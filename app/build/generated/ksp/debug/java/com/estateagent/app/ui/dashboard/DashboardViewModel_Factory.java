package com.estateagent.app.ui.dashboard;

import com.estateagent.app.data.local.DashboardDao;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<DashboardDao> daoProvider;

  public DashboardViewModel_Factory(Provider<DashboardDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<DashboardDao> daoProvider) {
    return new DashboardViewModel_Factory(daoProvider);
  }

  public static DashboardViewModel newInstance(DashboardDao dao) {
    return new DashboardViewModel(dao);
  }
}
