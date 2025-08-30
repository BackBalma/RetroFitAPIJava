package com.ayudantia.retrofitjava.service;

import com.ayudantia.retrofitjava.model.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface UserService {
    @GET("/users")
    public Call<List<User>> getAllUsers();
}
