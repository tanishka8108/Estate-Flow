package com.estateagent.app.ui.share;

import android.content.Context;
import androidx.lifecycle.SavedStateHandle;
import com.estateagent.app.data.local.MediaDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.data.local.ShareHistoryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ShareViewModel_Factory implements Factory<ShareViewModel> {
  private final Provider<Context> ctxProvider;

  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<MediaDao> mediaDaoProvider;

  private final Provider<ShareHistoryDao> historyDaoProvider;

  private final Provider<SavedStateHandle> savedStateProvider;

  public ShareViewModel_Factory(Provider<Context> ctxProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<MediaDao> mediaDaoProvider,
      Provider<ShareHistoryDao> historyDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    this.ctxProvider = ctxProvider;
    this.propertyDaoProvider = propertyDaoProvider;
    this.mediaDaoProvider = mediaDaoProvider;
    this.historyDaoProvider = historyDaoProvider;
    this.savedStateProvider = savedStateProvider;
  }

  @Override
  public ShareViewModel get() {
    return newInstance(ctxProvider.get(), propertyDaoProvider.get(), mediaDaoProvider.get(), historyDaoProvider.get(), savedStateProvider.get());
  }

  public static ShareViewModel_Factory create(Provider<Context> ctxProvider,
      Provider<PropertyDao> propertyDaoProvider, Provider<MediaDao> mediaDaoProvider,
      Provider<ShareHistoryDao> historyDaoProvider, Provider<SavedStateHandle> savedStateProvider) {
    return new ShareViewModel_Factory(ctxProvider, propertyDaoProvider, mediaDaoProvider, historyDaoProvider, savedStateProvider);
  }

  public static ShareViewModel newInstance(Context ctx, PropertyDao propertyDao, MediaDao mediaDao,
      ShareHistoryDao historyDao, SavedStateHandle savedState) {
    return new ShareViewModel(ctx, propertyDao, mediaDao, historyDao, savedState);
  }
}
