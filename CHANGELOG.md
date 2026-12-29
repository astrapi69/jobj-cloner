## Change log
----------------------

Version 2.2-SNAPSHOT
-------------

ADDED:

- new libs.versions.toml file for new automatic catalog versions update

CHANGED:

- update of gradle to new version 8.8
- update of gradle-plugin dependency 'com.diffplug.spotless:spotless-plugin-gradle' to new minor version 7.0.0.BETA1
- update of dependency jobj-reflect in minor version 2.4
- update of test dependency junit-jupiter to new version 5.11.0-M2
- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`, which signs with the signing subkey that the secret
  `GPG_KEY_ID` names. An upload leaves only from CI, a release only from its tag; a half-configured key
  and a release without a key are refused. The OSSRH this project published to is shut down: its settings
  are gone, and snapshots resolve from the Central Portal's snapshot repository

FIXED:

- the clone of an object no longer replaces the static arrays of its class with copies, copies the inherited fields too, and an object with a null array or a null enum can be cloned (#1)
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
