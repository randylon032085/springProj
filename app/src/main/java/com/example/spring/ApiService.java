package com.example.spring;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @GET("/v3/users")
    Call<List<UserModel>>getUSer();

    @POST("/v3/users")
    Call<UserModel>createUser(@Body UserModel userModel);

    @DELETE("/v3/users/{id}")
    Call<Void>deleteUser(@Path("id") Long id );

}
