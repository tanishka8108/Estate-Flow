package com.estateagent.app.ui.property;

import android.content.Context;
import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.MediaDao;
import com.estateagent.app.data.local.PropertyDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class PropertyEditViewModel_Factory implements Factory<PropertyEditViewModel> {
  private final Provider<Context> ctxProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<MediaDao> mediaDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public PropertyEditViewModel_Factory(Provider<Context> ctxProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<MediaDao> mediaDaoProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    this.ctxProvider = ctxProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.mediaDaoProvider = mediaDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public PropertyEditViewModel get() {
    return newInstance(ctxProvider.get(), propertyDaoProvider.get(), mediaDaoProvider.get(), savedStateProvider.get());
  }

  public static PropertyEditViewModel_Factory create(Provider<Context> ctxProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<MediaDao> mediaDaoProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    return new PropertyEditViewModel_Factory(ctxProvider, propertyDaoProvider, mediaDaoProvider, savedStateProvider);
  }

  public static PropertyEditViewModel newInstance(Context ctx, PropertyDao propertyDao,
      MediaDao mediaDao, SavedStateHandle savedState) {
    return new PropertyEditViewModel(ctx, propertyDao, mediaDao, savedState);
  }
}
