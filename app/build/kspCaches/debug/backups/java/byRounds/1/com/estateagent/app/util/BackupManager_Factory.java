package com.estateagent.app.util;

import android.content.Context;
import com.estateagent.app.data.local.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class BackupManager_Factory implements Factory<BackupManager> {
  private final Provider<Context> ctxProvider;

  private final Provider<AppDatabase> dbProvider;

  public BackupManager_Factory(Provider<Context> ctxProvider, Provider<AppDatabase> dbProvider) {
    this.ctxProvider = ctxProvider;
    this.dbProvider = dbProvider;
  }

  @Override
  public BackupManager get() {
    return newInstance(ctxProvider.get(), dbProvider.get());
  }

  public static BackupManager_Factory create(Provider<Context> ctxProvider,
      Provider<AppDatabase> dbProvider) {
    return new BackupManager_Factory(ctxProvider, dbProvider);
  }

  public static BackupManager newInstance(Context ctx, AppDatabase db) {
    return new BackupManager(ctx, db);
  }
}
