package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.FollowUpDao;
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
public final class DatabaseModule_FollowUpFactory implements Factory<FollowUpDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_FollowUpFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FollowUpDao get() {
    return followUp(dbProvider.get());
  }

  public static DatabaseModule_FollowUpFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_FollowUpFactory(dbProvider);
  }

  public static FollowUpDao followUp(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.followUp(db));
  }
}
