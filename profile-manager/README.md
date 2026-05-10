# Profile Manager
This service manages profiles of the users and their communication preferences.

## Testing
1. Run Aerospike
   ```commandline
   docker run -d --name aerospike\ -p 3000-3002:3000-3002 \ aerospike/aerospike-server:7.0
   ``` 
2. Discover services
   ```commandline
   grpcurl -plaintext localhost:9090 list
   ```
3. GetProfile
   ```commandline
   grpcurl -plaintext -d '{"user_id": "u123"}' \
   localhost:9090 profile.ProfileService/GetProfile
   ```
### Quick Load Testing
Install ghz.
```commandline
brew install ghz
```
Run this from `profile-manager` folder. 
```commandline
ghz --insecure \
  --proto src/main/proto/profile.proto \
  --call profile.ProfileService/GetProfile \
  -d '{"user_id":"u123"}' \
  -n 1000 -c 10 \
  localhost:9090
```

## Useful commands
1. Insert element into aerospike
   ```commandline
   docker run --rm -it aerospike/aerospike-tools\ aql -h host.docker.internal
   INSERT INTO test.profiles (PK, email, phone) VALUES ('u123', 'sub@example.com', '+919999999999');
   SELECT * FROM test.profiles WHERE PK='u123';
   ```
