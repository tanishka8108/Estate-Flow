package com.estateagent.app.ui.property;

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
public final class PropertyViewModel_Factory implements Factory<PropertyViewModel> {
  private final Provider<PropertyDao> daoProvider;

  public PropertyViewModel_Factory(Provider<PropertyDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public PropertyViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static PropertyViewModel_Factory create(Provider<PropertyDao> daoProvider) {
    return new PropertyViewModel_Factory(daoProvider);
  }

  public static PropertyViewModel newInstance(PropertyDao dao) {
    return new PropertyViewModel(dao);
  }
}
