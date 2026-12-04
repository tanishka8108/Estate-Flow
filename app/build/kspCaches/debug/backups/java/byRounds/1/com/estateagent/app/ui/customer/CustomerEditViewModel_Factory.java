package com.estateagent.app.ui.customer;

import androidx.lifecycle.SavedStateHandle;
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
public final class CustomerEditViewModel_Factory implements Factory<CustomerEditViewModel> {
  private final Provider<CustomerDao> daoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public CustomerEditViewModel_Factory(Provider<CustomerDao> daoProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    this.daoProvider = daoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public CustomerEditViewModel get() {
    return newInstance(daoProvider.get(), savedStateProvider.get());
  }

  public static CustomerEditViewModel_Factory create(Provider<CustomerDao> daoProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    return new CustomerEditViewModel_Factory(daoProvider, savedStateProvider);
  }

  public static CustomerEditViewModel newInstance(CustomerDao dao, SavedStateHandle savedState) {
    return new CustomerEditViewModel(dao, savedState);
  }
}
