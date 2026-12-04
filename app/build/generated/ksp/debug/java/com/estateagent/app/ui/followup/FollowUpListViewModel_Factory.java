package com.estateagent.app.ui.followup;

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
public final class FollowUpListViewModel_Factory implements Factory<FollowUpListViewModel> {
  private final Provider<FollowUpDao> daoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  public FollowUpListViewModel_Factory(Provider<FollowUpDao> daoProvider,
      Provider<ReminderScheduler> remindersProvider) {
    this.daoProvider = daoProvider;
    this.remindersProvider = remindersProvider;
  }

  @Override
  public FollowUpListViewModel get() {
    return newInstance(daoProvider.get(), remindersProvider.get());
  }

  public static FollowUpListViewModel_Factory create(Provider<FollowUpDao> daoProvider,
      Provider<ReminderScheduler> remindersProvider) {
    return new FollowUpListViewModel_Factory(daoProvider, remindersProvider);
  }

  public static FollowUpListViewModel newInstance(FollowUpDao dao, ReminderScheduler reminders) {
    return new FollowUpListViewModel(dao, reminders);
  }
}
