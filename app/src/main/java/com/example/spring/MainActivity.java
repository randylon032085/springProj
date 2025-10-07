package com.example.spring;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import adapters.UserAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    Button getUserButton, createUserBut, searchByNameBut, deleteButton;
    TextView getuserView;
    ApiService apiService;
    EditText editTextUser, editTextEmail, editId;

    List<UserModel> users = new ArrayList<>();

    RecyclerView rv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        getUserButton = findViewById(R.id.getAllUser);
        getuserView = findViewById(R.id.getUserView);
        createUserBut = findViewById(R.id.CreateUser);
        searchByNameBut = findViewById(R.id.searchByName);
        editTextUser = findViewById(R.id.inputUser);
        editTextEmail = findViewById(R.id.inputEmail);
        deleteButton = findViewById(R.id.delButton);
        editId = findViewById(R.id.idText);

        rv = findViewById(R.id.recView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        //create API service

        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);


        getUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fetchUsers();
            }
        });

        createUserBut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            //trapings
                String name = editTextUser.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                if(name.isEmpty() || email.isEmpty()){ getuserView.setText("Please complete the field");return;}
                getuserView.setText("");
                apiService.createUser(new UserModel(name,email)).enqueue(new Callback<UserModel>() {
                    @Override
                    public void onResponse(Call<UserModel> call, Response<UserModel> response) {
                        if(response.isSuccessful() && response.body()!=null){
                            getuserView.setText("Created: " + response.body().getName());
                        }else{
                            getuserView.setText("Create Failed" + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<UserModel> call, Throwable t) {
                        getuserView.setText(t.getMessage());
                    }
                });

            }
        });

        searchByNameBut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Long userId = Long.parseLong(editId.getText().toString());
                apiService.deleteUser(userId).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        Toast.makeText(MainActivity.this, "Successful Deleted", Toast.LENGTH_SHORT).show();
                        apiService.getUSer().enqueue(new Callback<List<UserModel>>() {
                            @Override
                            public void onResponse(Call<List<UserModel>> call, Response<List<UserModel>> response) {
                                if(response.isSuccessful() && response.body()!=null){
                                    StringBuilder sb = new StringBuilder("All Users: \n");
                                    users.clear();
                                    for(UserModel user : response.body()){
                                        sb.append(user.getId()).append(".").append(user.getName()).append(" ->").append(user.getEmail()).append("\n");
                                        users.add(user);
                                    }

                                    Log.d("tao" , users.toString());
                                    UserAdapter userAdapter = new UserAdapter(users);

                                    rv.setAdapter(userAdapter);
                                    getuserView.setText(sb.toString());
                                }


                            }

                            @Override
                            public void onFailure(Call<List<UserModel>> call, Throwable t) {
                                getuserView.setText(t.getMessage());
                            }
                        });
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "" + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });


    }

    public void fetchUsers(){
        apiService.getUSer().enqueue(new Callback<List<UserModel>>() {
            @Override
            public void onResponse(Call<List<UserModel>> call, Response<List<UserModel>> response) {
                if(response.isSuccessful() && response.body()!=null){
                    StringBuilder sb = new StringBuilder("All Users: \n");
                    users.clear();
                    for(UserModel user : response.body()){
                        sb.append(user.getId()).append(".").append(user.getName()).append(" ->").append(user.getEmail()).append("\n");
                        users.add(user);
                    }

                    Log.d("tao" , users.toString());
                    UserAdapter userAdapter = new UserAdapter(users);

                    rv.setAdapter(userAdapter);
                    getuserView.setText(sb.toString());
                }


            }

            @Override
            public void onFailure(Call<List<UserModel>> call, Throwable t) {
                getuserView.setText(t.getMessage());
            }
        });
    }
}

