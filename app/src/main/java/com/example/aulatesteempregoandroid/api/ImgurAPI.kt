package com.example.aulatesteempregoandroid.api

import com.example.aulatesteempregoandroid.api.model.Resultado
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ImgurAPI {

    @GET("gallery/search/") //?q=cats
    suspend fun pesquisarImagensGaleria(
        @Query("q") q: String
    ): Response<Resultado>

}