# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [unreleased]

## [2.3.0] - 2026-12-09

### Added

- Added callback methods (`object`, `memberObject`, `array`, and `memberArray`) that
  start the JSON structure, invoke the consumer callback with the writer, and end the
  structure automatically
- Added the `JsonStringWriter` class as a convenience to write JSON to a string
- The `JsonWriter` class now provides the `getWriter` method to obtain the underlying `Writer`

### Changed

- The unit test methods are now package private rather than public in keeping with
  modern JUnit best practice
- Updated Gradle version
- Updated dependency versions

## [2.2.0] - 2026-11-15

### Added

- Added convenience methods to write empty arrays and objects.

## [2.1.0] - 2025-12-26

### Added

- Added a `flush` method. This is useful when using the default constructor to flush the standard output.

## [2.0.0] - 2024-10-25

### Changed

- The library has been migrated from JSR 305 to [JSpecify](https://jspecify.dev/) for `null` checking
- Use the [cthing-projectversion](https://github.com/cthing/cthing-projectversion) library
  [ProjectVersion](https://javadoc.io/doc/org.cthing/cthing-projectversion/latest/org/cthing/projectversion/ProjectVersion.html)
  object for the project version

## [1.0.0] - 2024-04-14

### Added

- First release

[unreleased]: https://github.com/cthing/jsonwriter/compare/2.3.0...HEAD
[2.3.0]: https://github.com/cthing/jsonwriter/releases/tag/2.3.0
[2.2.0]: https://github.com/cthing/jsonwriter/releases/tag/2.2.0
[2.1.0]: https://github.com/cthing/jsonwriter/releases/tag/2.1.0
[2.0.0]: https://github.com/cthing/jsonwriter/releases/tag/2.0.0
[1.0.0]: https://github.com/cthing/jsonwriter/releases/tag/1.0.0
