package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.SiteVisitDao;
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
public final class DatabaseModule_VisitFactory implements Factory<SiteVisitDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_VisitFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public SiteVisitDao get() {
    return visit(dbProvider.get());
  }

  public static DatabaseModule_VisitFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_VisitFactory(dbProvider);
  }

  public static SiteVisitDao visit(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.visit(db));
  }
}
