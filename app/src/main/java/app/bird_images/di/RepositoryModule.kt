package app.bird_images.di

import app.bird_images.data.repo_impl.BirdRepositoryImpl
import app.bird_images.domain.repo.BirdRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindBirdRepository(impl: BirdRepositoryImpl): BirdRepository
}