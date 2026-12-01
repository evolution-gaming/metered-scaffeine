[![Build Status](https://travis-ci.org/evolution-gaming/metered-scaffeine.svg)](https://travis-ci.org/evolution-gaming/metered-scaffeine) [![Coverage Status](https://coveralls.io/repos/evolution-gaming/metered-scaffeine/badge.svg)](https://coveralls.io/r/evolution-gaming/metered-scaffeine) [ ![version](https://api.bintray.com/packages/evolutiongaming/maven/metered-scaffeine/images/download.svg) ](https://bintray.com/evolutiongaming/maven/metered-scaffeine/_latestVersion)

# metered-scaffeine 
Scaffeine cache integrated with Prometheus metrics and support for scala ExecutionContext

## Installation

```scala
addSbtPlugin("com.evolution" % "sbt-artifactory-plugin" % "0.0.2")

libraryDependencies += "com.evolutiongaming" %% "metered-scaffeine" % "5.0.0"
```

## Metrics

Caches record their statistics with the Prometheus client 1.x:

```scala
Scaffeine().asyncCache[K, V]("cache_name", prometheusRegistry)(loader)
```

The metrics are `<name>_hits_total`, `_misses_total`, `_evictions_total`, `_blocking_calls_total`,
`_load_result_total`, `_load_time` and `_estimated_size`.

To record them elsewhere implement `MeteredStatsCounter` and pass it to `Scaffeine().meteredAsyncCache`.

## Migrating from 4.x

5.0.0 removes the Prometheus simpleclient 0.x API that 4.2.0 deprecated:

- `MetricsStatsCounter` is gone, use `PrometheusV1MetricsStatsCounter`.
- `asyncCache` takes a `PrometheusRegistry` of the client 1.x instead of a `CollectorRegistry`.
- `simpleclient_common` is no longer a dependency, and `prometheus-metrics-core` is no longer optional.
- When moving from the 0.x client, the counters get the `_total` suffix, which the 1.x client adds on its own
  (`<name>_hits` becomes `<name>_hits_total`), and the `_load_time` quantiles are computed over the last 5 minutes
  instead of 10.
