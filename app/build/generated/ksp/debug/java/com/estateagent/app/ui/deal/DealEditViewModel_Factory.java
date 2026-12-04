package com.estateagent.app.ui.deal;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.ActivityLogDao;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.data.local.TransactionDao;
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
public final class DealEditViewModel_Factory implements Factory<DealEditViewModel> {
  private final Provider<TransactionDao> daoProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<ActivityLogDao> activityDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public DealEditViewModel_Factory(Provider<TransactionDao> daoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<CustomerDao> customerDaoProvider,
      Provider<ActivityLogDao> activityDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    this.daoProvider = daoProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.customerDaoProvider = customerDaoProvider;
    this.activityDaoProvider = activityDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public DealEditViewModel get() {
    return newInstance(daoProvider.get(), propertyDaoProvider.get(), customerDaoProvider.get(), activityDaoProvider.get(), savedStateProvider.get());
  }

  public static DealEditViewModel_Factory create(Provider<TransactionDao> daoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<CustomerDao> customerDaoProvider,
      Provider<ActivityLogDao> activityDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    return new DealEditViewModel_Factory(daoProvider, propertyDaoProvider, customerDaoProvider, activityDaoProvider, savedStateProvider);
  }

  public static DealEditViewModel newInstance(TransactionDao dao, PropertyDao propertyDao,
      CustomerDao customerDao, ActivityLogDao activityDao, SavedStateHandle savedState) {
    return new DealEditViewModel(dao, propertyDao, customerDao, activityDao, savedState);
  }
}
