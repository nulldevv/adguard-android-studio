package p504v1;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import p010B.HomeBasicLevelExperiment;
import p010B.ProtectionExperiment;
import p020C.ExtensionsManager;
import p023C2.LocaleSwitchAssistant;
import p023C2.LocaleSwitchAssistant3;
import p032D1.Configurations;
import p032D1.Links;
import p033D2.AppThemeResolver;
import p033D2.MobileThemeResolver;
import p042E1.WidgetSettingsStorage;
import p056F5.LocaleConnector;
import p056F5.Localization;
import p060G.FilteringLogFilterSettings;
import p060G.FilteringLogManager;
import p061G0.NotificationManager;
import p070H.FirewallManager;
import p074H3.DnsServersManager;
import p074H3.DnsValidator;
import p080I.HomeStoryCardsManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p090J.MagiskHelper;
import p093J2.AppLanguageViewModel;
import p093J2.GeneralSettingsViewModel;
import p094J3.EventsManager;
import p100K.IconsProvider;
import p101K0.PlusManager;
import p104K3.ExperimentManager;
import p110L.StorageImpExManager;
import p113L2.AutomaticDnsViewModel;
import p113L2.DnsCustomServerDetailsViewModel;
import p113L2.DnsFilterViewModel;
import p113L2.DnsModuleViewModel;
import p113L2.DnsProviderDetailsViewModel;
import p113L2.DnsServersViewModel;
import p133N2.ExportViewModel;
import p133N2.ImportViewModel;
import p141O0.PrivateBrowserManager;
import p141O0.PrivateBrowserWidgetManager;
import p142O1.MobileStartupRedirector;
import p142O1.StartupRedirector;
import p153P2.LowLevelPreferencesBlockingModeViewModel;
import p153P2.LowLevelPreferencesBootstrapUpstreamsViewModel;
import p153P2.LowLevelPreferencesFallbackUpstreamsViewModel;
import p153P2.LowLevelPreferencesFilterSecureDnsViewModel;
import p153P2.LowLevelPreferencesViewModel;
import p161Q0.ProcessManager;
import p171R0.PromotionManager;
import p173R2.AdvancedSettingsViewModel;
import p173R2.AutomationSettingsViewModel;
import p173R2.SettingsSearchViewModel;
import p183S2.HttpsExclusionsViewModel;
import p183S2.HttpsFilteredAppsViewModel;
import p183S2.HttpsFilteredWebsitesViewModel;
import p183S2.HttpsFilteringViewModel;
import p183S2.NetworkSettingsViewModel;
import p183S2.ProxyServerEditViewModel;
import p183S2.ProxyViewModel;
import p183S2.RoutingModeViewModel;
import p183S2.SecurityCertificateViewModel;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p193T2.RequestDetailsViewModel;
import p203U2.StartupViewModel;
import p213V2.AllApplicationsStatisticsViewModel;
import p213V2.AllCompaniesStatisticsViewModel;
import p213V2.AllDomainsStatisticsViewModel;
import p213V2.AllSubdomainsStatisticsViewModel;
import p213V2.ApplicationStatisticsViewModel;
import p213V2.CompanyStatisticsViewModel;
import p213V2.DomainStatisticsViewModel;
import p213V2.FilterRequestsViewModel2;
import p213V2.RecentActivityViewModel;
import p213V2.StatisticsViewModel;
import p213V2.SubdomainStatisticsViewModel;
import p233X2.UserRulesEditorViewModel;
import p233X2.UserRulesViewModel;
import p234X3.JsonSerializer2;
import p241Y0.ProtectionSettingsManager;
import p243Y2.AppStoreDetector;
import p251Z0.SamsungPayManager;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p292c5.StoryViewerIntegration;
import p323e7.Unit;
import p334f7.Iterables2;
import p348h.ApplicationExitManager;
import p348h.AppsProvider;
import p348h.LogLevelManager;
import p348h.ManagedAppsProvider;
import p359i.ApplicationUpdateManager;
import p370j.ApplySettingsManager;
import p372j1.UiSettingsManager;
import p383k1.UpdateManager2;
import p394l1.VpnSettingsManager;
import p397l4.InterfaceC9494c;
import p403m.AutomationManager;
import p404m0.ImpExSettingsByLinkManager;
import p405m1.WidgetManager;
import p407m3.Bus;
import p407m3.Threading;
import p411m7.EnumEntries;
import p415n0.IntegrationManager;
import p419n4.MigrationManager;
import p425o.AndroidPermissionManager;
import p436p.BatteryManager;
import p437p0.LocalizationManager;
import p450q2.DefaultSettingsTextResolver;
import p450q2.SettingsSearchOverlay;
import p450q2.SettingsTextResolver;
import p452q4.InterfaceC9980a;
import p458r.BrowsersManager;
import p459r0.MigrationOutcomeKeeper;
import p472s2.StoriesViewerSetup;
import p488t7.InterfaceC10177a;
import p502v.DevSettingsManager;
import p505v2.SuggestionProvider;
import p506v3.C10450g;
import p506v3.DI;
import p506v3.DIDependencyBundle;
import p513w.DeviceManager;
import p517w3.PrivateDnsConflictManager;
import p524x.DistributionManager;
import p526x1.AdguardTileCoordinator;
import p534y.DnsFilteringManager;
import p537y2.DeepLinkHandler;
import p537y2.MobileDeepLinkHandler;
import p537y2.MobileNotificationIntentFactory;
import p537y2.NotificationIntentFactory;
import p546z1.CompaniesDataProvider;
import p554I2.AboutAppViewModel;
import p554I2.AboutLicenseViewModel;
import p554I2.AboutYoutubePlayerViewModel;
import p554I2.AdBlockingViewModel;
import p554I2.AdGuardVPNIntegrationViewModel;
import p554I2.AddFilterRuleViewModel;
import p554I2.AllowListViewModel;
import p554I2.AnnoyanceBlockingViewModel;
import p554I2.AppDetailsViewModel;
import p554I2.ApplySettingsViewModel;
import p554I2.AppsManagementViewModel;
import p554I2.AppsOperatingThroughOutboundProxyViewModel;
import p554I2.AssistantViewModel;
import p554I2.BackgroundWorkStoryViewModel;
import p554I2.BrowsingSecurityViewModel;
import p554I2.ConfigureUpdatesViewModel;
import p554I2.DefaultSearchEngineViewModel;
import p554I2.DeveloperToolsViewModel;
import p554I2.DnsFilterDetailsViewModel;
import p554I2.ExtensionDetailsViewModel;
import p554I2.ExtensionEditorViewModel;
import p554I2.ExtensionsViewModel;
import p554I2.FilterDetailsViewModel;
import p554I2.FilteringSettingsViewModel;
import p554I2.FiltersGroupViewModel;
import p554I2.FiltersViewModel;
import p554I2.FirewallAppRulesViewModel;
import p554I2.FirewallGlobalRuleViewModel;
import p554I2.FirewallNotificationsSettingsViewModel;
import p554I2.FirewallRuleDetailsViewModel;
import p554I2.FirewallViewModel;
import p554I2.HomeViewModel;
import p554I2.HttpsExplanationViewModel;
import p554I2.HttpsInstallCaViewModel;
import p554I2.HttpsSaveCaViewModel;
import p554I2.HttpsSecureViewModel;
import p554I2.ImportSettingsByLinkViewModel;
import p554I2.LicenseOrTrialExpiredViewModel;
import p554I2.LicenseOrTrialSuccessActivationViewModel;
import p554I2.PermissionsForAutoUpdateViewModel;
import p554I2.PreferencesViewModel;
import p554I2.PrivateBrowserOnboardingViewModel;
import p554I2.PrivateBrowserSettingsViewModel;
import p554I2.PromoViewModel;
import p554I2.ProtectionViewModel;
import p554I2.ProxyServerViewModel;
import p554I2.QuickActionsViewModel;
import p554I2.RegionalListsViewModel;
import p554I2.SupportViewModel;
import p554I2.TrackingProtectionClientHelloViewModel;
import p554I2.TrackingProtectionProtectAgainstDpiViewModel;
import p554I2.TrackingProtectionViewModel;
import p554I2.UpdateChannelViewModel;
import p554I2.UpdatesViewModel;
import p554I2.XiaomiBackgroundPermissionViewModel;
import p554I2.YoutubeViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.AboutAppSettingsCatalog;
import p570o2.AdvancedSettingsCatalog;
import p570o2.AutomationSettingsCatalog;
import p570o2.CatalogChoices;
import p570o2.CatalogGenerations;
import p570o2.CatalogStore;
import p570o2.ExtensionsCatalog;
import p570o2.FilteringSettingsCatalog;
import p570o2.FiltersCatalog;
import p570o2.GeneralSettingsCatalog;
import p570o2.HttpsFilteredWebsitesCatalog;
import p570o2.HttpsFilteringSettingsCatalog;
import p570o2.LowLevelSettingsCatalog3;
import p570o2.NetworkSettingsCatalog;
import p570o2.PreferencesCatalog;
import p570o2.ProxySettingsCatalog;
import p570o2.SettingConfirmations;
import p570o2.SettingsCatalog;
import p570o2.SettingsCatalogRegistry;
import p570o2.SettingsScreen;
import p570o2.SupportSettingsCatalog;
import p570o2.UpdatesSettingsCatalog;

/* JADX INFO: renamed from: v1.e, reason: use source file name */
/* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lv1/e;", "Lv1/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/N;", "threading", "", Action.NAME_ATTRIBUTE, "<init>", "(Landroid/content/Context;Lm3/N;Ljava/lang/String;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PlatformRespawnConfigurator extends BaseRespawnConfigurator {

    /* JADX INFO: renamed from: v1.e$a */
    /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f40859e = new a();

        /* JADX INFO: renamed from: v1.e$a$A */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/c0;", "a", "()LI2/c0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A extends Lambda implements InterfaceC10177a<UpdateChannelViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40860e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40860e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdateChannelViewModel invoke() {
                return new UpdateChannelViewModel((SettingsManager) this.f40860e.m39282b(Reflection.m34216b(SettingsManager.class), null), (StorageImpExManager) this.f40860e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (Threading) this.f40860e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$A0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/f;", "a", "()LV2/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A0 extends Lambda implements InterfaceC10177a<CompanyStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40861e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40861e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CompanyStatisticsViewModel invoke() {
                return new CompanyStatisticsViewModel((Links) this.f40861e.m39282b(Reflection.m34216b(Links.class), null), (UiSettingsManager) this.f40861e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40861e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (AppsProvider) this.f40861e.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40861e.m39282b(Reflection.m34216b(IconsProvider.class), null), (CompaniesDataProvider) this.f40861e.m39282b(Reflection.m34216b(CompaniesDataProvider.class), null), (Localization) this.f40861e.m39282b(Reflection.m34216b(Localization.class), null), (Threading) this.f40861e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$B */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/d0;", "a", "()LI2/d0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B extends Lambda implements InterfaceC10177a<UpdatesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40862e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40863i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40862e = c10450g;
                this.f40863i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdatesViewModel invoke() {
                return new UpdatesViewModel(this.f40862e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (ApplicationUpdateManager) this.f40863i.m39282b(Reflection.m34216b(ApplicationUpdateManager.class), null), (FilteringManager) this.f40863i.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40863i.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ExtensionsManager) this.f40863i.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (LocalizationManager) this.f40863i.m39282b(Reflection.m34216b(LocalizationManager.class), null), (UpdateManager2) this.f40863i.m39282b(Reflection.m34216b(UpdateManager2.class), null), (UiSettingsManager) this.f40863i.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (PlusManager) this.f40863i.m39282b(Reflection.m34216b(PlusManager.class), null), (SettingsManager) this.f40863i.m39282b(Reflection.m34216b(SettingsManager.class), null), (AndroidPermissionManager) this.f40863i.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (DistributionManager) this.f40863i.m39282b(Reflection.m34216b(DistributionManager.class), null), (EventsManager) this.f40863i.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40863i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$B0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/q;", "a", "()LI2/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B0 extends Lambda implements InterfaceC10177a<ConfigureUpdatesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40864e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40864e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConfigureUpdatesViewModel invoke() {
                return new ConfigureUpdatesViewModel((UiSettingsManager) this.f40864e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (SettingsManager) this.f40864e.m39282b(Reflection.m34216b(SettingsManager.class), null), (AndroidPermissionManager) this.f40864e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (UpdatesSettingsCatalog) this.f40864e.m39282b(Reflection.m34216b(UpdatesSettingsCatalog.class), null), (Bus) this.f40864e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40864e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40864e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40864e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$C */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/b;", "a", "()LX2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C extends Lambda implements InterfaceC10177a<UserRulesEditorViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40865e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40865e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UserRulesEditorViewModel invoke() {
                return new UserRulesEditorViewModel((Links) this.f40865e.m39282b(Reflection.m34216b(Links.class), null), (FilteringManager) this.f40865e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40865e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (OutboundProxyManager) this.f40865e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (PrivateDnsConflictManager) this.f40865e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40865e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40865e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40865e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$C0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/r;", "a", "()LI2/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C0 extends Lambda implements InterfaceC10177a<DefaultSearchEngineViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40866e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40866e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DefaultSearchEngineViewModel invoke() {
                return new DefaultSearchEngineViewModel((PrivateBrowserManager) this.f40866e.m39282b(Reflection.m34216b(PrivateBrowserManager.class), null), (Threading) this.f40866e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$D */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c;", "a", "()LX2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D extends Lambda implements InterfaceC10177a<UserRulesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40867e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40867e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UserRulesViewModel invoke() {
                return new UserRulesViewModel((FilteringManager) this.f40867e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40867e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ProtectionSettingsManager) this.f40867e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (PrivateDnsConflictManager) this.f40867e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (Links) this.f40867e.m39282b(Reflection.m34216b(Links.class), null), (OutboundProxyManager) this.f40867e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (InterfaceC9980a) this.f40867e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (Bus) this.f40867e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40867e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40867e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$D0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/s;", "a", "()LI2/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D0 extends Lambda implements InterfaceC10177a<DeveloperToolsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40868e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40868e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeveloperToolsViewModel invoke() {
                return new DeveloperToolsViewModel((DevSettingsManager) this.f40868e.m39282b(Reflection.m34216b(DevSettingsManager.class), null), (SettingsManager) this.f40868e.m39282b(Reflection.m34216b(SettingsManager.class), null), (StorageImpExManager) this.f40868e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (HttpsFilteringManager) this.f40868e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (SamsungPayManager) this.f40868e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (FirewallManager) this.f40868e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40868e.m39282b(Reflection.m34216b(ProcessManager.class), null), (FilteringManager) this.f40868e.m39282b(Reflection.m34216b(FilteringManager.class), null), (OutboundProxyManager) this.f40868e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (DnsFilteringManager) this.f40868e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ExtensionsManager) this.f40868e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (PlusManager) this.f40868e.m39282b(Reflection.m34216b(PlusManager.class), null), (Links) this.f40868e.m39282b(Reflection.m34216b(Links.class), null), (LogLevelManager) this.f40868e.m39282b(Reflection.m34216b(LogLevelManager.class), null), (EventsManager) this.f40868e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40868e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$E */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/e0;", "a", "()LI2/e0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E extends Lambda implements InterfaceC10177a<XiaomiBackgroundPermissionViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40869e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40869e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final XiaomiBackgroundPermissionViewModel invoke() {
                return new XiaomiBackgroundPermissionViewModel((UiSettingsManager) this.f40869e.m39282b(Reflection.m34216b(UiSettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$E0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/b;", "a", "()LL2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E0 extends Lambda implements InterfaceC10177a<DnsCustomServerDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40870e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40870e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsCustomServerDetailsViewModel invoke() {
                return new DnsCustomServerDetailsViewModel((DnsFilteringManager) this.f40870e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40870e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40870e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40870e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40870e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$F */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/f0;", "a", "()LI2/f0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F extends Lambda implements InterfaceC10177a<YoutubeViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40871e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40871e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final YoutubeViewModel invoke() {
                return new YoutubeViewModel((EventsManager) this.f40871e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$F0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/t;", "a", "()LI2/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F0 extends Lambda implements InterfaceC10177a<DnsFilterDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40872e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40872e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilterDetailsViewModel invoke() {
                return new DnsFilterDetailsViewModel((DnsFilteringManager) this.f40872e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (LocalizationManager) this.f40872e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (ProtectionSettingsManager) this.f40872e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (PrivateDnsConflictManager) this.f40872e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (OutboundProxyManager) this.f40872e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Bus) this.f40872e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40872e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$G */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/l;", "a", "()Lo2/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G extends Lambda implements InterfaceC10177a<CatalogStore> {

            /* JADX INFO: renamed from: e */
            public static final G f40873e = new G();

            public G() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CatalogStore invoke() {
                return new CatalogStore(new CatalogChoices(), new CatalogGenerations());
            }
        }

        /* JADX INFO: renamed from: v1.e$a$G0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/c;", "a", "()LL2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G0 extends Lambda implements InterfaceC10177a<DnsFilterViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40874e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40874e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilterViewModel invoke() {
                return new DnsFilterViewModel((DnsFilteringManager) this.f40874e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ProtectionSettingsManager) this.f40874e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (PrivateDnsConflictManager) this.f40874e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (OutboundProxyManager) this.f40874e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Bus) this.f40874e.m39282b(Reflection.m34216b(Bus.class), null), (InterfaceC9494c) this.f40874e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (EventsManager) this.f40874e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40874e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$H */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/d0;", "a", "()Lo2/d0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H extends Lambda implements InterfaceC10177a<PreferencesCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40875e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40875e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesCatalog invoke() {
                return new PreferencesCatalog((UiSettingsManager) this.f40875e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (EventsManager) this.f40875e.m39282b(Reflection.m34216b(EventsManager.class), null), (ApplicationExitManager) this.f40875e.m39282b(Reflection.m34216b(ApplicationExitManager.class), null), (Links) this.f40875e.m39282b(Reflection.m34216b(Links.class), null), (Threading) this.f40875e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$H0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/d;", "a", "()LL2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H0 extends Lambda implements InterfaceC10177a<DnsModuleViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40876e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsModuleViewModel invoke() {
                return new DnsModuleViewModel((DnsFilteringManager) this.f40876e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40876e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40876e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (OutboundProxyManager) this.f40876e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Bus) this.f40876e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40876e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40876e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$I */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/z;", "a", "()Lo2/z;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class I extends Lambda implements InterfaceC10177a<GeneralSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40877e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40877e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GeneralSettingsCatalog invoke() {
                return new GeneralSettingsCatalog((SettingsManager) this.f40877e.m39282b(Reflection.m34216b(SettingsManager.class), null), (EventsManager) this.f40877e.m39282b(Reflection.m34216b(EventsManager.class), null), (Bus) this.f40877e.m39282b(Reflection.m34216b(Bus.class), null), (Configurations) this.f40877e.m39282b(Reflection.m34216b(Configurations.class), null), (Localization) this.f40877e.m39282b(Reflection.m34216b(Localization.class), null), (Threading) this.f40877e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$I0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/e;", "a", "()LL2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class I0 extends Lambda implements InterfaceC10177a<DnsProviderDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40878e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40878e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsProviderDetailsViewModel invoke() {
                return new DnsProviderDetailsViewModel((DnsFilteringManager) this.f40878e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (DnsServersManager) this.f40878e.m39282b(Reflection.m34216b(DnsServersManager.class), null), (ProtectionSettingsManager) this.f40878e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (PrivateDnsConflictManager) this.f40878e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (OutboundProxyManager) this.f40878e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Bus) this.f40878e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40878e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$J */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/O0;", "a", "()Lo2/O0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class J extends Lambda implements InterfaceC10177a<UpdatesSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40879e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40879e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdatesSettingsCatalog invoke() {
                return new UpdatesSettingsCatalog((SettingsManager) this.f40879e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Threading) this.f40879e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$J0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/f;", "a", "()LL2/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class J0 extends Lambda implements InterfaceC10177a<DnsServersViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40880e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40880e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsServersViewModel invoke() {
                return new DnsServersViewModel((DnsFilteringManager) this.f40880e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (DnsServersManager) this.f40880e.m39282b(Reflection.m34216b(DnsServersManager.class), null), (PrivateDnsConflictManager) this.f40880e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40880e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (IntegrationManager) this.f40880e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (OutboundProxyManager) this.f40880e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Bus) this.f40880e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40880e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40880e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$K */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/c;", "a", "()Lo2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class K extends Lambda implements InterfaceC10177a<AdvancedSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40881e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40881e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AdvancedSettingsCatalog invoke() {
                return new AdvancedSettingsCatalog((AutomationManager) this.f40881e.m39282b(Reflection.m34216b(AutomationManager.class), null), (SettingsManager) this.f40881e.m39282b(Reflection.m34216b(SettingsManager.class), null), (AndroidPermissionManager) this.f40881e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (LogLevelManager) this.f40881e.m39282b(Reflection.m34216b(LogLevelManager.class), null), (Threading) this.f40881e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$K0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/j;", "a", "()LV2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class K0 extends Lambda implements InterfaceC10177a<DomainStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40882e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40882e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DomainStatisticsViewModel invoke() {
                return new DomainStatisticsViewModel((UiSettingsManager) this.f40882e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40882e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (AppsProvider) this.f40882e.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40882e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Threading) this.f40882e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$L */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/g;", "a", "()Lo2/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class L extends Lambda implements InterfaceC10177a<AutomationSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40883e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40883e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationSettingsCatalog invoke() {
                return new AutomationSettingsCatalog((AutomationManager) this.f40883e.m39282b(Reflection.m34216b(AutomationManager.class), null), (Links) this.f40883e.m39282b(Reflection.m34216b(Links.class), null), (Threading) this.f40883e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$L0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN2/a;", "a", "()LN2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class L0 extends Lambda implements InterfaceC10177a<ExportViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40884e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40884e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportViewModel invoke() {
                return new ExportViewModel((StorageImpExManager) this.f40884e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (EventsManager) this.f40884e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40884e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$M */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/s;", "a", "()Lo2/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class M extends Lambda implements InterfaceC10177a<FilteringSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40885e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40885e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringSettingsCatalog invoke() {
                return new FilteringSettingsCatalog((FilteringManager) this.f40885e.m39282b(Reflection.m34216b(FilteringManager.class), null), (ExtensionsManager) this.f40885e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (PlusManager) this.f40885e.m39282b(Reflection.m34216b(PlusManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$M0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/w;", "a", "()LI2/w;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class M0 extends Lambda implements InterfaceC10177a<ExtensionsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40886e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40886e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsViewModel invoke() {
                return new ExtensionsViewModel((PlusManager) this.f40886e.m39282b(Reflection.m34216b(PlusManager.class), null), (ExtensionsManager) this.f40886e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (Localization) this.f40886e.m39282b(Reflection.m34216b(Localization.class), null), (ExtensionsCatalog) this.f40886e.m39282b(Reflection.m34216b(ExtensionsCatalog.class), null), (Bus) this.f40886e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40886e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40886e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40886e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$N */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/b0;", "a", "()Lo2/b0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class N extends Lambda implements InterfaceC10177a<NetworkSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40887e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40887e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NetworkSettingsCatalog invoke() {
                return new NetworkSettingsCatalog((OutboundProxyManager) this.f40887e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (IntegrationManager) this.f40887e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (HttpsFilteringManager) this.f40887e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (ProtectionSettingsManager) this.f40887e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$N0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/x;", "a", "()LI2/x;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class N0 extends Lambda implements InterfaceC10177a<FilterDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40888e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40888e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterDetailsViewModel invoke() {
                return new FilterDetailsViewModel((FilteringManager) this.f40888e.m39282b(Reflection.m34216b(FilteringManager.class), null), (LocalizationManager) this.f40888e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (PlusManager) this.f40888e.m39282b(Reflection.m34216b(PlusManager.class), null), (Threading) this.f40888e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$O */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly2/j;", "a", "()Ly2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class O extends Lambda implements InterfaceC10177a<NotificationIntentFactory> {

            /* JADX INFO: renamed from: e */
            public static final O f40889e = new O();

            public O() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NotificationIntentFactory invoke() {
                return new MobileNotificationIntentFactory();
            }
        }

        /* JADX INFO: renamed from: v1.e$a$O0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/u;", "a", "()LI2/u;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class O0 extends Lambda implements InterfaceC10177a<ExtensionDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40890e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40890e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionDetailsViewModel invoke() {
                return new ExtensionDetailsViewModel((ExtensionsManager) this.f40890e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (PlusManager) this.f40890e.m39282b(Reflection.m34216b(PlusManager.class), null), (Bus) this.f40890e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40890e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$P */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/L;", "a", "()Lo2/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class P extends Lambda implements InterfaceC10177a<HttpsFilteringSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40891e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40891e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringSettingsCatalog invoke() {
                return new HttpsFilteringSettingsCatalog((HttpsFilteringManager) this.f40891e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (MagiskHelper) this.f40891e.m39282b(Reflection.m34216b(MagiskHelper.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$P0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/v;", "a", "()LI2/v;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class P0 extends Lambda implements InterfaceC10177a<ExtensionEditorViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40892e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40892e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionEditorViewModel invoke() {
                return new ExtensionEditorViewModel((ExtensionsManager) this.f40892e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (EventsManager) this.f40892e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40892e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Q */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/K;", "a", "()Lo2/K;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Q extends Lambda implements InterfaceC10177a<HttpsFilteredWebsitesCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40893e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40893e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteredWebsitesCatalog invoke() {
                return new HttpsFilteredWebsitesCatalog((HttpsFilteringManager) this.f40893e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Q0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/k;", "a", "()LV2/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Q0 extends Lambda implements InterfaceC10177a<FilterRequestsViewModel2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40894e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40894e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterRequestsViewModel2 invoke() {
                return new FilterRequestsViewModel2((FilteringLogFilterSettings) this.f40894e.m39282b(Reflection.m34216b(FilteringLogFilterSettings.class), null), (ManagedAppsProvider) this.f40894e.m39282b(Reflection.m34216b(ManagedAppsProvider.class), null), (CompaniesDataProvider) this.f40894e.m39282b(Reflection.m34216b(CompaniesDataProvider.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$R */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/i0;", "a", "()Lo2/i0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class R extends Lambda implements InterfaceC10177a<ProxySettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40895e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40895e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProxySettingsCatalog invoke() {
                return new ProxySettingsCatalog((OutboundProxyManager) this.f40895e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (IntegrationManager) this.f40895e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (Threading) this.f40895e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$R0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm1/b;", "a", "()Lm1/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class R0 extends Lambda implements InterfaceC10177a<WidgetManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40896e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40897i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40896e = c10450g;
                this.f40897i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WidgetManager invoke() {
                return new WidgetManager(this.f40896e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (WidgetSettingsStorage) this.f40897i.m39282b(Reflection.m34216b(WidgetSettingsStorage.class), null), (ProtectionManager) this.f40897i.m39282b(Reflection.m34216b(ProtectionManager.class), null), (SettingsManager) this.f40897i.m39282b(Reflection.m34216b(SettingsManager.class), null), (Localization) this.f40897i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40897i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$S */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/L0;", "a", "()Lo2/L0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class S extends Lambda implements InterfaceC10177a<SupportSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40898e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40898e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportSettingsCatalog invoke() {
                return new SupportSettingsCatalog((Links) this.f40898e.m39282b(Reflection.m34216b(Links.class), null), (ImpExSettingsByLinkManager) this.f40898e.m39282b(Reflection.m34216b(ImpExSettingsByLinkManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$S0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/f;", "a", "()LI2/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class S0 extends Lambda implements InterfaceC10177a<AddFilterRuleViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40899e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40899e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AddFilterRuleViewModel invoke() {
                return new AddFilterRuleViewModel((FilteringManager) this.f40899e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40899e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (Bus) this.f40899e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40899e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40899e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$T */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/a;", "a", "()Lo2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class T extends Lambda implements InterfaceC10177a<AboutAppSettingsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40900e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40900e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AboutAppSettingsCatalog invoke() {
                return new AboutAppSettingsCatalog((Links) this.f40900e.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40900e.m39282b(Reflection.m34216b(SettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$T0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/y;", "a", "()LI2/y;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class T0 extends Lambda implements InterfaceC10177a<FilteringSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40901e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40901e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringSettingsViewModel invoke() {
                return new FilteringSettingsViewModel((FilteringSettingsCatalog) this.f40901e.m39282b(Reflection.m34216b(FilteringSettingsCatalog.class), null), (Bus) this.f40901e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40901e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40901e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40901e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$U */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/a0;", "a", "()Lo2/a0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class U extends Lambda implements InterfaceC10177a<LowLevelSettingsCatalog3> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40902e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40902e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelSettingsCatalog3 invoke() {
                return new LowLevelSettingsCatalog3((DnsFilteringManager) this.f40902e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ProtectionSettingsManager) this.f40902e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (VpnSettingsManager) this.f40902e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null), (PrivateDnsConflictManager) this.f40902e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (SamsungPayManager) this.f40902e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (ProcessManager) this.f40902e.m39282b(Reflection.m34216b(ProcessManager.class), null), (AndroidPermissionManager) this.f40902e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (FilteringManager) this.f40902e.m39282b(Reflection.m34216b(FilteringManager.class), null), (HttpsFilteringManager) this.f40902e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (OutboundProxyManager) this.f40902e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (UiSettingsManager) this.f40902e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (DistributionManager) this.f40902e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Links) this.f40902e.m39282b(Reflection.m34216b(Links.class), null), (Threading) this.f40902e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$U0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/z;", "a", "()LI2/z;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class U0 extends Lambda implements InterfaceC10177a<FiltersGroupViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40903e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40903e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersGroupViewModel invoke() {
                return new FiltersGroupViewModel((FilteringManager) this.f40903e.m39282b(Reflection.m34216b(FilteringManager.class), null), (LocalizationManager) this.f40903e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (PlusManager) this.f40903e.m39282b(Reflection.m34216b(PlusManager.class), null), (InterfaceC9494c) this.f40903e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (EventsManager) this.f40903e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40903e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$V */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/t;", "a", "()Lo2/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class V extends Lambda implements InterfaceC10177a<FiltersCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40904e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40904e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersCatalog invoke() {
                return new FiltersCatalog((FilteringManager) this.f40904e.m39282b(Reflection.m34216b(FilteringManager.class), null), (LocalizationManager) this.f40904e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (Localization) this.f40904e.m39282b(Reflection.m34216b(Localization.class), null), (PlusManager) this.f40904e.m39282b(Reflection.m34216b(PlusManager.class), null), (DistributionManager) this.f40904e.m39282b(Reflection.m34216b(DistributionManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$V0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/A;", "a", "()LI2/A;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class V0 extends Lambda implements InterfaceC10177a<FiltersViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40905e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40905e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersViewModel invoke() {
                return new FiltersViewModel((Links) this.f40905e.m39282b(Reflection.m34216b(Links.class), null), (FiltersCatalog) this.f40905e.m39282b(Reflection.m34216b(FiltersCatalog.class), null), (Bus) this.f40905e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40905e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40905e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40905e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$W */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/r;", "a", "()Lo2/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class W extends Lambda implements InterfaceC10177a<ExtensionsCatalog> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40906e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40906e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsCatalog invoke() {
                return new ExtensionsCatalog((ExtensionsManager) this.f40906e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (PlusManager) this.f40906e.m39282b(Reflection.m34216b(PlusManager.class), null), (Localization) this.f40906e.m39282b(Reflection.m34216b(Localization.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$W0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/B;", "a", "()LI2/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class W0 extends Lambda implements InterfaceC10177a<FirewallAppRulesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40907e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40907e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallAppRulesViewModel invoke() {
                return new FirewallAppRulesViewModel((AppsProvider) this.f40907e.m39282b(Reflection.m34216b(AppsProvider.class), null), (FirewallManager) this.f40907e.m39282b(Reflection.m34216b(FirewallManager.class), null), (FilteringManager) this.f40907e.m39282b(Reflection.m34216b(FilteringManager.class), null), (ProcessManager) this.f40907e.m39282b(Reflection.m34216b(ProcessManager.class), null), (Bus) this.f40907e.m39282b(Reflection.m34216b(Bus.class), null), (Links) this.f40907e.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40907e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40907e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$X */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/I0;", "a", "()Lo2/I0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class X extends Lambda implements InterfaceC10177a<SettingsCatalogRegistry> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40908e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40908e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsCatalogRegistry invoke() {
                EnumEntries<SettingsScreen> entries = SettingsScreen.getEntries();
                DIDependencyBundle dIDependencyBundle = this.f40908e;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(entries, 10));
                Iterator<SettingsScreen> it = entries.iterator();
                while (it.hasNext()) {
                    arrayList.add((SettingsCatalog) DIDependencyBundle.m39280c(dIDependencyBundle, it.next().getCatalogClass(), null, 2, null));
                }
                return new SettingsCatalogRegistry(arrayList);
            }
        }

        /* JADX INFO: renamed from: v1.e$a$X0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/C;", "a", "()LI2/C;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class X0 extends Lambda implements InterfaceC10177a<FirewallGlobalRuleViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40909e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40909e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallGlobalRuleViewModel invoke() {
                return new FirewallGlobalRuleViewModel((FirewallManager) this.f40909e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40909e.m39282b(Reflection.m34216b(ProcessManager.class), null), (Links) this.f40909e.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40909e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40909e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Y */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/a;", "a", "()LI2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Y extends Lambda implements InterfaceC10177a<AboutAppViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40910e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40910e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AboutAppViewModel invoke() {
                return new AboutAppViewModel((Configurations) this.f40910e.m39282b(Reflection.m34216b(Configurations.class), null), (AboutAppSettingsCatalog) this.f40910e.m39282b(Reflection.m34216b(AboutAppSettingsCatalog.class), null), (Bus) this.f40910e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40910e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40910e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40910e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Y0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/D;", "a", "()LI2/D;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Y0 extends Lambda implements InterfaceC10177a<FirewallNotificationsSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40911e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40912i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40911e = c10450g;
                this.f40912i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallNotificationsSettingsViewModel invoke() {
                return new FirewallNotificationsSettingsViewModel(this.f40911e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FirewallManager) this.f40912i.m39282b(Reflection.m34216b(FirewallManager.class), null), (AppsProvider) this.f40912i.m39282b(Reflection.m34216b(AppsProvider.class), null), (FilteringManager) this.f40912i.m39282b(Reflection.m34216b(FilteringManager.class), null), (ProcessManager) this.f40912i.m39282b(Reflection.m34216b(ProcessManager.class), null), (Links) this.f40912i.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40912i.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40912i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Z */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly2/f;", "a", "()Ly2/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Z extends Lambda implements InterfaceC10177a<DeepLinkHandler> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40913e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Z(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40913e = dIDependencyBundle;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeepLinkHandler invoke() {
                return new MobileDeepLinkHandler((Bus) this.f40913e.m39282b(Reflection.m34216b(Bus.class), null), null, 2, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: renamed from: v1.e$a$Z0 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/E;", "a", "()LI2/E;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Z0 extends Lambda implements InterfaceC10177a<FirewallRuleDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40914e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Z0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40914e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallRuleDetailsViewModel invoke() {
                return new FirewallRuleDetailsViewModel((FirewallManager) this.f40914e.m39282b(Reflection.m34216b(FirewallManager.class), null), (FilteringManager) this.f40914e.m39282b(Reflection.m34216b(FilteringManager.class), null), (AppsProvider) this.f40914e.m39282b(Reflection.m34216b(AppsProvider.class), null), (ProcessManager) this.f40914e.m39282b(Reflection.m34216b(ProcessManager.class), null), (Links) this.f40914e.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40914e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40914e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/e;", "a", "()LS2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11708a extends Lambda implements InterfaceC10177a<NetworkSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40915e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11708a(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40915e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NetworkSettingsViewModel invoke() {
                return new NetworkSettingsViewModel((NetworkSettingsCatalog) this.f40915e.m39282b(Reflection.m34216b(NetworkSettingsCatalog.class), null), (Bus) this.f40915e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40915e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40915e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40915e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$a0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/b;", "a", "()LI2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12137a0 extends Lambda implements InterfaceC10177a<AboutLicenseViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40916e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12137a0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40916e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AboutLicenseViewModel invoke() {
                return new AboutLicenseViewModel((Links) this.f40916e.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40916e.m39282b(Reflection.m34216b(SettingsManager.class), null), (PlusManager) this.f40916e.m39282b(Reflection.m34216b(PlusManager.class), null), (Bus) this.f40916e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40916e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40916e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$a1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/F;", "a", "()LI2/F;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a1 extends Lambda implements InterfaceC10177a<FirewallViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40917e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40917e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallViewModel invoke() {
                return new FirewallViewModel((FirewallManager) this.f40917e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40917e.m39282b(Reflection.m34216b(ProcessManager.class), null), (Links) this.f40917e.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40917e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40917e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a;", "a", "()Lcom/adguard/android/ui/viewmodel/onboarding/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12138b extends Lambda implements InterfaceC10177a<OnboardingViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40918e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12138b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40918e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OnboardingViewModel invoke() {
                return new OnboardingViewModel((Links) this.f40918e.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40918e.m39282b(Reflection.m34216b(SettingsManager.class), null), (UiSettingsManager) this.f40918e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (HttpsFilteringManager) this.f40918e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (FilteringManager) this.f40918e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40918e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ProtectionSettingsManager) this.f40918e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (PlusManager) this.f40918e.m39282b(Reflection.m34216b(PlusManager.class), null), (DistributionManager) this.f40918e.m39282b(Reflection.m34216b(DistributionManager.class), null), (EventsManager) this.f40918e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40918e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$b0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/c;", "a", "()LI2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12139b0 extends Lambda implements InterfaceC10177a<AboutYoutubePlayerViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40919e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12139b0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40919e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AboutYoutubePlayerViewModel invoke() {
                return new AboutYoutubePlayerViewModel((EventsManager) this.f40919e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$b1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ2/b;", "a", "()LJ2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b1 extends Lambda implements InterfaceC10177a<GeneralSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40920e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40920e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GeneralSettingsViewModel invoke() {
                return new GeneralSettingsViewModel((GeneralSettingsCatalog) this.f40920e.m39282b(Reflection.m34216b(GeneralSettingsCatalog.class), null), (Bus) this.f40920e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40920e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40920e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40920e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$c, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/O;", "a", "()LI2/O;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12140c extends Lambda implements InterfaceC10177a<PermissionsForAutoUpdateViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40921e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40922i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12140c(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40921e = c10450g;
                this.f40922i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PermissionsForAutoUpdateViewModel invoke() {
                return new PermissionsForAutoUpdateViewModel(this.f40921e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (AndroidPermissionManager) this.f40922i.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (EventsManager) this.f40922i.m39282b(Reflection.m34216b(EventsManager.class), null), (Bus) this.f40922i.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40922i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$c0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/d;", "a", "()LI2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12141c0 extends Lambda implements InterfaceC10177a<AdBlockingViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40923e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12141c0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40923e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AdBlockingViewModel invoke() {
                return new AdBlockingViewModel((FilteringManager) this.f40923e.m39282b(Reflection.m34216b(FilteringManager.class), null), (PlusManager) this.f40923e.m39282b(Reflection.m34216b(PlusManager.class), null), (EventsManager) this.f40923e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40923e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$c1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LO0/c;", "a", "()LO0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c1 extends Lambda implements InterfaceC10177a<PrivateBrowserWidgetManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40924e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c1(C10450g c10450g) {
                super(0);
                this.f40924e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserWidgetManager invoke() {
                return new PrivateBrowserWidgetManager(this.f40924e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.e$a$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/P;", "a", "()LI2/P;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12142d extends Lambda implements InterfaceC10177a<PreferencesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40925e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12142d(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40925e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesViewModel invoke() {
                return new PreferencesViewModel((HttpsFilteringManager) this.f40925e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (StorageImpExManager) this.f40925e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (ProcessManager) this.f40925e.m39282b(Reflection.m34216b(ProcessManager.class), null), (SamsungPayManager) this.f40925e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (FirewallManager) this.f40925e.m39282b(Reflection.m34216b(FirewallManager.class), null), (SettingsManager) this.f40925e.m39282b(Reflection.m34216b(SettingsManager.class), null), (AutomationManager) this.f40925e.m39282b(Reflection.m34216b(AutomationManager.class), null), (FilteringManager) this.f40925e.m39282b(Reflection.m34216b(FilteringManager.class), null), (ExtensionsManager) this.f40925e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (DnsFilteringManager) this.f40925e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (OutboundProxyManager) this.f40925e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (ProtectionSettingsManager) this.f40925e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (VpnSettingsManager) this.f40925e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null), (UiSettingsManager) this.f40925e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (DistributionManager) this.f40925e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Links) this.f40925e.m39282b(Reflection.m34216b(Links.class), null), (ImpExSettingsByLinkManager) this.f40925e.m39282b(Reflection.m34216b(ImpExSettingsByLinkManager.class), null), (FilteringLogManager) this.f40925e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (PrivateBrowserManager) this.f40925e.m39282b(Reflection.m34216b(PrivateBrowserManager.class), null), (EventsManager) this.f40925e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40925e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$d0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/e;", "a", "()LI2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12143d0 extends Lambda implements InterfaceC10177a<AdGuardVPNIntegrationViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40926e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12143d0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40926e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AdGuardVPNIntegrationViewModel invoke() {
                return new AdGuardVPNIntegrationViewModel((IntegrationManager) this.f40926e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (UiSettingsManager) this.f40926e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (SettingsManager) this.f40926e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Links) this.f40926e.m39282b(Reflection.m34216b(Links.class), null), (AppStoreDetector) this.f40926e.m39282b(Reflection.m34216b(AppStoreDetector.class), null), (EventsManager) this.f40926e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40926e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$d1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/G;", "a", "()LI2/G;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d1 extends Lambda implements InterfaceC10177a<HomeViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40927e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40927e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeViewModel invoke() {
                return new HomeViewModel((StatisticsManager) this.f40927e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (UiSettingsManager) this.f40927e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (HomeStoryCardsManager) this.f40927e.m39282b(Reflection.m34216b(HomeStoryCardsManager.class), null), (PlusManager) this.f40927e.m39282b(Reflection.m34216b(PlusManager.class), null), (IntegrationManager) this.f40927e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (HttpsFilteringManager) this.f40927e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (ProtectionManager) this.f40927e.m39282b(Reflection.m34216b(ProtectionManager.class), null), (DnsFilteringManager) this.f40927e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (FilteringManager) this.f40927e.m39282b(Reflection.m34216b(FilteringManager.class), null), (SettingsManager) this.f40927e.m39282b(Reflection.m34216b(SettingsManager.class), null), (FirewallManager) this.f40927e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40927e.m39282b(Reflection.m34216b(ProcessManager.class), null), (NotificationManager) this.f40927e.m39282b(Reflection.m34216b(NotificationManager.class), null), (AndroidPermissionManager) this.f40927e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (DistributionManager) this.f40927e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Bus) this.f40927e.m39282b(Reflection.m34216b(Bus.class), null), (Links) this.f40927e.m39282b(Reflection.m34216b(Links.class), null), (UpdateManager2) this.f40927e.m39282b(Reflection.m34216b(UpdateManager2.class), null), (ExperimentManager) this.f40927e.m39282b(Reflection.m34216b(ExperimentManager.class), null), (HomeBasicLevelExperiment) this.f40927e.m39282b(Reflection.m34216b(HomeBasicLevelExperiment.class), null), (EventsManager) this.f40927e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40927e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/Q;", "a", "()LI2/Q;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12144e extends Lambda implements InterfaceC10177a<PrivateBrowserOnboardingViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40928e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12144e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40928e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserOnboardingViewModel invoke() {
                return new PrivateBrowserOnboardingViewModel((UiSettingsManager) this.f40928e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (EventsManager) this.f40928e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40928e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$e0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/g;", "a", "()LI2/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12145e0 extends Lambda implements InterfaceC10177a<AllowListViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40929e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12145e0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40929e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllowListViewModel invoke() {
                return new AllowListViewModel((FilteringManager) this.f40929e.m39282b(Reflection.m34216b(FilteringManager.class), null), (IconsProvider) this.f40929e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Links) this.f40929e.m39282b(Reflection.m34216b(Links.class), null), (StatisticsManager) this.f40929e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (EventsManager) this.f40929e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40929e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$e1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ls2/p;", "a", "()Ls2/p;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e1 extends Lambda implements InterfaceC10177a<StoriesViewerSetup> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40930e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40930e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StoriesViewerSetup invoke() {
                return new StoriesViewerSetup((EventsManager) this.f40930e.m39282b(Reflection.m34216b(EventsManager.class), null), (HomeStoryCardsManager) this.f40930e.m39282b(Reflection.m34216b(HomeStoryCardsManager.class), null), null, 4, null);
            }
        }

        /* JADX INFO: renamed from: v1.e$a$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/T;", "a", "()LI2/T;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12146f extends Lambda implements InterfaceC10177a<PromoViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40931e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12146f(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40931e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromoViewModel invoke() {
                return new PromoViewModel((Links) this.f40931e.m39282b(Reflection.m34216b(Links.class), null), (PlusManager) this.f40931e.m39282b(Reflection.m34216b(PlusManager.class), null), (SettingsManager) this.f40931e.m39282b(Reflection.m34216b(SettingsManager.class), null), (UiSettingsManager) this.f40931e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (Bus) this.f40931e.m39282b(Reflection.m34216b(Bus.class), null), (PromotionManager) this.f40931e.m39282b(Reflection.m34216b(PromotionManager.class), null), (EventsManager) this.f40931e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40931e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$f0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/a;", "a", "()LV2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12147f0 extends Lambda implements InterfaceC10177a<AllApplicationsStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40932e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12147f0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40932e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllApplicationsStatisticsViewModel invoke() {
                return new AllApplicationsStatisticsViewModel((Links) this.f40932e.m39282b(Reflection.m34216b(Links.class), null), (UiSettingsManager) this.f40932e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40932e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (AppsProvider) this.f40932e.m39282b(Reflection.m34216b(AppsProvider.class), null), (Threading) this.f40932e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$f1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc5/r;", "a", "()Lc5/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f1 extends Lambda implements InterfaceC10177a<StoryViewerIntegration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40933e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40933e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StoryViewerIntegration invoke() {
                return ((StoriesViewerSetup) this.f40933e.m39282b(Reflection.m34216b(StoriesViewerSetup.class), null)).m37921e();
            }
        }

        /* JADX INFO: renamed from: v1.e$a$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/U;", "a", "()LI2/U;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12148g extends Lambda implements InterfaceC10177a<ProtectionViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40934e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12148g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40934e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionViewModel invoke() {
                return new ProtectionViewModel((PlusManager) this.f40934e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40934e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40934e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (FirewallManager) this.f40934e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40934e.m39282b(Reflection.m34216b(ProcessManager.class), null), (IntegrationManager) this.f40934e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (SettingsManager) this.f40934e.m39282b(Reflection.m34216b(SettingsManager.class), null), (DistributionManager) this.f40934e.m39282b(Reflection.m34216b(DistributionManager.class), null), (ExperimentManager) this.f40934e.m39282b(Reflection.m34216b(ExperimentManager.class), null), (ProtectionExperiment) this.f40934e.m39282b(Reflection.m34216b(ProtectionExperiment.class), null), (Links) this.f40934e.m39282b(Reflection.m34216b(Links.class), null), (AppStoreDetector) this.f40934e.m39282b(Reflection.m34216b(AppStoreDetector.class), null), ((Threading) this.f40934e.m39282b(Reflection.m34216b(Threading.class), null)).mo34954b("protection-view-model"), (EventsManager) this.f40934e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$g0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/b;", "a", "()LV2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12149g0 extends Lambda implements InterfaceC10177a<AllCompaniesStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40935e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12149g0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40935e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllCompaniesStatisticsViewModel invoke() {
                return new AllCompaniesStatisticsViewModel((Links) this.f40935e.m39282b(Reflection.m34216b(Links.class), null), (UiSettingsManager) this.f40935e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40935e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (IconsProvider) this.f40935e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Threading) this.f40935e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$g1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/a;", "a", "()LS2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g1 extends Lambda implements InterfaceC10177a<HttpsExclusionsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40936e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40936e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsExclusionsViewModel invoke() {
                return new HttpsExclusionsViewModel((HttpsFilteringManager) this.f40936e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (Threading) this.f40936e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/f;", "a", "()LS2/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12150h extends Lambda implements InterfaceC10177a<ProxyServerEditViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40937e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12150h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40937e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProxyServerEditViewModel invoke() {
                return new ProxyServerEditViewModel((OutboundProxyManager) this.f40937e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Threading) this.f40937e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$h0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/c;", "a", "()LV2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12151h0 extends Lambda implements InterfaceC10177a<AllDomainsStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40938e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12151h0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40938e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllDomainsStatisticsViewModel invoke() {
                return new AllDomainsStatisticsViewModel((UiSettingsManager) this.f40938e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40938e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (IconsProvider) this.f40938e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Threading) this.f40938e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$h1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/H;", "a", "()LI2/H;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h1 extends Lambda implements InterfaceC10177a<HttpsExplanationViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40939e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40939e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsExplanationViewModel invoke() {
                return new HttpsExplanationViewModel((EventsManager) this.f40939e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/V;", "a", "()LI2/V;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12152i extends Lambda implements InterfaceC10177a<ProxyServerViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40940e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12152i(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40940e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProxyServerViewModel invoke() {
                return new ProxyServerViewModel((OutboundProxyManager) this.f40940e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (Threading) this.f40940e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$i0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/d;", "a", "()LV2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12153i0 extends Lambda implements InterfaceC10177a<AllSubdomainsStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40941e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12153i0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40941e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllSubdomainsStatisticsViewModel invoke() {
                return new AllSubdomainsStatisticsViewModel((UiSettingsManager) this.f40941e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40941e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (IconsProvider) this.f40941e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Threading) this.f40941e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$i1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/b;", "a", "()LS2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i1 extends Lambda implements InterfaceC10177a<HttpsFilteredAppsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40942e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40942e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteredAppsViewModel invoke() {
                return new HttpsFilteredAppsViewModel((Links) this.f40942e.m39282b(Reflection.m34216b(Links.class), null), (AppsProvider) this.f40942e.m39282b(Reflection.m34216b(AppsProvider.class), null), (PlusManager) this.f40942e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40942e.m39282b(Reflection.m34216b(FilteringManager.class), null), (HttpsFilteringManager) this.f40942e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (BrowsersManager) this.f40942e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (Bus) this.f40942e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40942e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/g;", "a", "()LS2/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12154j extends Lambda implements InterfaceC10177a<ProxyViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40943e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12154j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40943e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProxyViewModel invoke() {
                return new ProxyViewModel((OutboundProxyManager) this.f40943e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (IntegrationManager) this.f40943e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (ProxySettingsCatalog) this.f40943e.m39282b(Reflection.m34216b(ProxySettingsCatalog.class), null), (Bus) this.f40943e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40943e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40943e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40943e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$j0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/h;", "a", "()LI2/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12155j0 extends Lambda implements InterfaceC10177a<AnnoyanceBlockingViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40944e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12155j0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40944e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AnnoyanceBlockingViewModel invoke() {
                return new AnnoyanceBlockingViewModel((FilteringManager) this.f40944e.m39282b(Reflection.m34216b(FilteringManager.class), null), (EventsManager) this.f40944e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40944e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$j1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/c;", "a", "()LS2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j1 extends Lambda implements InterfaceC10177a<HttpsFilteredWebsitesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40945e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40945e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteredWebsitesViewModel invoke() {
                return new HttpsFilteredWebsitesViewModel((HttpsFilteredWebsitesCatalog) this.f40945e.m39282b(Reflection.m34216b(HttpsFilteredWebsitesCatalog.class), null), (HttpsFilteringManager) this.f40945e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (Bus) this.f40945e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40945e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40945e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40945e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lq2/d;", "a", "()Lq2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12156k extends Lambda implements InterfaceC10177a<SettingsSearchOverlay> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40946e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12156k(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40946e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsSearchOverlay invoke() {
                return new SettingsSearchOverlay((Configurations) this.f40946e.m39282b(Reflection.m34216b(Configurations.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$k0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD2/a;", "a", "()LD2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12157k0 extends Lambda implements InterfaceC10177a<AppThemeResolver> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40947e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12157k0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40947e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppThemeResolver invoke() {
                return new MobileThemeResolver((SettingsManager) this.f40947e.m39282b(Reflection.m34216b(SettingsManager.class), null), null, 2, null);
            }
        }

        /* JADX INFO: renamed from: v1.e$a$k1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/d;", "a", "()LS2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k1 extends Lambda implements InterfaceC10177a<HttpsFilteringViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40948e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40948e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringViewModel invoke() {
                return new HttpsFilteringViewModel((HttpsFilteringSettingsCatalog) this.f40948e.m39282b(Reflection.m34216b(HttpsFilteringSettingsCatalog.class), null), (HttpsFilteringManager) this.f40948e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (Bus) this.f40948e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40948e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40948e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40948e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$l, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/S;", "a", "()LI2/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12158l extends Lambda implements InterfaceC10177a<PrivateBrowserSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40949e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12158l(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40949e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserSettingsViewModel invoke() {
                return new PrivateBrowserSettingsViewModel((PrivateBrowserManager) this.f40949e.m39282b(Reflection.m34216b(PrivateBrowserManager.class), null), (EventsManager) this.f40949e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40949e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$l0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/i;", "a", "()LI2/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12159l0 extends Lambda implements InterfaceC10177a<AppDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40950e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40951i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12159l0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40950e = c10450g;
                this.f40951i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppDetailsViewModel invoke() {
                return new AppDetailsViewModel(this.f40950e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (BrowsersManager) this.f40951i.m39282b(Reflection.m34216b(BrowsersManager.class), null), (OutboundProxyManager) this.f40951i.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (IntegrationManager) this.f40951i.m39282b(Reflection.m34216b(IntegrationManager.class), null), (FilteringManager) this.f40951i.m39282b(Reflection.m34216b(FilteringManager.class), null), (PlusManager) this.f40951i.m39282b(Reflection.m34216b(PlusManager.class), null), (FirewallManager) this.f40951i.m39282b(Reflection.m34216b(FirewallManager.class), null), (AppsProvider) this.f40951i.m39282b(Reflection.m34216b(AppsProvider.class), null), (HttpsFilteringManager) this.f40951i.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (StatisticsManager) this.f40951i.m39282b(Reflection.m34216b(StatisticsManager.class), null), (UiSettingsManager) this.f40951i.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (Bus) this.f40951i.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40951i.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40951i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$l1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/I;", "a", "()LI2/I;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l1 extends Lambda implements InterfaceC10177a<HttpsInstallCaViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40952e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40952e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsInstallCaViewModel invoke() {
                return new HttpsInstallCaViewModel((HttpsFilteringManager) this.f40952e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (DeviceManager) this.f40952e.m39282b(Reflection.m34216b(DeviceManager.class), null), (EventsManager) this.f40952e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40952e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$m, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/W;", "a", "()LI2/W;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12160m extends Lambda implements InterfaceC10177a<QuickActionsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40953e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12160m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40953e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final QuickActionsViewModel invoke() {
                return new QuickActionsViewModel((FilteringManager) this.f40953e.m39282b(Reflection.m34216b(FilteringManager.class), null), (FirewallManager) this.f40953e.m39282b(Reflection.m34216b(FirewallManager.class), null), (AppsProvider) this.f40953e.m39282b(Reflection.m34216b(AppsProvider.class), null), (ProcessManager) this.f40953e.m39282b(Reflection.m34216b(ProcessManager.class), null), (Bus) this.f40953e.m39282b(Reflection.m34216b(Bus.class), null), (Links) this.f40953e.m39282b(Reflection.m34216b(Links.class), null), (EventsManager) this.f40953e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40953e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$m0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ2/a;", "a", "()LJ2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12161m0 extends Lambda implements InterfaceC10177a<AppLanguageViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40954e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12161m0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40954e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppLanguageViewModel invoke() {
                return new AppLanguageViewModel((Localization) this.f40954e.m39282b(Reflection.m34216b(Localization.class), null), (SettingsManager) this.f40954e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Configurations) this.f40954e.m39282b(Reflection.m34216b(Configurations.class), null), (EventsManager) this.f40954e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40954e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$m1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/J;", "a", "()LI2/J;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m1 extends Lambda implements InterfaceC10177a<HttpsSaveCaViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40955e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40955e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsSaveCaViewModel invoke() {
                return new HttpsSaveCaViewModel((HttpsFilteringManager) this.f40955e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (Links) this.f40955e.m39282b(Reflection.m34216b(Links.class), null), (UiSettingsManager) this.f40955e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (EventsManager) this.f40955e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$n, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/l;", "a", "()LV2/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12162n extends Lambda implements InterfaceC10177a<RecentActivityViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40956e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12162n(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40956e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RecentActivityViewModel invoke() {
                return new RecentActivityViewModel((Links) this.f40956e.m39282b(Reflection.m34216b(Links.class), null), (StatisticsManager) this.f40956e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (FilteringLogManager) this.f40956e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (AppsProvider) this.f40956e.m39282b(Reflection.m34216b(AppsProvider.class), null), (SettingsManager) this.f40956e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Bus) this.f40956e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40956e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40956e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$n0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/e;", "a", "()LV2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12163n0 extends Lambda implements InterfaceC10177a<ApplicationStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40957e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40958i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12163n0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40957e = c10450g;
                this.f40958i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationStatisticsViewModel invoke() {
                return new ApplicationStatisticsViewModel(this.f40957e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (UiSettingsManager) this.f40958i.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40958i.m39282b(Reflection.m34216b(StatisticsManager.class), null), (AppsProvider) this.f40958i.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40958i.m39282b(Reflection.m34216b(IconsProvider.class), null), (FilteringManager) this.f40958i.m39282b(Reflection.m34216b(FilteringManager.class), null), (HttpsFilteringManager) this.f40958i.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (OutboundProxyManager) this.f40958i.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (FirewallManager) this.f40958i.m39282b(Reflection.m34216b(FirewallManager.class), null), (Threading) this.f40958i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$n1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lx1/b;", "a", "()Lx1/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n1 extends Lambda implements InterfaceC10177a<AdguardTileCoordinator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40959e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40960i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40959e = c10450g;
                this.f40960i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AdguardTileCoordinator invoke() {
                return new AdguardTileCoordinator(this.f40959e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f40960i.m39282b(Reflection.m34216b(Bus.class), null), (ProtectionManager) this.f40960i.m39282b(Reflection.m34216b(ProtectionManager.class), null), (ProtectionSettingsManager) this.f40960i.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (SettingsManager) this.f40960i.m39282b(Reflection.m34216b(SettingsManager.class), null), (Threading) this.f40960i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$o, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/X;", "a", "()LI2/X;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12164o extends Lambda implements InterfaceC10177a<RegionalListsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40961e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12164o(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40961e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RegionalListsViewModel invoke() {
                return new RegionalListsViewModel((FilteringManager) this.f40961e.m39282b(Reflection.m34216b(FilteringManager.class), null), (EventsManager) this.f40961e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40961e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$o0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/j;", "a", "()LI2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12165o0 extends Lambda implements InterfaceC10177a<ApplySettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40962e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12165o0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40962e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplySettingsViewModel invoke() {
                return new ApplySettingsViewModel((ApplySettingsManager) this.f40962e.m39282b(Reflection.m34216b(ApplySettingsManager.class), null), (PlusManager) this.f40962e.m39282b(Reflection.m34216b(PlusManager.class), null), (AppsProvider) this.f40962e.m39282b(Reflection.m34216b(AppsProvider.class), null), (LocalizationManager) this.f40962e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (DnsFilteringManager) this.f40962e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (Threading) this.f40962e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$o1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/K;", "a", "()LI2/K;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o1 extends Lambda implements InterfaceC10177a<HttpsSecureViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40963e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40963e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsSecureViewModel invoke() {
                return new HttpsSecureViewModel((EventsManager) this.f40963e.m39282b(Reflection.m34216b(EventsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$p, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT2/g;", "a", "()LT2/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12166p extends Lambda implements InterfaceC10177a<RequestDetailsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40964e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12166p(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40964e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RequestDetailsViewModel invoke() {
                return new RequestDetailsViewModel((FilteringLogManager) this.f40964e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (FilteringManager) this.f40964e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40964e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (FirewallManager) this.f40964e.m39282b(Reflection.m34216b(FirewallManager.class), null), (LocalizationManager) this.f40964e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (AppsProvider) this.f40964e.m39282b(Reflection.m34216b(AppsProvider.class), null), (BrowsersManager) this.f40964e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (Threading) this.f40964e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$p0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LR2/a;", "a", "()LR2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12167p0 extends Lambda implements InterfaceC10177a<AdvancedSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40965e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12167p0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40965e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AdvancedSettingsViewModel invoke() {
                return new AdvancedSettingsViewModel((AdvancedSettingsCatalog) this.f40965e.m39282b(Reflection.m34216b(AdvancedSettingsCatalog.class), null), (Bus) this.f40965e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40965e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40965e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40965e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$p1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/L;", "a", "()LI2/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p1 extends Lambda implements InterfaceC10177a<ImportSettingsByLinkViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40966e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40966e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportSettingsByLinkViewModel invoke() {
                return new ImportSettingsByLinkViewModel((ImpExSettingsByLinkManager) this.f40966e.m39282b(Reflection.m34216b(ImpExSettingsByLinkManager.class), null), (LocalizationManager) this.f40966e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (HttpsFilteringManager) this.f40966e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (Threading) this.f40966e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$q, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/h;", "a", "()LS2/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12168q extends Lambda implements InterfaceC10177a<RoutingModeViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40967e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12168q(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40967e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoutingModeViewModel invoke() {
                return new RoutingModeViewModel((ProtectionSettingsManager) this.f40967e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Threading) this.f40967e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$q0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/k;", "a", "()LI2/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12169q0 extends Lambda implements InterfaceC10177a<AppsManagementViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40968e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12169q0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40968e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppsManagementViewModel invoke() {
                return new AppsManagementViewModel((PlusManager) this.f40968e.m39282b(Reflection.m34216b(PlusManager.class), null), (AppsProvider) this.f40968e.m39282b(Reflection.m34216b(AppsProvider.class), null), (FilteringManager) this.f40968e.m39282b(Reflection.m34216b(FilteringManager.class), null), (HttpsFilteringManager) this.f40968e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (OutboundProxyManager) this.f40968e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (FirewallManager) this.f40968e.m39282b(Reflection.m34216b(FirewallManager.class), null), (BrowsersManager) this.f40968e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (Bus) this.f40968e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40968e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40968e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$q1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN2/b;", "a", "()LN2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q1 extends Lambda implements InterfaceC10177a<ImportViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40969e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40969e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportViewModel invoke() {
                return new ImportViewModel((StorageImpExManager) this.f40969e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (HttpsFilteringManager) this.f40969e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (FilteringManager) this.f40969e.m39282b(Reflection.m34216b(FilteringManager.class), null), (FirewallManager) this.f40969e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ProcessManager) this.f40969e.m39282b(Reflection.m34216b(ProcessManager.class), null), (SamsungPayManager) this.f40969e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (SettingsManager) this.f40969e.m39282b(Reflection.m34216b(SettingsManager.class), null), (LocaleSwitchAssistant) this.f40969e.m39282b(Reflection.m34216b(LocaleSwitchAssistant3.class), null), (AndroidPermissionManager) this.f40969e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (Links) this.f40969e.m39282b(Reflection.m34216b(Links.class), null), (Bus) this.f40969e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40969e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40969e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$r, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/i;", "a", "()LS2/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12170r extends Lambda implements InterfaceC10177a<SecurityCertificateViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40970e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12170r(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40970e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SecurityCertificateViewModel invoke() {
                return new SecurityCertificateViewModel((HttpsFilteringManager) this.f40970e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (MagiskHelper) this.f40970e.m39282b(Reflection.m34216b(MagiskHelper.class), null), (Bus) this.f40970e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40970e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$r0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/l;", "a", "()LI2/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12171r0 extends Lambda implements InterfaceC10177a<AppsOperatingThroughOutboundProxyViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40971e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12171r0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40971e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppsOperatingThroughOutboundProxyViewModel invoke() {
                return new AppsOperatingThroughOutboundProxyViewModel((AppsProvider) this.f40971e.m39282b(Reflection.m34216b(AppsProvider.class), null), (FilteringManager) this.f40971e.m39282b(Reflection.m34216b(FilteringManager.class), null), (OutboundProxyManager) this.f40971e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (IntegrationManager) this.f40971e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (Bus) this.f40971e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40971e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$r1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/N;", "a", "()LI2/N;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class r1 extends Lambda implements InterfaceC10177a<LicenseOrTrialSuccessActivationViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40972e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40972e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LicenseOrTrialSuccessActivationViewModel invoke() {
                return new LicenseOrTrialSuccessActivationViewModel((PlusManager) this.f40972e.m39282b(Reflection.m34216b(PlusManager.class), null), (Localization) this.f40972e.m39282b(Reflection.m34216b(Localization.class), null), (EventsManager) this.f40972e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40972e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$s, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LR2/c;", "a", "()LR2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12172s extends Lambda implements InterfaceC10177a<SettingsSearchViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40973e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12172s(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40973e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsSearchViewModel invoke() {
                return new SettingsSearchViewModel((SettingsTextResolver) this.f40973e.m39282b(Reflection.m34216b(SettingsTextResolver.class), null), (SettingsSearchOverlay) this.f40973e.m39282b(Reflection.m34216b(SettingsSearchOverlay.class), null), (SettingsCatalogRegistry) this.f40973e.m39282b(Reflection.m34216b(SettingsCatalogRegistry.class), null), (Bus) this.f40973e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40973e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40973e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40973e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$s0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/m;", "a", "()LI2/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12173s0 extends Lambda implements InterfaceC10177a<AssistantViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40974e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12173s0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40974e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AssistantViewModel invoke() {
                return new AssistantViewModel((FilteringLogManager) this.f40974e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (AppsProvider) this.f40974e.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40974e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Links) this.f40974e.m39282b(Reflection.m34216b(Links.class), null), (BrowsersManager) this.f40974e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (FilteringManager) this.f40974e.m39282b(Reflection.m34216b(FilteringManager.class), null), (StatisticsManager) this.f40974e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (EventsManager) this.f40974e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40974e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$s1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/M;", "a", "()LI2/M;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class s1 extends Lambda implements InterfaceC10177a<LicenseOrTrialExpiredViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40975e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public s1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40975e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LicenseOrTrialExpiredViewModel invoke() {
                return new LicenseOrTrialExpiredViewModel((Links) this.f40975e.m39282b(Reflection.m34216b(Links.class), null), (StatisticsManager) this.f40975e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (UiSettingsManager) this.f40975e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (PlusManager) this.f40975e.m39282b(Reflection.m34216b(PlusManager.class), null), (SettingsManager) this.f40975e.m39282b(Reflection.m34216b(SettingsManager.class), null), (PromotionManager) this.f40975e.m39282b(Reflection.m34216b(PromotionManager.class), null), (EventsManager) this.f40975e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40975e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$t, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/m;", "a", "()LV2/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12174t extends Lambda implements InterfaceC10177a<StatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40976e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12174t(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40976e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsViewModel invoke() {
                return new StatisticsViewModel((StatisticsManager) this.f40976e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (Links) this.f40976e.m39282b(Reflection.m34216b(Links.class), null), (UiSettingsManager) this.f40976e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (AppsProvider) this.f40976e.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40976e.m39282b(Reflection.m34216b(IconsProvider.class), null), (BatteryManager) this.f40976e.m39282b(Reflection.m34216b(BatteryManager.class), null), (FilteringLogManager) this.f40976e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (EventsManager) this.f40976e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40976e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$t0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/a;", "a", "()LL2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12175t0 extends Lambda implements InterfaceC10177a<AutomaticDnsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40977e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12175t0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40977e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomaticDnsViewModel invoke() {
                return new AutomaticDnsViewModel((DnsFilteringManager) this.f40977e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (IntegrationManager) this.f40977e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (OutboundProxyManager) this.f40977e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (PrivateDnsConflictManager) this.f40977e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40977e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40977e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40977e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$t1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP2/a;", "a", "()LP2/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class t1 extends Lambda implements InterfaceC10177a<LowLevelPreferencesBlockingModeViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40978e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40978e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelPreferencesBlockingModeViewModel invoke() {
                return new LowLevelPreferencesBlockingModeViewModel((DnsFilteringManager) this.f40978e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40978e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40978e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40978e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40978e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$u, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LV2/n;", "a", "()LV2/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12176u extends Lambda implements InterfaceC10177a<SubdomainStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40979e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12176u(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40979e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SubdomainStatisticsViewModel invoke() {
                return new SubdomainStatisticsViewModel((UiSettingsManager) this.f40979e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (StatisticsManager) this.f40979e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (AppsProvider) this.f40979e.m39282b(Reflection.m34216b(AppsProvider.class), null), (IconsProvider) this.f40979e.m39282b(Reflection.m34216b(IconsProvider.class), null), (Threading) this.f40979e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$u0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LR2/b;", "a", "()LR2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12177u0 extends Lambda implements InterfaceC10177a<AutomationSettingsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40980e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12177u0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40980e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationSettingsViewModel invoke() {
                return new AutomationSettingsViewModel((AutomationSettingsCatalog) this.f40980e.m39282b(Reflection.m34216b(AutomationSettingsCatalog.class), null), (Bus) this.f40980e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40980e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40980e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40980e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$u1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP2/b;", "a", "()LP2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class u1 extends Lambda implements InterfaceC10177a<LowLevelPreferencesBootstrapUpstreamsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40981e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40981e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelPreferencesBootstrapUpstreamsViewModel invoke() {
                return new LowLevelPreferencesBootstrapUpstreamsViewModel((DnsFilteringManager) this.f40981e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40981e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40981e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40981e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40981e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$v, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/x0;", "a", "()Lo2/x0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12178v extends Lambda implements InterfaceC10177a<SettingConfirmations> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40982e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12178v(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40982e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingConfirmations invoke() {
                return new SettingConfirmations((DnsFilteringManager) this.f40982e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (HttpsFilteringManager) this.f40982e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (ProcessManager) this.f40982e.m39282b(Reflection.m34216b(ProcessManager.class), null), (AndroidPermissionManager) this.f40982e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (SamsungPayManager) this.f40982e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (FilteringManager) this.f40982e.m39282b(Reflection.m34216b(FilteringManager.class), null), (Links) this.f40982e.m39282b(Reflection.m34216b(Links.class), null), (LocalizationManager) this.f40982e.m39282b(Reflection.m34216b(LocalizationManager.class), null), (Threading) this.f40982e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$v0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LO1/c;", "a", "()LO1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12179v0 extends Lambda implements InterfaceC10177a<StartupRedirector> {

            /* JADX INFO: renamed from: e */
            public static final C12179v0 f40983e = new C12179v0();

            public C12179v0() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StartupRedirector invoke() {
                return new MobileStartupRedirector();
            }
        }

        /* JADX INFO: renamed from: v1.e$a$v1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP2/c;", "a", "()LP2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class v1 extends Lambda implements InterfaceC10177a<LowLevelPreferencesFallbackUpstreamsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40984e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40984e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelPreferencesFallbackUpstreamsViewModel invoke() {
                return new LowLevelPreferencesFallbackUpstreamsViewModel((DnsFilteringManager) this.f40984e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40984e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40984e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40984e.m39282b(Reflection.m34216b(Bus.class), null), (DnsValidator) this.f40984e.m39282b(Reflection.m34216b(DnsValidator.class), null), (Threading) this.f40984e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$w, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/Y;", "a", "()LI2/Y;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12180w extends Lambda implements InterfaceC10177a<SupportViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40985e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12180w(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40985e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportViewModel invoke() {
                return new SupportViewModel((SupportSettingsCatalog) this.f40985e.m39282b(Reflection.m34216b(SupportSettingsCatalog.class), null), (Bus) this.f40985e.m39282b(Reflection.m34216b(Bus.class), null), (EventsManager) this.f40985e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40985e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40985e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$w0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LU2/b;", "a", "()LU2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12181w0 extends Lambda implements InterfaceC10177a<StartupViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40986e;

            /* JADX INFO: renamed from: v1.e$a$w0$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C11709a extends AdaptedFunctionReference implements InterfaceC10177a<MigrationManager> {
                public C11709a(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MigrationManager invoke() {
                    return (MigrationManager) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(MigrationManager.class), null);
                }
            }

            /* JADX INFO: renamed from: v1.e$a$w0$b */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class b extends AdaptedFunctionReference implements InterfaceC10177a<MigrationOutcomeKeeper> {
                public b(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MigrationOutcomeKeeper invoke() {
                    return (MigrationOutcomeKeeper) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(MigrationOutcomeKeeper.class), null);
                }
            }

            /* JADX INFO: renamed from: v1.e$a$w0$c */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class c extends AdaptedFunctionReference implements InterfaceC10177a<SettingsManager> {
                public c(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final SettingsManager invoke() {
                    return (SettingsManager) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(SettingsManager.class), null);
                }
            }

            /* JADX INFO: renamed from: v1.e$a$w0$d */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class d extends AdaptedFunctionReference implements InterfaceC10177a<PlusManager> {
                public d(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PlusManager invoke() {
                    return (PlusManager) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(PlusManager.class), null);
                }
            }

            /* JADX INFO: renamed from: v1.e$a$w0$e */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class e extends AdaptedFunctionReference implements InterfaceC10177a<ProtectionSettingsManager> {
                public e(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionSettingsManager invoke() {
                    return (ProtectionSettingsManager) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null);
                }
            }

            /* JADX INFO: renamed from: v1.e$a$w0$f */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class f extends AdaptedFunctionReference implements InterfaceC10177a<ProtectionStarter> {
                public f(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionStarter invoke() {
                    return (ProtectionStarter) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(ProtectionStarter.class), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12181w0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40986e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StartupViewModel invoke() {
                return new StartupViewModel(new C11709a(this.f40986e), new b(this.f40986e), (ApplicationSpawnAwaiter) this.f40986e.m39282b(Reflection.m34216b(ApplicationSpawnAwaiter.class), null), new c(this.f40986e), new d(this.f40986e), new e(this.f40986e), new f(this.f40986e), false, (Threading) this.f40986e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$w1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP2/d;", "a", "()LP2/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class w1 extends Lambda implements InterfaceC10177a<LowLevelPreferencesFilterSecureDnsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40987e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40987e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelPreferencesFilterSecureDnsViewModel invoke() {
                return new LowLevelPreferencesFilterSecureDnsViewModel((DnsFilteringManager) this.f40987e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (PrivateDnsConflictManager) this.f40987e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (ProtectionSettingsManager) this.f40987e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Bus) this.f40987e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40987e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$x, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/b0;", "a", "()LI2/b0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12182x extends Lambda implements InterfaceC10177a<TrackingProtectionViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40988e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12182x(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40988e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TrackingProtectionViewModel invoke() {
                return new TrackingProtectionViewModel((PlusManager) this.f40988e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40988e.m39282b(Reflection.m34216b(FilteringManager.class), null), (EventsManager) this.f40988e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40988e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$x0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/n;", "a", "()LI2/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12183x0 extends Lambda implements InterfaceC10177a<BackgroundWorkStoryViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40989e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12183x0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40989e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BackgroundWorkStoryViewModel invoke() {
                return new BackgroundWorkStoryViewModel((AndroidPermissionManager) this.f40989e.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (EventsManager) this.f40989e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40989e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$x1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP2/e;", "a", "()LP2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class x1 extends Lambda implements InterfaceC10177a<LowLevelPreferencesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40990e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40990e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LowLevelPreferencesViewModel invoke() {
                return new LowLevelPreferencesViewModel((FilteringManager) this.f40990e.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40990e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (OutboundProxyManager) this.f40990e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (ProtectionSettingsManager) this.f40990e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (VpnSettingsManager) this.f40990e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null), (SamsungPayManager) this.f40990e.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (HttpsFilteringManager) this.f40990e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (UiSettingsManager) this.f40990e.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (DistributionManager) this.f40990e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Bus) this.f40990e.m39282b(Reflection.m34216b(Bus.class), null), (LowLevelSettingsCatalog3) this.f40990e.m39282b(Reflection.m34216b(LowLevelSettingsCatalog3.class), null), (EventsManager) this.f40990e.m39282b(Reflection.m34216b(EventsManager.class), null), (CatalogStore) this.f40990e.m39282b(Reflection.m34216b(CatalogStore.class), null), (Threading) this.f40990e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$y, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/a0;", "a", "()LI2/a0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12184y extends Lambda implements InterfaceC10177a<TrackingProtectionProtectAgainstDpiViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40991e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12184y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40991e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TrackingProtectionProtectAgainstDpiViewModel invoke() {
                return new TrackingProtectionProtectAgainstDpiViewModel((PlusManager) this.f40991e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40991e.m39282b(Reflection.m34216b(FilteringManager.class), null), (Threading) this.f40991e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$y0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "a", "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12185y0 extends Lambda implements InterfaceC10177a<BrowserViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40992e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40993i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12185y0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40992e = c10450g;
                this.f40993i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrowserViewModel invoke() {
                return new BrowserViewModel(this.f40992e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Localization) this.f40993i.m39282b(Reflection.m34216b(Localization.class), null), (SettingsManager) this.f40993i.m39282b(Reflection.m34216b(SettingsManager.class), null), (PrivateBrowserManager) this.f40993i.m39282b(Reflection.m34216b(PrivateBrowserManager.class), null), (FilteringManager) this.f40993i.m39282b(Reflection.m34216b(FilteringManager.class), null), (ExtensionsManager) this.f40993i.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (PlusManager) this.f40993i.m39282b(Reflection.m34216b(PlusManager.class), null), (OutboundProxyManager) this.f40993i.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (ProtectionManager) this.f40993i.m39282b(Reflection.m34216b(ProtectionManager.class), null), (Bus) this.f40993i.m39282b(Reflection.m34216b(Bus.class), null), (SuggestionProvider) this.f40993i.m39282b(Reflection.m34216b(SuggestionProvider.class), null), (Threading) this.f40993i.m39282b(Reflection.m34216b(Threading.class), null), (InterfaceC9980a) this.f40993i.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (EventsManager) this.f40993i.m39282b(Reflection.m34216b(EventsManager.class), null), (JsonSerializer2) this.f40993i.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$y1 */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lq2/e;", "a", "()Lq2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class y1 extends Lambda implements InterfaceC10177a<SettingsTextResolver> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40994e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40995i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40994e = c10450g;
                this.f40995i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsTextResolver invoke() {
                return new DefaultSettingsTextResolver(this.f40994e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (LocaleConnector) this.f40995i.m39282b(Reflection.m34216b(LocaleConnector.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$z, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/Z;", "a", "()LI2/Z;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12186z extends Lambda implements InterfaceC10177a<TrackingProtectionClientHelloViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40996e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12186z(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40996e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TrackingProtectionClientHelloViewModel invoke() {
                return new TrackingProtectionClientHelloViewModel((PlusManager) this.f40996e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40996e.m39282b(Reflection.m34216b(FilteringManager.class), null), (Threading) this.f40996e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.e$a$z0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/o;", "a", "()LI2/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12187z0 extends Lambda implements InterfaceC10177a<BrowsingSecurityViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40997e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12187z0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40997e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrowsingSecurityViewModel invoke() {
                return new BrowsingSecurityViewModel((PlusManager) this.f40997e.m39282b(Reflection.m34216b(PlusManager.class), null), (FilteringManager) this.f40997e.m39282b(Reflection.m34216b(FilteringManager.class), null), (EventsManager) this.f40997e.m39282b(Reflection.m34216b(EventsManager.class), null), (Threading) this.f40997e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m39010a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(NotificationIntentFactory.class), O.f40889e);
            inflate.m39281a(Reflection.m34216b(DeepLinkHandler.class), new Z(inflate));
            inflate.m39281a(Reflection.m34216b(AppThemeResolver.class), new C12157k0(inflate));
            inflate.m39281a(Reflection.m34216b(StartupRedirector.class), C12179v0.f40983e);
            inflate.m39281a(Reflection.m34216b(StartupViewModel.class), new C12181w0(inflate));
            inflate.m39281a(Reflection.m34216b(WidgetManager.class), new R0(it, inflate));
            inflate.m39281a(Reflection.m34216b(PrivateBrowserWidgetManager.class), new c1(it));
            inflate.m39281a(Reflection.m34216b(AdguardTileCoordinator.class), new n1(it, inflate));
            inflate.m39281a(Reflection.m34216b(SettingsTextResolver.class), new y1(it, inflate));
            inflate.m39281a(Reflection.m34216b(SettingsSearchOverlay.class), new C12156k(inflate));
            inflate.m39281a(Reflection.m34216b(SettingConfirmations.class), new C12178v(inflate));
            inflate.m39281a(Reflection.m34216b(CatalogStore.class), G.f40873e);
            inflate.m39281a(Reflection.m34216b(PreferencesCatalog.class), new H(inflate));
            inflate.m39281a(Reflection.m34216b(GeneralSettingsCatalog.class), new I(inflate));
            inflate.m39281a(Reflection.m34216b(UpdatesSettingsCatalog.class), new J(inflate));
            inflate.m39281a(Reflection.m34216b(AdvancedSettingsCatalog.class), new K(inflate));
            inflate.m39281a(Reflection.m34216b(AutomationSettingsCatalog.class), new L(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringSettingsCatalog.class), new M(inflate));
            inflate.m39281a(Reflection.m34216b(NetworkSettingsCatalog.class), new N(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteringSettingsCatalog.class), new P(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteredWebsitesCatalog.class), new Q(inflate));
            inflate.m39281a(Reflection.m34216b(ProxySettingsCatalog.class), new R(inflate));
            inflate.m39281a(Reflection.m34216b(SupportSettingsCatalog.class), new S(inflate));
            inflate.m39281a(Reflection.m34216b(AboutAppSettingsCatalog.class), new T(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelSettingsCatalog3.class), new U(inflate));
            inflate.m39281a(Reflection.m34216b(FiltersCatalog.class), new V(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionsCatalog.class), new W(inflate));
            inflate.m39281a(Reflection.m34216b(SettingsCatalogRegistry.class), new X(inflate));
            inflate.m39281a(Reflection.m34216b(AboutAppViewModel.class), new Y(inflate));
            inflate.m39281a(Reflection.m34216b(AboutLicenseViewModel.class), new C12137a0(inflate));
            inflate.m39281a(Reflection.m34216b(AboutYoutubePlayerViewModel.class), new C12139b0(inflate));
            inflate.m39281a(Reflection.m34216b(AdBlockingViewModel.class), new C12141c0(inflate));
            inflate.m39281a(Reflection.m34216b(AdGuardVPNIntegrationViewModel.class), new C12143d0(inflate));
            inflate.m39281a(Reflection.m34216b(AllowListViewModel.class), new C12145e0(inflate));
            inflate.m39281a(Reflection.m34216b(AllApplicationsStatisticsViewModel.class), new C12147f0(inflate));
            inflate.m39281a(Reflection.m34216b(AllCompaniesStatisticsViewModel.class), new C12149g0(inflate));
            inflate.m39281a(Reflection.m34216b(AllDomainsStatisticsViewModel.class), new C12151h0(inflate));
            inflate.m39281a(Reflection.m34216b(AllSubdomainsStatisticsViewModel.class), new C12153i0(inflate));
            inflate.m39281a(Reflection.m34216b(AnnoyanceBlockingViewModel.class), new C12155j0(inflate));
            inflate.m39281a(Reflection.m34216b(AppDetailsViewModel.class), new C12159l0(it, inflate));
            inflate.m39281a(Reflection.m34216b(AppLanguageViewModel.class), new C12161m0(inflate));
            inflate.m39281a(Reflection.m34216b(ApplicationStatisticsViewModel.class), new C12163n0(it, inflate));
            inflate.m39281a(Reflection.m34216b(ApplySettingsViewModel.class), new C12165o0(inflate));
            inflate.m39281a(Reflection.m34216b(AdvancedSettingsViewModel.class), new C12167p0(inflate));
            inflate.m39281a(Reflection.m34216b(AppsManagementViewModel.class), new C12169q0(inflate));
            inflate.m39281a(Reflection.m34216b(AppsOperatingThroughOutboundProxyViewModel.class), new C12171r0(inflate));
            inflate.m39281a(Reflection.m34216b(AssistantViewModel.class), new C12173s0(inflate));
            inflate.m39281a(Reflection.m34216b(AutomaticDnsViewModel.class), new C12175t0(inflate));
            inflate.m39281a(Reflection.m34216b(AutomationSettingsViewModel.class), new C12177u0(inflate));
            inflate.m39281a(Reflection.m34216b(BackgroundWorkStoryViewModel.class), new C12183x0(inflate));
            inflate.m39281a(Reflection.m34216b(BrowserViewModel.class), new C12185y0(it, inflate));
            inflate.m39281a(Reflection.m34216b(BrowsingSecurityViewModel.class), new C12187z0(inflate));
            inflate.m39281a(Reflection.m34216b(CompanyStatisticsViewModel.class), new A0(inflate));
            inflate.m39281a(Reflection.m34216b(ConfigureUpdatesViewModel.class), new B0(inflate));
            inflate.m39281a(Reflection.m34216b(DefaultSearchEngineViewModel.class), new C0(inflate));
            inflate.m39281a(Reflection.m34216b(DeveloperToolsViewModel.class), new D0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsCustomServerDetailsViewModel.class), new E0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsFilterDetailsViewModel.class), new F0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsFilterViewModel.class), new G0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsModuleViewModel.class), new H0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsProviderDetailsViewModel.class), new I0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsServersViewModel.class), new J0(inflate));
            inflate.m39281a(Reflection.m34216b(DomainStatisticsViewModel.class), new K0(inflate));
            inflate.m39281a(Reflection.m34216b(ExportViewModel.class), new L0(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionsViewModel.class), new M0(inflate));
            inflate.m39281a(Reflection.m34216b(FilterDetailsViewModel.class), new N0(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionDetailsViewModel.class), new O0(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionEditorViewModel.class), new P0(inflate));
            inflate.m39281a(Reflection.m34216b(FilterRequestsViewModel2.class), new Q0(inflate));
            inflate.m39281a(Reflection.m34216b(AddFilterRuleViewModel.class), new S0(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringSettingsViewModel.class), new T0(inflate));
            inflate.m39281a(Reflection.m34216b(FiltersGroupViewModel.class), new U0(inflate));
            inflate.m39281a(Reflection.m34216b(FiltersViewModel.class), new V0(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallAppRulesViewModel.class), new W0(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallGlobalRuleViewModel.class), new X0(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallNotificationsSettingsViewModel.class), new Y0(it, inflate));
            inflate.m39281a(Reflection.m34216b(FirewallRuleDetailsViewModel.class), new Z0(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallViewModel.class), new a1(inflate));
            inflate.m39281a(Reflection.m34216b(GeneralSettingsViewModel.class), new b1(inflate));
            inflate.m39281a(Reflection.m34216b(HomeViewModel.class), new d1(inflate));
            inflate.m39281a(Reflection.m34216b(StoriesViewerSetup.class), new e1(inflate));
            inflate.m39281a(Reflection.m34216b(StoryViewerIntegration.class), new f1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsExclusionsViewModel.class), new g1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsExplanationViewModel.class), new h1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteredAppsViewModel.class), new i1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteredWebsitesViewModel.class), new j1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteringViewModel.class), new k1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsInstallCaViewModel.class), new l1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsSaveCaViewModel.class), new m1(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsSecureViewModel.class), new o1(inflate));
            inflate.m39281a(Reflection.m34216b(ImportSettingsByLinkViewModel.class), new p1(inflate));
            inflate.m39281a(Reflection.m34216b(ImportViewModel.class), new q1(inflate));
            inflate.m39281a(Reflection.m34216b(LicenseOrTrialSuccessActivationViewModel.class), new r1(inflate));
            inflate.m39281a(Reflection.m34216b(LicenseOrTrialExpiredViewModel.class), new s1(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelPreferencesBlockingModeViewModel.class), new t1(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelPreferencesBootstrapUpstreamsViewModel.class), new u1(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelPreferencesFallbackUpstreamsViewModel.class), new v1(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelPreferencesFilterSecureDnsViewModel.class), new w1(inflate));
            inflate.m39281a(Reflection.m34216b(LowLevelPreferencesViewModel.class), new x1(inflate));
            inflate.m39281a(Reflection.m34216b(NetworkSettingsViewModel.class), new C11708a(inflate));
            inflate.m39281a(Reflection.m34216b(OnboardingViewModel.class), new C12138b(inflate));
            inflate.m39281a(Reflection.m34216b(PermissionsForAutoUpdateViewModel.class), new C12140c(it, inflate));
            inflate.m39281a(Reflection.m34216b(PreferencesViewModel.class), new C12142d(inflate));
            inflate.m39281a(Reflection.m34216b(PrivateBrowserOnboardingViewModel.class), new C12144e(inflate));
            inflate.m39281a(Reflection.m34216b(PromoViewModel.class), new C12146f(inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionViewModel.class), new C12148g(inflate));
            inflate.m39281a(Reflection.m34216b(ProxyServerEditViewModel.class), new C12150h(inflate));
            inflate.m39281a(Reflection.m34216b(ProxyServerViewModel.class), new C12152i(inflate));
            inflate.m39281a(Reflection.m34216b(ProxyViewModel.class), new C12154j(inflate));
            inflate.m39281a(Reflection.m34216b(PrivateBrowserSettingsViewModel.class), new C12158l(inflate));
            inflate.m39281a(Reflection.m34216b(QuickActionsViewModel.class), new C12160m(inflate));
            inflate.m39281a(Reflection.m34216b(RecentActivityViewModel.class), new C12162n(inflate));
            inflate.m39281a(Reflection.m34216b(RegionalListsViewModel.class), new C12164o(inflate));
            inflate.m39281a(Reflection.m34216b(RequestDetailsViewModel.class), new C12166p(inflate));
            inflate.m39281a(Reflection.m34216b(RoutingModeViewModel.class), new C12168q(inflate));
            inflate.m39281a(Reflection.m34216b(SecurityCertificateViewModel.class), new C12170r(inflate));
            inflate.m39281a(Reflection.m34216b(SettingsSearchViewModel.class), new C12172s(inflate));
            inflate.m39281a(Reflection.m34216b(StatisticsViewModel.class), new C12174t(inflate));
            inflate.m39281a(Reflection.m34216b(SubdomainStatisticsViewModel.class), new C12176u(inflate));
            inflate.m39281a(Reflection.m34216b(SupportViewModel.class), new C12180w(inflate));
            inflate.m39281a(Reflection.m34216b(TrackingProtectionViewModel.class), new C12182x(inflate));
            inflate.m39281a(Reflection.m34216b(TrackingProtectionProtectAgainstDpiViewModel.class), new C12184y(inflate));
            inflate.m39281a(Reflection.m34216b(TrackingProtectionClientHelloViewModel.class), new C12186z(inflate));
            inflate.m39281a(Reflection.m34216b(UpdateChannelViewModel.class), new A(inflate));
            inflate.m39281a(Reflection.m34216b(UpdatesViewModel.class), new B(it, inflate));
            inflate.m39281a(Reflection.m34216b(UserRulesEditorViewModel.class), new C(inflate));
            inflate.m39281a(Reflection.m34216b(UserRulesViewModel.class), new D(inflate));
            inflate.m39281a(Reflection.m34216b(XiaomiBackgroundPermissionViewModel.class), new E(inflate));
            inflate.m39281a(Reflection.m34216b(YoutubeViewModel.class), new F(inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m39010a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ PlatformRespawnConfigurator(Context context, Threading threading, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, threading, (i10 & 4) != 0 ? "base" : str);
    }

    @Override // p504v1.BaseRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: a */
    public void mo12925a() {
        super.mo12925a();
        DI di = DI.f41138a;
        di.m39276f(Reflection.m34216b(WidgetManager.class), null);
        di.m39276f(Reflection.m34216b(PrivateBrowserWidgetManager.class), null);
        di.m39276f(Reflection.m34216b(AdguardTileCoordinator.class), null);
    }

    @Override // p504v1.BaseRespawnConfigurator, p224W3.AndroidRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo12888d() {
        super.mo12888d();
        DI.m39271h(DI.f41138a, getRequisite(), null, true, a.f40859e, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformRespawnConfigurator(Context context, Threading threading, String name) {
        super(context, threading, name);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(name, "name");
    }
}
