package com.estateagent.app.ui.followup;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.FollowUpDao;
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
public final class FollowUpEditViewModel_Factory implements Factory<FollowUpEditViewModel> {
  private final Provider<FollowUpDao> daoProvider;

  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public FollowUpEditViewModel_Factory(Provider<FollowUpDao> daoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    this.daoProvider = daoProvider;
    this.customerDaoProvider = customerDaoProvider;
    this.remindersProvider = remindersProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public FollowUpEditViewModel get() {
    return newInstance(daoProvider.get(), customerDaoProvider.get(), remindersProvider.get(), savedStateProvider.get());
  }

  public static FollowUpEditViewModel_Factory create(Provider<FollowUpDao> daoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SavedStateHandle> savedStateProvider) {
    return new FollowUpEditViewModel_Factory(daoProvider, customerDaoProvider, remindersProvider, savedStateProvider);
  }

  public static FollowUpEditViewModel newInstance(FollowUpDao dao, CustomerDao customerDao,
      ReminderScheduler reminders, SavedStateHandle savedState) {
    return new FollowUpEditViewModel(dao, customerDao, reminders, savedState);
  }
}
