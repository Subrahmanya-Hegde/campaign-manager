package com.hegde.profile.repository;

import com.aerospike.client.Bin;
import com.aerospike.client.IAerospikeClient;
import com.aerospike.client.Key;
import com.hegde.profile.config.AerospikeProperties;
import com.hegde.profile.domain.Profile;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProfileRepository {
    private final IAerospikeClient client;
    private final AerospikeProperties props;

    public ProfileRepository(IAerospikeClient client, AerospikeProperties props) {
        this.client = client;
        this.props = props;
    }

    public Optional<Profile> findById(String userId){
        var key = new Key(props.namespace(), props.set(), userId);
        var record = client.get(null, key);
        return Optional.ofNullable(record)
                .map(r -> new Profile(userId,
                        record.getString("email"),
                        record.getString("phone"))
                );
    }

    public void save(Profile p) {
        Key key = new Key(props.namespace(), props.set(), p.userId());
        client.put(null, key,
                new Bin("email", p.email()),
                new Bin("phone", p.phone())
        );
    }
}
