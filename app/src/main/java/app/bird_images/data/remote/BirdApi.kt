package app.bird_images.data.remote

import app.bird_images.data.model.BirdImageDto
import retrofit2.http.GET

interface BirdApi {

    @GET("img/birb")
    suspend fun getBirdImage(): BirdImageDto

}