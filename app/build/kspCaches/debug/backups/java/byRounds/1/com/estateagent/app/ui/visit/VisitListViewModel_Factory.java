package com.estateagent.app.ui.visit;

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
public final class VisitListViewModel_Factory implements Factory<VisitListViewModel> {
  private final Provider<SiteVisitDao> daoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  public VisitListViewModel_Factory(Provider<SiteVisitDao> daoProvider,
      Provider<ReminderScheduler> remindersProvider) {
    this.daoProvider = daoProvider;
    this.remindersProvider = remindersProvider;
  }

  @Override
  public VisitListViewModel get() {
    return newInstance(daoProvider.get(), remindersProvider.get());
  }

  public static VisitListViewModel_Factory create(Provider<SiteVisitDao> daoProvider,
      Provider<ReminderScheduler> remindersProvider) {
    return new VisitListViewModel_Factory(daoProvider, remindersProvider);
  }

  public static VisitListViewModel newInstance(SiteVisitDao dao, ReminderScheduler reminders) {
    return new VisitListViewModel(dao, reminders);
  }
}
