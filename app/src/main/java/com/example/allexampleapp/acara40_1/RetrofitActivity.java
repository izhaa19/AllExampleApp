package com.example.allexampleapp.acara40_1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitActivity extends AppCompatActivity {
    private TextView tvResult;

    interface ApiService {
        @GET("posts/1")
        Call<Post> getPost();
    }

    class Post {
        int userId;
        int id;
        String title;
        String body;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tvResult = new TextView(this);
        setContentView(tvResult);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        api.getPost().enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post post = response.body();
                    tvResult.setText("Retrofit Response:\n" + post.title + "\n" + post.body);
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                tvResult.setText("Retrofit Error: " + t.getMessage());
            }
        });
    }
}
