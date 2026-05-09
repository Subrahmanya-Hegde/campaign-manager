package com.hegde.profile.handler;

import com.hegde.profile.grpc.GetProfileRequest;
import com.hegde.profile.grpc.Profile;
import com.hegde.profile.grpc.ProfileServiceGrpc;
import com.hegde.profile.repository.ProfileRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@AllArgsConstructor
public class ProfileServiceImpl extends ProfileServiceGrpc.ProfileServiceImplBase {

    private final ProfileRepository profileRepository;

    @Override
    public void getProfile(GetProfileRequest request, StreamObserver<Profile> responseObserver) {
        profileRepository.findById(request.getUserId())
                .ifPresentOrElse( profile -> {
                    responseObserver.onNext(toProfileRPC(profile));
                    responseObserver.onCompleted();
                },
                () -> responseObserver.onError(Status.NOT_FOUND
                        .withDescription("profile not found: " + request.getUserId())
                        .asRuntimeException())
                );
    }

    private Profile toProfileRPC(com.hegde.profile.domain.Profile profileFromDb){
        return Profile.newBuilder()
                .setUserId(profileFromDb.userId())
                .setEmail(profileFromDb.email())
                .setPhone(profileFromDb.phone())
                .build();
    }
}
