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

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Optional;

import io.github.astrapi69.reflection.ReflectionExtensions;

/**
 * The class {@link CloneObjectExtensions} provide methods for clone an object
 */
public final class CloneObjectExtensions
{

	private CloneObjectExtensions()
	{
	}

	/**
	 * Try to clone the given generic object.
	 *
	 * @param <T>
	 *            the generic type
	 * @param object
	 *            the object to clone
	 * @return The cloned object or null if the clone process failed.
	 * @throws NoSuchMethodException
	 *             Thrown if a matching method is not found or if the name is "&lt;init&gt;"or
	 *             "&lt;clinit&gt;".
	 * @throws IllegalAccessException
	 *             Thrown if this {@code Method} object is enforcing Java language access control
	 *             and the underlying method is inaccessible.
	 * @throws InvocationTargetException
	 *             Thrown if the property accessor method throws an exception
	 */
	@SuppressWarnings("unchecked")
	public static <T> T clone(final T object)
		throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		return (T)cloneObject(object);
	}

	/**
	 * Try to clone the given object that implements {@link Cloneable}.
	 *
	 * @param object
	 *            The object to clone.
	 * @return The cloned object or null if the clone process failed.
	 * @throws NoSuchMethodException
	 *             Thrown if a matching method is not found or if the name is "&lt;init&gt;"or
	 *             "&lt;clinit&gt;".
	 * @throws IllegalAccessException
	 *             Thrown if this {@code Method} object is enforcing Java language access control
	 *             and the underlying method is inaccessible.
	 * @throws InvocationTargetException
	 *             Thrown if the property accessor method throws an exception
	 */
	public static Object cloneCloneable(final Object object)
		throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		Object clone;
		if (object.getClass().isArray())
		{
			final Class<?> componentType = object.getClass().getComponentType();
			if (componentType.isPrimitive())
			{
				int length = Array.getLength(object);
				clone = Array.newInstance(componentType, length);
				while (length-- > 0)
				{
					Array.set(clone, length, Array.get(object, length));
				}
			}
			else
			{
				clone = ((Object[])object).clone();
			}
			if (clone != null)
			{
				return clone;
			}
		}

		final Class<?> clazz = object.getClass();
		final Method cloneMethod = clazz.getDeclaredMethod("clone");
		cloneMethod.setAccessible(true);
		return cloneMethod.invoke(object, (Object[])null);
	}

	/**
	 * Try to clone the given object.
	 *
	 * @param object
	 *            The object to clone.
	 * @return The cloned object or null if the clone process failed.
	 * @throws NoSuchMethodException
	 *             Thrown if a matching method is not found or if the name is "&lt;init&gt;"or
	 *             "&lt;clinit&gt;".
	 * @throws IllegalAccessException
	 *             Thrown if this {@code Method} object is enforcing Java language access control
	 *             and the underlying method is inaccessible.
	 * @throws InvocationTargetException
	 *             Thrown if the property accessor method throws an exception
	 */
	public static Object cloneObject(final Object object)
		throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		if (object == null)
		{
			return object;
		}
		Object clone = null;

		// Try to clone the object if it is 'Cloneable'
		if (object instanceof Cloneable)
		{
			clone = cloneCloneable(object);
		}

		// Try to clone the object with reflection
		if (clone == null)
		{
			Optional<Object> optional = cloneObjectWithReflection(object);
			if (optional.isPresent())
			{
				clone = optional.get();
			}
		}

		return clone;
	}

	/**
	 * Clones the given object with reflection: a new instance from the constructor without
	 * arguments that gets the values of the instance fields, the inherited ones included.<br>
	 * <br>
	 * Static fields belong to the class and are left alone. A final field keeps what the
	 * constructor gave it, and so do the fields of a superclass whose module does not open them,
	 * for instance a class of the JDK. The clone is shallow but for arrays, which are copied.
	 *
	 * @param <T>
	 *            the type parameter
	 * @param source
	 *            the source
	 * @return the optional with the clone or an empty optional if the object could not be cloned
	 */
	@SuppressWarnings("unchecked")
	public static <T> Optional<T> cloneObjectWithReflection(T source)
	{
		if (source instanceof String)
		{
			return Optional.of((T)new String(((String)source).getBytes()));
		}
		try
		{
			T clone = (T)source.getClass().getDeclaredConstructor().newInstance();
			boolean sourceIsClosed = isClosed(source.getClass());
			for (Class<?> type = source.getClass(); type != null; type = type.getSuperclass())
			{
				if (sourceIsClosed || !isClosed(type))
				{
					copyInstanceFields(source, clone, type);
				}
			}
			return Optional.of(clone);
		}
		catch (Exception e)
		{
			return Optional.empty();
		}
	}

	/**
	 * Copies the values of the instance fields that the given class declares
	 *
	 * @param source
	 *            the object to read from
	 * @param clone
	 *            the object to write to
	 * @param type
	 *            the class of both objects or one of its superclasses
	 * @throws IllegalAccessException
	 *             if a field can not be read or written
	 */
	private static void copyInstanceFields(final Object source, final Object clone,
		final Class<?> type) throws IllegalAccessException
	{
		for (Field field : type.getDeclaredFields())
		{
			if (!Modifier.isStatic(field.getModifiers()))
			{
				copyInstanceField(source, clone, field);
			}
		}
	}

	/**
	 * Copies the value of the given instance field. A null value is set here, because
	 * {@link ReflectionExtensions#copyFieldValue(Object, Object, Field)} fails on a null array and
	 * on a null enum
	 *
	 * @param source
	 *            the object to read from
	 * @param clone
	 *            the object to write to
	 * @param field
	 *            the instance field
	 * @throws IllegalAccessException
	 *             if the field can not be read or written
	 */
	private static void copyInstanceField(final Object source, final Object clone,
		final Field field) throws IllegalAccessException
	{
		boolean writable = !Modifier.isFinal(field.getModifiers()) && field.trySetAccessible();
		if (writable && field.get(source) == null)
		{
			field.set(clone, null);
			return;
		}
		ReflectionExtensions.copyFieldValue(source, clone, field);
	}

	/**
	 * Checks if the module of the given class keeps the fields of the class from
	 * {@link ReflectionExtensions}, which reads and writes them
	 *
	 * @param type
	 *            the class
	 * @return true if the fields can not be read
	 */
	private static boolean isClosed(final Class<?> type)
	{
		return !type.getModule().isOpen(type.getPackageName(),
			ReflectionExtensions.class.getModule());
	}

}
