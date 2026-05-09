# Profile Manager
This is service manages, profiles of the users and their communication preferences.

## Testing
1. Discover services
    ```commandline
    grpcurl -plaintext localhost:9090 list
    ```
2. GetProfile
    ```commandline
    grpcurl -plaintext -d '{"user_id": "u123"}' \
      localhost:9090 profile.ProfileService/GetProfile
    ```

