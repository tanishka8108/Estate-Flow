package com.estateagent.app.ui.customer;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.CustomerInterestDao;
import com.estateagent.app.data.local.FollowUpDao;
import com.estateagent.app.data.local.LeadDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.data.local.SiteVisitDao;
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
public final class CustomerDetailViewModel_Factory implements Factory<CustomerDetailViewModel> {
  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<LeadDao> leadDaoProvider;

  private final Provider<FollowUpDao> followUpDaoProvider;

  private final Provider<SiteVisitDao> visitDaoProvider;

  private final Provider<CustomerInterestDao> interestDaoProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public CustomerDetailViewModel_Factory(Provider<CustomerDao> customerDaoProvider,
      Provider<LeadDao> leadDaoProvider, Provider<FollowUpDao> followUpDaoProvider,
      Provider<SiteVisitDao> visitDaoProvider, Provider<CustomerInterestDao> interestDaoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    this.customerDaoProvider = customerDaoProvider;
    this.leadDaoProvider = leadDaoProvider;
    this.followUpDaoProvider = followUpDaoProvider;
    this.visitDaoProvider = visitDaoProvider;
    this.interestDaoProvider = interestDaoProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public CustomerDetailViewModel get() {
    return newInstance(customerDaoProvider.get(), leadDaoProvider.get(), followUpDaoProvider.get(), visitDaoProvider.get(), interestDaoProvider.get(), propertyDaoProvider.get(), savedStateProvider.get());
  }

  public static CustomerDetailViewModel_Factory create(Provider<CustomerDao> customerDaoProvider,
      Provider<LeadDao> leadDaoProvider, Provider<FollowUpDao> followUpDaoProvider,
      Provider<SiteVisitDao> visitDaoProvider, Provider<CustomerInterestDao> interestDaoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    return new CustomerDetailViewModel_Factory(customerDaoProvider, leadDaoProvider, followUpDaoProvider, visitDaoProvider, interestDaoProvider, propertyDaoProvider, savedStateProvider);
  }

  public static CustomerDetailViewModel newInstance(CustomerDao customerDao, LeadDao leadDao,
      FollowUpDao followUpDao, SiteVisitDao visitDao, CustomerInterestDao interestDao,
      PropertyDao propertyDao, SavedStateHandle savedState) {
    return new CustomerDetailViewModel(customerDao, leadDao, followUpDao, visitDao, interestDao, propertyDao, savedState);
  }
}
