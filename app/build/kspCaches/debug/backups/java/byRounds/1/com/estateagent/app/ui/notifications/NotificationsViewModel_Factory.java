package com.estateagent.app.ui.notifications;

import com.estateagent.app.data.local.FollowUpDao;
import com.estateagent.app.data.local.ReportDao;
import com.estateagent.app.data.local.SiteVisitDao;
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
public final class NotificationsViewModel_Factory implements Factory<NotificationsViewModel> {
  private final Provider<FollowUpDao> followUpDaoProvider;

  private final Provider<SiteVisitDao> visitDaoProvider;

  private final Provider<TransactionDao> txnDaoProvider;

  private final Provider<ReportDao> reportDaoProvider;

  public NotificationsViewModel_Factory(Provider<FollowUpDao> followUpDaoProvider,
      Provider<SiteVisitDao> visitDaoProvider, Provider<TransactionDao> txnDaoProvider,
      Provider<ReportDao> reportDaoProvider) {
    this.followUpDaoProvider = followUpDaoProvider;
    this.visitDaoProvider = visitDaoProvider;
    this.txnDaoProvider = txnDaoProvider;
    this.reportDaoProvider = reportDaoProvider;
  }

  @Override
  public NotificationsViewModel get() {
    return newInstance(followUpDaoProvider.get(), visitDaoProvider.get(), txnDaoProvider.get(), reportDaoProvider.get());
  }

  public static NotificationsViewModel_Factory create(Provider<FollowUpDao> followUpDaoProvider,
      Provider<SiteVisitDao> visitDaoProvider, Provider<TransactionDao> txnDaoProvider,
      Provider<ReportDao> reportDaoProvider) {
    return new NotificationsViewModel_Factory(followUpDaoProvider, visitDaoProvider, txnDaoProvider, reportDaoProvider);
  }

  public static NotificationsViewModel newInstance(FollowUpDao followUpDao, SiteVisitDao visitDao,
      TransactionDao txnDao, ReportDao reportDao) {
    return new NotificationsViewModel(followUpDao, visitDao, txnDao, reportDao);
  }
}
