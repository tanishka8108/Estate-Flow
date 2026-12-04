package com.estateagent.app.ui.deal;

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
public final class DealListViewModel_Factory implements Factory<DealListViewModel> {
  private final Provider<TransactionDao> daoProvider;

  public DealListViewModel_Factory(Provider<TransactionDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public DealListViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static DealListViewModel_Factory create(Provider<TransactionDao> daoProvider) {
    return new DealListViewModel_Factory(daoProvider);
  }

  public static DealListViewModel newInstance(TransactionDao dao) {
    return new DealListViewModel(dao);
  }
}
