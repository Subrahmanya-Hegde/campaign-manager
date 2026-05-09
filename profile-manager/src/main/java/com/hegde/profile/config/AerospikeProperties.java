package com.hegde.profile.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "aerospike")
public record AerospikeProperties(String host, int port, String namespace, String set) {}