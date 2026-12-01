---
title: sbt Plugin
---

# `sbt-version` Plugin

Integrates automatic version derivation into sbt builds.

```scala
addSbtPlugin("africa.shuwari" % "sbt-version" % "@VERSION@")
```

`sbt-version` is an sbt `AutoPlugin` and is automatically enabled. Once added, `ThisBuild / version` is derived from Git state without intervention.

## Behaviour

A clean, annotated tag resolves to that exact version; otherwise the plugin resolves a snapshot of the release the
working tree is heading towards.

By default, `version` renders the numbers and any pre-release and stops there - `1.2.4-SNAPSHOT` - so the coordinate a
dependent build pins stays stable across publishes. Configure [`versionResolver`](settings.md#versionresolver) with a
formatter to publish the build metadata as well:

```scala
versionResolver := VersionResolver.withDefaults[SemVer]
  .withFormatter(SemVer.Formatter.Full)
```

## At a Release Tag

```bash
git tag -a v1.2.3 -m "Release 1.2.3"
```

```
> show version
[info] 1.2.3
```

## During Development

```
> show version
[info] 1.2.4-SNAPSHOT
```

## With Full Rendering

```scala
versionResolver := VersionResolver.withDefaults[SemVer]
  .withFormatter(SemVer.Formatter.Full)
```

```
> show version
[info] 1.2.4-SNAPSHOT+202605170145.main.0123456789abcdef0123456789abcdef01234567
```

The commit SHA is emitted at full hash length so the rendered string round-trips through `SemVer.parse`. To produce
a shorter form (still well-formed SemVer build metadata) configure `Formatter.Full.withShaLength`:

```scala
versionResolver := VersionResolver.withDefaults[SemVer]
  .withFormatter(SemVer.Formatter.Full.withShaLength(12))
```

```
> show version
[info] 1.2.4-SNAPSHOT+202605170145.main.0123456789ab
```

---

## Requirements

- **sbt 2.1 or later**
- **Git repository** - detached worktrees supported via `versionBranchOverride`

If your CI fetches shallow clones, ensure relevant tags are present. For detached HEAD builds, supply the branch via
`VERSION_BRANCH` or `versionBranchOverride`.

### See Also

- [Settings](settings.md) - all configuration keys
- [Automatic Versioning](../versioning/overview.md) - how version derivation works
