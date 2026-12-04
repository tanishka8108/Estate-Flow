package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.CustomerDao;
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
public final class DatabaseModule_CustomerFactory implements Factory<CustomerDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_CustomerFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CustomerDao get() {
    return customer(dbProvider.get());
  }

  public static DatabaseModule_CustomerFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_CustomerFactory(dbProvider);
  }

  public static CustomerDao customer(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.customer(db));
  }
}
