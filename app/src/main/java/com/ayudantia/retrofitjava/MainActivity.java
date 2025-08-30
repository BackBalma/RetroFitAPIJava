package com.ayudantia.retrofitjava;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ayudantia.retrofitjava.adapter.UserAdapter;
import com.ayudantia.retrofitjava.model.User;
import com.ayudantia.retrofitjava.service.UserService;
import com.ayudantia.retrofitjava.service.UserServiceFactory;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private UserService serviceRetrofit;
    private UserAdapter userAdapter;
    private RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView=findViewById(R.id.listaUsuarios);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        serviceRetrofit=UserServiceFactory.makeRetrofitService();
        obtenerTodosLosUsuarios();

    }
    public void obtenerTodosLosUsuarios(){
        Call<List<User>> call = serviceRetrofit.getAllUsers();
        call.enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if(response.isSuccessful()&&response.body()!=null){
                    List<User> users=response.body();
                    recyclerView.setAdapter(new UserAdapter(users));
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

}