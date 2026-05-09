package com.hegde.profile.config;

import com.aerospike.client.AerospikeClient;
import com.aerospike.client.IAerospikeClient;
import com.hegde.profile.domain.Profile;
import com.hegde.profile.repository.ProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AerospikeConfig{

    @Bean(destroyMethod = "close")
    public IAerospikeClient aerospikeClient(AerospikeProperties props) {
        return new AerospikeClient(props.host(), props.port());
    }

    @Bean
    @org.springframework.context.annotation.Profile("!prod")
    CommandLineRunner seed(ProfileRepository repo) {
        return args -> repo.save(new Profile("hegde", "sub@example.com", "+919999999999"));
    }
}