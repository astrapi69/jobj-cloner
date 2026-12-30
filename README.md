# Overview

<div style="text-align: center">

[![Java CI with Gradle](https://github.com/astrapi69/jobj-cloner/actions/workflows/gradle.yml/badge.svg)](https://github.com/astrapi69/jobj-cloner/actions/workflows/gradle.yml)
[![Coverage Status](https://codecov.io/gh/astrapi69/jobj-cloner/branch/develop/graph/badge.svg)](https://codecov.io/gh/astrapi69/jobj-cloner)
[![Open Issues](https://img.shields.io/github/issues/astrapi69/jobj-cloner.svg?style=flat)](https://github.com/astrapi69/jobj-cloner/issues)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/jobj-cloner)](https://central.sonatype.com/artifact/io.github.astrapi69/jobj-cloner)
[![Javadocs](http://www.javadoc.io/badge/io.github.astrapi69/jobj-cloner.svg)](http://www.javadoc.io/doc/io.github.astrapi69/jobj-cloner)
[![MIT License](http://img.shields.io/badge/license-MIT-brightgreen.svg?style=flat)](http://opensource.org/licenses/MIT)
[![Donate](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)
[![Hits Of Code](https://hitsofcode.com/github/astrapi69/jobj-cloner?branch=develop)](https://hitsofcode.com/github/astrapi69/jobj-cloner/view?branch=develop)

</div>

Utility library for simply clone java objects.

> Share this library with friends on Twitter and everywhere else you can
>
> If you love this project
> [![Donation](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)

## Note

No animals were harmed in the making of this library.

## License

The source code comes under the liberal MIT License, making jobj-cloner great for all types of applications.

## gradle dependency

Replace the variable ${latestVersion} with the current latest
version: [![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/jobj-cloner)](https://central.sonatype.com/artifact/io.github.astrapi69/jobj-cloner)

You can first define the version in the ext section and add than the following gradle dependency to
your project `build.gradle` if you want to import the core functionality of jobj-cloner:

define version in file gradle.properties

```
jobjClonerVersion=${latestVersion}
```

or in build.gradle ext area

```
    jobjClonerVersion = "${latestVersion}"
```

then add the dependency to the dependencies area

```
    implementation("io.github.astrapi69:jobj-cloner:$jobjClonerVersion")
```

## Maven dependency

The library is on Maven Central. Check out [Maven Central](https://central.sonatype.com/artifact/io.github.astrapi69/jobj-cloner) for the latest release.

Add the following maven dependency to your project `pom.xml` if you want to import the core
functionality of jobj-cloner:

Than you can add the dependency to your dependencies:

    <properties>
            ...
        <!-- jobj-cloner version -->
        <jobj-cloner.version>${latestVersion}</jobj-cloner.version>
            ...
    </properties>
            ...
        <dependencies>
            ...
            <!-- jobj-cloner DEPENDENCY -->
            <dependency>
                <groupId>io.github.astrapi69</groupId>
                <artifactId>jobj-cloner</artifactId>
                <version>${jobj-cloner.version}</version>
            </dependency>
            ...
        </dependencies>

## Support this project

If jobj-cloner is useful to you, a star on [GitHub](https://github.com/astrapi69/jobj-cloner) helps others find it.
Sharing it or reporting a bug helps just as much.

If you would like to contribute financially, the channels are on the repository's Sponsor button, which
reads [.github/FUNDING.yml](.github/FUNDING.yml): GitHub Sponsors, Liberapay, Ko-fi and PayPal.

## Semantic Versioning

The versions of jobj-cloner are maintained with the Semantic Versioning guidelines.

Release version numbers will be incremented in the following format:

`<major>.<minor>.<patch>`

For detailed information on versioning you can visit
the [wiki page](https://github.com/lightblueseas/mvn-parent-projects/wiki/Semantic-Versioning).

## What can i do to support this project

You can donate or contribute solve issues or pull request. Every support are welcome.

## Releasing

What a release consists of, in the order it is run:

1. **One pull request** with the CHANGELOG entry and `projectVersion` without `-SNAPSHOT`, the build green on it and
   `scripts/check-reproducible.sh` reporting the five artifacts identical. The build compares the public API with the
   last release, which `apiBaselineVersion` in `gradle.properties` names.
2. **The release gate** on the head of that pull request: the family's `library-gate.yml` in
   [astrapi69/astrapi69](https://github.com/astrapi69/astrapi69), started by `workflow_dispatch`, once per consumer of
   the family (mystic-crypt), each built and tested against the candidate.
3. **Tag the merge commit** `RELEASE-X.Y` and push the tag. `./gradlew tagRelease` refuses a `-SNAPSHOT` version.
   `publish.yml` uploads to the Central Portal, where the maintainer releases the deployment. A pushed tag is never
   moved or deleted; a failed run is fixed on the branch and run again.
4. **Verify on Central**: the pom, the jar and their `.asc`, and `gpg --verify` reporting the signing subkey.
5. **`main` follows the release**: a fast-forward onto the tag where `main` is an ancestor,
   `git push origin "RELEASE-X.Y^{}:main"`, else a merge of the tag; never a force push.
6. **GitHub release** from the CHANGELOG entry, published after the verification.
7. **Open the next cycle**: `projectVersion` to the next `-SNAPSHOT`, `apiBaselineVersion` to the release, and an
   empty CHANGELOG heading.

## Want to Help and improve it? ###

The source code for jobj-cloner are on GitHub. Please feel free to fork and send pull requests!

Create your own fork of [astrapi69/jobj-cloner/fork](https://github.com/astrapi69/jobj-cloner/fork)

To share your changes, [submit a pull request](https://github.com/astrapi69/jobj-cloner/pull/new/develop).

Don't forget to add new units tests on your changes.

## Contacting the Developers

Do not hesitate to contact the jobj-cloner developers with your questions, concerns, comments, bug reports, or feature
requests.

- Feature requests, questions and bug reports can be reported at
  the [issues page](https://github.com/astrapi69/jobj-cloner/issues).

## Similar projects

## Credits
