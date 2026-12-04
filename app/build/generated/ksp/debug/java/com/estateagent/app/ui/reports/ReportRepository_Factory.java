package com.estateagent.app.ui.reports;

import com.estateagent.app.data.local.ReportDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ReportRepository_Factory implements Factory<ReportRepository> {
  private final Provider<ReportDao> daoProvider;

  public ReportRepository_Factory(Provider<ReportDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ReportRepository get() {
    return newInstance(daoProvider.get());
  }

  public static ReportRepository_Factory create(Provider<ReportDao> daoProvider) {
    return new ReportRepository_Factory(daoProvider);
  }

  public static ReportRepository newInstance(ReportDao dao) {
    return new ReportRepository(dao);
  }
}
