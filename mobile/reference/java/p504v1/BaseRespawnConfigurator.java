package p504v1;

import android.content.Context;
import android.content.IntentFilter;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.ApplicationLifecycleManager;
import com.adguard.android.management.SupportManager;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.filtering.FilteringManagerImpl;
import com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl;
import com.adguard.android.service.SamsungPayService;
import com.adguard.android.service.WatchdogService;
import com.adguard.android.service.protectionstate.ProtectionStateServiceSupporter;
import com.adguard.android.storage.UpdateChannel;
import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.CoreLibsConfig;
import dalvik.system.ZipPathValidator;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Logger2;
import kotlin.LoggerConfigurator;
import kotlin.LoggerFactory;
import p002A1.BatteryStatisticsStorage;
import p002A1.BatteryStatisticsStorageImpl;
import p002A1.FilteringLogStorage;
import p002A1.FilteringLogStorageImpl;
import p002A1.StatisticsStorage;
import p002A1.StatisticsStorageImpl;
import p002A1.SupportFeedbackStorage;
import p002A1.SupportFeedbackStorageImpl;
import p010B.HomeBasicLevelExperiment;
import p010B.ProtectionExperiment;
import p012B1.DatabaseAdapterInitDecorator;
import p020C.ExtensionsManager;
import p020C.ExtensionsManagerImpl;
import p023C2.LocaleSwitchAssistant3;
import p023C2.SymbioteCommander;
import p030D.FilteringDataResolver;
import p030D.FilteringDataResolverImpl;
import p030D.InitialSafeBrowsingUpdateAssistant;
import p032D1.Configurations;
import p032D1.DefaultConfigurations;
import p032D1.DefaultLinks;
import p032D1.DnsFilterLocalizationsSource;
import p032D1.DnsProvidersSource;
import p032D1.FilterLocalizationsSource;
import p032D1.Links;
import p032D1.PresetDnsFilterLocalizationsSource;
import p032D1.PresetDnsProvidersSource;
import p032D1.PresetFilterLocalizationsSource;
import p033D2.AppThemeResolver;
import p040E.FlmBootstrapAfterMigration;
import p040E.FlmBootstrapImpl;
import p040E.FlmFilterCrudDelegate;
import p040E.FlmUpdateDelegate;
import p042E1.AutomationSettingsStorage;
import p042E1.AutomationSettingsStorageImpl;
import p042E1.ConflictCaseSettingsStorage;
import p042E1.ConflictCaseSettingsStorageImpl;
import p042E1.DevSettingsStorage;
import p042E1.DevSettingsStorageImpl;
import p042E1.DistributionSettingsStorage;
import p042E1.DistributionSettingsStorageImpl;
import p042E1.DnsFiltersStorage;
import p042E1.DnsFiltersStorageImpl;
import p042E1.DnsServersSettingsStorageImpl;
import p042E1.DnsSettingsStorage;
import p042E1.DnsSettingsStorageImpl;
import p042E1.ExtensionsSettingsStorage;
import p042E1.ExtensionsSettingsStorageImpl;
import p042E1.FilteringPermissionsStorage;
import p042E1.FilteringPermissionsStorageImpl;
import p042E1.FilteringSettingsStorage;
import p042E1.FilteringSettingsStorageImpl;
import p042E1.FiltersStorage;
import p042E1.FiltersStorageImpl;
import p042E1.FirewallSettingsStorage;
import p042E1.FirewallSettingsStorageImpl;
import p042E1.GeneralSettingsStorage;
import p042E1.GeneralSettingsStorageImpl;
import p042E1.HomeStoryCardsStorage;
import p042E1.HomeStoryCardsStorageImpl;
import p042E1.HttpsFilteringSettingsStorage;
import p042E1.HttpsFilteringSettingsStorageImpl;
import p042E1.IntegrationSettingsStorage;
import p042E1.IntegrationSettingsStorageImpl;
import p042E1.LocalizationSettingsStorage;
import p042E1.LocalizationSettingsStorageImpl;
import p042E1.OutboundProxySettingsStorage;
import p042E1.OutboundProxySettingsStorageImpl;
import p042E1.PlusSettingsStorage;
import p042E1.PlusSettingsStorageImpl;
import p042E1.PrivateBrowserSettingsStorage;
import p042E1.PrivateBrowserSettingsStorageImpl;
import p042E1.ProtectionSettingsStorage;
import p042E1.ProtectionSettingsStorageImpl;
import p042E1.SamsungPaySettingsStorage;
import p042E1.SamsungPaySettingsStorageImpl;
import p042E1.StorageFactoryImpl;
import p042E1.UiSettingsStorage;
import p042E1.UiSettingsStorageImpl;
import p042E1.VpnServiceSettingsStorage;
import p042E1.VpnServiceSettingsStorageImpl;
import p042E1.WidgetSettingsStorage;
import p042E1.WidgetSettingsStorageImpl;
import p043E2.PerAppLanguageManager;
import p044E3.ResolveApplicationId;
import p044E3.ResolveApplicationIdImpl;
import p046E5.C0477a;
import p046E5.Icon;
import p050F.PermissionsProvider;
import p054F3.ConnectivityManager;
import p054F3.ConnectivityStateProvider;
import p056F5.Localization;
import p060G.FilterAppsStore;
import p060G.FilterAppsStoreImpl;
import p060G.FilteringLogFilterSettings;
import p060G.FilteringLogManager;
import p061G0.NotificationManager;
import p061G0.PrivateDnsConflictNotificationPresenter;
import p061G0.SlowDownNotificationManager;
import p064G3.DeviceScreenStateAssistant;
import p070H.FirewallManager;
import p070H.FirewallManagerImpl;
import p074H3.DnsServersDataResolver;
import p074H3.DnsServersManager;
import p074H3.DnsServersModuleDi;
import p074H3.DnsServersStorage;
import p074H3.DnsValidator;
import p080I.HomeStoryCardsManager;
import p080I.HomeStoryCardsManagerImpl;
import p081I0.OutboundProxyManager;
import p081I0.OutboundProxyManagerImpl;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringManagerImpl;
import p090J.MagiskHelper;
import p090J.MagiskHelperImpl;
import p094J3.EventsDataSource;
import p094J3.EventsManager;
import p094J3.EventsManagerImpl;
import p094J3.EventsPropertiesProvider;
import p094J3.EventsSender;
import p100K.IconsProvider;
import p101K0.PlusManager;
import p101K0.PlusManagerImpl;
import p104K3.ExperimentManager;
import p104K3.ExperimentSlotConfig;
import p104K3.ExperimentSource;
import p104K3.ExperimentStorage;
import p104K3.ExperimentStorageImpl;
import p104K3.ProductExperiment;
import p110L.ExportTimelineTerminalProvider;
import p110L.ImpExFileExtensionResolver;
import p110L.ImpExFileExtensionResolverImpl;
import p110L.ImpExMigrationManagerFactory;
import p110L.ImpExMigrationManagerFactoryImpl;
import p110L.ImpExMigrationStorageFactory;
import p110L.ImpExMigrationStorageFactoryImpl;
import p110L.ImpExTimelineTerminalsProviderImpl;
import p110L.ImportTimelineTerminalsProvider;
import p110L.StorageImpExManager;
import p110L.StorageImpExManagerImpl;
import p114L3.JobId;
import p120M.CategorizationAssistant;
import p120M.CategorizationAssistant2;
import p120M.ExportAssistant;
import p120M.ExportAssistantImpl;
import p120M.ImportAssistant;
import p120M.ImportAssistantImpl;
import p120M.TimelinePointIdentificationAssistant;
import p120M.TimelinePointIdentificationAssistantImpl;
import p131N0.ActiveProtectionState;
import p131N0.ActiveProtectionStateImpl;
import p131N0.PlusManagerBackendSupporter;
import p131N0.PlusManagerBackendSupporterImpl;
import p131N0.PlusManagerNotificationAssistant;
import p131N0.PlusManagerNotificationAssistantImpl;
import p141O0.PrivateBrowserManager;
import p141O0.PrivateBrowserManagerImpl;
import p151P0.PrivateDnsConflictManagerImpl;
import p160Q.ImpExDataConverter;
import p160Q.ImpExDataConverterImpl;
import p161Q0.ProcessManager;
import p161Q0.ProcessManagerImpl;
import p164Q3.HttpClient;
import p164Q3.HttpClientConfiguration;
import p164Q3.HttpDataUsage2;
import p171R0.PromotionCampaignFactory;
import p171R0.PromotionManager;
import p171R0.PromotionManagerImpl;
import p191T0.PauseAutoResumeTrigger;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p195T4.SymbioteCommander2;
import p214V3.ScreenStateReceiver;
import p220W.FilteringLogImpexParamsApplier;
import p220W.FilteringLogImpexParamsProvider;
import p224W3.AndroidRespawnConfigurator;
import p234X3.JsonSerializer2;
import p241Y0.ProtectionSettingsManager;
import p241Y0.ProtectionSettingsManagerAssistant;
import p241Y0.ProtectionSettingsManagerAssistantImpl;
import p241Y0.ProtectionSettingsManagerImpl;
import p243Y2.AppStoreDetector;
import p243Y2.AppStoreDetectorImpl;
import p251Z0.SamsungPayManager;
import p251Z0.SamsungPayManagerImpl;
import p262a1.SettingsManager;
import p262a1.SettingsManagerImpl;
import p288c1.StatisticsDataResolver;
import p288c1.StatisticsDataResolverImpl;
import p288c1.StatisticsManager;
import p319e3.IntegrationReceiver;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p320e4.SystemCallConfiguration;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p326f.UpdateModulesOnAppInitializedEvent;
import p330f3.AndroidFlmPlatformEnvironment;
import p330f3.FlmAdapters;
import p330f3.FlmConfigurationFactory;
import p330f3.FlmPlatformEnvironment;
import p331f4.StorageBootstrapper;
import p334f7.Collections4;
import p348h.ApplicationExitManager;
import p348h.ApplicationExitManagerImpl;
import p348h.AppsProvider;
import p348h.CRLiteManager;
import p348h.LocalizedContextProvider;
import p348h.LogLevelManager;
import p348h.LogLevelManagerImpl;
import p348h.LoggerConfigurator2;
import p348h.ManagedAppsProvider;
import p348h.PcapManager;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseAdapterImpl;
import p353h4.DatabaseInfo;
import p359i.ApplicationUpdateManager;
import p361i1.RoutingManager;
import p370j.ApplySettingsManager;
import p372j1.UiSettingsDataResolver;
import p372j1.UiSettingsDataResolverImpl;
import p372j1.UiSettingsManager;
import p372j1.UiSettingsManagerImpl;
import p383k1.FiltersUpdater;
import p383k1.UpdateManager2;
import p385k3.AndroidVersion;
import p385k3.DeviceName;
import p394l1.VpnSettingsManager;
import p394l1.VpnSettingsManagerImpl;
import p397l4.InterfaceC9494c;
import p403m.AutomationManager;
import p403m.AutomationManagerImpl;
import p403m.UpdatesAutomatableModule;
import p404m0.ImpExSettingsByLinkManager;
import p404m0.ImpExSettingsByLinkManagerImpl;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p408m4.IpcLocker;
import p415n0.DefaultProtectionRestartDecision;
import p415n0.IntegrationManager;
import p415n0.IntegrationManagerImpl;
import p415n0.ProtectionRestartDecision;
import p419n4.AndroidCleanSlateExecutor;
import p419n4.C9679j;
import p419n4.InterfaceC9676g;
import p419n4.MigrationManager;
import p419n4.MigrationManagerImpl;
import p425o.AndroidPermissionManager;
import p425o.AndroidPermissionManagerImpl;
import p426o0.ProcessInfoProvider;
import p430o4.AbstractC9808c;
import p430o4.EncryptedPreferencesAdapter;
import p430o4.PreferencesAdapter;
import p430o4.PreferencesInfoFactory;
import p436p.BatteryManager;
import p437p0.LocalizationManager;
import p437p0.LocalizationManagerImpl;
import p441p4.InterfaceC9929a;
import p441p4.ProcessFileSystemAdapter;
import p448q0.LogDataManager;
import p448q0.LogDataSections;
import p452q4.InterfaceC9980a;
import p458r.BrowsersManager;
import p459r0.AppMigrationAdapterFactory;
import p459r0.AppTimelineProvider;
import p459r0.AppTimelineProviderImpl;
import p459r0.BundledFlmPresetMaterializer;
import p459r0.FlmPresetMaterializer;
import p459r0.LiveAppMigrationAdapterFactory;
import p459r0.MigrationOutcomeKeeper;
import p459r0.MigrationOutcomeKeeperImpl;
import p459r0.OutcomeRecordingMigrationManager;
import p463r4.AndroidZipperFactory;
import p469s.ConflictCaseManager;
import p469s.ConflictCaseManagerImpl;
import p488t7.InterfaceC10177a;
import p491u.CrashReportingManager2;
import p491u.CrashReportingManagerStorageImpl;
import p491u.SentryApiImpl;
import p493u1.CloseSystemDialogsReceiver;
import p493u1.FirewallNotificationReceiver;
import p493u1.NotificationCancelledReceiver;
import p493u1.PackageReceiver;
import p493u1.SlowDownNotificationReceiver;
import p493u1.SystemLocaleChangeReceiver;
import p502v.DevSettingsManager;
import p505v2.DefaultSuggestionFetcher;
import p505v2.DefaultSuggestionProvider;
import p505v2.SuggestionFetcher;
import p505v2.SuggestionProvider;
import p506v3.C10450g;
import p506v3.DI;
import p506v3.DIDependencyBundle;
import p513w.DeviceManager;
import p517w3.LocalVpnRoutingProvider;
import p517w3.PrivateDnsConflictManager;
import p517w3.PrivateDnsWatcher2;
import p517w3.PrivateDnsWatcherImpl;
import p524x.DistributionManager;
import p524x.DistributionManagerImpl;
import p530x5.Android2;
import p530x5.BuildAuthenticity;
import p530x5.DateStringProviderImpl;
import p530x5.DexChecksumBuildAuthenticity;
import p530x5.MemCache;
import p530x5.Threader;
import p534y.AdGuardDnsValidator;
import p534y.DnsFilteringManager;
import p534y.DnsFilteringManagerImpl;
import p536y1.ConnectionIdFinderHolder;
import p536y1.VpnSocketProtectorHolder;
import p537y2.NotificationIntentFactory;
import p538y3.ReceiverExtensions;
import p544z.AdGuardEventsDataSource;
import p544z.AdGuardEventsPropertiesProvider;
import p544z.AdGuardEventsSender;
import p546z1.AssetDescriptionsSource;
import p546z1.CompaniesDataProvider;
import p546z1.DescriptionsSource;
import p556J0.PeriodicUpdateJobFactory;
import p556J0.PeriodicUpdateJobId;
import p556J0.PeriodicUpdatesManager;
import p560U3.ListPrinterPackager;
import p566e1.PeriodicStatisticsMergeJobFactory;
import p566e1.PeriodicStatisticsMergeManager;
import p567g4.PreferencesAdapterBootstrapDecorator;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p569l3.KitDIRuntime;

/* JADX INFO: renamed from: v1.d, reason: use source file name */
/* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J/\u0010.\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\fJ\u0013\u00105\u001a\u00020\u0006*\u000204H\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, m34209d2 = {"Lv1/d;", "LW3/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/N;", "threading", "", Action.NAME_ATTRIBUTE, "<init>", "(Landroid/content/Context;Lm3/N;Ljava/lang/String;)V", "Le7/E;", "b", "()V", "c", DateTokenConverter.CONVERTER_KEY, "e", "a", "Lv3/e;", "bundle", "Lv3/g;", "requisite", "Ln4/h;", "p", "(Lv3/e;Lv3/g;)Ln4/h;", "LJ3/s;", "g", "(Lv3/e;Lv3/g;)LJ3/s;", "LJ3/v;", "h", "(Lv3/e;Lv3/g;)LJ3/v;", "LJ3/x;", IntegerTokenConverter.CONVERTER_KEY, "(Lv3/e;Lv3/g;)LJ3/x;", "Lf3/f;", "I", "(Landroid/content/Context;)Lf3/f;", "prefsName", "Lo4/b;", "H", "(Lv3/e;Ljava/lang/String;)Lo4/b;", "LD1/a;", "configurations", "Lx5/c;", "buildAuthenticity", "LC3/n;", "log", "J", "(Landroid/content/Context;LD1/a;Lx5/c;LC3/n;)V", "K", "(Landroid/content/Context;)V", "L", "M", "Lcom/adguard/corelibs/CoreLibs$Versions;", "N", "(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class BaseRespawnConfigurator extends AndroidRespawnConfigurator {

    /* JADX INFO: renamed from: v1.d$a */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40628a;

        static {
            int[] iArr = new int[UpdateChannel.values().length];
            try {
                iArr[UpdateChannel.Release.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateChannel.Nightly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40628a = iArr;
        }
    }

    /* JADX INFO: renamed from: v1.d$b */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: v1.d$b$a */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/k;", "a", "()Lh/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<LoggerConfigurator2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40630e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f40631i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f40630e = dIDependencyBundle;
                this.f40631i = baseRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator2 invoke() {
                return new LoggerConfigurator2((InterfaceC9929a) this.f40630e.m39282b(Reflection.m34216b(InterfaceC9929a.class), null), (ProcessFileSystemAdapter) this.f40630e.m39282b(Reflection.m34216b(ProcessFileSystemAdapter.class), null), this.f40631i.mo12891k());
            }
        }

        /* JADX INFO: renamed from: v1.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/o;", "a", "()LC3/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11705b extends Lambda implements InterfaceC10177a<LoggerConfigurator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40632e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11705b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40632e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator invoke() {
                return (LoggerConfigurator) this.f40632e.m39282b(Reflection.m34216b(LoggerConfigurator2.class), null);
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m38838a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(LoggerConfigurator2.class), new a(inflate, BaseRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(LoggerConfigurator.class), new C11705b(inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m38838a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v1.d$c */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: v1.d$c$A */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/q;", "a", "()LL/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A extends Lambda implements InterfaceC10177a<StorageImpExManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40634e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40634e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StorageImpExManager invoke() {
                Configurations configurations = (Configurations) this.f40634e.m39282b(Reflection.m34216b(Configurations.class), null);
                SettingsManager settingsManager = (SettingsManager) this.f40634e.m39282b(Reflection.m34216b(SettingsManager.class), null);
                PlusManager plusManager = (PlusManager) this.f40634e.m39282b(Reflection.m34216b(PlusManager.class), null);
                AutomationManager automationManager = (AutomationManager) this.f40634e.m39282b(Reflection.m34216b(AutomationManager.class), null);
                ConflictCaseManager conflictCaseManager = (ConflictCaseManager) this.f40634e.m39282b(Reflection.m34216b(ConflictCaseManager.class), null);
                FirewallManager firewallManager = (FirewallManager) this.f40634e.m39282b(Reflection.m34216b(FirewallManager.class), null);
                HttpsFilteringManager httpsFilteringManager = (HttpsFilteringManager) this.f40634e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null);
                IntegrationManager integrationManager = (IntegrationManager) this.f40634e.m39282b(Reflection.m34216b(IntegrationManager.class), null);
                LocalizationManager localizationManager = (LocalizationManager) this.f40634e.m39282b(Reflection.m34216b(LocalizationManager.class), null);
                OutboundProxyManager outboundProxyManager = (OutboundProxyManager) this.f40634e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null);
                ProtectionSettingsManager protectionSettingsManager = (ProtectionSettingsManager) this.f40634e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null);
                SamsungPayManager samsungPayManager = (SamsungPayManager) this.f40634e.m39282b(Reflection.m34216b(SamsungPayManager.class), null);
                ExtensionsManager extensionsManager = (ExtensionsManager) this.f40634e.m39282b(Reflection.m34216b(ExtensionsManager.class), null);
                FilteringManager filteringManager = (FilteringManager) this.f40634e.m39282b(Reflection.m34216b(FilteringManager.class), null);
                DnsFilteringManager dnsFilteringManager = (DnsFilteringManager) this.f40634e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null);
                UiSettingsManager uiSettingsManager = (UiSettingsManager) this.f40634e.m39282b(Reflection.m34216b(UiSettingsManager.class), null);
                VpnSettingsManager vpnSettingsManager = (VpnSettingsManager) this.f40634e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null);
                PrivateBrowserManager privateBrowserManager = (PrivateBrowserManager) this.f40634e.m39282b(Reflection.m34216b(PrivateBrowserManager.class), null);
                FilteringLogImpexParamsProvider filteringLogImpexParamsProvider = (FilteringLogImpexParamsProvider) this.f40634e.m39282b(Reflection.m34216b(FilteringLogManager.class), null);
                FilteringLogImpexParamsApplier filteringLogImpexParamsApplier = (FilteringLogImpexParamsApplier) this.f40634e.m39282b(Reflection.m34216b(FilteringLogManager.class), null);
                InterfaceC9980a interfaceC9980a = (InterfaceC9980a) this.f40634e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null);
                SerialWorkExecutor serialWorkExecutorMo34954b = ((Threading) this.f40634e.m39282b(Reflection.m34216b(Threading.class), null)).mo34954b("storage-impex-manager");
                Locale US = Locale.US;
                Intrinsics3.m34266f(US, "US");
                return new StorageImpExManagerImpl(configurations, settingsManager, plusManager, automationManager, conflictCaseManager, firewallManager, httpsFilteringManager, integrationManager, localizationManager, outboundProxyManager, protectionSettingsManager, samsungPayManager, extensionsManager, filteringManager, dnsFilteringManager, uiSettingsManager, vpnSettingsManager, privateBrowserManager, filteringLogImpexParamsProvider, filteringLogImpexParamsApplier, interfaceC9980a, serialWorkExecutorMo34954b, new DateStringProviderImpl(US), (CategorizationAssistant) this.f40634e.m39282b(Reflection.m34216b(CategorizationAssistant.class), null), (TimelinePointIdentificationAssistant) this.f40634e.m39282b(Reflection.m34216b(TimelinePointIdentificationAssistant.class), null), (ImportAssistant) this.f40634e.m39282b(Reflection.m34216b(ImportAssistant.class), null), (ExportAssistant) this.f40634e.m39282b(Reflection.m34216b(ExportAssistant.class), null), (ImpExFileExtensionResolver) this.f40634e.m39282b(Reflection.m34216b(ImpExFileExtensionResolver.class), null), (ImpExMigrationStorageFactory) this.f40634e.m39282b(Reflection.m34216b(ImpExMigrationStorageFactory.class), null), (ImpExMigrationManagerFactory) this.f40634e.m39282b(Reflection.m34216b(ImpExMigrationManagerFactory.class), null), (ExportTimelineTerminalProvider) this.f40634e.m39282b(Reflection.m34216b(ExportTimelineTerminalProvider.class), null), (ImportTimelineTerminalsProvider) this.f40634e.m39282b(Reflection.m34216b(ImportTimelineTerminalsProvider.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$A0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/i;", "a", "()LN0/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A0 extends Lambda implements InterfaceC10177a<PlusManagerNotificationAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40635e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40636i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40635e = c10450g;
                this.f40636i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManagerNotificationAssistant invoke() {
                return new PlusManagerNotificationAssistantImpl(this.f40635e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f40636i.m39282b(Reflection.m34216b(NotificationManager.class), null), (UiSettingsManager) this.f40636i.m39282b(Reflection.m34216b(UiSettingsManager.class), null), (EventsManager) this.f40636i.m39282b(Reflection.m34216b(EventsManager.class), null), (NotificationIntentFactory) this.f40636i.m39282b(Reflection.m34216b(NotificationIntentFactory.class), null), (Threading) this.f40636i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$A1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LM/c;", "a", "()LM/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A1 extends Lambda implements InterfaceC10177a<ExportAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40637e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40637e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportAssistant invoke() {
                return new ExportAssistantImpl((InterfaceC9494c) this.f40637e.m39282b(Reflection.m34216b(InterfaceC9494c.class), null), (ImpExDataConverter) this.f40637e.m39282b(Reflection.m34216b(ImpExDataConverter.class), null), (AndroidZipperFactory) this.f40637e.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f40637e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), ((Configurations) this.f40637e.m39282b(Reflection.m34216b(Configurations.class), null)).getAppVersion());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$B */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp0/a;", "a", "()Lp0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B extends Lambda implements InterfaceC10177a<LocalizationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40638e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40638e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocalizationManager invoke() {
                return new LocalizationManagerImpl((LocalizationSettingsStorage) this.f40638e.m39282b(Reflection.m34216b(LocalizationSettingsStorage.class), null), (Localization) this.f40638e.m39282b(Reflection.m34216b(Localization.class), null), (Links) this.f40638e.m39282b(Reflection.m34216b(Links.class), null), (HttpClient) this.f40638e.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40638e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (FilterLocalizationsSource) this.f40638e.m39282b(Reflection.m34216b(FilterLocalizationsSource.class), null), (DnsFilterLocalizationsSource) this.f40638e.m39282b(Reflection.m34216b(DnsFilterLocalizationsSource.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$B0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/b;", "a", "()Lcom/adguard/android/service/protectionstate/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B0 extends Lambda implements InterfaceC10177a<ProtectionStateServiceSupporter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40639e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40640i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40639e = c10450g;
                this.f40640i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionStateServiceSupporter invoke() {
                return new ProtectionStateServiceSupporter(this.f40639e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (OutboundProxyManager) this.f40640i.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (SettingsManager) this.f40640i.m39282b(Reflection.m34216b(SettingsManager.class), null), (IntegrationManager) this.f40640i.m39282b(Reflection.m34216b(IntegrationManager.class), null), (Bus) this.f40640i.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40640i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$B1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LM/e;", "a", "()LM/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B1 extends Lambda implements InterfaceC10177a<ImportAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40641e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40641e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportAssistant invoke() {
                return new ImportAssistantImpl((PreferencesInfoFactory) this.f40641e.m39282b(Reflection.m34216b(PreferencesInfoFactory.class), null), (ImpExDataConverter) this.f40641e.m39282b(Reflection.m34216b(ImpExDataConverter.class), null), new StorageFactoryImpl((JsonSerializer2) this.f40641e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (DnsProvidersSource) this.f40641e.m39282b(Reflection.m34216b(DnsProvidersSource.class), null), (DnsServersDataResolver) this.f40641e.m39282b(Reflection.m34216b(DnsServersDataResolver.class), null)), (FilteringDataResolver) this.f40641e.m39282b(Reflection.m34216b(FilteringDataResolver.class), null), (UiSettingsDataResolver) this.f40641e.m39282b(Reflection.m34216b(UiSettingsDataResolver.class), null), (JsonSerializer2) this.f40641e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$C */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lq0/a;", "a", "()Lq0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C extends Lambda implements InterfaceC10177a<LogDataManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40642e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40642e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LogDataManager invoke() {
                return new LogDataManager(new LogDataSections((GeneralSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(GeneralSettingsStorage.class), null), (PlusSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(PlusSettingsStorage.class), null), (DistributionSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(DistributionSettingsStorage.class), null), (AutomationSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(AutomationSettingsStorage.class), null), (ConflictCaseSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(ConflictCaseSettingsStorage.class), null), (FirewallSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(FirewallSettingsStorage.class), null), (HttpsFilteringSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(HttpsFilteringSettingsStorage.class), null), (FilteringPermissionsStorage) this.f40642e.m39282b(Reflection.m34216b(FilteringPermissionsStorage.class), null), (IntegrationSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(IntegrationSettingsStorage.class), null), (OutboundProxySettingsStorage) this.f40642e.m39282b(Reflection.m34216b(OutboundProxySettingsStorage.class), null), (ProtectionSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(ProtectionSettingsStorage.class), null), (SamsungPaySettingsStorage) this.f40642e.m39282b(Reflection.m34216b(SamsungPaySettingsStorage.class), null), (ExtensionsSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(ExtensionsSettingsStorage.class), null), (FiltersStorage) this.f40642e.m39282b(Reflection.m34216b(FiltersStorage.class), null), (FilteringSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(FilteringSettingsStorage.class), null), (DnsSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(DnsSettingsStorage.class), null), (DnsFiltersStorage) this.f40642e.m39282b(Reflection.m34216b(DnsFiltersStorage.class), null), (DnsServersStorage) this.f40642e.m39282b(Reflection.m34216b(DnsServersStorage.class), null), (VpnServiceSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(VpnServiceSettingsStorage.class), null), (UiSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(UiSettingsStorage.class), null), (PrivateBrowserSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(PrivateBrowserSettingsStorage.class), null), (DevSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(DevSettingsStorage.class), null), (WidgetSettingsStorage) this.f40642e.m39282b(Reflection.m34216b(WidgetSettingsStorage.class), null), (FilteringLogStorage) this.f40642e.m39282b(Reflection.m34216b(FilteringLogStorage.class), null), (HomeStoryCardsStorage) this.f40642e.m39282b(Reflection.m34216b(HomeStoryCardsStorage.class), null)), (StorageImpExManager) this.f40642e.m39282b(Reflection.m34216b(StorageImpExManager.class), null), (PcapManager) this.f40642e.m39282b(Reflection.m34216b(PcapManager.class), null), (Configurations) this.f40642e.m39282b(Reflection.m34216b(Configurations.class), null), (ConnectivityManager) this.f40642e.m39282b(Reflection.m34216b(ConnectivityManager.class), null), (PrivateDnsConflictManager) this.f40642e.m39282b(Reflection.m34216b(PrivateDnsConflictManager.class), null), (DnsFilteringManager) this.f40642e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (HttpsFilteringManager) this.f40642e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (AppsProvider) this.f40642e.m39282b(Reflection.m34216b(AppsProvider.class), null), (LoggerConfigurator2) this.f40642e.m39282b(Reflection.m34216b(LoggerConfigurator2.class), null), (InterfaceC9980a) this.f40642e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (Bus) this.f40642e.m39282b(Reflection.m34216b(Bus.class), null), (AndroidZipperFactory) this.f40642e.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null), (Threader) this.f40642e.m39282b(Reflection.m34216b(Threader.class), null), (JsonSerializer2) this.f40642e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40642e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$C0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/service/SamsungPayService$a;", "a", "()Lcom/adguard/android/service/SamsungPayService$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C0 extends Lambda implements InterfaceC10177a<SamsungPayService.C4418a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40643e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40644i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40643e = c10450g;
                this.f40644i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPayService.C4418a invoke() {
                return new SamsungPayService.C4418a(this.f40643e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPayManager) this.f40644i.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (AndroidPermissionManager) this.f40644i.m39282b(Reflection.m34216b(AndroidPermissionManager.class), null), (Bus) this.f40644i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$C1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LM/g;", "a", "()LM/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C1 extends Lambda implements InterfaceC10177a<TimelinePointIdentificationAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40645e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40645e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TimelinePointIdentificationAssistant invoke() {
                return new TimelinePointIdentificationAssistantImpl((AndroidZipperFactory) this.f40645e.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f40645e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$D */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/g;", "a", "()Lh/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D extends Lambda implements InterfaceC10177a<LogLevelManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40646e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40646e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LogLevelManager invoke() {
                return new LogLevelManagerImpl((LoggerConfigurator2) this.f40646e.m39282b(Reflection.m34216b(LoggerConfigurator2.class), null), (SettingsManager) this.f40646e.m39282b(Reflection.m34216b(SettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$D0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a;", "a", "()Lcom/adguard/android/service/WatchdogService$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D0 extends Lambda implements InterfaceC10177a<WatchdogService.C4434a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40647e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40648i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40647e = c10450g;
                this.f40648i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WatchdogService.C4434a invoke() {
                return new WatchdogService.C4434a(this.f40647e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (ProtectionManager) this.f40648i.m39282b(Reflection.m34216b(ProtectionManager.class), null), (SettingsManager) this.f40648i.m39282b(Reflection.m34216b(SettingsManager.class), null), (Bus) this.f40648i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$D1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/n;", "a", "()LL/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D1 extends Lambda implements InterfaceC10177a<ImpExTimelineTerminalsProviderImpl> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40649e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40650i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40649e = c10450g;
                this.f40650i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExTimelineTerminalsProviderImpl invoke() {
                return new ImpExTimelineTerminalsProviderImpl(this.f40649e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (InterfaceC9980a) this.f40650i.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (AndroidZipperFactory) this.f40650i.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f40650i.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40650i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$E */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG0/e;", "a", "()LG0/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E extends Lambda implements InterfaceC10177a<SlowDownNotificationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40651e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40651e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SlowDownNotificationManager invoke() {
                return new SlowDownNotificationManager((SettingsManager) this.f40651e.m39282b(Reflection.m34216b(SettingsManager.class), null), (FilteringManager) this.f40651e.m39282b(Reflection.m34216b(FilteringManager.class), null), (VpnSettingsManager) this.f40651e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null), (NotificationManager) this.f40651e.m39282b(Reflection.m34216b(NotificationManager.class), null), (ProtectionManager) this.f40651e.m39282b(Reflection.m34216b(ProtectionManager.class), null), (LogLevelManager) this.f40651e.m39282b(Reflection.m34216b(LogLevelManager.class), null), (Bus) this.f40651e.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$E0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly1/l;", "a", "()Ly1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E0 extends Lambda implements InterfaceC10177a<VpnSocketProtectorHolder> {

            /* JADX INFO: renamed from: e */
            public static final E0 f40652e = new E0();

            public E0() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnSocketProtectorHolder invoke() {
                return new VpnSocketProtectorHolder();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$E1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/e;", "a", "()LL/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E1 extends Lambda implements InterfaceC10177a<ExportTimelineTerminalProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40653e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40653e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportTimelineTerminalProvider invoke() {
                return (ExportTimelineTerminalProvider) this.f40653e.m39282b(Reflection.m34216b(ImpExTimelineTerminalsProviderImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$F */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG0/c;", "a", "()LG0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F extends Lambda implements InterfaceC10177a<NotificationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40654e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40655i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40654e = c10450g;
                this.f40655i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NotificationManager invoke() {
                return new NotificationManager(this.f40654e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (LocaleSwitchAssistant3) this.f40655i.m39282b(Reflection.m34216b(LocaleSwitchAssistant3.class), null), (Bus) this.f40655i.m39282b(Reflection.m34216b(Bus.class), null), (Threader) this.f40655i.m39282b(Reflection.m34216b(Threader.class), null), (Threading) this.f40655i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$F0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly1/c;", "a", "()Ly1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F0 extends Lambda implements InterfaceC10177a<ConnectionIdFinderHolder> {

            /* JADX INFO: renamed from: e */
            public static final F0 f40656e = new F0();

            public F0() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectionIdFinderHolder invoke() {
                return new ConnectionIdFinderHolder();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$F1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/o;", "a", "()LL/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F1 extends Lambda implements InterfaceC10177a<ImportTimelineTerminalsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40657e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40657e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportTimelineTerminalsProvider invoke() {
                return (ImportTimelineTerminalsProvider) this.f40657e.m39282b(Reflection.m34216b(ImpExTimelineTerminalsProviderImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$G */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lv2/A;", "a", "()Lv2/A;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G extends Lambda implements InterfaceC10177a<SuggestionProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40658e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40658e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SuggestionProvider invoke() {
                return new DefaultSuggestionProvider((SuggestionFetcher) this.f40658e.m39282b(Reflection.m34216b(SuggestionFetcher.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$G0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lq4/a;", "a", "()Lq4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G0 extends Lambda implements InterfaceC10177a<InterfaceC9980a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f40659e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40660i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G0(BaseRespawnConfigurator baseRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40659e = baseRespawnConfigurator;
                this.f40660i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9980a invoke() {
                BaseRespawnConfigurator baseRespawnConfigurator = this.f40659e;
                return baseRespawnConfigurator.mo12899t(this.f40660i, baseRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$G1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/f;", "a", "()LL/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G1 extends Lambda implements InterfaceC10177a<ImpExFileExtensionResolver> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40661e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G1(C10450g c10450g) {
                super(0);
                this.f40661e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExFileExtensionResolver invoke() {
                return new ImpExFileExtensionResolverImpl(this.f40661e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$H */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI0/d;", "a", "()LI0/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H extends Lambda implements InterfaceC10177a<OutboundProxyManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40662e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40663i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40662e = c10450g;
                this.f40663i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxyManager invoke() {
                return new OutboundProxyManagerImpl(this.f40662e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (OutboundProxySettingsStorage) this.f40663i.m39282b(Reflection.m34216b(OutboundProxySettingsStorage.class), null), (AutomationManager) this.f40663i.m39282b(Reflection.m34216b(AutomationManager.class), null), (AppsProvider) this.f40663i.m39282b(Reflection.m34216b(AppsProvider.class), null), (Localization) this.f40663i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40663i.m39282b(Reflection.m34216b(Bus.class), null), (VpnSocketProtectorHolder) this.f40663i.m39282b(Reflection.m34216b(VpnSocketProtectorHolder.class), null), (Threading) this.f40663i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$H0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/l;", "a", "()Lc1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H0 extends Lambda implements InterfaceC10177a<StatisticsDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final H0 f40664e = new H0();

            public H0() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsDataResolver invoke() {
                return new StatisticsDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$H1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/k;", "a", "()LL/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H1 extends Lambda implements InterfaceC10177a<ImpExMigrationStorageFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40665e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40665e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExMigrationStorageFactory invoke() {
                return new ImpExMigrationStorageFactoryImpl((InterfaceC9980a) this.f40665e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (Threading) this.f40665e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$I */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/m;", "a", "()Lh/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class I extends Lambda implements InterfaceC10177a<PcapManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40666e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40666e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PcapManager invoke() {
                return new PcapManager((InterfaceC9980a) this.f40666e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$I0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/e$e;", "a", "()Lh/e$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class I0 extends Lambda implements InterfaceC10177a<CRLiteManager.e> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40667e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40667e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CRLiteManager.e invoke() {
                return new CRLiteManager.e((UpdateManager2) this.f40667e.m39282b(Reflection.m34216b(UpdateManager2.class), null), (Bus) this.f40667e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40667e.m39282b(Reflection.m34216b(Threading.class), null), false, 8, null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$I1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr0/b;", "a", "()Lr0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class I1 extends Lambda implements InterfaceC10177a<AppTimelineProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40668e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40669i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40668e = c10450g;
                this.f40669i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppTimelineProvider invoke() {
                return new AppTimelineProviderImpl(this.f40668e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (JsonSerializer2) this.f40669i.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$J */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ0/c;", "a", "()LJ0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class J extends Lambda implements InterfaceC10177a<PeriodicUpdatesManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40670e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40671i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40670e = c10450g;
                this.f40671i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicUpdatesManager invoke() {
                return new PeriodicUpdatesManager(this.f40670e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f40671i.m39282b(Reflection.m34216b(Configurations.class), null), (Bus) this.f40671i.m39282b(Reflection.m34216b(Bus.class), null), (SettingsManager) this.f40671i.m39282b(Reflection.m34216b(SettingsManager.class), null), (PeriodicUpdateJobFactory) this.f40671i.m39282b(Reflection.m34216b(PeriodicUpdateJobFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$J0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LY2/c;", "a", "()LY2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class J0 extends Lambda implements InterfaceC10177a<AppStoreDetector> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40672e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J0(C10450g c10450g) {
                super(0);
                this.f40672e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppStoreDetector invoke() {
                return new AppStoreDetectorImpl(this.f40672e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$J1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lf3/f;", "a", "()Lf3/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class J1 extends Lambda implements InterfaceC10177a<FlmPlatformEnvironment> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f40673e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40674i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J1(BaseRespawnConfigurator baseRespawnConfigurator, C10450g c10450g) {
                super(0);
                this.f40673e = baseRespawnConfigurator;
                this.f40674i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmPlatformEnvironment invoke() {
                return this.f40673e.m38832I(this.f40674i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$K */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le1/c;", "a", "()Le1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class K extends Lambda implements InterfaceC10177a<PeriodicStatisticsMergeManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40675e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40676i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40675e = c10450g;
                this.f40676i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicStatisticsMergeManager invoke() {
                return new PeriodicStatisticsMergeManager(this.f40675e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f40676i.m39282b(Reflection.m34216b(Configurations.class), null), (PeriodicStatisticsMergeJobFactory) this.f40676i.m39282b(Reflection.m34216b(PeriodicStatisticsMergeJobFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$K0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE3/a;", "a", "()LE3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class K0 extends Lambda implements InterfaceC10177a<ResolveApplicationId> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40677e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K0(C10450g c10450g) {
                super(0);
                this.f40677e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ResolveApplicationId invoke() {
                return new ResolveApplicationIdImpl(this.f40677e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$K1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lz1/d;", "a", "()Lz1/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class K1 extends Lambda implements InterfaceC10177a<CompaniesDataProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40678e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40678e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CompaniesDataProvider invoke() {
                return new CompaniesDataProvider((DescriptionsSource) this.f40678e.m39282b(Reflection.m34216b(DescriptionsSource.class), null), (StatisticsDataResolver) this.f40678e.m39282b(Reflection.m34216b(StatisticsDataResolver.class), null), (JsonSerializer2) this.f40678e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$L */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF/b;", "a", "()LF/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class L extends Lambda implements InterfaceC10177a<PermissionsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40679e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40679e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PermissionsProvider invoke() {
                return new PermissionsProvider((FilteringPermissionsStorage) this.f40679e.m39282b(Reflection.m34216b(FilteringPermissionsStorage.class), null), (AppsProvider) this.f40679e.m39282b(Reflection.m34216b(AppsProvider.class), null), (Bus) this.f40679e.m39282b(Reflection.m34216b(Bus.class), null), (JsonSerializer2) this.f40679e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40679e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$L0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ/n;", "a", "()LJ/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class L0 extends Lambda implements InterfaceC10177a<MagiskHelper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40680e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L0(C10450g c10450g) {
                super(0);
                this.f40680e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MagiskHelper invoke() {
                return new MagiskHelperImpl(this.f40680e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$L1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr0/g;", "a", "()Lr0/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class L1 extends Lambda implements InterfaceC10177a<FlmPresetMaterializer> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40681e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L1(C10450g c10450g) {
                super(0);
                this.f40681e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmPresetMaterializer invoke() {
                return new BundledFlmPresetMaterializer(this.f40681e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$M */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LK0/a;", "a", "()LK0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class M extends Lambda implements InterfaceC10177a<PlusManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40682e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40682e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManager invoke() {
                return new PlusManagerImpl((PlusSettingsStorage) this.f40682e.m39282b(Reflection.m34216b(PlusSettingsStorage.class), null), (PlusManagerBackendSupporter) this.f40682e.m39282b(Reflection.m34216b(PlusManagerBackendSupporter.class), null), (PlusManagerNotificationAssistant) this.f40682e.m39282b(Reflection.m34216b(PlusManagerNotificationAssistant.class), null), (EventsManager) this.f40682e.m39282b(Reflection.m34216b(EventsManager.class), null), (Bus) this.f40682e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40682e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$M0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/a;", "a", "()LE1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class M0 extends Lambda implements InterfaceC10177a<AutomationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40683e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40683e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationSettingsStorage invoke() {
                return new AutomationSettingsStorageImpl((PreferencesAdapter) this.f40683e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$M1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr0/a;", "a", "()Lr0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class M1 extends Lambda implements InterfaceC10177a<AppMigrationAdapterFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40684e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40685i;

            /* JADX INFO: renamed from: v1.d$c$M1$a */
            /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lf3/e;", "configuration", "Lf3/d;", "a", "(Lf3/e;)Lf3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<FlmConfigurationFactory, FlmAdapters> {

                /* JADX INFO: renamed from: e */
                public static final a f40686e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FlmAdapters invoke(FlmConfigurationFactory configuration) {
                    Intrinsics3.m34267g(configuration, "configuration");
                    return FlmAdapters.INSTANCE.m28157a(configuration);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M1(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40684e = dIDependencyBundle;
                this.f40685i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppMigrationAdapterFactory invoke() {
                return new LiveAppMigrationAdapterFactory((InterfaceC9676g) this.f40684e.m39282b(Reflection.m34216b(InterfaceC9676g.class), null), this.f40685i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FlmPlatformEnvironment) this.f40684e.m39282b(Reflection.m34216b(FlmPlatformEnvironment.class), null), (FlmPresetMaterializer) this.f40684e.m39282b(Reflection.m34216b(FlmPresetMaterializer.class), null), a.f40686e);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$N */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LO0/a;", "a", "()LO0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class N extends Lambda implements InterfaceC10177a<PrivateBrowserManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40687e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40688i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40687e = c10450g;
                this.f40688i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserManager invoke() {
                return new PrivateBrowserManagerImpl(this.f40687e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (PrivateBrowserSettingsStorage) this.f40688i.m39282b(Reflection.m34216b(PrivateBrowserSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$N0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/c;", "a", "()LE1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class N0 extends Lambda implements InterfaceC10177a<ConflictCaseSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40689e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40689e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConflictCaseSettingsStorage invoke() {
                return new ConflictCaseSettingsStorageImpl((PreferencesAdapter) this.f40689e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$N1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL/h;", "a", "()LL/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class N1 extends Lambda implements InterfaceC10177a<ImpExMigrationManagerFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40690e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40690e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExMigrationManagerFactory invoke() {
                return new ImpExMigrationManagerFactoryImpl((Bus) this.f40690e.m39282b(Reflection.m34216b(Bus.class), null), (IpcLocker) this.f40690e.m39282b(Reflection.m34216b(IpcLocker.class), null), (C9679j) this.f40690e.m39282b(Reflection.m34216b(C9679j.class), null), (AppTimelineProvider) this.f40690e.m39282b(Reflection.m34216b(AppTimelineProvider.class), null), (Threading) this.f40690e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$O */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lw3/l;", "a", "()Lw3/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class O extends Lambda implements InterfaceC10177a<PrivateDnsWatcher2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40691e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O(C10450g c10450g) {
                super(0);
                this.f40691e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateDnsWatcher2 invoke() {
                return new PrivateDnsWatcherImpl(this.f40691e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$O0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/v;", "a", "()LE1/v;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class O0 extends Lambda implements InterfaceC10177a<FirewallSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40692e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40692e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallSettingsStorage invoke() {
                return new FirewallSettingsStorageImpl((PreferencesAdapter) this.f40692e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40692e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$O1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lx5/c;", "a", "()Lx5/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class O1 extends Lambda implements InterfaceC10177a<BuildAuthenticity> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40693e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O1(C10450g c10450g) {
                super(0);
                this.f40693e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BuildAuthenticity invoke() {
                return new DexChecksumBuildAuthenticity(this.f40693e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), "/serial.txt");
            }
        }

        /* JADX INFO: renamed from: v1.d$c$P */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lw3/f;", "a", "()Lw3/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class P extends Lambda implements InterfaceC10177a<PrivateDnsConflictManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40694e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40694e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateDnsConflictManager invoke() {
                return new PrivateDnsConflictManagerImpl((PrivateDnsWatcher2) this.f40694e.m39282b(Reflection.m34216b(PrivateDnsWatcher2.class), null), (ProtectionManager) this.f40694e.m39282b(Reflection.m34216b(ProtectionManager.class), null), (ProtectionSettingsManager) this.f40694e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), new PrivateDnsConflictNotificationPresenter((NotificationManager) this.f40694e.m39282b(Reflection.m34216b(NotificationManager.class), null)), (Bus) this.f40694e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40694e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$P0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/B;", "a", "()LE1/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class P0 extends Lambda implements InterfaceC10177a<HttpsFilteringSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40695e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f40696i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P0(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f40695e = dIDependencyBundle;
                this.f40696i = baseRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringSettingsStorage invoke() {
                return new HttpsFilteringSettingsStorageImpl((PreferencesAdapter) this.f40695e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), this.f40696i.m38831H(this.f40695e, "encrypted-certificates"), (JsonSerializer2) this.f40695e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$P1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo/a;", "a", "()Lo/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class P1 extends Lambda implements InterfaceC10177a<AndroidPermissionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40697e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P1(C10450g c10450g) {
                super(0);
                this.f40697e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AndroidPermissionManager invoke() {
                return new AndroidPermissionManagerImpl(this.f40697e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Q */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT0/c;", "a", "()LT0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Q extends Lambda implements InterfaceC10177a<PauseAutoResumeTrigger> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40698e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40699i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40698e = c10450g;
                this.f40699i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PauseAutoResumeTrigger invoke() {
                return new PauseAutoResumeTrigger(this.f40698e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (DeviceScreenStateAssistant) this.f40699i.m39282b(Reflection.m34216b(DeviceScreenStateAssistant.class), null), (Bus) this.f40699i.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40699i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Q0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/p;", "a", "()LE1/p;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Q0 extends Lambda implements InterfaceC10177a<FilteringPermissionsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40700e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40700e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringPermissionsStorage invoke() {
                return new FilteringPermissionsStorageImpl((PreferencesAdapter) this.f40700e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40700e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Q1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager;", "a", "()Lcom/adguard/android/management/ApplicationLifecycleManager;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Q1 extends Lambda implements InterfaceC10177a<ApplicationLifecycleManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40701e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40701e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationLifecycleManager invoke() {
                return new ApplicationLifecycleManager((Bus) this.f40701e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40701e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$R */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/h;", "a", "()LD1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class R extends Lambda implements InterfaceC10177a<Links> {

            /* JADX INFO: renamed from: e */
            public static final R f40702e = new R();

            public R() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Links invoke() {
                return new DefaultLinks();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$R0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/D;", "a", "()LE1/D;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class R0 extends Lambda implements InterfaceC10177a<IntegrationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40703e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40703e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IntegrationSettingsStorage invoke() {
                return new IntegrationSettingsStorageImpl((PreferencesAdapter) this.f40703e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$R1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Li/d;", "a", "()Li/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class R1 extends Lambda implements InterfaceC10177a<ApplicationUpdateManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40704e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40705i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40704e = c10450g;
                this.f40705i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationUpdateManager invoke() {
                return new ApplicationUpdateManager(this.f40704e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Links) this.f40705i.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40705i.m39282b(Reflection.m34216b(SettingsManager.class), null), (NotificationManager) this.f40705i.m39282b(Reflection.m34216b(NotificationManager.class), null), (Configurations) this.f40705i.m39282b(Reflection.m34216b(Configurations.class), null), (Localization) this.f40705i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40705i.m39282b(Reflection.m34216b(Bus.class), null), (HttpClient) this.f40705i.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40705i.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40705i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$S */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo0/a;", "a", "()Lo0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class S extends Lambda implements InterfaceC10177a<ProcessInfoProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40706e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S(C10450g c10450g) {
                super(0);
                this.f40706e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessInfoProvider invoke() {
                return new ProcessInfoProvider(this.f40706e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$S0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD/d;", "a", "()LD/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class S0 extends Lambda implements InterfaceC10177a<FilteringDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final S0 f40707e = new S0();

            public S0() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringDataResolver invoke() {
                return new FilteringDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$S1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/a;", "a", "()Lh/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class S1 extends Lambda implements InterfaceC10177a<ApplicationExitManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40708e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40708e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationExitManager invoke() {
                return new ApplicationExitManagerImpl((BatteryManager) this.f40708e.m39282b(Reflection.m34216b(BatteryManager.class), null), (ProtectionManager) this.f40708e.m39282b(Reflection.m34216b(ProtectionManager.class), null), (StatisticsManager) this.f40708e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (FilteringLogManager) this.f40708e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (NotificationManager) this.f40708e.m39282b(Reflection.m34216b(NotificationManager.class), null), (Threading) this.f40708e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$T */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ0/a;", "a", "()LQ0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class T extends Lambda implements InterfaceC10177a<ProcessManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40709e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T(C10450g c10450g) {
                super(0);
                this.f40709e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessManager invoke() {
                return new ProcessManagerImpl(this.f40709e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$T0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/F;", "a", "()LE1/F;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class T0 extends Lambda implements InterfaceC10177a<LocalizationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40710e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40710e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocalizationSettingsStorage invoke() {
                return new LocalizationSettingsStorageImpl((PreferencesAdapter) this.f40710e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40710e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$T1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/d;", "a", "()Lh/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class T1 extends Lambda implements InterfaceC10177a<AppsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40711e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40712i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40711e = c10450g;
                this.f40712i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppsProvider invoke() {
                return new AppsProvider(this.f40711e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (MemCache) this.f40712i.m39282b(Reflection.m34216b(MemCache.class), null), (Bus) this.f40712i.m39282b(Reflection.m34216b(Bus.class), null), (LocalizedContextProvider) this.f40712i.m39282b(Reflection.m34216b(LocaleSwitchAssistant3.class), null), (Threading) this.f40712i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$U */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LR0/b;", "a", "()LR0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class U extends Lambda implements InterfaceC10177a<PromotionCampaignFactory> {

            /* JADX INFO: renamed from: e */
            public static final U f40713e = new U();

            public U() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromotionCampaignFactory invoke() {
                return new PromotionCampaignFactory();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$U0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/J;", "a", "()LE1/J;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class U0 extends Lambda implements InterfaceC10177a<OutboundProxySettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40714e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40714e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxySettingsStorage invoke() {
                return new OutboundProxySettingsStorageImpl((PreferencesAdapter) this.f40714e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40714e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$U1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/l;", "a", "()Lh/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class U1 extends Lambda implements InterfaceC10177a<ManagedAppsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40715e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40715e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ManagedAppsProvider invoke() {
                return (ManagedAppsProvider) this.f40715e.m39282b(Reflection.m34216b(AppsProvider.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$V */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LR0/c;", "a", "()LR0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class V extends Lambda implements InterfaceC10177a<PromotionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40716e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40716e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromotionManager invoke() {
                return new PromotionManagerImpl((Links) this.f40716e.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40716e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Configurations) this.f40716e.m39282b(Reflection.m34216b(Configurations.class), null), (Localization) this.f40716e.m39282b(Reflection.m34216b(Localization.class), null), (PromotionCampaignFactory) this.f40716e.m39282b(Reflection.m34216b(PromotionCampaignFactory.class), null), (HttpClient) this.f40716e.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40716e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$V0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/P;", "a", "()LE1/P;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class V0 extends Lambda implements InterfaceC10177a<ProtectionSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40717e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40717e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsStorage invoke() {
                return new ProtectionSettingsStorageImpl((PreferencesAdapter) this.f40717e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40717e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (InterfaceC9494c) this.f40717e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$V1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/a;", "a", "()LD1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class V1 extends Lambda implements InterfaceC10177a<Configurations> {

            /* JADX INFO: renamed from: e */
            public static final V1 f40718e = new V1();

            public V1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configurations invoke() {
                return new DefaultConfigurations();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$W */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT0/g;", "a", "()LT0/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class W extends Lambda implements InterfaceC10177a<ProtectionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40719e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40720i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40719e = dIDependencyBundle;
                this.f40720i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionManager invoke() {
                return new ProtectionManager((Localization) this.f40719e.m39282b(Reflection.m34216b(Localization.class), null), this.f40720i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f40719e.m39282b(Reflection.m34216b(Configurations.class), null), (ProcessInfoProvider) this.f40719e.m39282b(Reflection.m34216b(ProcessInfoProvider.class), null), (FilteringManager) this.f40719e.m39282b(Reflection.m34216b(FilteringManager.class), null), (HttpsFilteringManager) this.f40719e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (DnsFilteringManager) this.f40719e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (DevSettingsManager) this.f40719e.m39282b(Reflection.m34216b(DevSettingsManager.class), null), (OutboundProxyManager) this.f40719e.m39282b(Reflection.m34216b(OutboundProxyManager.class), null), (AppsProvider) this.f40719e.m39282b(Reflection.m34216b(AppsProvider.class), null), (NotificationManager) this.f40719e.m39282b(Reflection.m34216b(NotificationManager.class), null), (FilteringLogManager) this.f40719e.m39282b(Reflection.m34216b(FilteringLogManager.class), null), (StatisticsManager) this.f40719e.m39282b(Reflection.m34216b(StatisticsManager.class), null), (FirewallManager) this.f40719e.m39282b(Reflection.m34216b(FirewallManager.class), null), (ExtensionsManager) this.f40719e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (SettingsManager) this.f40719e.m39282b(Reflection.m34216b(SettingsManager.class), null), (ProtectionSettingsManager) this.f40719e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (VpnSettingsManager) this.f40719e.m39282b(Reflection.m34216b(VpnSettingsManager.class), null), (PlusManager) this.f40719e.m39282b(Reflection.m34216b(PlusManager.class), null), (AutomationManager) this.f40719e.m39282b(Reflection.m34216b(AutomationManager.class), null), (IntegrationManager) this.f40719e.m39282b(Reflection.m34216b(IntegrationManager.class), null), (RoutingManager) this.f40719e.m39282b(Reflection.m34216b(RoutingManager.class), null), (BatteryManager) this.f40719e.m39282b(Reflection.m34216b(BatteryManager.class), null), (BrowsersManager) this.f40719e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (Bus) this.f40719e.m39282b(Reflection.m34216b(Bus.class), null), (PauseAutoResumeTrigger) this.f40719e.m39282b(Reflection.m34216b(PauseAutoResumeTrigger.class), null), (VpnSocketProtectorHolder) this.f40719e.m39282b(Reflection.m34216b(VpnSocketProtectorHolder.class), null), (InterfaceC9980a) this.f40719e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (JsonSerializer2) this.f40719e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40719e.m39282b(Reflection.m34216b(Threading.class), null), (ConnectionIdFinderHolder) this.f40719e.m39282b(Reflection.m34216b(ConnectionIdFinderHolder.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$W0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/S;", "a", "()LE1/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class W0 extends Lambda implements InterfaceC10177a<SamsungPaySettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40721e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40721e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPaySettingsStorage invoke() {
                return new SamsungPaySettingsStorageImpl((PreferencesAdapter) this.f40721e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$W1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj/a;", "a", "()Lj/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class W1 extends Lambda implements InterfaceC10177a<ApplySettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40722e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40722e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplySettingsManager invoke() {
                return new ApplySettingsManager((DnsFilteringManager) this.f40722e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (FilteringManager) this.f40722e.m39282b(Reflection.m34216b(FilteringManager.class), null), (PlusManager) this.f40722e.m39282b(Reflection.m34216b(PlusManager.class), null), (DistributionManager) this.f40722e.m39282b(Reflection.m34216b(DistributionManager.class), null), (JsonSerializer2) this.f40722e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$X */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln0/e;", "a", "()Ln0/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class X extends Lambda implements InterfaceC10177a<ProtectionRestartDecision> {

            /* JADX INFO: renamed from: e */
            public static final X f40723e = new X();

            public X() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionRestartDecision invoke() {
                return new DefaultProtectionRestartDecision();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$X0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/n;", "a", "()LE1/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class X0 extends Lambda implements InterfaceC10177a<ExtensionsSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40724e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40724e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsSettingsStorage invoke() {
                return new ExtensionsSettingsStorageImpl((PreferencesAdapter) this.f40724e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40724e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (InterfaceC9494c) this.f40724e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$X1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm/b;", "a", "()Lm/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class X1 extends Lambda implements InterfaceC10177a<AutomationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40725e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40726i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40725e = c10450g;
                this.f40726i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationManager invoke() {
                return new AutomationManagerImpl(this.f40725e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f40726i.m39282b(Reflection.m34216b(NotificationManager.class), null), (AutomationSettingsStorage) this.f40726i.m39282b(Reflection.m34216b(AutomationSettingsStorage.class), null), (Threading) this.f40726i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Y */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT0/h;", "a", "()LT0/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Y extends Lambda implements InterfaceC10177a<ProtectionStarter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40727e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40727e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionStarter invoke() {
                return (ProtectionStarter) this.f40727e.m39282b(Reflection.m34216b(ProtectionManager.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Y0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/r;", "a", "()LE1/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Y0 extends Lambda implements InterfaceC10177a<FilteringSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40728e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40728e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringSettingsStorage invoke() {
                return new FilteringSettingsStorageImpl((PreferencesAdapter) this.f40728e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Y1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp/a;", "a", "()Lp/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Y1 extends Lambda implements InterfaceC10177a<BatteryManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40729e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40730i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y1(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40729e = c10450g;
                this.f40730i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BatteryManager invoke() {
                return new BatteryManager(this.f40729e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (BatteryStatisticsStorage) this.f40730i.m39282b(Reflection.m34216b(BatteryStatisticsStorage.class), null), (ApplicationLifecycleManager) this.f40730i.m39282b(Reflection.m34216b(ApplicationLifecycleManager.class), null), (ConnectivityManager) this.f40730i.m39282b(Reflection.m34216b(ConnectivityManager.class), null), (Bus) this.f40730i.m39282b(Reflection.m34216b(Bus.class), null), (HttpDataUsage2) this.f40730i.m39282b(Reflection.m34216b(HttpDataUsage2.class), null), (Threading) this.f40730i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Z */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LY0/d;", "a", "()LY0/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Z extends Lambda implements InterfaceC10177a<ProtectionSettingsManagerAssistant> {

            /* JADX INFO: renamed from: e */
            public static final Z f40731e = new Z();

            public Z() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsManagerAssistant invoke() {
                return new ProtectionSettingsManagerAssistantImpl();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Z0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/t;", "a", "()LE1/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Z0 extends Lambda implements InterfaceC10177a<FiltersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40732e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Z0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40732e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersStorage invoke() {
                return new FiltersStorageImpl((PreferencesAdapter) this.f40732e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40732e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$Z1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr/a;", "a", "()Lr/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Z1 extends Lambda implements InterfaceC10177a<BrowsersManager> {

            /* JADX INFO: renamed from: e */
            public static final Z1 f40733e = new Z1();

            public Z1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrowsersManager invoke() {
                return new BrowsersManager();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$a, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG3/a;", "a", "()LG3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12060a extends Lambda implements InterfaceC10177a<DeviceScreenStateAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40734e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40735i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12060a(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40734e = c10450g;
                this.f40735i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeviceScreenStateAssistant invoke() {
                return new DeviceScreenStateAssistant(this.f40734e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f40735i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$a0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LY0/c;", "a", "()LY0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12061a0 extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40736e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12061a0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40736e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsManager invoke() {
                return new ProtectionSettingsManagerImpl((ProtectionSettingsStorage) this.f40736e.m39282b(Reflection.m34216b(ProtectionSettingsStorage.class), null), (SettingsManager) this.f40736e.m39282b(Reflection.m34216b(SettingsManager.class), null), (ProtectionSettingsManagerAssistant) this.f40736e.m39282b(Reflection.m34216b(ProtectionSettingsManagerAssistant.class), null), (Bus) this.f40736e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40736e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$a1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/l;", "a", "()LE1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12062a1 extends Lambda implements InterfaceC10177a<DnsSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40737e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12062a1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40737e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsSettingsStorage invoke() {
                return new DnsSettingsStorageImpl((PreferencesAdapter) this.f40737e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40737e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$a2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ls/b;", "a", "()Ls/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a2 extends Lambda implements InterfaceC10177a<ConflictCaseManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40738e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40739i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a2(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40738e = c10450g;
                this.f40739i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConflictCaseManager invoke() {
                return new ConflictCaseManagerImpl(this.f40738e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f40739i.m39282b(Reflection.m34216b(NotificationManager.class), null), (AppsProvider) this.f40739i.m39282b(Reflection.m34216b(AppsProvider.class), null), (ConflictCaseSettingsStorage) this.f40739i.m39282b(Reflection.m34216b(ConflictCaseSettingsStorage.class), null), (Links) this.f40739i.m39282b(Reflection.m34216b(Links.class), null), (ProtectionSettingsManager) this.f40739i.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (Localization) this.f40739i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40739i.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40739i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lx/a;", "a", "()Lx/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12063b extends Lambda implements InterfaceC10177a<DistributionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40740e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12063b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40740e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DistributionManager invoke() {
                return new DistributionManagerImpl((DistributionSettingsStorage) this.f40740e.m39282b(Reflection.m34216b(DistributionSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$b0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Li1/h;", "a", "()Li1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12064b0 extends Lambda implements InterfaceC10177a<RoutingManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40741e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12064b0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40741e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoutingManager invoke() {
                return new RoutingManager((InterfaceC9980a) this.f40741e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$b1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/i;", "a", "()LE1/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12065b1 extends Lambda implements InterfaceC10177a<DnsFiltersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40742e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12065b1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40742e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFiltersStorage invoke() {
                return new DnsFiltersStorageImpl((PreferencesAdapter) this.f40742e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40742e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$b2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF3/e;", "a", "()LF3/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b2 extends Lambda implements InterfaceC10177a<ConnectivityManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40743e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40744i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b2(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40743e = c10450g;
                this.f40744i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectivityManager invoke() {
                return new ConnectivityManager(this.f40743e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f40744i.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40744i.m39282b(Reflection.m34216b(Threading.class), null), null, 8, null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LH3/d;", "a", "()LH3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11706c extends Lambda implements InterfaceC10177a<DnsServersManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40745e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11706c(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40745e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsServersManager invoke() {
                return new DnsServersManager((DnsServersStorage) this.f40745e.m39282b(Reflection.m34216b(DnsServersStorage.class), null), (DnsValidator) this.f40745e.m39282b(Reflection.m34216b(DnsValidator.class), null), (Threading) this.f40745e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$c0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD/i;", "a", "()LD/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12066c0 extends Lambda implements InterfaceC10177a<InitialSafeBrowsingUpdateAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40746e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12066c0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40746e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InitialSafeBrowsingUpdateAssistant invoke() {
                return new InitialSafeBrowsingUpdateAssistantImpl((UpdateManager2) this.f40746e.m39282b(Reflection.m34216b(UpdateManager2.class), null), (Bus) this.f40746e.m39282b(Reflection.m34216b(Bus.class), null), (SettingsManager) this.f40746e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Threading) this.f40746e.m39282b(Reflection.m34216b(Threading.class), null), false, 16, null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$c1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/e;", "a", "()LD1/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12067c1 extends Lambda implements InterfaceC10177a<DnsProvidersSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40747e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12067c1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40747e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsProvidersSource invoke() {
                return new PresetDnsProvidersSource((DnsServersDataResolver) this.f40747e.m39282b(Reflection.m34216b(DnsServersDataResolver.class), null), (JsonSerializer2) this.f40747e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$c2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF3/h;", "a", "()LF3/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c2 extends Lambda implements InterfaceC10177a<ConnectivityStateProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40748e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c2(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40748e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectivityStateProvider invoke() {
                return (ConnectivityStateProvider) this.f40748e.m39282b(Reflection.m34216b(ConnectivityManager.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly/c;", "a", "()Ly/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12068d extends Lambda implements InterfaceC10177a<DnsFilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40749e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40750i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12068d(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40749e = c10450g;
                this.f40750i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilteringManager invoke() {
                return new DnsFilteringManagerImpl(this.f40749e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (DnsSettingsStorage) this.f40750i.m39282b(Reflection.m34216b(DnsSettingsStorage.class), null), (DnsFiltersStorage) this.f40750i.m39282b(Reflection.m34216b(DnsFiltersStorage.class), null), (DnsServersStorage) this.f40750i.m39282b(Reflection.m34216b(DnsServersStorage.class), null), (AutomationManager) this.f40750i.m39282b(Reflection.m34216b(AutomationManager.class), null), (Localization) this.f40750i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40750i.m39282b(Reflection.m34216b(Bus.class), null), (DnsServersManager) this.f40750i.m39282b(Reflection.m34216b(DnsServersManager.class), null), (FlmFilterCrudDelegate) this.f40750i.m39282b(Reflection.m34216b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f40750i.m39282b(Reflection.m34216b(FlmUpdateDelegate.class), null), (LocalVpnRoutingProvider) this.f40750i.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (DnsValidator) this.f40750i.m39282b(Reflection.m34216b(DnsValidator.class), null), (Threading) this.f40750i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$d0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LZ0/a;", "a", "()LZ0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12069d0 extends Lambda implements InterfaceC10177a<SamsungPayManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40751e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40752i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12069d0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40751e = c10450g;
                this.f40752i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPayManager invoke() {
                return new SamsungPayManagerImpl(this.f40751e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPaySettingsStorage) this.f40752i.m39282b(Reflection.m34216b(SamsungPaySettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$d1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj1/a;", "a", "()Lj1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12070d1 extends Lambda implements InterfaceC10177a<UiSettingsDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final C12070d1 f40753e = new C12070d1();

            public C12070d1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsDataResolver invoke() {
                return new UiSettingsDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$d2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lu/a;", "a", "()Lu/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d2 extends Lambda implements InterfaceC10177a<CrashReportingManager2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40754e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40755i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d2(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40754e = dIDependencyBundle;
                this.f40755i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CrashReportingManager2 invoke() {
                return new CrashReportingManager2(new CrashReportingManagerStorageImpl((DevSettingsStorage) this.f40754e.m39282b(Reflection.m34216b(DevSettingsStorage.class), null), (SettingsManager) this.f40754e.m39282b(Reflection.m34216b(SettingsManager.class), null), (Configurations) this.f40754e.m39282b(Reflection.m34216b(Configurations.class), null), (InterfaceC9929a) this.f40754e.m39282b(Reflection.m34216b(InterfaceC9929a.class), null)), new SentryApiImpl(this.f40755i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String()), this.f40755i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f40754e.m39282b(Reflection.m34216b(Bus.class), null), (Configurations) this.f40754e.m39282b(Reflection.m34216b(Configurations.class), null), (BuildAuthenticity) this.f40754e.m39282b(Reflection.m34216b(BuildAuthenticity.class), null), (Threading) this.f40754e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LK3/b;", "a", "()LK3/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12071e extends Lambda implements InterfaceC10177a<ExperimentManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40756e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12071e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40756e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentManager invoke() {
                return new ExperimentManager((ExperimentSlotConfig) this.f40756e.m39282b(Reflection.m34216b(ExperimentSlotConfig.class), null), (ExperimentStorage) this.f40756e.m39282b(Reflection.m34216b(ExperimentStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$e0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"La1/a;", "a", "()La1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12072e0 extends Lambda implements InterfaceC10177a<SettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40757e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12072e0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40757e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsManager invoke() {
                return new SettingsManagerImpl((GeneralSettingsStorage) this.f40757e.m39282b(Reflection.m34216b(GeneralSettingsStorage.class), null), (Configurations) this.f40757e.m39282b(Reflection.m34216b(Configurations.class), null), (DistributionManager) this.f40757e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Localization) this.f40757e.m39282b(Reflection.m34216b(Localization.class), null), (ResolveApplicationId) this.f40757e.m39282b(Reflection.m34216b(ResolveApplicationId.class), null), (BuildAuthenticity) this.f40757e.m39282b(Reflection.m34216b(BuildAuthenticity.class), null), (JsonSerializer2) this.f40757e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$e1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/f;", "a", "()LD1/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12073e1 extends Lambda implements InterfaceC10177a<FilterLocalizationsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40758e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12073e1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40758e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterLocalizationsSource invoke() {
                return new PresetFilterLocalizationsSource((JsonSerializer2) this.f40758e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$e2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lw/a;", "a", "()Lw/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e2 extends Lambda implements InterfaceC10177a<DeviceManager> {

            /* JADX INFO: renamed from: e */
            public static final e2 f40759e = new e2();

            public e2() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeviceManager invoke() {
                return new DeviceManager();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LB/b;", "a", "()LB/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12074f extends Lambda implements InterfaceC10177a<ProtectionExperiment> {

            /* JADX INFO: renamed from: e */
            public static final C12074f f40760e = new C12074f();

            public C12074f() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionExperiment invoke() {
                return new ProtectionExperiment();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$f0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/n;", "a", "()Lc1/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12075f0 extends Lambda implements InterfaceC10177a<StatisticsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40761e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12075f0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40761e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsManager invoke() {
                return new StatisticsManager((ConnectivityManager) this.f40761e.m39282b(Reflection.m34216b(ConnectivityManager.class), null), (BrowsersManager) this.f40761e.m39282b(Reflection.m34216b(BrowsersManager.class), null), (StatisticsStorage) this.f40761e.m39282b(Reflection.m34216b(StatisticsStorage.class), null), (StatisticsDataResolver) this.f40761e.m39282b(Reflection.m34216b(StatisticsDataResolver.class), null), (Links) this.f40761e.m39282b(Reflection.m34216b(Links.class), null), (DatabaseAdapter) this.f40761e.m39282b(Reflection.m34216b(DatabaseAdapter.class), null), (CompaniesDataProvider) this.f40761e.m39282b(Reflection.m34216b(CompaniesDataProvider.class), null), (Localization) this.f40761e.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40761e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40761e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$f1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/d;", "a", "()LD1/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12076f1 extends Lambda implements InterfaceC10177a<DnsFilterLocalizationsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40762e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12076f1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40762e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilterLocalizationsSource invoke() {
                return new PresetDnsFilterLocalizationsSource((JsonSerializer2) this.f40762e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$f2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lv/a;", "a", "()Lv/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f2 extends Lambda implements InterfaceC10177a<DevSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40763e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f2(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40763e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DevSettingsManager invoke() {
                return new DevSettingsManager((DevSettingsStorage) this.f40763e.m39282b(Reflection.m34216b(DevSettingsStorage.class), null), (Configurations) this.f40763e.m39282b(Reflection.m34216b(Configurations.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LB/a;", "a", "()LB/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12077g extends Lambda implements InterfaceC10177a<HomeBasicLevelExperiment> {

            /* JADX INFO: renamed from: e */
            public static final C12077g f40764e = new C12077g();

            public C12077g() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeBasicLevelExperiment invoke() {
                return new HomeBasicLevelExperiment();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$g0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager;", "a", "()Lcom/adguard/android/management/SupportManager;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12078g0 extends Lambda implements InterfaceC10177a<SupportManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40765e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40766i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12078g0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40765e = c10450g;
                this.f40766i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportManager invoke() {
                return new SupportManager(this.f40765e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Links) this.f40766i.m39282b(Reflection.m34216b(Links.class), null), (SupportFeedbackStorage) this.f40766i.m39282b(Reflection.m34216b(SupportFeedbackStorage.class), null), (SettingsManager) this.f40766i.m39282b(Reflection.m34216b(SettingsManager.class), null), (LogDataManager) this.f40766i.m39282b(Reflection.m34216b(LogDataManager.class), null), (Configurations) this.f40766i.m39282b(Reflection.m34216b(Configurations.class), null), (Localization) this.f40766i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40766i.m39282b(Reflection.m34216b(Bus.class), null), (HttpClient) this.f40766i.m39282b(Reflection.m34216b(HttpClient.class), null), (Threading) this.f40766i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$g1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LH3/f;", "a", "()LH3/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12079g1 extends Lambda implements InterfaceC10177a<DnsServersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40767e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12079g1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40767e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsServersStorage invoke() {
                return new DnsServersSettingsStorageImpl((PreferencesAdapter) this.f40767e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40767e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (DnsProvidersSource) this.f40767e.m39282b(Reflection.m34216b(DnsProvidersSource.class), null), (DnsServersDataResolver) this.f40767e.m39282b(Reflection.m34216b(DnsServersDataResolver.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$g2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh4/a;", "a", "()Lh4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g2 extends Lambda implements InterfaceC10177a<DatabaseAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseInfo f40768e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40769i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g2(DatabaseInfo databaseInfo, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40768e = databaseInfo;
                this.f40769i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DatabaseAdapter invoke() {
                DatabaseAdapterImpl databaseAdapterImpl = new DatabaseAdapterImpl(this.f40768e, (InterfaceC9494c) this.f40769i.m39282b(Reflection.m34216b(InterfaceC9494c.class), null), (SystemCallConfiguration) this.f40769i.m39282b(Reflection.m34216b(SystemCallConfiguration.class), null), (Threading) this.f40769i.m39282b(Reflection.m34216b(Threading.class), null));
                CompaniesDataProvider companiesDataProvider = (CompaniesDataProvider) this.f40769i.m39282b(Reflection.m34216b(CompaniesDataProvider.class), null);
                return new DatabaseAdapterInitDecorator(databaseAdapterImpl, companiesDataProvider.m40623f(), companiesDataProvider.m40624g(), (Threading) this.f40769i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LK3/c;", "a", "()LK3/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12080h extends Lambda implements InterfaceC10177a<ExperimentSlotConfig> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40770e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12080h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40770e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentSlotConfig invoke() {
                return new ExperimentSlotConfig(null, (ProductExperiment) this.f40770e.m39282b(Reflection.m34216b(ProtectionExperiment.class), null), (ProductExperiment) this.f40770e.m39282b(Reflection.m34216b(HomeBasicLevelExperiment.class), null), 5);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$h0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj1/c;", "a", "()Lj1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12081h0 extends Lambda implements InterfaceC10177a<UiSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40771e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12081h0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40771e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsManager invoke() {
                return new UiSettingsManagerImpl((UiSettingsStorage) this.f40771e.m39282b(Reflection.m34216b(UiSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$h1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/Y;", "a", "()LE1/Y;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12082h1 extends Lambda implements InterfaceC10177a<VpnServiceSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40772e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12082h1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40772e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnServiceSettingsStorage invoke() {
                return new VpnServiceSettingsStorageImpl((PreferencesAdapter) this.f40772e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LK3/e;", "a", "()LK3/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12083i extends Lambda implements InterfaceC10177a<ExperimentStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40773e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12083i(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40773e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentStorage invoke() {
                return new ExperimentStorageImpl((PreferencesAdapter) this.f40773e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$i0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI/a;", "a", "()LI/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12084i0 extends Lambda implements InterfaceC10177a<HomeStoryCardsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40774e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12084i0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40774e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeStoryCardsManager invoke() {
                return new HomeStoryCardsManagerImpl((HomeStoryCardsStorage) this.f40774e.m39282b(Reflection.m34216b(HomeStoryCardsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$i1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/W;", "a", "()LE1/W;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12085i1 extends Lambda implements InterfaceC10177a<UiSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40775e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12085i1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40775e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsStorage invoke() {
                return new UiSettingsStorageImpl((PreferencesAdapter) this.f40775e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40775e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ3/t;", "a", "()LJ3/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12086j extends Lambda implements InterfaceC10177a<EventsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40776e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12086j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40776e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsManager invoke() {
                return new EventsManagerImpl((EventsPropertiesProvider) this.f40776e.m39282b(Reflection.m34216b(EventsPropertiesProvider.class), null), (EventsDataSource) this.f40776e.m39282b(Reflection.m34216b(EventsDataSource.class), null), (EventsSender) this.f40776e.m39282b(Reflection.m34216b(EventsSender.class), null), (Threading) this.f40776e.m39282b(Reflection.m34216b(Threading.class), null), (ExperimentSource) this.f40776e.m39282b(Reflection.m34216b(ExperimentManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$j0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr0/i;", "a", "()Lr0/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12087j0 extends Lambda implements InterfaceC10177a<MigrationOutcomeKeeper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40777e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f40778i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C10450g f40779j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12087j0(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator, C10450g c10450g) {
                super(0);
                this.f40777e = dIDependencyBundle;
                this.f40778i = baseRespawnConfigurator;
                this.f40779j = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MigrationOutcomeKeeper invoke() {
                return new MigrationOutcomeKeeperImpl(((InterfaceC9676g) this.f40777e.m39282b(Reflection.m34216b(InterfaceC9676g.class), null)).mo9080e(new AbstractC9808c.a(this.f40778i.getRequisite().getPrefsName(), this.f40779j.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String())));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$j1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/z;", "a", "()LE1/z;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12088j1 extends Lambda implements InterfaceC10177a<HomeStoryCardsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40780e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12088j1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40780e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeStoryCardsStorage invoke() {
                return new HomeStoryCardsStorageImpl((PreferencesAdapter) this.f40780e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40780e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE5/a;", "a", "()LE5/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12089k extends Lambda implements InterfaceC10177a<C0477a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40781e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12089k(C10450g c10450g) {
                super(0);
                this.f40781e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C0477a invoke() {
                return new C0477a(this.f40781e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$k0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lk1/d;", "a", "()Lk1/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12090k0 extends Lambda implements InterfaceC10177a<UpdateManager2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40782e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12090k0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40782e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdateManager2 invoke() {
                return new UpdateManager2((Bus) this.f40782e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40782e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$k1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/N;", "a", "()LE1/N;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12091k1 extends Lambda implements InterfaceC10177a<PrivateBrowserSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40783e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12091k1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40783e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserSettingsStorage invoke() {
                return new PrivateBrowserSettingsStorageImpl((PreferencesAdapter) this.f40783e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$l, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC/d;", "a", "()LC/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12092l extends Lambda implements InterfaceC10177a<ExtensionsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40784e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40785i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12092l(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40784e = c10450g;
                this.f40785i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsManager invoke() {
                return new ExtensionsManagerImpl(this.f40784e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (ExtensionsSettingsStorage) this.f40785i.m39282b(Reflection.m34216b(ExtensionsSettingsStorage.class), null), (ConnectivityManager) this.f40785i.m39282b(Reflection.m34216b(ConnectivityManager.class), null), (InterfaceC9980a) this.f40785i.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (Bus) this.f40785i.m39282b(Reflection.m34216b(Bus.class), null), (ImpExDataConverter) this.f40785i.m39282b(Reflection.m34216b(ImpExDataConverter.class), null), (HttpClient) this.f40785i.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40785i.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (Threading) this.f40785i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$l0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm/d;", "a", "()Lm/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12093l0 extends Lambda implements InterfaceC10177a<UpdatesAutomatableModule> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40786e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40787i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12093l0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40786e = c10450g;
                this.f40787i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdatesAutomatableModule invoke() {
                return new UpdatesAutomatableModule(this.f40786e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (UpdateManager2) this.f40787i.m39282b(Reflection.m34216b(UpdateManager2.class), null), (FilteringManager) this.f40787i.m39282b(Reflection.m34216b(FilteringManager.class), null), (AutomationManager) this.f40787i.m39282b(Reflection.m34216b(AutomationManager.class), null), (DnsFilteringManager) this.f40787i.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (ExtensionsManager) this.f40787i.m39282b(Reflection.m34216b(ExtensionsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$l1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/e;", "a", "()LE1/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12094l1 extends Lambda implements InterfaceC10177a<DevSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40788e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12094l1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40788e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DevSettingsStorage invoke() {
                return new DevSettingsStorageImpl((PreferencesAdapter) this.f40788e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$m, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG/c;", "a", "()LG/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12095m extends Lambda implements InterfaceC10177a<FilterAppsStore> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40789e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12095m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40789e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterAppsStore invoke() {
                return new FilterAppsStoreImpl((FilteringLogStorage) this.f40789e.m39282b(Reflection.m34216b(FilteringLogStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$m0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll1/a;", "a", "()Ll1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12096m0 extends Lambda implements InterfaceC10177a<VpnSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12096m0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40790e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnSettingsManager invoke() {
                return new VpnSettingsManagerImpl((VpnServiceSettingsStorage) this.f40790e.m39282b(Reflection.m34216b(VpnServiceSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$m1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/a0;", "a", "()LE1/a0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12097m1 extends Lambda implements InterfaceC10177a<WidgetSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40791e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12097m1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40791e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WidgetSettingsStorage invoke() {
                return new WidgetSettingsStorageImpl((PreferencesAdapter) this.f40791e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40791e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$n, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG/n;", "a", "()LG/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12098n extends Lambda implements InterfaceC10177a<FilteringLogManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40792e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12098n(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40792e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogManager invoke() {
                return new FilteringLogManager((FilteringLogStorage) this.f40792e.m39282b(Reflection.m34216b(FilteringLogStorage.class), null), (Bus) this.f40792e.m39282b(Reflection.m34216b(Bus.class), null), (Configurations) this.f40792e.m39282b(Reflection.m34216b(Configurations.class), null), (InterfaceC9980a) this.f40792e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (AndroidZipperFactory) this.f40792e.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null), (ManagedAppsProvider) this.f40792e.m39282b(Reflection.m34216b(ManagedAppsProvider.class), null), (JsonSerializer2) this.f40792e.m39282b(Reflection.m34216b(JsonSerializer2.class), null), (FilterAppsStore) this.f40792e.m39282b(Reflection.m34216b(FilterAppsStore.class), null), (Threading) this.f40792e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$n0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/c;", "a", "()Ll4/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12099n0 extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC9494c f40793e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12099n0(InterfaceC9494c interfaceC9494c) {
                super(0);
                this.f40793e = interfaceC9494c;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9494c invoke() {
                return this.f40793e;
            }
        }

        /* JADX INFO: renamed from: v1.d$c$n1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA1/d;", "a", "()LA1/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12100n1 extends Lambda implements InterfaceC10177a<FilteringLogStorageImpl> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40794e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12100n1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40794e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogStorageImpl invoke() {
                return new FilteringLogStorageImpl((PreferencesAdapter) this.f40794e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (DatabaseAdapter) this.f40794e.m39282b(Reflection.m34216b(DatabaseAdapter.class), null), (JsonSerializer2) this.f40794e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$o, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG/m;", "a", "()LG/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12101o extends Lambda implements InterfaceC10177a<FilteringLogFilterSettings> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40795e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12101o(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40795e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogFilterSettings invoke() {
                return (FilteringLogFilterSettings) this.f40795e.m39282b(Reflection.m34216b(FilteringLogManager.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$o0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh/e;", "a", "()Lh/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12102o0 extends Lambda implements InterfaceC10177a<CRLiteManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40796e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12102o0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40796e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CRLiteManager invoke() {
                return new CRLiteManager((DevSettingsStorage) this.f40796e.m39282b(Reflection.m34216b(DevSettingsStorage.class), null), (HttpClient) this.f40796e.m39282b(Reflection.m34216b(HttpClient.class), null), (Threading) this.f40796e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$o1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ3/b;", "a", "()LQ3/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12103o1 extends Lambda implements InterfaceC10177a<HttpClientConfiguration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40797e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12103o1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40797e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClientConfiguration invoke() {
                Configurations configurations = (Configurations) this.f40797e.m39282b(Reflection.m34216b(Configurations.class), null);
                return new HttpClientConfiguration(configurations.getAppName(), configurations.getAppVersion());
            }
        }

        /* JADX INFO: renamed from: v1.d$c$p, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a;", "a", "()Lcom/adguard/android/management/filtering/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12104p extends Lambda implements InterfaceC10177a<FilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40798e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40799i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12104p(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40798e = c10450g;
                this.f40799i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringManager invoke() {
                return new FilteringManagerImpl(this.f40798e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FilteringSettingsStorage) this.f40799i.m39282b(Reflection.m34216b(FilteringSettingsStorage.class), null), (FiltersStorage) this.f40799i.m39282b(Reflection.m34216b(FiltersStorage.class), null), (PermissionsProvider) this.f40799i.m39282b(Reflection.m34216b(PermissionsProvider.class), null), (AppsProvider) this.f40799i.m39282b(Reflection.m34216b(AppsProvider.class), null), (Localization) this.f40799i.m39282b(Reflection.m34216b(Localization.class), null), (Bus) this.f40799i.m39282b(Reflection.m34216b(Bus.class), null), (FlmFilterCrudDelegate) this.f40799i.m39282b(Reflection.m34216b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f40799i.m39282b(Reflection.m34216b(FlmUpdateDelegate.class), null), (HttpClient) this.f40799i.m39282b(Reflection.m34216b(HttpClient.class), null), (Threading) this.f40799i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$p0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo4/b;", "a", "()Lo4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12105p0 extends Lambda implements InterfaceC10177a<PreferencesAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f40800e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40801i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C10450g f40802j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12105p0(BaseRespawnConfigurator baseRespawnConfigurator, DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40800e = baseRespawnConfigurator;
                this.f40801i = dIDependencyBundle;
                this.f40802j = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesAdapter invoke() {
                return this.f40800e.mo12897r(this.f40801i, this.f40802j);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$p1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA1/c;", "a", "()LA1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12106p1 extends Lambda implements InterfaceC10177a<FilteringLogStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40803e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12106p1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40803e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogStorage invoke() {
                return (FilteringLogStorage) this.f40803e.m39282b(Reflection.m34216b(FilteringLogStorageImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$q, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lk1/a;", "a", "()Lk1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12107q extends Lambda implements InterfaceC10177a<FiltersUpdater> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40804e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40805i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12107q(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40804e = c10450g;
                this.f40805i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersUpdater invoke() {
                return new FiltersUpdater(this.f40804e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FlmFilterCrudDelegate) this.f40805i.m39282b(Reflection.m34216b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f40805i.m39282b(Reflection.m34216b(FlmUpdateDelegate.class), null), (LocalizationManager) this.f40805i.m39282b(Reflection.m34216b(LocalizationManager.class), null), (FilteringManager) this.f40805i.m39282b(Reflection.m34216b(FilteringManager.class), null), (DnsFilteringManager) this.f40805i.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (Threading) this.f40805i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$q0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lv1/a;", "a", "()Lv1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12108q0 extends Lambda implements InterfaceC10177a<ApplicationSpawnAwaiter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f40806e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12108q0(BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f40806e = baseRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationSpawnAwaiter invoke() {
                return new ApplicationSpawnAwaiterImpl(this.f40806e);
            }
        }

        /* JADX INFO: renamed from: v1.d$c$q1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA1/e;", "a", "()LA1/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12109q1 extends Lambda implements InterfaceC10177a<StatisticsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40807e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12109q1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40807e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsStorage invoke() {
                return new StatisticsStorageImpl((DatabaseAdapter) this.f40807e.m39282b(Reflection.m34216b(DatabaseAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$r, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lf3/d;", "a", "()Lf3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12110r extends Lambda implements InterfaceC10177a<FlmAdapters> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40808e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40809i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12110r(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40808e = dIDependencyBundle;
                this.f40809i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmAdapters invoke() {
                Links links = (Links) this.f40808e.m39282b(Reflection.m34216b(Links.class), null);
                FlmPlatformEnvironment flmPlatformEnvironment = (FlmPlatformEnvironment) this.f40808e.m39282b(Reflection.m34216b(FlmPlatformEnvironment.class), null);
                new FlmBootstrapAfterMigration((MigrationManager) this.f40808e.m39282b(Reflection.m34216b(MigrationManager.class), null), new FlmBootstrapImpl(this.f40809i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), flmPlatformEnvironment)).mo2138a();
                String strMo1618H = links.mo1618H();
                String strMo1667x = links.mo1667x();
                String strMo1669z = links.mo1669z();
                String strMo1644d0 = links.mo1644d0();
                String language = Locale.getDefault().getLanguage();
                Intrinsics3.m34266f(language, "getLanguage(...)");
                return FlmAdapters.INSTANCE.m28157a(new FlmConfigurationFactory(flmPlatformEnvironment, strMo1618H, strMo1667x, strMo1669z, strMo1644d0, language));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$r0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT4/b;", "a", "()LT4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12111r0 extends Lambda implements InterfaceC10177a<SymbioteCommander2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40810e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12111r0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40810e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SymbioteCommander2 invoke() {
                return new SymbioteCommander((NotificationManager) this.f40810e.m39282b(Reflection.m34216b(NotificationManager.class), null), (FirewallManager) this.f40810e.m39282b(Reflection.m34216b(FirewallManager.class), null), (LocaleSwitchAssistant3) this.f40810e.m39282b(Reflection.m34216b(LocaleSwitchAssistant3.class), null), (Bus) this.f40810e.m39282b(Reflection.m34216b(Bus.class), null), (AppThemeResolver) this.f40810e.m39282b(Reflection.m34216b(AppThemeResolver.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$r1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA1/a;", "a", "()LA1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12112r1 extends Lambda implements InterfaceC10177a<BatteryStatisticsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40811e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12112r1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40811e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BatteryStatisticsStorage invoke() {
                return new BatteryStatisticsStorageImpl((InterfaceC9494c) this.f40811e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$s, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE/d;", "a", "()LE/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12113s extends Lambda implements InterfaceC10177a<FlmFilterCrudDelegate> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40812e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12113s(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40812e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmFilterCrudDelegate invoke() {
                return new FlmFilterCrudDelegate((FlmAdapters) this.f40812e.m39282b(Reflection.m34216b(FlmAdapters.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$s0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE2/b;", "a", "()LE2/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12114s0 extends Lambda implements InterfaceC10177a<PerAppLanguageManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40813e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40814i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12114s0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40813e = c10450g;
                this.f40814i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PerAppLanguageManager invoke() {
                return new PerAppLanguageManager(this.f40813e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f40814i.m39282b(Reflection.m34216b(Configurations.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$s1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA1/g;", "a", "()LA1/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12115s1 extends Lambda implements InterfaceC10177a<SupportFeedbackStorage> {

            /* JADX INFO: renamed from: e */
            public static final C12115s1 f40815e = new C12115s1();

            public C12115s1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportFeedbackStorage invoke() {
                return new SupportFeedbackStorageImpl();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$t, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE/f;", "a", "()LE/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12116t extends Lambda implements InterfaceC10177a<FlmUpdateDelegate> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40816e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12116t(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40816e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmUpdateDelegate invoke() {
                return new FlmUpdateDelegate((FlmAdapters) this.f40816e.m39282b(Reflection.m34216b(FlmAdapters.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$t0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC2/c;", "a", "()LC2/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12117t0 extends Lambda implements InterfaceC10177a<LocaleSwitchAssistant3> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40817e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40818i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12117t0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40817e = c10450g;
                this.f40818i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocaleSwitchAssistant3 invoke() {
                return new LocaleSwitchAssistant3(this.f40817e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SettingsManager) this.f40818i.m39282b(Reflection.m34216b(SettingsManager.class), null), (Configurations) this.f40818i.m39282b(Reflection.m34216b(Configurations.class), null), (Localization) this.f40818i.m39282b(Reflection.m34216b(Localization.class), null), (PerAppLanguageManager) this.f40818i.m39282b(Reflection.m34216b(PerAppLanguageManager.class), null), (Bus) this.f40818i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$t1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/g;", "a", "()LE1/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12118t1 extends Lambda implements InterfaceC10177a<DistributionSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40819e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12118t1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40819e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DistributionSettingsStorage invoke() {
                return new DistributionSettingsStorageImpl((PreferencesAdapter) this.f40819e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$u, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LH/x;", "a", "()LH/x;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12119u extends Lambda implements InterfaceC10177a<FirewallManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40820e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12119u(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40820e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallManager invoke() {
                return new FirewallManagerImpl((FirewallSettingsStorage) this.f40820e.m39282b(Reflection.m34216b(FirewallSettingsStorage.class), null), (ConnectivityStateProvider) this.f40820e.m39282b(Reflection.m34216b(ConnectivityStateProvider.class), null), (DeviceScreenStateAssistant) this.f40820e.m39282b(Reflection.m34216b(DeviceScreenStateAssistant.class), null), (NotificationManager) this.f40820e.m39282b(Reflection.m34216b(NotificationManager.class), null), (AppsProvider) this.f40820e.m39282b(Reflection.m34216b(AppsProvider.class), null), (ProcessManager) this.f40820e.m39282b(Reflection.m34216b(ProcessManager.class), null), (MemCache) this.f40820e.m39282b(Reflection.m34216b(MemCache.class), null), (Bus) this.f40820e.m39282b(Reflection.m34216b(Bus.class), null), (NotificationIntentFactory) this.f40820e.m39282b(Reflection.m34216b(NotificationIntentFactory.class), null), (Threading) this.f40820e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$u0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lx5/n;", "", "LE5/b;", "a", "()Lx5/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12120u0 extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40821e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12120u0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40821e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MemCache<String, Icon> invoke() {
                return new MemCache<>((MemCache.c) this.f40821e.m39282b(Reflection.m34216b(C0477a.class), null), (Threading) this.f40821e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$u1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LH3/g;", "a", "()LH3/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12121u1 extends Lambda implements InterfaceC10177a<DnsValidator> {

            /* JADX INFO: renamed from: e */
            public static final C12121u1 f40822e = new C12121u1();

            public C12121u1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsValidator invoke() {
                return new AdGuardDnsValidator();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$v, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lv2/z;", "a", "()Lv2/z;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12122v extends Lambda implements InterfaceC10177a<SuggestionFetcher> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40823e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12122v(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40823e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SuggestionFetcher invoke() {
                return new DefaultSuggestionFetcher((HttpClient) this.f40823e.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40823e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$v0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ0/a;", "a", "()LJ0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12123v0 extends Lambda implements InterfaceC10177a<PeriodicUpdateJobFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40824e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12123v0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40824e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicUpdateJobFactory invoke() {
                return new PeriodicUpdateJobFactory((SettingsManager) this.f40824e.m39282b(Reflection.m34216b(SettingsManager.class), null), (FilteringManager) this.f40824e.m39282b(Reflection.m34216b(FilteringManager.class), null), (CRLiteManager) this.f40824e.m39282b(Reflection.m34216b(CRLiteManager.class), null), (UpdateManager2) this.f40824e.m39282b(Reflection.m34216b(UpdateManager2.class), null), (NotificationManager) this.f40824e.m39282b(Reflection.m34216b(NotificationManager.class), null), (NotificationIntentFactory) this.f40824e.m39282b(Reflection.m34216b(NotificationIntentFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$v1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/L;", "a", "()LE1/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12124v1 extends Lambda implements InterfaceC10177a<PlusSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40825e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12124v1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40825e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusSettingsStorage invoke() {
                return new PlusSettingsStorageImpl((PreferencesAdapter) this.f40825e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null), (JsonSerializer2) this.f40825e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$w, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ/i;", "a", "()LJ/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12125w extends Lambda implements InterfaceC10177a<HttpsFilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40826e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12125w(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40826e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringManager invoke() {
                return new HttpsFilteringManagerImpl((HttpsFilteringSettingsStorage) this.f40826e.m39282b(Reflection.m34216b(HttpsFilteringSettingsStorage.class), null), (Configurations) this.f40826e.m39282b(Reflection.m34216b(Configurations.class), null), (ProcessInfoProvider) this.f40826e.m39282b(Reflection.m34216b(ProcessInfoProvider.class), null), (PermissionsProvider) this.f40826e.m39282b(Reflection.m34216b(PermissionsProvider.class), null), (AppsProvider) this.f40826e.m39282b(Reflection.m34216b(AppsProvider.class), null), (InterfaceC9980a) this.f40826e.m39282b(Reflection.m34216b(InterfaceC9980a.class), null), (Bus) this.f40826e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f40826e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$w0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lu1/a$a;", "a", "()Lu1/a$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12126w0 extends Lambda implements InterfaceC10177a<CloseSystemDialogsReceiver.a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40827e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40828i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12126w0(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40827e = c10450g;
                this.f40828i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CloseSystemDialogsReceiver.a invoke() {
                return new CloseSystemDialogsReceiver.a(this.f40827e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPayManager) this.f40828i.m39282b(Reflection.m34216b(SamsungPayManager.class), null), (Bus) this.f40828i.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$w1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE1/x;", "a", "()LE1/x;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12127w1 extends Lambda implements InterfaceC10177a<GeneralSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40829e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f40830i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12127w1(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f40829e = dIDependencyBundle;
                this.f40830i = baseRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GeneralSettingsStorage invoke() {
                PreferencesAdapter preferencesAdapter = (PreferencesAdapter) this.f40829e.m39282b(Reflection.m34216b(PreferencesAdapter.class), null);
                BaseRespawnConfigurator baseRespawnConfigurator = this.f40830i;
                return new GeneralSettingsStorageImpl(preferencesAdapter, baseRespawnConfigurator.m38831H(this.f40829e, "encrypted-" + baseRespawnConfigurator.getRequisite().getPrefsName()));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$x, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LK/a;", "a", "()LK/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12128x extends Lambda implements InterfaceC10177a<IconsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40831e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40832i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12128x(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40831e = c10450g;
                this.f40832i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IconsProvider invoke() {
                return new IconsProvider(this.f40831e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (MemCache) this.f40832i.m39282b(Reflection.m34216b(MemCache.class), null), (HttpClient) this.f40832i.m39282b(Reflection.m34216b(HttpClient.class), null), (Threading) this.f40832i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$x0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le1/a;", "a", "()Le1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12129x0 extends Lambda implements InterfaceC10177a<PeriodicStatisticsMergeJobFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40833e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12129x0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40833e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicStatisticsMergeJobFactory invoke() {
                return new PeriodicStatisticsMergeJobFactory((StatisticsManager) this.f40833e.m39282b(Reflection.m34216b(StatisticsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$x1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LM/a;", "a", "()LM/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12130x1 extends Lambda implements InterfaceC10177a<CategorizationAssistant> {

            /* JADX INFO: renamed from: e */
            public static final C12130x1 f40834e = new C12130x1();

            public C12130x1() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CategorizationAssistant invoke() {
                return new CategorizationAssistant2();
            }
        }

        /* JADX INFO: renamed from: v1.d$c$y, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm0/b;", "a", "()Lm0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12131y extends Lambda implements InterfaceC10177a<ImpExSettingsByLinkManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40835e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12131y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40835e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExSettingsByLinkManager invoke() {
                return new ImpExSettingsByLinkManagerImpl((DnsFilteringManager) this.f40835e.m39282b(Reflection.m34216b(DnsFilteringManager.class), null), (FilteringManager) this.f40835e.m39282b(Reflection.m34216b(FilteringManager.class), null), (ExtensionsManager) this.f40835e.m39282b(Reflection.m34216b(ExtensionsManager.class), null), (ProtectionSettingsManager) this.f40835e.m39282b(Reflection.m34216b(ProtectionSettingsManager.class), null), (HttpsFilteringManager) this.f40835e.m39282b(Reflection.m34216b(HttpsFilteringManager.class), null), (PlusManager) this.f40835e.m39282b(Reflection.m34216b(PlusManager.class), null), (Configurations) this.f40835e.m39282b(Reflection.m34216b(Configurations.class), null), (DistributionManager) this.f40835e.m39282b(Reflection.m34216b(DistributionManager.class), null), (Threading) this.f40835e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$y0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/a;", "a", "()LN0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12132y0 extends Lambda implements InterfaceC10177a<ActiveProtectionState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40836e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12132y0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40836e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ActiveProtectionState invoke() {
                return new ActiveProtectionStateImpl((Bus) this.f40836e.m39282b(Reflection.m34216b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$y1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ/b;", "a", "()LQ/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12133y1 extends Lambda implements InterfaceC10177a<ImpExDataConverter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40837e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12133y1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40837e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExDataConverter invoke() {
                return new ImpExDataConverterImpl((JsonSerializer2) this.f40837e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$z, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln0/b;", "a", "()Ln0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12134z extends Lambda implements InterfaceC10177a<IntegrationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f40838e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f40839i;

            /* JADX INFO: renamed from: v1.d$c$z$a */
            /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class a extends AdaptedFunctionReference implements InterfaceC10177a<ProtectionManager> {
                public a(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionManager invoke() {
                    return (ProtectionManager) ((DIDependencyBundle) this.f36714e).m39282b(Reflection.m34216b(ProtectionManager.class), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12134z(C10450g c10450g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40838e = c10450g;
                this.f40839i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IntegrationManager invoke() {
                return new IntegrationManagerImpl(this.f40838e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f40839i.m39282b(Reflection.m34216b(Bus.class), null), (IntegrationSettingsStorage) this.f40839i.m39282b(Reflection.m34216b(IntegrationSettingsStorage.class), null), new a(this.f40839i), (ProtectionRestartDecision) this.f40839i.m39282b(Reflection.m34216b(ProtectionRestartDecision.class), null), (Threading) this.f40839i.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$z0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/g;", "a", "()LN0/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12135z0 extends Lambda implements InterfaceC10177a<PlusManagerBackendSupporter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40840e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C10450g f40841i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12135z0(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
                super(0);
                this.f40840e = dIDependencyBundle;
                this.f40841i = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManagerBackendSupporter invoke() {
                return new PlusManagerBackendSupporterImpl((Links) this.f40840e.m39282b(Reflection.m34216b(Links.class), null), (SettingsManager) this.f40840e.m39282b(Reflection.m34216b(SettingsManager.class), null), this.f40841i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Localization) this.f40840e.m39282b(Reflection.m34216b(Localization.class), null), (ActiveProtectionState) this.f40840e.m39282b(Reflection.m34216b(ActiveProtectionState.class), null), (HttpClient) this.f40840e.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) this.f40840e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: v1.d$c$z1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lz1/e;", "a", "()Lz1/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C12136z1 extends Lambda implements InterfaceC10177a<DescriptionsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f40842e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C12136z1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f40842e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DescriptionsSource invoke() {
                return new AssetDescriptionsSource((JsonSerializer2) this.f40842e.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m38841a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            InterfaceC9494c interfaceC9494cMo12890j = BaseRespawnConfigurator.this.mo12890j(inflate, it);
            DatabaseInfo databaseInfo = new DatabaseInfo(interfaceC9494cMo12890j.getVirtualRootDir().mo34367b("databases").mo34367b("base.db"));
            inflate.m39281a(Reflection.m34216b(CloseSystemDialogsReceiver.a.class), new C12126w0(it, inflate));
            inflate.m39281a(Reflection.m34216b(StatisticsDataResolver.class), H0.f40664e);
            inflate.m39281a(Reflection.m34216b(FilteringDataResolver.class), S0.f40707e);
            inflate.m39281a(Reflection.m34216b(UiSettingsDataResolver.class), C12070d1.f40753e);
            DnsServersModuleDi.m4402a(inflate);
            inflate.m39281a(Reflection.m34216b(HttpClientConfiguration.class), new C12103o1(inflate));
            inflate.m39281a(Reflection.m34216b(DescriptionsSource.class), new C12136z1(inflate));
            inflate.m39281a(Reflection.m34216b(CompaniesDataProvider.class), new K1(inflate));
            inflate.m39281a(Reflection.m34216b(Configurations.class), V1.f40718e);
            inflate.m39281a(Reflection.m34216b(DatabaseAdapter.class), new g2(databaseInfo, inflate));
            inflate.m39281a(Reflection.m34216b(C0477a.class), new C12089k(it));
            inflate.m39281a(Reflection.m34216b(SuggestionFetcher.class), new C12122v(inflate));
            inflate.m39281a(Reflection.m34216b(SuggestionProvider.class), new G(inflate));
            inflate.m39281a(Reflection.m34216b(Links.class), R.f40702e);
            inflate.m39281a(Reflection.m34216b(InitialSafeBrowsingUpdateAssistant.class), new C12066c0(inflate));
            inflate.m39281a(Reflection.m34216b(InterfaceC9494c.class), new C12099n0(interfaceC9494cMo12890j));
            inflate.m39281a(Reflection.m34216b(PerAppLanguageManager.class), new C12114s0(it, inflate));
            inflate.m39281a(Reflection.m34216b(LocaleSwitchAssistant3.class), new C12117t0(it, inflate));
            inflate.m39281a(Reflection.m34216b(MemCache.class), new C12120u0(inflate));
            inflate.m39281a(Reflection.m34216b(PeriodicUpdateJobFactory.class), new C12123v0(inflate));
            inflate.m39281a(Reflection.m34216b(PeriodicStatisticsMergeJobFactory.class), new C12129x0(inflate));
            inflate.m39281a(Reflection.m34216b(ActiveProtectionState.class), new C12132y0(inflate));
            inflate.m39281a(Reflection.m34216b(PlusManagerBackendSupporter.class), new C12135z0(inflate, it));
            inflate.m39281a(Reflection.m34216b(PlusManagerNotificationAssistant.class), new A0(it, inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionStateServiceSupporter.class), new B0(it, inflate));
            inflate.m39281a(Reflection.m34216b(SamsungPayService.C4418a.class), new C0(it, inflate));
            inflate.m39281a(Reflection.m34216b(WatchdogService.C4434a.class), new D0(it, inflate));
            inflate.m39281a(Reflection.m34216b(VpnSocketProtectorHolder.class), E0.f40652e);
            inflate.m39281a(Reflection.m34216b(ConnectionIdFinderHolder.class), F0.f40656e);
            inflate.m39281a(Reflection.m34216b(InterfaceC9980a.class), new G0(BaseRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(CRLiteManager.e.class), new I0(inflate));
            inflate.m39281a(Reflection.m34216b(AppStoreDetector.class), new J0(it));
            inflate.m39281a(Reflection.m34216b(ResolveApplicationId.class), new K0(it));
            inflate.m39281a(Reflection.m34216b(MagiskHelper.class), new L0(it));
            inflate.m39281a(Reflection.m34216b(AutomationSettingsStorage.class), new M0(inflate));
            inflate.m39281a(Reflection.m34216b(ConflictCaseSettingsStorage.class), new N0(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallSettingsStorage.class), new O0(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteringSettingsStorage.class), new P0(inflate, BaseRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(FilteringPermissionsStorage.class), new Q0(inflate));
            inflate.m39281a(Reflection.m34216b(IntegrationSettingsStorage.class), new R0(inflate));
            inflate.m39281a(Reflection.m34216b(LocalizationSettingsStorage.class), new T0(inflate));
            inflate.m39281a(Reflection.m34216b(OutboundProxySettingsStorage.class), new U0(inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionSettingsStorage.class), new V0(inflate));
            inflate.m39281a(Reflection.m34216b(SamsungPaySettingsStorage.class), new W0(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionsSettingsStorage.class), new X0(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringSettingsStorage.class), new Y0(inflate));
            inflate.m39281a(Reflection.m34216b(FiltersStorage.class), new Z0(inflate));
            inflate.m39281a(Reflection.m34216b(DnsSettingsStorage.class), new C12062a1(inflate));
            inflate.m39281a(Reflection.m34216b(DnsFiltersStorage.class), new C12065b1(inflate));
            inflate.m39281a(Reflection.m34216b(DnsProvidersSource.class), new C12067c1(inflate));
            inflate.m39281a(Reflection.m34216b(FilterLocalizationsSource.class), new C12073e1(inflate));
            inflate.m39281a(Reflection.m34216b(DnsFilterLocalizationsSource.class), new C12076f1(inflate));
            inflate.m39281a(Reflection.m34216b(DnsServersStorage.class), new C12079g1(inflate));
            inflate.m39281a(Reflection.m34216b(VpnServiceSettingsStorage.class), new C12082h1(inflate));
            inflate.m39281a(Reflection.m34216b(UiSettingsStorage.class), new C12085i1(inflate));
            inflate.m39281a(Reflection.m34216b(HomeStoryCardsStorage.class), new C12088j1(inflate));
            inflate.m39281a(Reflection.m34216b(PrivateBrowserSettingsStorage.class), new C12091k1(inflate));
            inflate.m39281a(Reflection.m34216b(DevSettingsStorage.class), new C12094l1(inflate));
            inflate.m39281a(Reflection.m34216b(WidgetSettingsStorage.class), new C12097m1(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringLogStorageImpl.class), new C12100n1(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringLogStorage.class), new C12106p1(inflate));
            inflate.m39281a(Reflection.m34216b(StatisticsStorage.class), new C12109q1(inflate));
            inflate.m39281a(Reflection.m34216b(BatteryStatisticsStorage.class), new C12112r1(inflate));
            inflate.m39281a(Reflection.m34216b(SupportFeedbackStorage.class), C12115s1.f40815e);
            inflate.m39281a(Reflection.m34216b(DistributionSettingsStorage.class), new C12118t1(inflate));
            inflate.m39281a(Reflection.m34216b(DnsValidator.class), C12121u1.f40822e);
            inflate.m39281a(Reflection.m34216b(PlusSettingsStorage.class), new C12124v1(inflate));
            inflate.m39281a(Reflection.m34216b(GeneralSettingsStorage.class), new C12127w1(inflate, BaseRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(CategorizationAssistant.class), C12130x1.f40834e);
            inflate.m39281a(Reflection.m34216b(ImpExDataConverter.class), new C12133y1(inflate));
            inflate.m39281a(Reflection.m34216b(ExportAssistant.class), new A1(inflate));
            inflate.m39281a(Reflection.m34216b(ImportAssistant.class), new B1(inflate));
            inflate.m39281a(Reflection.m34216b(TimelinePointIdentificationAssistant.class), new C1(inflate));
            inflate.m39281a(Reflection.m34216b(ImpExTimelineTerminalsProviderImpl.class), new D1(it, inflate));
            inflate.m39281a(Reflection.m34216b(ExportTimelineTerminalProvider.class), new E1(inflate));
            inflate.m39281a(Reflection.m34216b(ImportTimelineTerminalsProvider.class), new F1(inflate));
            inflate.m39281a(Reflection.m34216b(ImpExFileExtensionResolver.class), new G1(it));
            inflate.m39281a(Reflection.m34216b(ImpExMigrationStorageFactory.class), new H1(inflate));
            inflate.m39281a(Reflection.m34216b(AppTimelineProvider.class), new I1(it, inflate));
            inflate.m39281a(Reflection.m34216b(FlmPlatformEnvironment.class), new J1(BaseRespawnConfigurator.this, it));
            inflate.m39281a(Reflection.m34216b(FlmPresetMaterializer.class), new L1(it));
            inflate.m39281a(Reflection.m34216b(AppMigrationAdapterFactory.class), new M1(inflate, it));
            inflate.m39281a(Reflection.m34216b(ImpExMigrationManagerFactory.class), new N1(inflate));
            inflate.m39281a(Reflection.m34216b(BuildAuthenticity.class), new O1(it));
            inflate.m39281a(Reflection.m34216b(AndroidPermissionManager.class), new P1(it));
            inflate.m39281a(Reflection.m34216b(ApplicationLifecycleManager.class), new Q1(inflate));
            inflate.m39281a(Reflection.m34216b(ApplicationUpdateManager.class), new R1(it, inflate));
            inflate.m39281a(Reflection.m34216b(ApplicationExitManager.class), new S1(inflate));
            inflate.m39281a(Reflection.m34216b(AppsProvider.class), new T1(it, inflate));
            inflate.m39281a(Reflection.m34216b(ManagedAppsProvider.class), new U1(inflate));
            inflate.m39281a(Reflection.m34216b(ApplySettingsManager.class), new W1(inflate));
            inflate.m39281a(Reflection.m34216b(AutomationManager.class), new X1(it, inflate));
            inflate.m39281a(Reflection.m34216b(BatteryManager.class), new Y1(it, inflate));
            inflate.m39281a(Reflection.m34216b(BrowsersManager.class), Z1.f40733e);
            inflate.m39281a(Reflection.m34216b(ConflictCaseManager.class), new a2(it, inflate));
            inflate.m39281a(Reflection.m34216b(ConnectivityManager.class), new b2(it, inflate));
            inflate.m39281a(Reflection.m34216b(ConnectivityStateProvider.class), new c2(inflate));
            inflate.m39281a(Reflection.m34216b(CrashReportingManager2.class), new d2(inflate, it));
            inflate.m39281a(Reflection.m34216b(DeviceManager.class), e2.f40759e);
            inflate.m39281a(Reflection.m34216b(DevSettingsManager.class), new f2(inflate));
            inflate.m39281a(Reflection.m34216b(DeviceScreenStateAssistant.class), new C12060a(it, inflate));
            inflate.m39281a(Reflection.m34216b(DistributionManager.class), new C12063b(inflate));
            inflate.m39281a(Reflection.m34216b(DnsServersManager.class), new C11706c(inflate));
            inflate.m39281a(Reflection.m34216b(DnsFilteringManager.class), new C12068d(it, inflate));
            inflate.m39281a(Reflection.m34216b(ExperimentManager.class), new C12071e(inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionExperiment.class), C12074f.f40760e);
            inflate.m39281a(Reflection.m34216b(HomeBasicLevelExperiment.class), C12077g.f40764e);
            inflate.m39281a(Reflection.m34216b(ExperimentSlotConfig.class), new C12080h(inflate));
            inflate.m39281a(Reflection.m34216b(ExperimentStorage.class), new C12083i(inflate));
            inflate.m39281a(Reflection.m34216b(EventsManager.class), new C12086j(inflate));
            inflate.m39281a(Reflection.m34216b(ExtensionsManager.class), new C12092l(it, inflate));
            inflate.m39281a(Reflection.m34216b(FilterAppsStore.class), new C12095m(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringLogManager.class), new C12098n(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringLogFilterSettings.class), new C12101o(inflate));
            inflate.m39281a(Reflection.m34216b(FilteringManager.class), new C12104p(it, inflate));
            inflate.m39281a(Reflection.m34216b(FiltersUpdater.class), new C12107q(it, inflate));
            inflate.m39281a(Reflection.m34216b(FlmAdapters.class), new C12110r(inflate, it));
            inflate.m39281a(Reflection.m34216b(FlmFilterCrudDelegate.class), new C12113s(inflate));
            inflate.m39281a(Reflection.m34216b(FlmUpdateDelegate.class), new C12116t(inflate));
            inflate.m39281a(Reflection.m34216b(FirewallManager.class), new C12119u(inflate));
            inflate.m39281a(Reflection.m34216b(HttpsFilteringManager.class), new C12125w(inflate));
            inflate.m39281a(Reflection.m34216b(IconsProvider.class), new C12128x(it, inflate));
            inflate.m39281a(Reflection.m34216b(ImpExSettingsByLinkManager.class), new C12131y(inflate));
            inflate.m39281a(Reflection.m34216b(IntegrationManager.class), new C12134z(it, inflate));
            inflate.m39281a(Reflection.m34216b(StorageImpExManager.class), new A(inflate));
            inflate.m39281a(Reflection.m34216b(LocalizationManager.class), new B(inflate));
            inflate.m39281a(Reflection.m34216b(LogDataManager.class), new C(inflate));
            inflate.m39281a(Reflection.m34216b(LogLevelManager.class), new D(inflate));
            inflate.m39281a(Reflection.m34216b(SlowDownNotificationManager.class), new E(inflate));
            inflate.m39281a(Reflection.m34216b(NotificationManager.class), new F(it, inflate));
            inflate.m39281a(Reflection.m34216b(OutboundProxyManager.class), new H(it, inflate));
            inflate.m39281a(Reflection.m34216b(PcapManager.class), new I(inflate));
            inflate.m39281a(Reflection.m34216b(PeriodicUpdatesManager.class), new J(it, inflate));
            inflate.m39281a(Reflection.m34216b(PeriodicStatisticsMergeManager.class), new K(it, inflate));
            inflate.m39281a(Reflection.m34216b(PermissionsProvider.class), new L(inflate));
            inflate.m39281a(Reflection.m34216b(PlusManager.class), new M(inflate));
            inflate.m39281a(Reflection.m34216b(PrivateBrowserManager.class), new N(it, inflate));
            inflate.m39281a(Reflection.m34216b(PrivateDnsWatcher2.class), new O(it));
            inflate.m39281a(Reflection.m34216b(PrivateDnsConflictManager.class), new P(inflate));
            inflate.m39281a(Reflection.m34216b(PauseAutoResumeTrigger.class), new Q(it, inflate));
            inflate.m39281a(Reflection.m34216b(ProcessInfoProvider.class), new S(it));
            inflate.m39281a(Reflection.m34216b(ProcessManager.class), new T(it));
            inflate.m39281a(Reflection.m34216b(PromotionCampaignFactory.class), U.f40713e);
            inflate.m39281a(Reflection.m34216b(PromotionManager.class), new V(inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionManager.class), new W(inflate, it));
            inflate.m39281a(Reflection.m34216b(ProtectionRestartDecision.class), X.f40723e);
            inflate.m39281a(Reflection.m34216b(ProtectionStarter.class), new Y(inflate));
            inflate.m39281a(Reflection.m34216b(ProtectionSettingsManagerAssistant.class), Z.f40731e);
            inflate.m39281a(Reflection.m34216b(ProtectionSettingsManager.class), new C12061a0(inflate));
            inflate.m39281a(Reflection.m34216b(RoutingManager.class), new C12064b0(inflate));
            inflate.m39281a(Reflection.m34216b(SamsungPayManager.class), new C12069d0(it, inflate));
            inflate.m39281a(Reflection.m34216b(SettingsManager.class), new C12072e0(inflate));
            inflate.m39281a(Reflection.m34216b(StatisticsManager.class), new C12075f0(inflate));
            inflate.m39281a(Reflection.m34216b(SupportManager.class), new C12078g0(it, inflate));
            inflate.m39281a(Reflection.m34216b(UiSettingsManager.class), new C12081h0(inflate));
            inflate.m39281a(Reflection.m34216b(HomeStoryCardsManager.class), new C12084i0(inflate));
            inflate.m39281a(Reflection.m34216b(MigrationOutcomeKeeper.class), new C12087j0(inflate, BaseRespawnConfigurator.this, it));
            inflate.m39281a(Reflection.m34216b(UpdateManager2.class), new C12090k0(inflate));
            inflate.m39281a(Reflection.m34216b(UpdatesAutomatableModule.class), new C12093l0(it, inflate));
            inflate.m39281a(Reflection.m34216b(VpnSettingsManager.class), new C12096m0(inflate));
            inflate.m39281a(Reflection.m34216b(CRLiteManager.class), new C12102o0(inflate));
            inflate.m39281a(Reflection.m34216b(PreferencesAdapter.class), new C12105p0(BaseRespawnConfigurator.this, inflate, it));
            inflate.m39281a(Reflection.m34216b(ApplicationSpawnAwaiter.class), new C12108q0(BaseRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(SymbioteCommander2.class), new C12111r0(inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m38841a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v1.d$d */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le4/c;", "it", "Le7/E;", "a", "(Le4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bus f40843e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bus bus) {
            super(1);
            this.f40843e = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m39007a(StorageKey it) {
            Intrinsics3.m34267g(it, "it");
            this.f40843e.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(it));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m39007a(storageKey);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v1.d$e */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005¨\u0006\u000f"}, m34209d2 = {"v1/d$e", "Lf3/f;", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "appVersion", DateTokenConverter.CONVERTER_KEY, "appName", "", "a", "()Ljava/util/List;", "compilerConditionalConstants", "c", "workingDirectory", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e implements FlmPlatformEnvironment {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AndroidFlmPlatformEnvironment f40844a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String appVersion = "0.0.0";

        public e(AndroidFlmPlatformEnvironment androidFlmPlatformEnvironment) {
            this.f40844a = androidFlmPlatformEnvironment;
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: a */
        public List<String> mo28151a() {
            return this.f40844a.mo28151a();
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getAppVersion() {
            return this.appVersion;
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: c */
        public String getWorkingDirectory() {
            return this.f40844a.getWorkingDirectory();
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: d */
        public String getAppName() {
            return this.f40844a.getAppName();
        }
    }

    /* JADX INFO: renamed from: v1.d$f */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m39008b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m39008b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v1.d$g */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/a;", "Le7/E;", "a", "(LU3/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<ListPrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Configurations f40846e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseRespawnConfigurator f40847i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f40848j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BuildAuthenticity f40849k;

        /* JADX INFO: renamed from: v1.d$g$a */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configurations f40850e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Configurations configurations) {
                super(0);
                this.f40850e = configurations;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "App version: " + this.f40850e.getAppVersion();
            }
        }

        /* JADX INFO: renamed from: v1.d$g$b */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f40851e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f40851e = baseRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                BaseRespawnConfigurator baseRespawnConfigurator = this.f40851e;
                CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
                Intrinsics3.m34266f(coreLibsVersions, "getCoreLibsVersions(...)");
                return "CoreLibs versions: " + baseRespawnConfigurator.m38837N(coreLibsVersions);
            }
        }

        /* JADX INFO: renamed from: v1.d$g$c */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final c f40852e = new c();

            public c() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "DnsLibs versions: 2.10.2";
            }
        }

        /* JADX INFO: renamed from: v1.d$g$d */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final d f40853e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "MultiKit version: 4.0.24";
            }
        }

        /* JADX INFO: renamed from: v1.d$g$e */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f40854e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Context context) {
                super(0);
                this.f40854e = context;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                String strM39874b = Android2.m39874b(this.f40854e);
                if (strM39874b == null) {
                    strM39874b = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return "AdGuard APK size: " + strM39874b + " Mb";
            }
        }

        /* JADX INFO: renamed from: v1.d$g$f */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class f extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BuildAuthenticity f40855e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(BuildAuthenticity buildAuthenticity) {
                super(0);
                this.f40855e = buildAuthenticity;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "Serial codes matched: " + this.f40855e.mo39882a();
            }
        }

        /* JADX INFO: renamed from: v1.d$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class C11707g extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final C11707g f40856e = new C11707g();

            public C11707g() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "Device information: " + DeviceName.INSTANCE.m33755a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Configurations configurations, BaseRespawnConfigurator baseRespawnConfigurator, Context context, BuildAuthenticity buildAuthenticity) {
            super(1);
            this.f40846e = configurations;
            this.f40847i = baseRespawnConfigurator;
            this.f40848j = context;
            this.f40849k = buildAuthenticity;
        }

        /* JADX INFO: renamed from: a */
        public final void m39009a(ListPrinterPackager listPrinter) {
            Intrinsics3.m34267g(listPrinter, "$this$listPrinter");
            listPrinter.m11787h("App information");
            listPrinter.m11766i(new a(this.f40846e));
            listPrinter.m11766i(new b(this.f40847i));
            listPrinter.m11766i(c.f40852e);
            listPrinter.m11766i(d.f40853e);
            listPrinter.m11766i(new e(this.f40848j));
            listPrinter.m11766i(new f(this.f40849k));
            listPrinter.m11766i(C11707g.f40856e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListPrinterPackager listPrinterPackager) {
            m39009a(listPrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v1.d$h */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f40857e = new h();

        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ProtectionManager) DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), null)).m11294V0();
        }
    }

    /* JADX INFO: renamed from: v1.d$i */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f40858e = new i();

        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ProtectionManager) DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), null)).m11294V0();
        }
    }

    public /* synthetic */ BaseRespawnConfigurator(Context context, Threading threading, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, threading, (i10 & 4) != 0 ? "base" : str);
    }

    /* JADX INFO: renamed from: H */
    public final PreferencesAdapter m38831H(DIDependencyBundle bundle, String prefsName) {
        return new PreferencesAdapterBootstrapDecorator(new EncryptedPreferencesAdapter(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), prefsName, new d((Bus) bundle.m39282b(Reflection.m34216b(Bus.class), null))), (StorageBootstrapper) bundle.m39282b(Reflection.m34216b(StorageBootstrapper.class), null), (Threading) bundle.m39282b(Reflection.m34216b(Threading.class), null));
    }

    /* JADX INFO: renamed from: I */
    public final FlmPlatformEnvironment m38832I(Context context) {
        AndroidFlmPlatformEnvironment androidFlmPlatformEnvironment = new AndroidFlmPlatformEnvironment(context);
        return androidFlmPlatformEnvironment.getAppVersion().length() > 0 ? androidFlmPlatformEnvironment : new e(androidFlmPlatformEnvironment);
    }

    /* JADX INFO: renamed from: J */
    public final void m38833J(Context context, Configurations configurations, BuildAuthenticity buildAuthenticity, Logger2 log) {
        p560U3.Function1.m11768a(new f(log), new g(configurations, this, context, buildAuthenticity));
    }

    /* JADX INFO: renamed from: K */
    public final void m38834K(Context context) {
        m38835L(context);
    }

    /* JADX INFO: renamed from: L */
    public final void m38835L(Context context) {
        DI di = DI.f41138a;
        PackageReceiver packageReceiver = new PackageReceiver((Bus) di.m39276f(Reflection.m34216b(Bus.class), null), (Threading) di.m39276f(Reflection.m34216b(Threading.class), null));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        intentFilter.addDataScheme("package");
        Unit unit = Unit.f31232a;
        ReceiverExtensions.m40381a(context, packageReceiver, intentFilter, true);
        NotificationCancelledReceiver notificationCancelledReceiver = new NotificationCancelledReceiver((NotificationManager) di.m39276f(Reflection.m34216b(NotificationManager.class), null), (FirewallManager) di.m39276f(Reflection.m34216b(FirewallManager.class), null), (PlusManager) di.m39276f(Reflection.m34216b(PlusManager.class), null), (ApplicationUpdateManager) di.m39276f(Reflection.m34216b(ApplicationUpdateManager.class), null), (Threading) di.m39276f(Reflection.m34216b(Threading.class), null));
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.adguard.android.manager.notification.NOTIFICATION_CANCELLED");
        ReceiverExtensions.m40381a(context, notificationCancelledReceiver, intentFilter2, false);
        FirewallNotificationReceiver firewallNotificationReceiver = new FirewallNotificationReceiver((FirewallManager) di.m39276f(Reflection.m34216b(FirewallManager.class), null), (Threading) di.m39276f(Reflection.m34216b(Threading.class), null));
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("Allow app temporary");
        intentFilter3.addAction("Mute app");
        ReceiverExtensions.m40381a(context, firewallNotificationReceiver, intentFilter3, false);
        ScreenStateReceiver screenStateReceiver = new ScreenStateReceiver((Bus) di.m39276f(Reflection.m34216b(Bus.class), null));
        IntentFilter intentFilter4 = new IntentFilter();
        intentFilter4.addAction("android.intent.action.SCREEN_ON");
        intentFilter4.addAction("android.intent.action.SCREEN_OFF");
        ReceiverExtensions.m40381a(context, screenStateReceiver, intentFilter4, true);
        SlowDownNotificationReceiver slowDownNotificationReceiver = new SlowDownNotificationReceiver((SlowDownNotificationManager) di.m39276f(Reflection.m34216b(SlowDownNotificationManager.class), null), (Bus) di.m39276f(Reflection.m34216b(Bus.class), null));
        IntentFilter intentFilter5 = new IntentFilter();
        intentFilter5.addAction("com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP");
        ReceiverExtensions.m40381a(context, slowDownNotificationReceiver, intentFilter5, false);
        SystemLocaleChangeReceiver systemLocaleChangeReceiver = new SystemLocaleChangeReceiver((Configurations) di.m39276f(Reflection.m34216b(Configurations.class), null), (Bus) di.m39276f(Reflection.m34216b(Bus.class), null));
        IntentFilter intentFilter6 = new IntentFilter();
        intentFilter6.addAction("android.intent.action.LOCALE_CHANGED");
        ReceiverExtensions.m40381a(context, systemLocaleChangeReceiver, intentFilter6, true);
        IntegrationReceiver integrationReceiver = new IntegrationReceiver((Bus) di.m39276f(Reflection.m34216b(Bus.class), null), (Threading) di.m39276f(Reflection.m34216b(Threading.class), null));
        IntentFilter intentFilter7 = new IntentFilter();
        intentFilter7.addAction("synchronize");
        ReceiverExtensions.m40381a(context, integrationReceiver, intentFilter7, true);
    }

    /* JADX INFO: renamed from: N */
    public final String m38837N(CoreLibs.Versions versions) {
        return "[core=" + versions.core + " contentScript=" + versions.contentScript + " scriptletsLibrary=" + versions.scriptletsLibrary + " stealthScript=" + versions.stealthScript + " userScriptWrapper=" + versions.userScriptWrapper + "]";
    }

    @Override // p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: a */
    public void mo12925a() {
        super.mo12925a();
        DI di = DI.f41138a;
        di.m39276f(Reflection.m34216b(CrashReportingManager2.class), null);
        di.m39276f(Reflection.m34216b(FilteringManager.class), null);
        di.m39276f(Reflection.m34216b(BatteryManager.class), null);
        di.m39276f(Reflection.m34216b(IntegrationManager.class), null);
        di.m39276f(Reflection.m34216b(ApplicationLifecycleManager.class), null);
        di.m39276f(Reflection.m34216b(ProtectionStateServiceSupporter.class), null);
        di.m39276f(Reflection.m34216b(ConnectivityManager.class), null);
        di.m39276f(Reflection.m34216b(DatabaseAdapter.class), null);
        di.m39276f(Reflection.m34216b(DeviceScreenStateAssistant.class), null);
        di.m39276f(Reflection.m34216b(EventsManager.class), null);
        di.m39276f(Reflection.m34216b(WatchdogService.C4434a.class), null);
        ((PrivateDnsWatcher2) di.m39276f(Reflection.m34216b(PrivateDnsWatcher2.class), null)).start();
        di.m39276f(Reflection.m34216b(PrivateDnsConflictManager.class), null);
        di.m39276f(Reflection.m34216b(SlowDownNotificationManager.class), null);
        di.m39276f(Reflection.m34216b(NotificationManager.class), null);
        di.m39276f(Reflection.m34216b(AppsProvider.class), null);
        di.m39276f(Reflection.m34216b(SamsungPayService.C4418a.class), null);
        di.m39276f(Reflection.m34216b(CloseSystemDialogsReceiver.a.class), null);
        di.m39276f(Reflection.m34216b(FirewallManager.class), null);
        di.m39276f(Reflection.m34216b(ConflictCaseManager.class), null);
        ((FiltersUpdater) di.m39276f(Reflection.m34216b(FiltersUpdater.class), null)).m33729s(h.f40857e);
        ((FiltersUpdater) di.m39276f(Reflection.m34216b(FiltersUpdater.class), null)).m33730t(i.f40858e);
        di.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), null);
        di.m39276f(Reflection.m34216b(UpdatesAutomatableModule.class), null);
        UpdateManager2 updateManager2 = (UpdateManager2) di.m39276f(Reflection.m34216b(UpdateManager2.class), null);
        FiltersUpdater filtersUpdater = (FiltersUpdater) di.m39276f(Reflection.m34216b(FiltersUpdater.class), null);
        ApplicationUpdateManager applicationUpdateManager = (ApplicationUpdateManager) di.m39276f(Reflection.m34216b(ApplicationUpdateManager.class), null);
        applicationUpdateManager.m29688Kb();
        ExtensionsManager extensionsManager = (ExtensionsManager) di.m39276f(Reflection.m34216b(ExtensionsManager.class), null);
        FilteringManager filteringManager = (FilteringManager) di.m39276f(Reflection.m34216b(FilteringManager.class), null);
        CRLiteManager cRLiteManager = (CRLiteManager) di.m39276f(Reflection.m34216b(CRLiteManager.class), null);
        SettingsManager settingsManager = (SettingsManager) di.m39276f(Reflection.m34216b(SettingsManager.class), null);
        ((PlusManager) di.m39276f(Reflection.m34216b(PlusManager.class), null)).mo7017x9(settingsManager);
        updateManager2.m7849b("filters-with-locales", filtersUpdater.getUpdatableFiltersWithLocalesModule());
        updateManager2.m7849b("dns-filters-with-locales", filtersUpdater.getUpdatableDnsFiltersWithLocalesModule());
        updateManager2.m7849b("filters-forced-with-locales", filtersUpdater.getUpdatableForcedFiltersWithLocalesModule());
        updateManager2.m7849b("dns-filters-forced-with-locales", filtersUpdater.getUpdatableForcedDnsFiltersWithLocalesModule());
        updateManager2.m7849b("filters", filtersUpdater.getUpdatableFiltersModule());
        updateManager2.m7849b("dns-filters", filtersUpdater.getUpdatableDnsFiltersModule());
        updateManager2.m7849b("application", applicationUpdateManager);
        updateManager2.m7849b("userscripts", extensionsManager);
        updateManager2.m7849b("safebrowsing", filteringManager);
        updateManager2.m7849b("crlite", cRLiteManager);
        if (settingsManager.mo14268c1()) {
            ((Bus) di.m39276f(Reflection.m34216b(Bus.class), null)).mo35001a(Reflection.m34216b(UpdateModulesOnAppInitializedEvent.class), new UpdateModulesOnAppInitializedEvent(Collections4.m28627p("filters", "dns-filters")));
        }
        di.m39276f(Reflection.m34216b(InitialSafeBrowsingUpdateAssistant.class), null);
        di.m39276f(Reflection.m34216b(CRLiteManager.e.class), null);
        PeriodicUpdatesManager periodicUpdatesManager = (PeriodicUpdatesManager) di.m39276f(Reflection.m34216b(PeriodicUpdatesManager.class), null);
        PeriodicUpdateJobId[] periodicUpdateJobIdArr = (PeriodicUpdateJobId[]) PeriodicUpdateJobId.getEntries().toArray(new PeriodicUpdateJobId[0]);
        periodicUpdatesManager.m7684b((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
        PeriodicUpdatesManager.Companion bVar = PeriodicUpdatesManager.INSTANCE;
        PeriodicUpdateJobId[] periodicUpdateJobIdArrM6722b = bVar.m6722b();
        periodicUpdatesManager.m7689g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArrM6722b, periodicUpdateJobIdArrM6722b.length));
        if (settingsManager.mo14268c1()) {
            PeriodicUpdateJobId[] periodicUpdateJobIdArrM6721a = bVar.m6721a();
            periodicUpdatesManager.m7689g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArrM6721a, periodicUpdateJobIdArrM6721a.length));
        }
        PeriodicStatisticsMergeManager periodicStatisticsMergeManager = (PeriodicStatisticsMergeManager) di.m39276f(Reflection.m34216b(PeriodicStatisticsMergeManager.class), null);
        periodicStatisticsMergeManager.m27575h();
        periodicStatisticsMergeManager.m27576i();
        ((EventsManager) di.m39276f(Reflection.m34216b(EventsManager.class), null)).mo6792a();
        ((LocaleSwitchAssistant3) di.m39276f(Reflection.m34216b(LocaleSwitchAssistant3.class), null)).m1100p();
        m38834K(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
        m38836M();
    }

    @Override // p224W3.AndroidRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo12887b() {
        super.mo12887b();
        DI.m39271h(DI.f41138a, getRequisite(), null, true, new b(), 2, null);
    }

    @Override // p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: c */
    public void mo12926c() {
        super.mo12926c();
        CoreLibs.checkCoreLibs();
    }

    @Override // p224W3.AndroidRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo12888d() {
        super.mo12888d();
        DI.m39271h(DI.f41138a, getRequisite(), null, true, new c(), 2, null);
    }

    @Override // p224W3.AndroidRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo12889e() {
        CoreLibsConfig.AppUpdateChannel appUpdateChannel;
        super.mo12889e();
        DI di = DI.f41138a;
        ((MigrationManager) di.m39276f(Reflection.m34216b(MigrationManager.class), null)).mo35393a();
        ((LoggerConfigurator2) di.m39276f(Reflection.m34216b(LoggerConfigurator2.class), null)).m29431f(((SettingsManager) di.m39276f(Reflection.m34216b(SettingsManager.class), null)).mo14283l1());
        Configurations configurations = (Configurations) di.m39276f(Reflection.m34216b(Configurations.class), null);
        Context context = getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
        BuildAuthenticity buildAuthenticity = (BuildAuthenticity) di.m39276f(Reflection.m34216b(BuildAuthenticity.class), null);
        Logger2 logger2M1214a = LoggerFactory.f756a.m1214a("BaseRespawnConfigurator");
        int i10 = a.f40628a[configurations.getDefaultUpdateChannel().ordinal()];
        if (i10 == 1) {
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.RELEASE;
        } else if (i10 == 2) {
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.BETA;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.NIGHTLY;
        }
        CoreLibs.init(context, new CoreLibsConfig(new File(context.getFilesDir(), CoreLibs.LIBNAME).toString(), configurations.getAppName(), configurations.getAppVersion(), appUpdateChannel, true, true));
        m38833J(context, configurations, buildAuthenticity, logger2M1214a);
        if (AndroidVersion.f36465a.m33753j()) {
            ZipPathValidator.clearCallback();
        }
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: g */
    public EventsDataSource mo12927g(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new AdGuardEventsDataSource((SettingsManager) bundle.m39282b(Reflection.m34216b(SettingsManager.class), null), (Localization) bundle.m39282b(Reflection.m34216b(Localization.class), null), (Configurations) bundle.m39282b(Reflection.m34216b(Configurations.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: h */
    public EventsPropertiesProvider mo12928h(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new AdGuardEventsPropertiesProvider((BuildAuthenticity) bundle.m39282b(Reflection.m34216b(BuildAuthenticity.class), null), (GeneralSettingsStorage) bundle.m39282b(Reflection.m34216b(GeneralSettingsStorage.class), null), (PlusSettingsStorage) bundle.m39282b(Reflection.m34216b(PlusSettingsStorage.class), null), (Bus) bundle.m39282b(Reflection.m34216b(Bus.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: i */
    public EventsSender mo12929i(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new AdGuardEventsSender((DevSettingsStorage) bundle.m39282b(Reflection.m34216b(DevSettingsStorage.class), null), (Links) bundle.m39282b(Reflection.m34216b(Links.class), null), (HttpClient) bundle.m39282b(Reflection.m34216b(HttpClient.class), null), (JsonSerializer2) bundle.m39282b(Reflection.m34216b(JsonSerializer2.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: p */
    public MigrationManager mo12930p(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        AppMigrationAdapterFactory appMigrationAdapterFactory = (AppMigrationAdapterFactory) bundle.m39282b(Reflection.m34216b(AppMigrationAdapterFactory.class), null);
        AppTimelineProvider appTimelineProvider = (AppTimelineProvider) bundle.m39282b(Reflection.m34216b(AppTimelineProvider.class), null);
        return new OutcomeRecordingMigrationManager(new MigrationManagerImpl((Bus) bundle.m39282b(Reflection.m34216b(Bus.class), null), (IpcLocker) bundle.m39282b(Reflection.m34216b(IpcLocker.class), null), (C9679j) bundle.m39282b(Reflection.m34216b(C9679j.class), null), appTimelineProvider.mo37696a(appMigrationAdapterFactory), appTimelineProvider.mo37697b(appMigrationAdapterFactory), new AndroidCleanSlateExecutor(requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), null, 2, null), (Threading) bundle.m39282b(Reflection.m34216b(Threading.class), null)), (MigrationOutcomeKeeper) bundle.m39282b(Reflection.m34216b(MigrationOutcomeKeeper.class), null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRespawnConfigurator(Context context, Threading threading, String name) {
        super(name, new C10450g("base", context), threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(name, "name");
        DI.f41138a.m39278i(KitDIRuntime.m34348a());
    }

    /* JADX INFO: renamed from: M */
    public final void m38836M() {
    }
}
