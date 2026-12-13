package com.tvlite.common.health;

import java.time.Instant;

public record HealthResponse(String status, Instant time) {
}
