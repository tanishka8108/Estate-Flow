package com.estateagent.app.ui.visit;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.data.local.SiteVisitDao;
import com.estateagent.app.reminders.ReminderScheduler;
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
public final class VisitEditViewModel_Factory implements Factory<VisitEditViewModel> {
  private final Provider<SiteVisitDao> daoProvider;

  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public VisitEditViewModel_Factory(Provider<SiteVisitDao> daoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<PropertyDao> propertyDaoProvider,
      Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    this.daoProvider = daoProvider;
    this.customerDaoProvider = customerDaoProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.remindersProvider = remindersProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public VisitEditViewModel get() {
    return newInstance(daoProvider.get(), customerDaoProvider.get(), propertyDaoProvider.get(), remindersProvider.get(), savedStateProvider.get());
  }

  public static VisitEditViewModel_Factory create(Provider<SiteVisitDao> daoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<PropertyDao> propertyDaoProvider,
      Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    return new VisitEditViewModel_Factory(daoProvider, customerDaoProvider, propertyDaoProvider, remindersProvider, savedStateProvider);
  }

  public static VisitEditViewModel newInstance(SiteVisitDao dao, CustomerDao customerDao,
      PropertyDao propertyDao, ReminderScheduler reminders, SavedStateHandle savedState) {
    return new VisitEditViewModel(dao, customerDao, propertyDao, reminders, savedState);
  }
}
