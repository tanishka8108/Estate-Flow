package com.estateagent.app.di;

import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.CustomerInterestDao;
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
public final class DatabaseModule_CustomerInterestFactory implements Factory<CustomerInterestDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_CustomerInterestFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CustomerInterestDao get() {
    return customerInterest(dbProvider.get());
  }

  public static DatabaseModule_CustomerInterestFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_CustomerInterestFactory(dbProvider);
  }

  public static CustomerInterestDao customerInterest(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.customerInterest(db));
  }
}
