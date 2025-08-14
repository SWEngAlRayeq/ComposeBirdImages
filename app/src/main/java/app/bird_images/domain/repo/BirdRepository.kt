package app.bird_images.domain.repo

import app.bird_images.domain.model.BirdImage

interface BirdRepository {
    suspend fun fetchRandomBird(): Result<BirdImage>
}