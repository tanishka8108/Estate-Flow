package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.LeadDao;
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
public final class DatabaseModule_LeadFactory implements Factory<LeadDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_LeadFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public LeadDao get() {
    return lead(dbProvider.get());
  }

  public static DatabaseModule_LeadFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_LeadFactory(dbProvider);
  }

  public static LeadDao lead(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.lead(db));
  }
}
