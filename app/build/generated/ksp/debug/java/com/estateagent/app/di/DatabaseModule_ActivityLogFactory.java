package com.estateagent.app.di;

import com.estateagent.app.data.local.ActivityLogDao;
import com.estateagent.app.data.local.AppDatabase;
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
public final class DatabaseModule_ActivityLogFactory implements Factory<ActivityLogDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ActivityLogFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ActivityLogDao get() {
    return activityLog(dbProvider.get());
  }

  public static DatabaseModule_ActivityLogFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ActivityLogFactory(dbProvider);
  }

  public static ActivityLogDao activityLog(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.activityLog(db));
  }
}
