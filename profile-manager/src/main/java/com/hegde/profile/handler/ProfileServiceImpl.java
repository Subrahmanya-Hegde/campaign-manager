package com.hegde.profile.handler;

import com.hegde.profile.grpc.GetProfileRequest;
import com.hegde.profile.grpc.Profile;
import com.hegde.profile.grpc.ProfileServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
public class ProfileServiceImpl extends ProfileServiceGrpc.ProfileServiceImplBase {

    @Override
    public void getProfile(GetProfileRequest request, StreamObserver<Profile> responseObserver) {
        var profile = Profile.newBuilder()
                .setUserId(UUID.randomUUID().toString())
                .setEmail("hegde@gmail.com")
                .setPhone("+919999999999999")
                .build();
        responseObserver.onNext(profile);
        responseObserver.onCompleted();
    }
}
