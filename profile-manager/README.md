# Profile Manager
This is service manages, profiles of the users and their communication preferences.

## Testing
1. Run Aerospike
   ```commandline
   docker run -d --name aerospike\ -p 3000-3002:3000-3002 \ aerospike/aerospike-server:7.0
   ``` 
2. Discover services
   ```commandline
   grpcurl -plaintext localhost:9090 list
   ```
3GetProfile
   ```commandline
   grpcurl -plaintext -d '{"user_id": "u123"}' \
   localhost:9090 profile.ProfileService/GetProfile
   ```
### Useful commands
1. Insert element into aerospike
   ```commandline
   docker run --rm -it aerospike/aerospike-tools\ aql -h host.docker.internal
   INSERT INTO test.profiles (PK, email, phone) VALUES ('u123', 'sub@example.com', '+919999999999');
   SELECT * FROM test.profiles WHERE PK='u123';
   ```
