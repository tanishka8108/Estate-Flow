package com.estateagent.app.ui.reports;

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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<ReportRepository> repoProvider;

  public ReportsViewModel_Factory(Provider<ReportRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static ReportsViewModel_Factory create(Provider<ReportRepository> repoProvider) {
    return new ReportsViewModel_Factory(repoProvider);
  }

  public static ReportsViewModel newInstance(ReportRepository repo) {
    return new ReportsViewModel(repo);
  }
}
