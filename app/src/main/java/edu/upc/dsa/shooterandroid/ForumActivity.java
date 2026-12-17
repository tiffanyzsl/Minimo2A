package edu.upc.dsa.shooterandroid;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ForumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forum);

        ListView lista = findViewById(R.id.listaForum);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8080/dsaApp/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);

        api.getForum().enqueue(new Callback<List<Forum>>() {
            @Override
            public void onResponse(Call<List<Forum>> call, Response<List<Forum>> response) {
                if (response.isSuccessful()) {
                    List<String> filas = new ArrayList<>();
                    for (Forum f : response.body()) {
                        filas.add(f.getUser() + ": " + f.getMessage() + " (" + f.getDate() + ")");
                    }
                    lista.setAdapter(new ArrayAdapter<>(ForumActivity.this,
                            android.R.layout.simple_list_item_1, filas));
                } else {
                    Toast.makeText(ForumActivity.this, "Error: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Forum>> call, Throwable t) {
                Toast.makeText(ForumActivity.this, "Fallo: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}