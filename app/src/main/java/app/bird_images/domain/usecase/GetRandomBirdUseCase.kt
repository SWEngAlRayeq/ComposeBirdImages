package app.bird_images.domain.usecase

import app.bird_images.domain.model.BirdImage
import app.bird_images.domain.repo.BirdRepository
import javax.inject.Inject

class GetRandomBirdUseCase @Inject constructor(
    private val birdRepository: BirdRepository
) {
    suspend operator fun invoke(): Result<BirdImage> {
        return birdRepository.fetchRandomBird()
    }
}