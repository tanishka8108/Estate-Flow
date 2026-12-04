package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.DashboardDao;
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
public final class DatabaseModule_DashboardFactory implements Factory<DashboardDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_DashboardFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DashboardDao get() {
    return dashboard(dbProvider.get());
  }

  public static DatabaseModule_DashboardFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_DashboardFactory(dbProvider);
  }

  public static DashboardDao dashboard(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.dashboard(db));
  }
}
