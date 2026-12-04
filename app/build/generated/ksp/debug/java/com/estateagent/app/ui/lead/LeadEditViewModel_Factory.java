package com.estateagent.app.ui.lead;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.FollowUpDao;
import com.estateagent.app.data.local.LeadDao;
import com.estateagent.app.data.local.PropertyDao;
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
public final class LeadEditViewModel_Factory implements Factory<LeadEditViewModel> {
  private final Provider<LeadDao> leadDaoProvider;

  private final Provider<FollowUpDao> followUpDaoProvider;

  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public LeadEditViewModel_Factory(Provider<LeadDao> leadDaoProvider,
      Provider<FollowUpDao> followUpDaoProvider, Provider<CustomerDao> customerDaoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    this.leadDaoProvider = leadDaoProvider;
    this.followUpDaoProvider = followUpDaoProvider;
    this.customerDaoProvider = customerDaoProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.remindersProvider = remindersProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public LeadEditViewModel get() {
    return newInstance(leadDaoProvider.get(), followUpDaoProvider.get(), customerDaoProvider.get(), propertyDaoProvider.get(), remindersProvider.get(), savedStateProvider.get());
  }

  public static LeadEditViewModel_Factory create(Provider<LeadDao> leadDaoProvider,
      Provider<FollowUpDao> followUpDaoProvider, Provider<CustomerDao> customerDaoProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    return new LeadEditViewModel_Factory(leadDaoProvider, followUpDaoProvider, customerDaoProvider, propertyDaoProvider, remindersProvider, savedStateProvider);
  }

  public static LeadEditViewModel newInstance(LeadDao leadDao, FollowUpDao followUpDao,
      CustomerDao customerDao, PropertyDao propertyDao, ReminderScheduler reminders,
      SavedStateHandle savedState) {
    return new LeadEditViewModel(leadDao, followUpDao, customerDao, propertyDao, reminders, savedState);
  }
}
