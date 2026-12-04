package com.estateagent.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.estateagent.app.data.local.ActivityLogDao;
import com.estateagent.app.data.local.AppDatabase;
import com.estateagent.app.data.local.CustomerDao;
import com.estateagent.app.data.local.CustomerInterestDao;
import com.estateagent.app.data.local.DashboardDao;
import com.estateagent.app.data.local.FollowUpDao;
import com.estateagent.app.data.local.LeadDao;
import com.estateagent.app.data.local.MediaDao;
import com.estateagent.app.data.local.PropertyDao;
import com.estateagent.app.data.local.ReportDao;
import com.estateagent.app.data.local.ShareHistoryDao;
import com.estateagent.app.data.local.SiteVisitDao;
import com.estateagent.app.data.local.SyncDao;
import com.estateagent.app.data.local.TransactionDao;
import com.estateagent.app.di.DatabaseModule_ActivityLogFactory;
import com.estateagent.app.di.DatabaseModule_CustomerFactory;
import com.estateagent.app.di.DatabaseModule_CustomerInterestFactory;
import com.estateagent.app.di.DatabaseModule_DashboardFactory;
import com.estateagent.app.di.DatabaseModule_DbFactory;
import com.estateagent.app.di.DatabaseModule_FollowUpFactory;
import com.estateagent.app.di.DatabaseModule_LeadFactory;
import com.estateagent.app.di.DatabaseModule_MediaFactory;
import com.estateagent.app.di.DatabaseModule_PropertyFactory;
import com.estateagent.app.di.DatabaseModule_ReportFactory;
import com.estateagent.app.di.DatabaseModule_ShareHistoryFactory;
import com.estateagent.app.di.DatabaseModule_SyncFactory;
import com.estateagent.app.di.DatabaseModule_TransactionFactory;
import com.estateagent.app.di.DatabaseModule_VisitFactory;
import com.estateagent.app.reminders.ReminderScheduler;
import com.estateagent.app.ui.assistant.AssistantViewModel;
import com.estateagent.app.ui.assistant.AssistantViewModel_HiltModules;
import com.estateagent.app.ui.customer.CustomerDetailViewModel;
import com.estateagent.app.ui.customer.CustomerDetailViewModel_HiltModules;
import com.estateagent.app.ui.customer.CustomerEditViewModel;
import com.estateagent.app.ui.customer.CustomerEditViewModel_HiltModules;
import com.estateagent.app.ui.customer.CustomerListViewModel;
import com.estateagent.app.ui.customer.CustomerListViewModel_HiltModules;
import com.estateagent.app.ui.dashboard.DashboardViewModel;
import com.estateagent.app.ui.dashboard.DashboardViewModel_HiltModules;
import com.estateagent.app.ui.deal.DealDetailViewModel;
import com.estateagent.app.ui.deal.DealDetailViewModel_HiltModules;
import com.estateagent.app.ui.deal.DealEditViewModel;
import com.estateagent.app.ui.deal.DealEditViewModel_HiltModules;
import com.estateagent.app.ui.deal.DealListViewModel;
import com.estateagent.app.ui.deal.DealListViewModel_HiltModules;
import com.estateagent.app.ui.followup.FollowUpEditViewModel;
import com.estateagent.app.ui.followup.FollowUpEditViewModel_HiltModules;
import com.estateagent.app.ui.followup.FollowUpListViewModel;
import com.estateagent.app.ui.followup.FollowUpListViewModel_HiltModules;
import com.estateagent.app.ui.lead.LeadEditViewModel;
import com.estateagent.app.ui.lead.LeadEditViewModel_HiltModules;
import com.estateagent.app.ui.lead.LeadListViewModel;
import com.estateagent.app.ui.lead.LeadListViewModel_HiltModules;
import com.estateagent.app.ui.notifications.NotificationsViewModel;
import com.estateagent.app.ui.notifications.NotificationsViewModel_HiltModules;
import com.estateagent.app.ui.property.PropertyDetailViewModel;
import com.estateagent.app.ui.property.PropertyDetailViewModel_HiltModules;
import com.estateagent.app.ui.property.PropertyEditViewModel;
import com.estateagent.app.ui.property.PropertyEditViewModel_HiltModules;
import com.estateagent.app.ui.property.PropertyViewModel;
import com.estateagent.app.ui.property.PropertyViewModel_HiltModules;
import com.estateagent.app.ui.reports.ReportRepository;
import com.estateagent.app.ui.reports.ReportsViewModel;
import com.estateagent.app.ui.reports.ReportsViewModel_HiltModules;
import com.estateagent.app.ui.settings.SettingsViewModel;
import com.estateagent.app.ui.settings.SettingsViewModel_HiltModules;
import com.estateagent.app.ui.share.ShareViewModel;
import com.estateagent.app.ui.share.ShareViewModel_HiltModules;
import com.estateagent.app.ui.visit.VisitEditViewModel;
import com.estateagent.app.ui.visit.VisitEditViewModel_HiltModules;
import com.estateagent.app.ui.visit.VisitListViewModel;
import com.estateagent.app.ui.visit.VisitListViewModel_HiltModules;
import com.estateagent.app.util.AccountManager;
import com.estateagent.app.util.AppLock;
import com.estateagent.app.util.AppSettings;
import com.estateagent.app.util.BackupManager;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerEstateApp_HiltComponents_SingletonC {
  private DaggerEstateApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public EstateApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements EstateApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements EstateApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements EstateApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements EstateApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements EstateApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements EstateApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements EstateApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public EstateApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends EstateApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends EstateApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends EstateApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends EstateApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(21).put(LazyClassKeyProvider.com_estateagent_app_ui_assistant_AssistantViewModel, AssistantViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerDetailViewModel, CustomerDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerEditViewModel, CustomerEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerListViewModel, CustomerListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_dashboard_DashboardViewModel, DashboardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealDetailViewModel, DealDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealEditViewModel, DealEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealListViewModel, DealListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_followup_FollowUpEditViewModel, FollowUpEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_followup_FollowUpListViewModel, FollowUpListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_lead_LeadEditViewModel, LeadEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_lead_LeadListViewModel, LeadListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_notifications_NotificationsViewModel, NotificationsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyDetailViewModel, PropertyDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyEditViewModel, PropertyEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyViewModel, PropertyViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_reports_ReportsViewModel, ReportsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_share_ShareViewModel, ShareViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_visit_VisitEditViewModel, VisitEditViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_estateagent_app_ui_visit_VisitListViewModel, VisitListViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectReminders(instance, singletonCImpl.reminderSchedulerProvider.get());
      MainActivity_MembersInjector.injectAppLock(instance, singletonCImpl.appLockProvider.get());
      MainActivity_MembersInjector.injectAccountManager(instance, singletonCImpl.accountManagerProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_estateagent_app_ui_lead_LeadListViewModel = "com.estateagent.app.ui.lead.LeadListViewModel";

      static String com_estateagent_app_ui_property_PropertyViewModel = "com.estateagent.app.ui.property.PropertyViewModel";

      static String com_estateagent_app_ui_visit_VisitListViewModel = "com.estateagent.app.ui.visit.VisitListViewModel";

      static String com_estateagent_app_ui_followup_FollowUpListViewModel = "com.estateagent.app.ui.followup.FollowUpListViewModel";

      static String com_estateagent_app_ui_settings_SettingsViewModel = "com.estateagent.app.ui.settings.SettingsViewModel";

      static String com_estateagent_app_ui_property_PropertyDetailViewModel = "com.estateagent.app.ui.property.PropertyDetailViewModel";

      static String com_estateagent_app_ui_deal_DealDetailViewModel = "com.estateagent.app.ui.deal.DealDetailViewModel";

      static String com_estateagent_app_ui_deal_DealListViewModel = "com.estateagent.app.ui.deal.DealListViewModel";

      static String com_estateagent_app_ui_share_ShareViewModel = "com.estateagent.app.ui.share.ShareViewModel";

      static String com_estateagent_app_ui_assistant_AssistantViewModel = "com.estateagent.app.ui.assistant.AssistantViewModel";

      static String com_estateagent_app_ui_reports_ReportsViewModel = "com.estateagent.app.ui.reports.ReportsViewModel";

      static String com_estateagent_app_ui_lead_LeadEditViewModel = "com.estateagent.app.ui.lead.LeadEditViewModel";

      static String com_estateagent_app_ui_followup_FollowUpEditViewModel = "com.estateagent.app.ui.followup.FollowUpEditViewModel";

      static String com_estateagent_app_ui_dashboard_DashboardViewModel = "com.estateagent.app.ui.dashboard.DashboardViewModel";

      static String com_estateagent_app_ui_customer_CustomerEditViewModel = "com.estateagent.app.ui.customer.CustomerEditViewModel";

      static String com_estateagent_app_ui_notifications_NotificationsViewModel = "com.estateagent.app.ui.notifications.NotificationsViewModel";

      static String com_estateagent_app_ui_customer_CustomerDetailViewModel = "com.estateagent.app.ui.customer.CustomerDetailViewModel";

      static String com_estateagent_app_ui_property_PropertyEditViewModel = "com.estateagent.app.ui.property.PropertyEditViewModel";

      static String com_estateagent_app_ui_customer_CustomerListViewModel = "com.estateagent.app.ui.customer.CustomerListViewModel";

      static String com_estateagent_app_ui_visit_VisitEditViewModel = "com.estateagent.app.ui.visit.VisitEditViewModel";

      static String com_estateagent_app_ui_deal_DealEditViewModel = "com.estateagent.app.ui.deal.DealEditViewModel";

      @KeepFieldType
      LeadListViewModel com_estateagent_app_ui_lead_LeadListViewModel2;

      @KeepFieldType
      PropertyViewModel com_estateagent_app_ui_property_PropertyViewModel2;

      @KeepFieldType
      VisitListViewModel com_estateagent_app_ui_visit_VisitListViewModel2;

      @KeepFieldType
      FollowUpListViewModel com_estateagent_app_ui_followup_FollowUpListViewModel2;

      @KeepFieldType
      SettingsViewModel com_estateagent_app_ui_settings_SettingsViewModel2;

      @KeepFieldType
      PropertyDetailViewModel com_estateagent_app_ui_property_PropertyDetailViewModel2;

      @KeepFieldType
      DealDetailViewModel com_estateagent_app_ui_deal_DealDetailViewModel2;

      @KeepFieldType
      DealListViewModel com_estateagent_app_ui_deal_DealListViewModel2;

      @KeepFieldType
      ShareViewModel com_estateagent_app_ui_share_ShareViewModel2;

      @KeepFieldType
      AssistantViewModel com_estateagent_app_ui_assistant_AssistantViewModel2;

      @KeepFieldType
      ReportsViewModel com_estateagent_app_ui_reports_ReportsViewModel2;

      @KeepFieldType
      LeadEditViewModel com_estateagent_app_ui_lead_LeadEditViewModel2;

      @KeepFieldType
      FollowUpEditViewModel com_estateagent_app_ui_followup_FollowUpEditViewModel2;

      @KeepFieldType
      DashboardViewModel com_estateagent_app_ui_dashboard_DashboardViewModel2;

      @KeepFieldType
      CustomerEditViewModel com_estateagent_app_ui_customer_CustomerEditViewModel2;

      @KeepFieldType
      NotificationsViewModel com_estateagent_app_ui_notifications_NotificationsViewModel2;

      @KeepFieldType
      CustomerDetailViewModel com_estateagent_app_ui_customer_CustomerDetailViewModel2;

      @KeepFieldType
      PropertyEditViewModel com_estateagent_app_ui_property_PropertyEditViewModel2;

      @KeepFieldType
      CustomerListViewModel com_estateagent_app_ui_customer_CustomerListViewModel2;

      @KeepFieldType
      VisitEditViewModel com_estateagent_app_ui_visit_VisitEditViewModel2;

      @KeepFieldType
      DealEditViewModel com_estateagent_app_ui_deal_DealEditViewModel2;
    }
  }

  private static final class ViewModelCImpl extends EstateApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AssistantViewModel> assistantViewModelProvider;

    private Provider<CustomerDetailViewModel> customerDetailViewModelProvider;

    private Provider<CustomerEditViewModel> customerEditViewModelProvider;

    private Provider<CustomerListViewModel> customerListViewModelProvider;

    private Provider<DashboardViewModel> dashboardViewModelProvider;

    private Provider<DealDetailViewModel> dealDetailViewModelProvider;

    private Provider<DealEditViewModel> dealEditViewModelProvider;

    private Provider<DealListViewModel> dealListViewModelProvider;

    private Provider<FollowUpEditViewModel> followUpEditViewModelProvider;

    private Provider<FollowUpListViewModel> followUpListViewModelProvider;

    private Provider<LeadEditViewModel> leadEditViewModelProvider;

    private Provider<LeadListViewModel> leadListViewModelProvider;

    private Provider<NotificationsViewModel> notificationsViewModelProvider;

    private Provider<PropertyDetailViewModel> propertyDetailViewModelProvider;

    private Provider<PropertyEditViewModel> propertyEditViewModelProvider;

    private Provider<PropertyViewModel> propertyViewModelProvider;

    private Provider<ReportsViewModel> reportsViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<ShareViewModel> shareViewModelProvider;

    private Provider<VisitEditViewModel> visitEditViewModelProvider;

    private Provider<VisitListViewModel> visitListViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.assistantViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.customerDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.customerEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.customerListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.dashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.dealDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.dealEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.dealListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.followUpEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.followUpListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.leadEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.leadListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.notificationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.propertyDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.propertyEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.propertyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
      this.reportsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 16);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 17);
      this.shareViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 18);
      this.visitEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 19);
      this.visitListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 20);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(21).put(LazyClassKeyProvider.com_estateagent_app_ui_assistant_AssistantViewModel, ((Provider) assistantViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerDetailViewModel, ((Provider) customerDetailViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerEditViewModel, ((Provider) customerEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_customer_CustomerListViewModel, ((Provider) customerListViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_dashboard_DashboardViewModel, ((Provider) dashboardViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealDetailViewModel, ((Provider) dealDetailViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealEditViewModel, ((Provider) dealEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_deal_DealListViewModel, ((Provider) dealListViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_followup_FollowUpEditViewModel, ((Provider) followUpEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_followup_FollowUpListViewModel, ((Provider) followUpListViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_lead_LeadEditViewModel, ((Provider) leadEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_lead_LeadListViewModel, ((Provider) leadListViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_notifications_NotificationsViewModel, ((Provider) notificationsViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyDetailViewModel, ((Provider) propertyDetailViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyEditViewModel, ((Provider) propertyEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_property_PropertyViewModel, ((Provider) propertyViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_reports_ReportsViewModel, ((Provider) reportsViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_share_ShareViewModel, ((Provider) shareViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_visit_VisitEditViewModel, ((Provider) visitEditViewModelProvider)).put(LazyClassKeyProvider.com_estateagent_app_ui_visit_VisitListViewModel, ((Provider) visitListViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_estateagent_app_ui_followup_FollowUpEditViewModel = "com.estateagent.app.ui.followup.FollowUpEditViewModel";

      static String com_estateagent_app_ui_share_ShareViewModel = "com.estateagent.app.ui.share.ShareViewModel";

      static String com_estateagent_app_ui_property_PropertyDetailViewModel = "com.estateagent.app.ui.property.PropertyDetailViewModel";

      static String com_estateagent_app_ui_deal_DealDetailViewModel = "com.estateagent.app.ui.deal.DealDetailViewModel";

      static String com_estateagent_app_ui_customer_CustomerEditViewModel = "com.estateagent.app.ui.customer.CustomerEditViewModel";

      static String com_estateagent_app_ui_property_PropertyEditViewModel = "com.estateagent.app.ui.property.PropertyEditViewModel";

      static String com_estateagent_app_ui_visit_VisitListViewModel = "com.estateagent.app.ui.visit.VisitListViewModel";

      static String com_estateagent_app_ui_deal_DealListViewModel = "com.estateagent.app.ui.deal.DealListViewModel";

      static String com_estateagent_app_ui_assistant_AssistantViewModel = "com.estateagent.app.ui.assistant.AssistantViewModel";

      static String com_estateagent_app_ui_customer_CustomerListViewModel = "com.estateagent.app.ui.customer.CustomerListViewModel";

      static String com_estateagent_app_ui_property_PropertyViewModel = "com.estateagent.app.ui.property.PropertyViewModel";

      static String com_estateagent_app_ui_customer_CustomerDetailViewModel = "com.estateagent.app.ui.customer.CustomerDetailViewModel";

      static String com_estateagent_app_ui_lead_LeadListViewModel = "com.estateagent.app.ui.lead.LeadListViewModel";

      static String com_estateagent_app_ui_reports_ReportsViewModel = "com.estateagent.app.ui.reports.ReportsViewModel";

      static String com_estateagent_app_ui_followup_FollowUpListViewModel = "com.estateagent.app.ui.followup.FollowUpListViewModel";

      static String com_estateagent_app_ui_deal_DealEditViewModel = "com.estateagent.app.ui.deal.DealEditViewModel";

      static String com_estateagent_app_ui_visit_VisitEditViewModel = "com.estateagent.app.ui.visit.VisitEditViewModel";

      static String com_estateagent_app_ui_notifications_NotificationsViewModel = "com.estateagent.app.ui.notifications.NotificationsViewModel";

      static String com_estateagent_app_ui_lead_LeadEditViewModel = "com.estateagent.app.ui.lead.LeadEditViewModel";

      static String com_estateagent_app_ui_dashboard_DashboardViewModel = "com.estateagent.app.ui.dashboard.DashboardViewModel";

      static String com_estateagent_app_ui_settings_SettingsViewModel = "com.estateagent.app.ui.settings.SettingsViewModel";

      @KeepFieldType
      FollowUpEditViewModel com_estateagent_app_ui_followup_FollowUpEditViewModel2;

      @KeepFieldType
      ShareViewModel com_estateagent_app_ui_share_ShareViewModel2;

      @KeepFieldType
      PropertyDetailViewModel com_estateagent_app_ui_property_PropertyDetailViewModel2;

      @KeepFieldType
      DealDetailViewModel com_estateagent_app_ui_deal_DealDetailViewModel2;

      @KeepFieldType
      CustomerEditViewModel com_estateagent_app_ui_customer_CustomerEditViewModel2;

      @KeepFieldType
      PropertyEditViewModel com_estateagent_app_ui_property_PropertyEditViewModel2;

      @KeepFieldType
      VisitListViewModel com_estateagent_app_ui_visit_VisitListViewModel2;

      @KeepFieldType
      DealListViewModel com_estateagent_app_ui_deal_DealListViewModel2;

      @KeepFieldType
      AssistantViewModel com_estateagent_app_ui_assistant_AssistantViewModel2;

      @KeepFieldType
      CustomerListViewModel com_estateagent_app_ui_customer_CustomerListViewModel2;

      @KeepFieldType
      PropertyViewModel com_estateagent_app_ui_property_PropertyViewModel2;

      @KeepFieldType
      CustomerDetailViewModel com_estateagent_app_ui_customer_CustomerDetailViewModel2;

      @KeepFieldType
      LeadListViewModel com_estateagent_app_ui_lead_LeadListViewModel2;

      @KeepFieldType
      ReportsViewModel com_estateagent_app_ui_reports_ReportsViewModel2;

      @KeepFieldType
      FollowUpListViewModel com_estateagent_app_ui_followup_FollowUpListViewModel2;

      @KeepFieldType
      DealEditViewModel com_estateagent_app_ui_deal_DealEditViewModel2;

      @KeepFieldType
      VisitEditViewModel com_estateagent_app_ui_visit_VisitEditViewModel2;

      @KeepFieldType
      NotificationsViewModel com_estateagent_app_ui_notifications_NotificationsViewModel2;

      @KeepFieldType
      LeadEditViewModel com_estateagent_app_ui_lead_LeadEditViewModel2;

      @KeepFieldType
      DashboardViewModel com_estateagent_app_ui_dashboard_DashboardViewModel2;

      @KeepFieldType
      SettingsViewModel com_estateagent_app_ui_settings_SettingsViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.estateagent.app.ui.assistant.AssistantViewModel 
          return (T) new AssistantViewModel(singletonCImpl.propertyDao(), singletonCImpl.customerDao(), singletonCImpl.leadDao(), singletonCImpl.appSettingsProvider.get());

          case 1: // com.estateagent.app.ui.customer.CustomerDetailViewModel 
          return (T) new CustomerDetailViewModel(singletonCImpl.customerDao(), singletonCImpl.leadDao(), singletonCImpl.followUpDao(), singletonCImpl.siteVisitDao(), singletonCImpl.customerInterestDao(), singletonCImpl.propertyDao(), viewModelCImpl.savedStateHandle);

          case 2: // com.estateagent.app.ui.customer.CustomerEditViewModel 
          return (T) new CustomerEditViewModel(singletonCImpl.customerDao(), viewModelCImpl.savedStateHandle);

          case 3: // com.estateagent.app.ui.customer.CustomerListViewModel 
          return (T) new CustomerListViewModel(singletonCImpl.customerDao());

          case 4: // com.estateagent.app.ui.dashboard.DashboardViewModel 
          return (T) new DashboardViewModel(singletonCImpl.dashboardDao());

          case 5: // com.estateagent.app.ui.deal.DealDetailViewModel 
          return (T) new DealDetailViewModel(singletonCImpl.transactionDao(), singletonCImpl.activityLogDao(), viewModelCImpl.savedStateHandle);

          case 6: // com.estateagent.app.ui.deal.DealEditViewModel 
          return (T) new DealEditViewModel(singletonCImpl.transactionDao(), singletonCImpl.propertyDao(), singletonCImpl.customerDao(), singletonCImpl.activityLogDao(), viewModelCImpl.savedStateHandle);

          case 7: // com.estateagent.app.ui.deal.DealListViewModel 
          return (T) new DealListViewModel(singletonCImpl.transactionDao());

          case 8: // com.estateagent.app.ui.followup.FollowUpEditViewModel 
          return (T) new FollowUpEditViewModel(singletonCImpl.followUpDao(), singletonCImpl.customerDao(), singletonCImpl.reminderSchedulerProvider.get(), viewModelCImpl.savedStateHandle);

          case 9: // com.estateagent.app.ui.followup.FollowUpListViewModel 
          return (T) new FollowUpListViewModel(singletonCImpl.followUpDao(), singletonCImpl.reminderSchedulerProvider.get());

          case 10: // com.estateagent.app.ui.lead.LeadEditViewModel 
          return (T) new LeadEditViewModel(singletonCImpl.leadDao(), singletonCImpl.followUpDao(), singletonCImpl.customerDao(), singletonCImpl.propertyDao(), singletonCImpl.reminderSchedulerProvider.get(), viewModelCImpl.savedStateHandle);

          case 11: // com.estateagent.app.ui.lead.LeadListViewModel 
          return (T) new LeadListViewModel(singletonCImpl.leadDao());

          case 12: // com.estateagent.app.ui.notifications.NotificationsViewModel 
          return (T) new NotificationsViewModel(singletonCImpl.followUpDao(), singletonCImpl.siteVisitDao(), singletonCImpl.transactionDao(), singletonCImpl.reportDao());

          case 13: // com.estateagent.app.ui.property.PropertyDetailViewModel 
          return (T) new PropertyDetailViewModel(singletonCImpl.propertyDao(), singletonCImpl.mediaDao(), viewModelCImpl.savedStateHandle);

          case 14: // com.estateagent.app.ui.property.PropertyEditViewModel 
          return (T) new PropertyEditViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.propertyDao(), singletonCImpl.mediaDao(), viewModelCImpl.savedStateHandle);

          case 15: // com.estateagent.app.ui.property.PropertyViewModel 
          return (T) new PropertyViewModel(singletonCImpl.propertyDao());

          case 16: // com.estateagent.app.ui.reports.ReportsViewModel 
          return (T) new ReportsViewModel(singletonCImpl.reportRepositoryProvider.get());

          case 17: // com.estateagent.app.ui.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.appSettingsProvider.get(), singletonCImpl.appLockProvider.get(), singletonCImpl.backupManagerProvider.get(), singletonCImpl.reportRepositoryProvider.get(), singletonCImpl.reminderSchedulerProvider.get(), singletonCImpl.syncDao(), singletonCImpl.accountManagerProvider.get());

          case 18: // com.estateagent.app.ui.share.ShareViewModel 
          return (T) new ShareViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.propertyDao(), singletonCImpl.mediaDao(), singletonCImpl.shareHistoryDao(), viewModelCImpl.savedStateHandle);

          case 19: // com.estateagent.app.ui.visit.VisitEditViewModel 
          return (T) new VisitEditViewModel(singletonCImpl.siteVisitDao(), singletonCImpl.customerDao(), singletonCImpl.propertyDao(), singletonCImpl.reminderSchedulerProvider.get(), viewModelCImpl.savedStateHandle);

          case 20: // com.estateagent.app.ui.visit.VisitListViewModel 
          return (T) new VisitListViewModel(singletonCImpl.siteVisitDao(), singletonCImpl.reminderSchedulerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends EstateApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends EstateApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends EstateApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<AppDatabase> dbProvider;

    private Provider<AppSettings> appSettingsProvider;

    private Provider<ReminderScheduler> reminderSchedulerProvider;

    private Provider<AppLock> appLockProvider;

    private Provider<AccountManager> accountManagerProvider;

    private Provider<ReportRepository> reportRepositoryProvider;

    private Provider<BackupManager> backupManagerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private FollowUpDao followUpDao() {
      return DatabaseModule_FollowUpFactory.followUp(dbProvider.get());
    }

    private SiteVisitDao siteVisitDao() {
      return DatabaseModule_VisitFactory.visit(dbProvider.get());
    }

    private PropertyDao propertyDao() {
      return DatabaseModule_PropertyFactory.property(dbProvider.get());
    }

    private CustomerDao customerDao() {
      return DatabaseModule_CustomerFactory.customer(dbProvider.get());
    }

    private LeadDao leadDao() {
      return DatabaseModule_LeadFactory.lead(dbProvider.get());
    }

    private CustomerInterestDao customerInterestDao() {
      return DatabaseModule_CustomerInterestFactory.customerInterest(dbProvider.get());
    }

    private DashboardDao dashboardDao() {
      return DatabaseModule_DashboardFactory.dashboard(dbProvider.get());
    }

    private TransactionDao transactionDao() {
      return DatabaseModule_TransactionFactory.transaction(dbProvider.get());
    }

    private ActivityLogDao activityLogDao() {
      return DatabaseModule_ActivityLogFactory.activityLog(dbProvider.get());
    }

    private ReportDao reportDao() {
      return DatabaseModule_ReportFactory.report(dbProvider.get());
    }

    private MediaDao mediaDao() {
      return DatabaseModule_MediaFactory.media(dbProvider.get());
    }

    private SyncDao syncDao() {
      return DatabaseModule_SyncFactory.sync(dbProvider.get());
    }

    private ShareHistoryDao shareHistoryDao() {
      return DatabaseModule_ShareHistoryFactory.shareHistory(dbProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.dbProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 1));
      this.appSettingsProvider = DoubleCheck.provider(new SwitchingProvider<AppSettings>(singletonCImpl, 2));
      this.reminderSchedulerProvider = DoubleCheck.provider(new SwitchingProvider<ReminderScheduler>(singletonCImpl, 0));
      this.appLockProvider = DoubleCheck.provider(new SwitchingProvider<AppLock>(singletonCImpl, 3));
      this.accountManagerProvider = DoubleCheck.provider(new SwitchingProvider<AccountManager>(singletonCImpl, 4));
      this.reportRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ReportRepository>(singletonCImpl, 5));
      this.backupManagerProvider = DoubleCheck.provider(new SwitchingProvider<BackupManager>(singletonCImpl, 6));
    }

    @Override
    public void injectEstateApp(EstateApp estateApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.estateagent.app.reminders.ReminderScheduler 
          return (T) new ReminderScheduler(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.followUpDao(), singletonCImpl.siteVisitDao(), singletonCImpl.appSettingsProvider.get());

          case 1: // com.estateagent.app.data.local.AppDatabase 
          return (T) DatabaseModule_DbFactory.db(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.estateagent.app.util.AppSettings 
          return (T) new AppSettings(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.estateagent.app.util.AppLock 
          return (T) new AppLock(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.estateagent.app.util.AccountManager 
          return (T) new AccountManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.appSettingsProvider.get());

          case 5: // com.estateagent.app.ui.reports.ReportRepository 
          return (T) new ReportRepository(singletonCImpl.reportDao());

          case 6: // com.estateagent.app.util.BackupManager 
          return (T) new BackupManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.dbProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
