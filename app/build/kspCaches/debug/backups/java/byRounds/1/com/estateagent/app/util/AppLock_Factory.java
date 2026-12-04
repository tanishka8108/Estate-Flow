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
public final class AppLock_Factory implements Factory<AppLock> {
  private final Provider<Context> ctxProvider;

  public AppLock_Factory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public AppLock get() {
    return newInstance(ctxProvider.get());
  }

  public static AppLock_Factory create(Provider<Context> ctxProvider) {
    return new AppLock_Factory(ctxProvider);
  }

  public static AppLock newInstance(Context ctx) {
    return new AppLock(ctx);
  }
}
