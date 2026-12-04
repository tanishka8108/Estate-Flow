package com.estateagent.app.ui.settings;

import com.estateagent.app.data.local.SyncDao;
import com.estateagent.app.reminders.ReminderScheduler;
import com.estateagent.app.ui.reports.ReportRepository;
import com.estateagent.app.util.AccountManager;
import com.estateagent.app.util.AppLock;
import com.estateagent.app.util.AppSettings;
import com.estateagent.app.util.BackupManager;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<AppSettings> settingsProvider;

  private final Provider<AppLock> lockProvider;

  private final Provider<BackupManager> backupProvider;

  private final Provider<ReportRepository> repoProvider;

  private final Provider<ReminderScheduler> remindersProvider;

  private final Provider<SyncDao> syncDaoProvider;

  private final Provider<AccountManager> accountManagerProvider;

  public SettingsViewModel_Factory(Provider<AppSettings> settingsProvider,
      Provider<AppLock> lockProvider, Provider<BackupManager> backupProvider,
      Provider<ReportRepository> repoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SyncDao> syncDaoProvider, Provider<AccountManager> accountManagerProvider) {
    this.settingsProvider = settingsProvider;
    this.lockProvider = lockProvider;
    this.backupProvider = backupProvider;
    this.repoProvider = repoProvider;
    this.remindersProvider = remindersProvider;
    this.syncDaoProvider = syncDaoProvider;
    this.accountManagerProvider = accountManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(settingsProvider.get(), lockProvider.get(), backupProvider.get(), repoProvider.get(), remindersProvider.get(), syncDaoProvider.get(), accountManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<AppSettings> settingsProvider,
      Provider<AppLock> lockProvider, Provider<BackupManager> backupProvider,
      Provider<ReportRepository> repoProvider, Provider<ReminderScheduler> remindersProvider,
      Provider<SyncDao> syncDaoProvider, Provider<AccountManager> accountManagerProvider) {
    return new SettingsViewModel_Factory(settingsProvider, lockProvider, backupProvider, repoProvider, remindersProvider, syncDaoProvider, accountManagerProvider);
  }

  public static SettingsViewModel newInstance(AppSettings settings, AppLock lock,
      BackupManager backup, ReportRepository repo, ReminderScheduler reminders, SyncDao syncDao,
      AccountManager accountManager) {
    return new SettingsViewModel(settings, lock, backup, repo, reminders, syncDao, accountManager);
  }
}
