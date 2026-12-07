# Project Cine Kronusboss - API Gateway

## Overview

This project is an API Gateway for Cine KronusBoss, built using Kotlin and Spring Cloud Gateway. The gateway serves as a
single entry point for all client requests, routing them to the appropriate backend services. It provides features such
as routing, request filtering, and global CORS configuration.

## Features

- **Global CORS Configuration**: Allows cross-origin requests from any origin.
- **Routing**: Routes client requests to various backend services based on URL paths.
- **Request Filtering**: Implements custom filters for authentication and authorization.

## Dependencies

- Kotlin
- Spring Cloud Gateway

## Gateway request budgets

The normal authenticated API route has independently configurable Redis request budgets:

- `GATEWAY_AUTH_REPLENISH_RATE` (default `15` requests/second)
- `GATEWAY_AUTH_BURST_CAPACITY` (default `40` requests)

Login, public and restricted routes retain their existing conservative budgets. All routes still enforce a finite limiter; authentication, authorization and routing are unchanged. Both new variables are optional. To restore the former normal API defaults, set the variables to `5` and `10`, respectively. Monitor upstream latency, error rates and rate-limit responses during deployment; do not generate synthetic bursts against production.

## Upstream DNS cache

The Reactor Netty HTTP client caps successful DNS cache entries at 5 seconds, sets no minimum TTL, and caches failed lookups for 3 seconds. This helps the gateway refresh an internal service address after container replacement; it does not retry writes or fix Docker network failures. No new environment variables are required. Existing pooled connections can still fail during an upstream restart.
