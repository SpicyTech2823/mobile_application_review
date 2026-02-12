package kh.edu.rupp.ite.review;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("kimsongsao/node-rest-api-with-jwt/refs/heads/main/images/products.json")
    Call<List<Product>> getProducts();
}
