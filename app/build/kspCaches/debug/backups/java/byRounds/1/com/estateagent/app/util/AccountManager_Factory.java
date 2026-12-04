package com.estateagent.app.util;

import android.content.Context;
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
public final class AccountManager_Factory implements Factory<AccountManager> {
  private final Provider<Context> ctxProvider;

  private final Provider<AppSettings> settingsProvider;

  public AccountManager_Factory(Provider<Context> ctxProvider,
      Provider<AppSettings> settingsProvider) {
    this.ctxProvider = ctxProvider;
    this.settingsProvider = settingsProvider;
  }

  @Override
  public AccountManager get() {
    return newInstance(ctxProvider.get(), settingsProvider.get());
  }

  public static AccountManager_Factory create(Provider<Context> ctxProvider,
      Provider<AppSettings> settingsProvider) {
    return new AccountManager_Factory(ctxProvider, settingsProvider);
  }

  public static AccountManager newInstance(Context ctx, AppSettings settings) {
    return new AccountManager(ctx, settings);
  }
}
