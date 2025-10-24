package com.tracao.avaliador.di

import android.content.Context
import androidx.room.Room
import com.tracao.avaliador.data.db.AppDatabase
import com.tracao.avaliador.data.dao.*
import com.tracao.avaliador.data.repo.Repository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Modules {
  @Provides @Singleton
  fun provideDb(@ApplicationContext ctx: Context) =
    Room.databaseBuilder(ctx, AppDatabase::class.java, "avaliador.db").build()

  @Provides fun provideItemDao(db: AppDatabase) = db.itemDao()
  @Provides fun provideSupplierDao(db: AppDatabase) = db.supplierDao()
  @Provides fun provideEvaluationDao(db: AppDatabase) = db.evaluationDao()

  @Provides @Singleton
  fun provideRepo(
    itemDao: ItemDao,
    supplierDao: SupplierDao,
    evalDao: EvaluationDao,
    @ApplicationContext ctx: Context
  ) = Repository(itemDao, supplierDao, evalDao, ctx)
}
