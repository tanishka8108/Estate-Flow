package com.estateagent.app.ui.customer;

import com.estateagent.app.data.local.CustomerDao;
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
public final class CustomerListViewModel_Factory implements Factory<CustomerListViewModel> {
  private final Provider<CustomerDao> daoProvider;

  public CustomerListViewModel_Factory(Provider<CustomerDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public CustomerListViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static CustomerListViewModel_Factory create(Provider<CustomerDao> daoProvider) {
    return new CustomerListViewModel_Factory(daoProvider);
  }

  public static CustomerListViewModel newInstance(CustomerDao dao) {
    return new CustomerListViewModel(dao);
  }
}
