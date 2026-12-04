package com.estateagent.app.ui.assistant;

import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.LeadDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.util.AppSettings;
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
public final class AssistantViewModel_Factory implements Factory<AssistantViewModel> {
  private final Provider<PropertyDao> propertyDaoProvider;

  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<LeadDao> leadDaoProvider;

  private final Provider<AppSettings> settingsProvider;

  public AssistantViewModel_Factory(Provider<PropertyDao> propertyDaoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<LeadDao> leadDaoProvider,
      Provider<AppSettings> settingsProvider) {
    this.propertyDaoProvider = propertyDaoProvider;
    this.customerDaoProvider = customerDaoProvider;
    this.leadDaoProvider = leadDaoProvider;
    this.settingsProvider = settingsProvider;
  }

  @Override
  public AssistantViewModel get() {
    return newInstance(propertyDaoProvider.get(), customerDaoProvider.get(), leadDaoProvider.get(), settingsProvider.get());
  }

  public static AssistantViewModel_Factory create(Provider<PropertyDao> propertyDaoProvider,
      Provider<CustomerDao> customerDaoProvider, Provider<LeadDao> leadDaoProvider,
      Provider<AppSettings> settingsProvider) {
    return new AssistantViewModel_Factory(propertyDaoProvider, customerDaoProvider, leadDaoProvider, settingsProvider);
  }

  public static AssistantViewModel newInstance(PropertyDao propertyDao, CustomerDao customerDao,
      LeadDao leadDao, AppSettings settings) {
    return new AssistantViewModel(propertyDao, customerDao, leadDao, settings);
  }
}
