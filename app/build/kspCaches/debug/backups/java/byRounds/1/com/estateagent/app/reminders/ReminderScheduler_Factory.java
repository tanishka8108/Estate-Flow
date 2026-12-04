package com.estateagent.app.reminders;

import android.content.Context;
import com.estateagent.app.data.local.FollowUpDao;
import com.estateagent.app.data.local.SiteVisitDao;
import com.estateagent.app.util.AppSettings;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ReminderScheduler_Factory implements Factory<ReminderScheduler> {
  private final Provider<Context> ctxProvider;

  private final Provider<FollowUpDao> followUpDaoProvider;

  private final Provider<SiteVisitDao> visitDaoProvider;

  private final Provider<AppSettings> settingsProvider;

  public ReminderScheduler_Factory(Provider<Context> ctxProvider,
      Provider<FollowUpDao> followUpDaoProvider, Provider<SiteVisitDao> visitDaoProvider,
      Provider<AppSettings> settingsProvider) {
    this.ctxProvider = ctxProvider;
    this.followUpDaoProvider = followUpDaoProvider;
    this.visitDaoProvider = visitDaoProvider;
    this.settingsProvider = settingsProvider;
  }

  @Override
  public ReminderScheduler get() {
    return newInstance(ctxProvider.get(), followUpDaoProvider.get(), visitDaoProvider.get(), settingsProvider.get());
  }

  public static ReminderScheduler_Factory create(Provider<Context> ctxProvider,
      Provider<FollowUpDao> followUpDaoProvider, Provider<SiteVisitDao> visitDaoProvider,
      Provider<AppSettings> settingsProvider) {
    return new ReminderScheduler_Factory(ctxProvider, followUpDaoProvider, visitDaoProvider, settingsProvider);
  }

  public static ReminderScheduler newInstance(Context ctx, FollowUpDao followUpDao,
      SiteVisitDao visitDao, AppSettings settings) {
    return new ReminderScheduler(ctx, followUpDao, visitDao, settings);
  }
}
