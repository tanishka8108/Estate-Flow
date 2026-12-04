package com.estateagent.app.ui.lead;

import com.estateagent.app.data.local.LeadDao;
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
public final class LeadListViewModel_Factory implements Factory<LeadListViewModel> {
  private final Provider<LeadDao> daoProvider;

  public LeadListViewModel_Factory(Provider<LeadDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public LeadListViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static LeadListViewModel_Factory create(Provider<LeadDao> daoProvider) {
    return new LeadListViewModel_Factory(daoProvider);
  }

  public static LeadListViewModel newInstance(LeadDao dao) {
    return new LeadListViewModel(dao);
  }
}
