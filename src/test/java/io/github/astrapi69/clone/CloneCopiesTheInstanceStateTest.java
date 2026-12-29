/**
 * The MIT License
 *
 * Copyright (C) 2022 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.clone;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * What a clone made with reflection holds: the state of the instance it was made from, and nothing
 * of the class. The static array is the case of issue #1: a coverage probe in a static array was
 * replaced by a copy when an instance was cloned, and the tool went on counting in the original
 */
class CloneCopiesTheInstanceStateTest
{

	/** a class with a static array, as a coverage tool puts one into every class it measures */
	static class Holder
	{
		static int[] shared = new int[] { 1 };
		int value;
	}

	/** a class that hands state down to its subclasses */
	static class Base
	{
		static int[] sharedOfTheBase = new int[] { 1 };
		private String inherited = "default";
		int[] inheritedNumbers = new int[0];
	}

	/** a class between, without a field of its own */
	static class Between extends Base
	{
	}

	/** a class that inherits its state from two levels above and adds some */
	static class Derived extends Between
	{
		String own = "default";
	}

	/** a class whose superclass belongs to the JDK, which does not open its fields */
	static class OwnFailure extends Exception
	{
		private static final long serialVersionUID = 1L;
		int code;
	}

	/** a class with a field of each kind that jobj-reflect copies in a way of its own */
	static class Defaults
	{
		int[] numbers = { 1 };
		TimeUnit unit = TimeUnit.DAYS;
		String text = "default";
	}

	@Test
	@DisplayName("a static array stays the same array when an instance is cloned")
	void aStaticArrayStaysTheSameArray()
	{
		int[] before = Holder.shared;
		Holder source = new Holder();
		source.value = 7;

		Holder clone = CloneQuietlyExtensions.clone(source);

		assertSame(before, Holder.shared);
		assertNotSame(source, clone);
		assertEquals(7, clone.value);
	}

	@Test
	@DisplayName("a static array of a superclass stays the same array when an instance is cloned")
	void aStaticArrayOfASuperclassStaysTheSameArray()
	{
		int[] before = Base.sharedOfTheBase;

		CloneQuietlyExtensions.clone(new Derived());

		assertSame(before, Base.sharedOfTheBase);
	}

	@Test
	@DisplayName("the fields inherited from every superclass are copied like the own ones")
	void inheritedFieldsAreCopied()
	{
		Derived source = new Derived();
		source.own = "own";
		((Base)source).inherited = "inherited";
		source.inheritedNumbers = new int[] { 1, 2 };

		Derived clone = CloneQuietlyExtensions.clone(source);

		assertEquals("own", clone.own);
		assertEquals("inherited", ((Base)clone).inherited);
		assertArrayEquals(new int[] { 1, 2 }, clone.inheritedNumbers);
		assertNotSame(source.inheritedNumbers, clone.inheritedNumbers);
	}

	@Test
	@DisplayName("a superclass that does not open its fields does not prevent the clone")
	void aClosedSuperclassDoesNotPreventTheClone()
	{
		OwnFailure source = new OwnFailure();
		source.code = 7;

		OwnFailure clone = CloneQuietlyExtensions.clone(source);

		assertNotNull(clone);
		assertEquals(7, clone.code);
	}

	@Test
	@DisplayName("no clone is made of an object whose state lies in a closed superclass only")
	void noEmptyCloneOfAnObjectThatCannotBeRead()
	{
		assertNull(CloneQuietlyExtensions.clone(new StringBuilder("text")));
	}

	@Test
	@DisplayName("a field that is null in the source is null in the clone")
	void aNullFieldIsNullInTheClone()
	{
		Defaults source = new Defaults();
		source.numbers = null;
		source.unit = null;
		source.text = null;

		Defaults clone = CloneQuietlyExtensions.clone(source);

		assertNotNull(clone);
		assertNull(clone.numbers);
		assertNull(clone.unit);
		assertNull(clone.text);
	}

}
