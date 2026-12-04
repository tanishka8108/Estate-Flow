package com.estateagent.app;

import com.estateagent.app.reminders.ReminderScheduler;
import com.estateagent.app.util.AccountManager;
import com.estateagent.app.util.AppLock;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<ReminderScheduler> remindersProvider;

  private final Provider<AppLock> appLockProvider;

  private final Provider<AccountManager> accountManagerProvider;

  public MainActivity_MembersInjector(Provider<ReminderScheduler> remindersProvider,
      Provider<AppLock> appLockProvider, Provider<AccountManager> accountManagerProvider) {
    this.remindersProvider = remindersProvider;
    this.appLockProvider = appLockProvider;
    this.accountManagerProvider = accountManagerProvider;
  }

  public static MembersInjector<MainActivity> create(Provider<ReminderScheduler> remindersProvider,
      Provider<AppLock> appLockProvider, Provider<AccountManager> accountManagerProvider) {
    return new MainActivity_MembersInjector(remindersProvider, appLockProvider, accountManagerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectReminders(instance, remindersProvider.get());
    injectAppLock(instance, appLockProvider.get());
    injectAccountManager(instance, accountManagerProvider.get());
  }

  @InjectedFieldSignature("com.estateagent.app.MainActivity.reminders")
  public static void injectReminders(MainActivity instance, ReminderScheduler reminders) {
    instance.reminders = reminders;
  }

  @InjectedFieldSignature("com.estateagent.app.MainActivity.appLock")
  public static void injectAppLock(MainActivity instance, AppLock appLock) {
    instance.appLock = appLock;
  }

  @InjectedFieldSignature("com.estateagent.app.MainActivity.accountManager")
  public static void injectAccountManager(MainActivity instance, AccountManager accountManager) {
    instance.accountManager = accountManager;
  }
}
