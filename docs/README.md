# version

A modular **versioning toolkit** - version types, parsing, manipulation, automatic derivation from Git, and
build integration.

Cross-platform (JVM, JS, Scala Native) with sbt integration and a CLI binary.

## Overview

Traditional versioning tools derive version numbers from repository _history_ - counting commits since the last tag,
appending distance suffixes, or inferring from branch patterns. This answers "how far are we from the last release?" but
leaves the _intended next version_ implicit.

`version` inverts this paradigm: developers declare the **target version** through commit message directives, and the
system validates and enforces that intent. Snapshots represent pre-releases of the _upcoming_ version, not post-release
distances from a _previous_ one.

| Paradigm                         | Question Answered             | Snapshot Semantics                          |
|----------------------------------|-------------------------------|---------------------------------------------|
| History-based (e.g., sbt-dynver) | "How far since last release?" | `1.2.3+5-abc1234` (5 commits after 1.2.3)   |
| Intent-based (version)           | "What are we releasing next?" | `1.3.0-SNAPSHOT+...` (working toward 1.3.0) |

See the [Full documentation](https://dev.shuwari.africa/version/docs/) for detail.

---

## Quick Start

### sbt Plugin

> **Note:** Requires sbt 2.1 or later.

Add to `project/plugins.sbt`:

```scala
addSbtPlugin("africa.shuwari" % "sbt-version" % "@VERSION@")
```

The plugin automatically derives and sets `version` for all projects.

### Library

```scala
//> using dep "africa.shuwari::version::@VERSION@"

import version.semver.*

// Parse: Either[ParseError, SemVer]
val parsed = SemVer.parse("2.1.0-rc.1+abc1234.123")

// Construct
val release = SemVer(Major(1), Minor(2), Patch(3)) // 1.2.3

// Operations
release.next[Minor]  // 1.3.0
release.as[Snapshot] // 1.2.3-SNAPSHOT
release.as[Alpha]    // 1.2.3-alpha.1
```

### Commit Directives

Embed directives anywhere in commit messages to control versioning:

```text
target: 2.5.0           # Set explicit target
version: major          # Increment major (1.2.3 -> 2.0.0)
version: minor          # Increment minor (1.2.3 -> 1.3.0)
version: patch          # Increment patch (1.2.3 -> 1.2.4)
```

Standalone shorthands (requires non-empty text after colon), and bracketed forms:

```text
breaking: Remove deprecated API     # Major increment
feat: Add caching support           # Minor increment
fix: Handle edge case               # Patch increment
[breaking]                          # Major increment (bracketed)
[feat]                              # Minor increment (bracketed)
```

During initial development (major version `0`), a `major`/`breaking` change advances the minor component; `1.0.0` is
reached only with `stable`, `target: 1.0.0` or `version: major: 1`.

## Modules

| Module               | Platforms       | Description                             |
|----------------------|-----------------|------------------------------------------|
| `version`            | JVM, JS, Native | Version model, parsing, operations      |
| `version-resolution` | JVM, Native     | Git-based version derivation            |
| `version-eff`        | JVM, Native     | Derivation as a cats-effect program     |
| `version-cli`        | Native          | CLI binary (shipped on GitHub Releases) |
| `sbt-version`        | sbt 2.1+        | Build integration                       |

---

## Licence

Apache 2.0
