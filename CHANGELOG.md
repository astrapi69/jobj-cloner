## Change log
----------------------

Version 3.1-SNAPSHOT
-------------

CHANGED:

- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

Version 3
-------------

The clone of an object leaves the static arrays of its class alone and has the fields it inherits from its superclasses too.
The version needs Java 25, which is why it is a new major version: the public API is the one of 2.1.

ADDED:

- new libs.versions.toml file for the versions, and the gradle plugin version-catalog-update in version 1.1.3, which
  updates it
- `./gradlew build` compares the public API with the last release on Maven Central: a break within a major version
  fails the build

CHANGED:

- this version needs Java 25, which makes it a new major version; 2.1 is the last one for Java 17
- update of gradle to new version 9.9.4
- update of gradle plugins: spotless to version 8.12.0, and versions to 0.67.0 under its new id
  'io.github.ben-manes.versions'
- update of dependency jobj-reflect in minor version 2.4, which brings io.github.astrapi69:modjenesis 1.2 into the
  runtime class path
- update of test dependencies: junit-jupiter to version 6.1.3, silly-collection to 30.0, test-object to 9.1 and
  vintage-time to 6
- Spotless keeps the license header, and tagRelease calls git itself
- a javadoc warning fails the build, and the pages are written in English whatever the locale of the machine
- two builds of the same commit give the same artifacts: the manifest no longer names the build time, the JDK's patch
  level and the operating system, and `.sdkmanrc` names the JDK the build and the workflows use. The local Maven
  repository is asked only with `-PuseMavenLocal`
- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`, which signs with the signing subkey that the secret
  `GPG_KEY_ID` names. An upload leaves only from CI, a release only from its tag; a half-configured key
  and a release without a key are refused. The OSSRH this project published to is shut down: its settings
  are gone, and snapshots resolve from the Central Portal's snapshot repository

REMOVED:

- the dependency 'io.github.kostaskougios:cloning': no class of this library uses it, and it brought org.objenesis into
  every consumer's class path
- the gradle plugins lombok, license and grgit, and with the license plugin the file LICENSE.txt in the jar, a template
  that named neither the year nor the owner

FIXED:

- the clone of an object no longer replaces the static arrays of its class with copies, copies the inherited fields too, except those of a superclass whose module does not open them, and an object with a null array or a null enum can be cloned (#1)
- the clone of a string no longer loses the characters that the default charset of the machine does not have

Version 2.1
-------------

ADDED:

- new dependency jobj-reflect in minor version 2.2
- modularization of the project

CHANGED:

- update of jdk to version 17
- update of gradle to new version 8.4

Version 2
-------------

ADDED:

- new extension class for clone quietly

Version 1
-------------

ADDED:

- new CHANGELOG.md file created

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
