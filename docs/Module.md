# Module Keypop Card KMP API

Kotlin Multiplatform transcription of the **Terminal Card API** specification proposed by the
[Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/) open-source
project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API is the one a card extension speaks: it carries the APDU requests and responses exchanged with a card,
and the contracts through which an extension plugs into the selection machinery. It is the backside of the
Terminal Reader API, which the application sees. It declares no behaviour and carries no platform-specific
code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/card/latest-3.0/#sec_class_diagram) gives the overall picture; the
signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-3.0` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Card API](https://docs.terminal-api.calypsonet.org/card/latest-3.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

The two packages follow the logical namespaces of the specification: `card` holds what the reader
implementation exposes -- the responses, the proxy reader and the errors -- and `card.spi` the contracts a
card extension implements, together with the requests it builds.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
