package com.ayudantia.retrofitjava.service;

import com.ayudantia.retrofitjava.model.User;

import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

public class UserServiceFactory {
    public static UserService makeRetrofitService()
    {
        Retrofit retrofit=new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
        return retrofit.create(UserService.class);
    }
}
