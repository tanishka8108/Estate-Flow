package com.estateagent.app.ui.property;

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
public final class PropertyDetailViewModel_Factory implements Factory<PropertyDetailViewModel> {
  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<MediaDao> mediaDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public PropertyDetailViewModel_Factory(Provider<PropertyDao> propertyDaoProvider,
      Provider<MediaDao> mediaDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    this.propertyDaoProvider = propertyDaoProvider;
    this.mediaDaoProvider = mediaDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public PropertyDetailViewModel get() {
    return newInstance(propertyDaoProvider.get(), mediaDaoProvider.get(), savedStateProvider.get());
  }

  public static PropertyDetailViewModel_Factory create(Provider<PropertyDao> propertyDaoProvider,
      Provider<MediaDao> mediaDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    return new PropertyDetailViewModel_Factory(propertyDaoProvider, mediaDaoProvider, savedStateProvider);
  }

  public static PropertyDetailViewModel newInstance(PropertyDao propertyDao, MediaDao mediaDao,
      SavedStateHandle savedState) {
    return new PropertyDetailViewModel(propertyDao, mediaDao, savedState);
  }
}
