package com.estateagent.app.ui.deal;

import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.ActivityLogDao;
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
public final class DealDetailViewModel_Factory implements Factory<DealDetailViewModel> {
  private final Provider<TransactionDao> daoProvider;

  private final Provider<ActivityLogDao> activityDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public DealDetailViewModel_Factory(Provider<TransactionDao> daoProvider,
      Provider<ActivityLogDao> activityDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    this.daoProvider = daoProvider;
    this.activityDaoProvider = activityDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public DealDetailViewModel get() {
    return newInstance(daoProvider.get(), activityDaoProvider.get(), savedStateProvider.get());
  }

  public static DealDetailViewModel_Factory create(Provider<TransactionDao> daoProvider,
      Provider<ActivityLogDao> activityDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    return new DealDetailViewModel_Factory(daoProvider, activityDaoProvider, savedStateProvider);
  }

  public static DealDetailViewModel newInstance(TransactionDao dao, ActivityLogDao activityDao,
      SavedStateHandle savedState) {
    return new DealDetailViewModel(dao, activityDao, savedState);
  }
}
