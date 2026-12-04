package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.ShareHistoryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class DatabaseModule_ShareHistoryFactory implements Factory<ShareHistoryDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ShareHistoryFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ShareHistoryDao get() {
    return shareHistory(dbProvider.get());
  }

  public static DatabaseModule_ShareHistoryFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ShareHistoryFactory(dbProvider);
  }

  public static ShareHistoryDao shareHistory(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.shareHistory(db));
  }
}
