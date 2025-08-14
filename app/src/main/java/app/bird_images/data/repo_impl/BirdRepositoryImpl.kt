package app.bird_images.data.repo_impl

import app.bird_images.data.remote.BirdApi
import app.bird_images.domain.model.BirdImage
import app.bird_images.domain.repo.BirdRepository
import javax.inject.Inject

class BirdRepositoryImpl @Inject constructor(
    private val birdApi: BirdApi
) : BirdRepository {
    override suspend fun fetchRandomBird(): Result<BirdImage> {
        return try {
            val dto = birdApi.getBirdImage()
            val url = dto.link?.takeIf { it.isNotBlank() }
                ?: return Result.failure(Exception("Empty Image Url"))
            Result.success(BirdImage(url))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}