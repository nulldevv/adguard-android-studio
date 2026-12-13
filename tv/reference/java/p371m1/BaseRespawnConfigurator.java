package p371m1;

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
import java.util.concurrent.ExecutionException;
import kotlin.PeriodicUpdateJobFactory;
import kotlin.PeriodicUpdateJobId;
import kotlin.PeriodicUpdatesManager;
import p000A.ExtensionsManager3;
import p000A.ExtensionsManagerImpl;
import p005A4.C0037a;
import p005A4.Icon;
import p009B.FilteringDataResolver;
import p009B.FilteringDataResolverImpl;
import p009B.InitialSafeBrowsingUpdateAssistant;
import p010B0.NotificationManager;
import p010B0.PrivateDnsConflictNotificationPresenter;
import p010B0.SlowDownNotificationManager;
import p012B2.ReceiverExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p018C.FlmBootstrapAfterMigration;
import p018C.FlmBootstrapImpl;
import p018C.FlmFilterCrudDelegate;
import p018C.FlmUpdateDelegate;
import p019C0.OutboundProxyManager;
import p019C0.OutboundProxyManagerImpl;
import p027D.PermissionsProvider;
import p036E.FilterAppsStore;
import p036E.FilterAppsStoreImpl;
import p036E.FilteringLogFilterSettings;
import p036E.FilteringLogManager;
import p037E0.PlusManager;
import p037E0.PlusManagerImpl;
import p045F.FirewallManager;
import p045F.FirewallManagerImpl;
import p054G.HomeStoryCardsManager;
import p054G.HomeStoryCardsManagerImpl;
import p063H.HttpsFilteringManager;
import p063H.HttpsFilteringManagerImpl;
import p063H.MagiskHelper;
import p063H.MagiskHelperImpl;
import p064H0.ActiveProtectionState;
import p064H0.ActiveProtectionStateImpl;
import p064H0.PlusManagerBackendSupporter;
import p064H0.PlusManagerBackendSupporterImpl;
import p064H0.PlusManagerNotificationAssistant;
import p064H0.PlusManagerNotificationAssistantImpl;
import p066H2.ResolveApplicationId;
import p066H2.ResolveApplicationIdImpl;
import p072I.IconsProvider;
import p073I0.PrivateBrowserManager;
import p073I0.PrivateBrowserManagerImpl;
import p075I2.ConnectivityManager;
import p075I2.ConnectivityStateProvider;
import p081J.ExportTimelineTerminalProvider;
import p081J.ImpExFileExtensionResolver;
import p081J.ImpExFileExtensionResolverImpl;
import p081J.ImpExMigrationManagerFactory;
import p081J.ImpExMigrationManagerFactoryImpl;
import p081J.ImpExMigrationStorageFactory;
import p081J.ImpExMigrationStorageFactoryImpl;
import p081J.ImpExTimelineTerminalsProviderImpl;
import p081J.ImportTimelineTerminalsProvider;
import p081J.StorageImpExManager;
import p081J.StorageImpExManagerImpl;
import p082J0.PrivateDnsConflictManagerImpl;
import p084J2.DeviceScreenStateAssistant;
import p090K.CategorizationAssistant;
import p090K.CategorizationAssistant2;
import p090K.ExportAssistant;
import p090K.ExportAssistantImpl;
import p090K.ImportAssistant;
import p090K.ImportAssistantImpl;
import p090K.TimelinePointIdentificationAssistant;
import p090K.TimelinePointIdentificationAssistantImpl;
import p091K0.ProcessManager;
import p091K0.ProcessManagerImpl;
import p093K2.DnsServersDataResolver;
import p093K2.DnsServersManager;
import p093K2.DnsServersModuleDi;
import p093K2.DnsServersStorage;
import p093K2.DnsValidator;
import p100L0.PromotionCampaignFactory;
import p100L0.PromotionManager;
import p100L0.PromotionManagerImpl;
import p108M.ImpExDataConverter;
import p108M.ImpExDataConverterImpl;
import p111M2.EventsDataSource;
import p111M2.EventsManager;
import p111M2.EventsManagerImpl;
import p111M2.EventsPropertiesProvider;
import p111M2.EventsSender;
import p118N0.PauseAutoResumeTrigger;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p120N2.ExperimentManager;
import p120N2.ExperimentSlotConfig;
import p120N2.ExperimentSource;
import p120N2.ExperimentStorage;
import p120N2.ExperimentStorageImpl;
import p120N2.ProductExperiment;
import p128O1.DefaultSuggestionFetcher;
import p128O1.DefaultSuggestionProvider;
import p128O1.SuggestionFetcher;
import p128O1.SuggestionProvider;
import p129O2.JobId;
import p146Q1.NotificationIntentFactory;
import p148Q3.SymbioteCommander;
import p155R1.LocaleSwitchAssistant2;
import p155R1.SymbioteCommander2;
import p162S.FilteringLogImpexParamsApplier;
import p162S.FilteringLogImpexParamsProvider;
import p163S0.ProtectionSettingsManager;
import p163S0.ProtectionSettingsManagerAssistant;
import p163S0.ProtectionSettingsManagerAssistantImpl;
import p163S0.ProtectionSettingsManagerImpl;
import p164S1.AppThemeResolver;
import p172T0.SamsungPayManager;
import p172T0.SamsungPayManagerImpl;
import p173T1.PerAppLanguageManager2;
import p174T2.HttpClient;
import p174T2.HttpClientConfiguration;
import p174T2.HttpDataUsage2;
import p181U0.SettingsManager;
import p181U0.SettingsManagerImpl;
import p199W0.StatisticsDataResolver;
import p199W0.StatisticsDataResolverImpl;
import p199W0.StatisticsManager;
import p219Y2.ScreenStateReceiver;
import p228Z2.AndroidRespawnConfigurator;
import p238a3.JsonSerializer2;
import p260c1.RoutingManager;
import p281d1.UiSettingsDataResolver;
import p281d1.UiSettingsDataResolverImpl;
import p281d1.UiSettingsManager;
import p281d1.UiSettingsManagerImpl;
import p282d2.AppStoreDetector;
import p282d2.AppStoreDetectorImpl;
import p291e1.FiltersUpdater;
import p291e1.UpdateManager2;
import p299f.UpdateModulesOnAppInitializedEvent;
import p301f1.VpnSettingsManager;
import p301f1.VpnSettingsManagerImpl;
import p319h.ApplicationExitManager;
import p319h.ApplicationExitManagerImpl;
import p319h.AppsProvider;
import p319h.CRLiteManager;
import p319h.LocalizedContextProvider;
import p319h.LogLevelManager;
import p319h.LogLevelManagerImpl;
import p319h.LoggerConfigurator2;
import p319h.ManagedAppsProvider;
import p319h.PcapManager;
import p320h0.ImpExSettingsByLinkManager;
import p320h0.ImpExSettingsByLinkManagerImpl;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p323h3.SystemCallConfiguration;
import p329i.ApplicationUpdateManager;
import p330i0.DefaultProtectionRestartDecision;
import p330i0.IntegrationManager;
import p330i0.IntegrationManagerImpl;
import p330i0.ProtectionRestartDecision;
import p333i3.StorageBootstrapper;
import p339j.ApplySettingsManager;
import p340j0.ProcessInfoProvider;
import p342j2.IntegrationReceiver;
import p349k.AutomationManager;
import p349k.AutomationManagerImpl;
import p349k.UpdatesAutomatableModule;
import p350k0.LocalizationManager;
import p350k0.LocalizationManagerImpl;
import p352k2.AndroidFlmPlatformEnvironment;
import p352k2.FlmAdapters;
import p352k2.FlmConfigurationFactory;
import p352k2.FlmPlatformEnvironment;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseAdapterImpl;
import p353k3.DatabaseInfo;
import p360l0.LogDataManager;
import p360l0.LogDataSections;
import p361l1.CloseSystemDialogsReceiver;
import p361l1.FirewallNotificationReceiver;
import p361l1.NotificationCancelledReceiver;
import p361l1.PackageReceiver;
import p361l1.SlowDownNotificationReceiver;
import p361l1.SystemLocaleChangeReceiver;
import p369m.AndroidPermissionManager;
import p369m.AndroidPermissionManagerImpl;
import p370m0.AppMigrationAdapterFactory;
import p370m0.AppTimelineProvider;
import p370m0.AppTimelineProviderImpl;
import p370m0.BundledFlmPresetMaterializer;
import p370m0.FlmPresetMaterializer;
import p370m0.LiveAppMigrationAdapterFactory;
import p370m0.MigrationOutcomeKeeper;
import p370m0.MigrationOutcomeKeeperImpl;
import p370m0.OutcomeRecordingMigrationManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p379n.BatteryManager;
import p381n1.ConnectionIdFinderHolder;
import p381n1.VpnSocketProtectorHolder;
import p382n2.AndroidVersion;
import p382n2.DeviceName;
import p386n6.Collections5;
import p391o1.AssetDescriptionsSource;
import p391o1.CompaniesDataProvider;
import p391o1.DescriptionsSource;
import p393o3.InterfaceC6790a;
import p399p.BrowsersManager;
import p401p1.BatteryStatisticsStorage;
import p401p1.BatteryStatisticsStorageImpl;
import p401p1.FilteringLogStorage;
import p401p1.FilteringLogStorageImpl;
import p401p1.StatisticsStorage;
import p401p1.StatisticsStorageImpl;
import p401p1.SupportFeedbackStorage;
import p401p1.SupportFeedbackStorageImpl;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p403p3.IpcLocker;
import p409q.ConflictCaseManager;
import p409q.ConflictCaseManagerImpl;
import p411q1.DatabaseAdapterInitDecorator;
import p413q3.AndroidCleanSlateExecutor;
import p413q3.C6949j;
import p413q3.InterfaceC6946g;
import p413q3.MigrationManager;
import p413q3.MigrationManagerImpl;
import p423r3.AbstractC7007c;
import p423r3.EncryptedPreferencesAdapter;
import p423r3.PreferencesAdapter;
import p423r3.PreferencesInfoFactory;
import p429s.CrashReportingManager;
import p429s.CrashReportingManagerStorageImpl;
import p429s.SentryApiImpl;
import p431s1.Configurations;
import p431s1.DefaultConfigurations;
import p431s1.DefaultLinks;
import p431s1.DnsFilterLocalizationsSource;
import p431s1.DnsProvidersSource;
import p431s1.FilterLocalizationsSource;
import p431s1.Links;
import p431s1.PresetDnsFilterLocalizationsSource;
import p431s1.PresetDnsProvidersSource;
import p431s1.PresetFilterLocalizationsSource;
import p433s3.InterfaceC7058a;
import p433s3.ProcessFileSystemAdapter;
import p439t.DevSettingsManager;
import p441t1.AutomationSettingsStorage;
import p441t1.AutomationSettingsStorageImpl;
import p441t1.ConflictCaseSettingsStorage;
import p441t1.ConflictCaseSettingsStorageImpl;
import p441t1.DevSettingsStorage;
import p441t1.DevSettingsStorageImpl;
import p441t1.DistributionSettingsStorage;
import p441t1.DistributionSettingsStorageImpl;
import p441t1.DnsFiltersStorage;
import p441t1.DnsFiltersStorageImpl;
import p441t1.DnsServersSettingsStorageImpl;
import p441t1.DnsSettingsStorage;
import p441t1.DnsSettingsStorageImpl;
import p441t1.ExtensionsSettingsStorage;
import p441t1.ExtensionsSettingsStorageImpl;
import p441t1.FilteringPermissionsStorage;
import p441t1.FilteringPermissionsStorageImpl;
import p441t1.FilteringSettingsStorage;
import p441t1.FilteringSettingsStorageImpl;
import p441t1.FiltersStorage;
import p441t1.FiltersStorageImpl;
import p441t1.FirewallSettingsStorage;
import p441t1.FirewallSettingsStorageImpl;
import p441t1.GeneralSettingsStorage;
import p441t1.GeneralSettingsStorageImpl;
import p441t1.HomeStoryCardsStorage;
import p441t1.HomeStoryCardsStorageImpl;
import p441t1.HttpsFilteringSettingsStorage;
import p441t1.HttpsFilteringSettingsStorageImpl;
import p441t1.IntegrationSettingsStorage;
import p441t1.IntegrationSettingsStorageImpl;
import p441t1.LocalizationSettingsStorage;
import p441t1.LocalizationSettingsStorageImpl;
import p441t1.OutboundProxySettingsStorage;
import p441t1.OutboundProxySettingsStorageImpl;
import p441t1.PlusSettingsStorage;
import p441t1.PlusSettingsStorageImpl;
import p441t1.PrivateBrowserSettingsStorage;
import p441t1.PrivateBrowserSettingsStorageImpl;
import p441t1.ProtectionSettingsStorage;
import p441t1.ProtectionSettingsStorageImpl;
import p441t1.SamsungPaySettingsStorage;
import p441t1.SamsungPaySettingsStorageImpl;
import p441t1.StorageFactoryImpl;
import p441t1.UiSettingsStorage;
import p441t1.UiSettingsStorageImpl;
import p441t1.VpnServiceSettingsStorage;
import p441t1.VpnServiceSettingsStorageImpl;
import p441t1.WidgetSettingsStorage;
import p441t1.WidgetSettingsStorageImpl;
import p443t3.InterfaceC7168a;
import p444t4.Android2;
import p444t4.BuildAuthenticity;
import p444t4.DateStringProviderImpl;
import p444t4.DexChecksumBuildAuthenticity;
import p444t4.MemCache;
import p444t4.Threader;
import p449u.DeviceManager;
import p453u3.AndroidZipperFactory;
import p459v.DistributionManager;
import p459v.DistributionManagerImpl;
import p469w.AdGuardDnsValidator;
import p469w.DnsFilteringManager;
import p469w.DnsFilteringManagerImpl;
import p479x.AdGuardEventsDataSource;
import p479x.AdGuardEventsPropertiesProvider;
import p479x.AdGuardEventsSender;
import p492y2.C7566g;
import p492y2.DI;
import p492y2.DIDependencyBundle;
import p499z.HomeBasicLevelExperiment;
import p499z.ProtectionExperiment;
import p502z2.LocalVpnRoutingProvider;
import p502z2.PrivateDnsConflictManager;
import p502z2.PrivateDnsWatcher2;
import p502z2.PrivateDnsWatcherImpl;
import p509F2.Logger2;
import p509F2.LoggerConfigurator;
import p509F2.LoggerFactory;
import p513X2.ListPrinterPackager;
import p514Y0.PeriodicStatisticsMergeJobFactory;
import p514Y0.PeriodicStatisticsMergeManager;
import p521j3.PreferencesAdapterBootstrapDecorator;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.AdaptedFunctionReference;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p523o2.KitDIRuntime;

/* JADX INFO: renamed from: m1.d, reason: use source file name */
/* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J/\u0010.\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\fJ\u0013\u00105\u001a\u00020\u0006*\u000204H\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, m19802d2 = {"Lm1/d;", "LZ2/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/M;", "threading", "", Action.NAME_ATTRIBUTE, "<init>", "(Landroid/content/Context;Lp2/M;Ljava/lang/String;)V", "Lm6/E;", "b", "()V", "c", DateTokenConverter.CONVERTER_KEY, "e", "a", "Ly2/e;", "bundle", "Ly2/g;", "requisite", "Lq3/h;", "p", "(Ly2/e;Ly2/g;)Lq3/h;", "LM2/r;", "g", "(Ly2/e;Ly2/g;)LM2/r;", "LM2/u;", "h", "(Ly2/e;Ly2/g;)LM2/u;", "LM2/w;", IntegerTokenConverter.CONVERTER_KEY, "(Ly2/e;Ly2/g;)LM2/w;", "Lk2/f;", "I", "(Landroid/content/Context;)Lk2/f;", "prefsName", "Lr3/b;", "H", "(Ly2/e;Ljava/lang/String;)Lr3/b;", "Ls1/a;", "configurations", "Lt4/c;", "buildAuthenticity", "LF2/n;", "log", "J", "(Landroid/content/Context;Ls1/a;Lt4/c;LF2/n;)V", "K", "(Landroid/content/Context;)V", "L", "M", "Lcom/adguard/corelibs/CoreLibs$Versions;", "N", "(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class BaseRespawnConfigurator extends AndroidRespawnConfigurator {

    /* JADX INFO: renamed from: m1.d$a */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18080a;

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
            f18080a = iArr;
        }
    }

    /* JADX INFO: renamed from: m1.d$b */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: m1.d$b$a */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/k;", "a", "()Lh/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<LoggerConfigurator2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18082e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f18083i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f18082e = dIDependencyBundle;
                this.f18083i = baseRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator2 invoke() {
                return new LoggerConfigurator2((InterfaceC7058a) this.f18082e.m26168b(Reflection.m19809b(InterfaceC7058a.class), null), (ProcessFileSystemAdapter) this.f18082e.m26168b(Reflection.m19809b(ProcessFileSystemAdapter.class), null), this.f18083i.mo8355k());
            }
        }

        /* JADX INFO: renamed from: m1.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF2/o;", "a", "()LF2/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7828b extends Lambda implements InterfaceC0107a<LoggerConfigurator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18084e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7828b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18084e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator invoke() {
                return (LoggerConfigurator) this.f18084e.m26168b(Reflection.m19809b(LoggerConfigurator2.class), null);
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m21204a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(LoggerConfigurator2.class), new a(inflate, BaseRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(LoggerConfigurator.class), new C7828b(inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m21204a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m1.d$c */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: m1.d$c$A */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/o;", "a", "()LJ/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class A extends Lambda implements InterfaceC0107a<StorageImpExManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18086e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18086e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StorageImpExManager invoke() {
                Configurations configurations = (Configurations) this.f18086e.m26168b(Reflection.m19809b(Configurations.class), null);
                SettingsManager settingsManager = (SettingsManager) this.f18086e.m26168b(Reflection.m19809b(SettingsManager.class), null);
                PlusManager plusManager = (PlusManager) this.f18086e.m26168b(Reflection.m19809b(PlusManager.class), null);
                AutomationManager automationManager = (AutomationManager) this.f18086e.m26168b(Reflection.m19809b(AutomationManager.class), null);
                ConflictCaseManager conflictCaseManager = (ConflictCaseManager) this.f18086e.m26168b(Reflection.m19809b(ConflictCaseManager.class), null);
                FirewallManager firewallManager = (FirewallManager) this.f18086e.m26168b(Reflection.m19809b(FirewallManager.class), null);
                HttpsFilteringManager httpsFilteringManager = (HttpsFilteringManager) this.f18086e.m26168b(Reflection.m19809b(HttpsFilteringManager.class), null);
                IntegrationManager integrationManager = (IntegrationManager) this.f18086e.m26168b(Reflection.m19809b(IntegrationManager.class), null);
                LocalizationManager localizationManager = (LocalizationManager) this.f18086e.m26168b(Reflection.m19809b(LocalizationManager.class), null);
                OutboundProxyManager outboundProxyManager = (OutboundProxyManager) this.f18086e.m26168b(Reflection.m19809b(OutboundProxyManager.class), null);
                ProtectionSettingsManager protectionSettingsManager = (ProtectionSettingsManager) this.f18086e.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null);
                SamsungPayManager samsungPayManager = (SamsungPayManager) this.f18086e.m26168b(Reflection.m19809b(SamsungPayManager.class), null);
                ExtensionsManager3 extensionsManager3 = (ExtensionsManager3) this.f18086e.m26168b(Reflection.m19809b(ExtensionsManager3.class), null);
                FilteringManager filteringManager = (FilteringManager) this.f18086e.m26168b(Reflection.m19809b(FilteringManager.class), null);
                DnsFilteringManager dnsFilteringManager = (DnsFilteringManager) this.f18086e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null);
                UiSettingsManager uiSettingsManager = (UiSettingsManager) this.f18086e.m26168b(Reflection.m19809b(UiSettingsManager.class), null);
                VpnSettingsManager vpnSettingsManager = (VpnSettingsManager) this.f18086e.m26168b(Reflection.m19809b(VpnSettingsManager.class), null);
                PrivateBrowserManager privateBrowserManager = (PrivateBrowserManager) this.f18086e.m26168b(Reflection.m19809b(PrivateBrowserManager.class), null);
                FilteringLogImpexParamsProvider filteringLogImpexParamsProvider = (FilteringLogImpexParamsProvider) this.f18086e.m26168b(Reflection.m19809b(FilteringLogManager.class), null);
                FilteringLogImpexParamsApplier filteringLogImpexParamsApplier = (FilteringLogImpexParamsApplier) this.f18086e.m26168b(Reflection.m19809b(FilteringLogManager.class), null);
                InterfaceC7168a interfaceC7168a = (InterfaceC7168a) this.f18086e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null);
                SerialWorkExecutor serialWorkExecutorMo22973b = ((Threading) this.f18086e.m26168b(Reflection.m19809b(Threading.class), null)).mo22973b("storage-impex-manager");
                Locale US = Locale.US;
                Intrinsics.m19858e(US, "US");
                return new StorageImpExManagerImpl(configurations, settingsManager, plusManager, automationManager, conflictCaseManager, firewallManager, httpsFilteringManager, integrationManager, localizationManager, outboundProxyManager, protectionSettingsManager, samsungPayManager, extensionsManager3, filteringManager, dnsFilteringManager, uiSettingsManager, vpnSettingsManager, privateBrowserManager, filteringLogImpexParamsProvider, filteringLogImpexParamsApplier, interfaceC7168a, serialWorkExecutorMo22973b, new DateStringProviderImpl(US), (CategorizationAssistant) this.f18086e.m26168b(Reflection.m19809b(CategorizationAssistant.class), null), (TimelinePointIdentificationAssistant) this.f18086e.m26168b(Reflection.m19809b(TimelinePointIdentificationAssistant.class), null), (ImportAssistant) this.f18086e.m26168b(Reflection.m19809b(ImportAssistant.class), null), (ExportAssistant) this.f18086e.m26168b(Reflection.m19809b(ExportAssistant.class), null), (ImpExFileExtensionResolver) this.f18086e.m26168b(Reflection.m19809b(ImpExFileExtensionResolver.class), null), (ImpExMigrationStorageFactory) this.f18086e.m26168b(Reflection.m19809b(ImpExMigrationStorageFactory.class), null), (ImpExMigrationManagerFactory) this.f18086e.m26168b(Reflection.m19809b(ImpExMigrationManagerFactory.class), null), (ExportTimelineTerminalProvider) this.f18086e.m26168b(Reflection.m19809b(ExportTimelineTerminalProvider.class), null), (ImportTimelineTerminalsProvider) this.f18086e.m26168b(Reflection.m19809b(ImportTimelineTerminalsProvider.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$A0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/g;", "a", "()LH0/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class A0 extends Lambda implements InterfaceC0107a<PlusManagerNotificationAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18087e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18088i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18087e = c7566g;
                this.f18088i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManagerNotificationAssistant invoke() {
                return new PlusManagerNotificationAssistantImpl(this.f18087e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f18088i.m26168b(Reflection.m19809b(NotificationManager.class), null), (UiSettingsManager) this.f18088i.m26168b(Reflection.m19809b(UiSettingsManager.class), null), (EventsManager) this.f18088i.m26168b(Reflection.m19809b(EventsManager.class), null), (NotificationIntentFactory) this.f18088i.m26168b(Reflection.m19809b(NotificationIntentFactory.class), null), (Threading) this.f18088i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$A1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK/c;", "a", "()LK/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class A1 extends Lambda implements InterfaceC0107a<ExportAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18089e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18089e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportAssistant invoke() {
                return new ExportAssistantImpl((InterfaceC6790a) this.f18089e.m26168b(Reflection.m19809b(InterfaceC6790a.class), null), (ImpExDataConverter) this.f18089e.m26168b(Reflection.m19809b(ImpExDataConverter.class), null), (AndroidZipperFactory) this.f18089e.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f18089e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), ((Configurations) this.f18089e.m26168b(Reflection.m19809b(Configurations.class), null)).getAppVersion());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$B */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk0/a;", "a", "()Lk0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class B extends Lambda implements InterfaceC0107a<LocalizationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18090e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18090e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocalizationManager invoke() {
                return new LocalizationManagerImpl((LocalizationSettingsStorage) this.f18090e.m26168b(Reflection.m19809b(LocalizationSettingsStorage.class), null), (Localization) this.f18090e.m26168b(Reflection.m19809b(Localization.class), null), (Links) this.f18090e.m26168b(Reflection.m19809b(Links.class), null), (HttpClient) this.f18090e.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18090e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (FilterLocalizationsSource) this.f18090e.m26168b(Reflection.m19809b(FilterLocalizationsSource.class), null), (DnsFilterLocalizationsSource) this.f18090e.m26168b(Reflection.m19809b(DnsFilterLocalizationsSource.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$B0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/b;", "a", "()Lcom/adguard/android/service/protectionstate/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class B0 extends Lambda implements InterfaceC0107a<ProtectionStateServiceSupporter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18091e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18092i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18091e = c7566g;
                this.f18092i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionStateServiceSupporter invoke() {
                return new ProtectionStateServiceSupporter(this.f18091e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (OutboundProxyManager) this.f18092i.m26168b(Reflection.m19809b(OutboundProxyManager.class), null), (SettingsManager) this.f18092i.m26168b(Reflection.m19809b(SettingsManager.class), null), (IntegrationManager) this.f18092i.m26168b(Reflection.m19809b(IntegrationManager.class), null), (Bus) this.f18092i.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18092i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$B1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK/e;", "a", "()LK/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class B1 extends Lambda implements InterfaceC0107a<ImportAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18093e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18093e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportAssistant invoke() {
                return new ImportAssistantImpl((PreferencesInfoFactory) this.f18093e.m26168b(Reflection.m19809b(PreferencesInfoFactory.class), null), (ImpExDataConverter) this.f18093e.m26168b(Reflection.m19809b(ImpExDataConverter.class), null), new StorageFactoryImpl((JsonSerializer2) this.f18093e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (DnsProvidersSource) this.f18093e.m26168b(Reflection.m19809b(DnsProvidersSource.class), null), (DnsServersDataResolver) this.f18093e.m26168b(Reflection.m19809b(DnsServersDataResolver.class), null)), (FilteringDataResolver) this.f18093e.m26168b(Reflection.m19809b(FilteringDataResolver.class), null), (UiSettingsDataResolver) this.f18093e.m26168b(Reflection.m19809b(UiSettingsDataResolver.class), null), (JsonSerializer2) this.f18093e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$C */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ll0/a;", "a", "()Ll0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C extends Lambda implements InterfaceC0107a<LogDataManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18094e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18094e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LogDataManager invoke() {
                return new LogDataManager(new LogDataSections((GeneralSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(GeneralSettingsStorage.class), null), (PlusSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(PlusSettingsStorage.class), null), (DistributionSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(DistributionSettingsStorage.class), null), (AutomationSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(AutomationSettingsStorage.class), null), (ConflictCaseSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(ConflictCaseSettingsStorage.class), null), (FirewallSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(FirewallSettingsStorage.class), null), (HttpsFilteringSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(HttpsFilteringSettingsStorage.class), null), (FilteringPermissionsStorage) this.f18094e.m26168b(Reflection.m19809b(FilteringPermissionsStorage.class), null), (IntegrationSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(IntegrationSettingsStorage.class), null), (OutboundProxySettingsStorage) this.f18094e.m26168b(Reflection.m19809b(OutboundProxySettingsStorage.class), null), (ProtectionSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(ProtectionSettingsStorage.class), null), (SamsungPaySettingsStorage) this.f18094e.m26168b(Reflection.m19809b(SamsungPaySettingsStorage.class), null), (ExtensionsSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(ExtensionsSettingsStorage.class), null), (FiltersStorage) this.f18094e.m26168b(Reflection.m19809b(FiltersStorage.class), null), (FilteringSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(FilteringSettingsStorage.class), null), (DnsSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(DnsSettingsStorage.class), null), (DnsFiltersStorage) this.f18094e.m26168b(Reflection.m19809b(DnsFiltersStorage.class), null), (DnsServersStorage) this.f18094e.m26168b(Reflection.m19809b(DnsServersStorage.class), null), (VpnServiceSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(VpnServiceSettingsStorage.class), null), (UiSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(UiSettingsStorage.class), null), (PrivateBrowserSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(PrivateBrowserSettingsStorage.class), null), (DevSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(DevSettingsStorage.class), null), (WidgetSettingsStorage) this.f18094e.m26168b(Reflection.m19809b(WidgetSettingsStorage.class), null), (FilteringLogStorage) this.f18094e.m26168b(Reflection.m19809b(FilteringLogStorage.class), null), (HomeStoryCardsStorage) this.f18094e.m26168b(Reflection.m19809b(HomeStoryCardsStorage.class), null)), (StorageImpExManager) this.f18094e.m26168b(Reflection.m19809b(StorageImpExManager.class), null), (PcapManager) this.f18094e.m26168b(Reflection.m19809b(PcapManager.class), null), (Configurations) this.f18094e.m26168b(Reflection.m19809b(Configurations.class), null), (ConnectivityManager) this.f18094e.m26168b(Reflection.m19809b(ConnectivityManager.class), null), (PrivateDnsConflictManager) this.f18094e.m26168b(Reflection.m19809b(PrivateDnsConflictManager.class), null), (DnsFilteringManager) this.f18094e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (HttpsFilteringManager) this.f18094e.m26168b(Reflection.m19809b(HttpsFilteringManager.class), null), (AppsProvider) this.f18094e.m26168b(Reflection.m19809b(AppsProvider.class), null), (LoggerConfigurator2) this.f18094e.m26168b(Reflection.m19809b(LoggerConfigurator2.class), null), (InterfaceC7168a) this.f18094e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (Bus) this.f18094e.m26168b(Reflection.m19809b(Bus.class), null), (AndroidZipperFactory) this.f18094e.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null), (Threader) this.f18094e.m26168b(Reflection.m19809b(Threader.class), null), (JsonSerializer2) this.f18094e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18094e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$C0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/service/SamsungPayService$a;", "a", "()Lcom/adguard/android/service/SamsungPayService$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C0 extends Lambda implements InterfaceC0107a<SamsungPayService.C3592a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18095e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18096i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18095e = c7566g;
                this.f18096i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPayService.C3592a invoke() {
                return new SamsungPayService.C3592a(this.f18095e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPayManager) this.f18096i.m26168b(Reflection.m19809b(SamsungPayManager.class), null), (AndroidPermissionManager) this.f18096i.m26168b(Reflection.m19809b(AndroidPermissionManager.class), null), (Bus) this.f18096i.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$C1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK/g;", "a", "()LK/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C1 extends Lambda implements InterfaceC0107a<TimelinePointIdentificationAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18097e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18097e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TimelinePointIdentificationAssistant invoke() {
                return new TimelinePointIdentificationAssistantImpl((AndroidZipperFactory) this.f18097e.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f18097e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$D */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/g;", "a", "()Lh/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class D extends Lambda implements InterfaceC0107a<LogLevelManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18098e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18098e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LogLevelManager invoke() {
                return new LogLevelManagerImpl((LoggerConfigurator2) this.f18098e.m26168b(Reflection.m19809b(LoggerConfigurator2.class), null), (SettingsManager) this.f18098e.m26168b(Reflection.m19809b(SettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$D0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a;", "a", "()Lcom/adguard/android/service/WatchdogService$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class D0 extends Lambda implements InterfaceC0107a<WatchdogService.C3608a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18099e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18100i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18099e = c7566g;
                this.f18100i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WatchdogService.C3608a invoke() {
                return new WatchdogService.C3608a(this.f18099e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (ProtectionManager) this.f18100i.m26168b(Reflection.m19809b(ProtectionManager.class), null), (SettingsManager) this.f18100i.m26168b(Reflection.m19809b(SettingsManager.class), null), (Bus) this.f18100i.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$D1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/m;", "a", "()LJ/m;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class D1 extends Lambda implements InterfaceC0107a<ImpExTimelineTerminalsProviderImpl> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18101e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18102i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18101e = c7566g;
                this.f18102i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExTimelineTerminalsProviderImpl invoke() {
                return new ImpExTimelineTerminalsProviderImpl(this.f18101e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (InterfaceC7168a) this.f18102i.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (AndroidZipperFactory) this.f18102i.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null), (JsonSerializer2) this.f18102i.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18102i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$E */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB0/e;", "a", "()LB0/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class E extends Lambda implements InterfaceC0107a<SlowDownNotificationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18103e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18103e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SlowDownNotificationManager invoke() {
                return new SlowDownNotificationManager((SettingsManager) this.f18103e.m26168b(Reflection.m19809b(SettingsManager.class), null), (FilteringManager) this.f18103e.m26168b(Reflection.m19809b(FilteringManager.class), null), (VpnSettingsManager) this.f18103e.m26168b(Reflection.m19809b(VpnSettingsManager.class), null), (NotificationManager) this.f18103e.m26168b(Reflection.m19809b(NotificationManager.class), null), (ProtectionManager) this.f18103e.m26168b(Reflection.m19809b(ProtectionManager.class), null), (LogLevelManager) this.f18103e.m26168b(Reflection.m19809b(LogLevelManager.class), null), (Bus) this.f18103e.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$E0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ln1/l;", "a", "()Ln1/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class E0 extends Lambda implements InterfaceC0107a<VpnSocketProtectorHolder> {

            /* JADX INFO: renamed from: e */
            public static final E0 f18104e = new E0();

            public E0() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnSocketProtectorHolder invoke() {
                return new VpnSocketProtectorHolder();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$E1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/d;", "a", "()LJ/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class E1 extends Lambda implements InterfaceC0107a<ExportTimelineTerminalProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18105e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18105e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportTimelineTerminalProvider invoke() {
                return (ExportTimelineTerminalProvider) this.f18105e.m26168b(Reflection.m19809b(ImpExTimelineTerminalsProviderImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$F */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB0/c;", "a", "()LB0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class F extends Lambda implements InterfaceC0107a<NotificationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18106e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18107i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18106e = c7566g;
                this.f18107i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NotificationManager invoke() {
                return new NotificationManager(this.f18106e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (LocaleSwitchAssistant2) this.f18107i.m26168b(Reflection.m19809b(LocaleSwitchAssistant2.class), null), (Bus) this.f18107i.m26168b(Reflection.m19809b(Bus.class), null), (Threader) this.f18107i.m26168b(Reflection.m19809b(Threader.class), null), (Threading) this.f18107i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$F0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ln1/c;", "a", "()Ln1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class F0 extends Lambda implements InterfaceC0107a<ConnectionIdFinderHolder> {

            /* JADX INFO: renamed from: e */
            public static final F0 f18108e = new F0();

            public F0() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectionIdFinderHolder invoke() {
                return new ConnectionIdFinderHolder();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$F1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/n;", "a", "()LJ/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class F1 extends Lambda implements InterfaceC0107a<ImportTimelineTerminalsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18109e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18109e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportTimelineTerminalsProvider invoke() {
                return (ImportTimelineTerminalsProvider) this.f18109e.m26168b(Reflection.m19809b(ImpExTimelineTerminalsProviderImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$G */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LO1/d;", "a", "()LO1/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class G extends Lambda implements InterfaceC0107a<SuggestionProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18110e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18110e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SuggestionProvider invoke() {
                return new DefaultSuggestionProvider((SuggestionFetcher) this.f18110e.m26168b(Reflection.m19809b(SuggestionFetcher.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$G0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt3/a;", "a", "()Lt3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class G0 extends Lambda implements InterfaceC0107a<InterfaceC7168a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f18111e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18112i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G0(BaseRespawnConfigurator baseRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18111e = baseRespawnConfigurator;
                this.f18112i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC7168a invoke() {
                BaseRespawnConfigurator baseRespawnConfigurator = this.f18111e;
                return baseRespawnConfigurator.mo8363t(this.f18112i, baseRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$G1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/e;", "a", "()LJ/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class G1 extends Lambda implements InterfaceC0107a<ImpExFileExtensionResolver> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18113e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G1(C7566g c7566g) {
                super(0);
                this.f18113e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExFileExtensionResolver invoke() {
                return new ImpExFileExtensionResolverImpl(this.f18113e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$H */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC0/d;", "a", "()LC0/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class H extends Lambda implements InterfaceC0107a<OutboundProxyManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18114e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18115i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18114e = c7566g;
                this.f18115i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxyManager invoke() {
                return new OutboundProxyManagerImpl(this.f18114e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (OutboundProxySettingsStorage) this.f18115i.m26168b(Reflection.m19809b(OutboundProxySettingsStorage.class), null), (AutomationManager) this.f18115i.m26168b(Reflection.m19809b(AutomationManager.class), null), (AppsProvider) this.f18115i.m26168b(Reflection.m19809b(AppsProvider.class), null), (Localization) this.f18115i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18115i.m26168b(Reflection.m19809b(Bus.class), null), (VpnSocketProtectorHolder) this.f18115i.m26168b(Reflection.m19809b(VpnSocketProtectorHolder.class), null), (Threading) this.f18115i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$H0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LW0/b;", "a", "()LW0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class H0 extends Lambda implements InterfaceC0107a<StatisticsDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final H0 f18116e = new H0();

            public H0() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsDataResolver invoke() {
                return new StatisticsDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$H1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/j;", "a", "()LJ/j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class H1 extends Lambda implements InterfaceC0107a<ImpExMigrationStorageFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18117e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18117e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExMigrationStorageFactory invoke() {
                return new ImpExMigrationStorageFactoryImpl((InterfaceC7168a) this.f18117e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (Threading) this.f18117e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$I */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/m;", "a", "()Lh/m;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class I extends Lambda implements InterfaceC0107a<PcapManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18118e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18118e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PcapManager invoke() {
                return new PcapManager((InterfaceC7168a) this.f18118e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$I0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/e$e;", "a", "()Lh/e$e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class I0 extends Lambda implements InterfaceC0107a<CRLiteManager.e> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18119e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18119e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CRLiteManager.e invoke() {
                return new CRLiteManager.e((UpdateManager2) this.f18119e.m26168b(Reflection.m19809b(UpdateManager2.class), null), (Bus) this.f18119e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18119e.m26168b(Reflection.m19809b(Threading.class), null), false, 8, null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$I1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm0/b;", "a", "()Lm0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class I1 extends Lambda implements InterfaceC0107a<AppTimelineProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18120e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18121i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public I1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18120e = c7566g;
                this.f18121i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppTimelineProvider invoke() {
                return new AppTimelineProviderImpl(this.f18120e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (JsonSerializer2) this.f18121i.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$J */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LD0/c;", "a", "()LD0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class J extends Lambda implements InterfaceC0107a<PeriodicUpdatesManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18122e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18123i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18122e = c7566g;
                this.f18123i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicUpdatesManager invoke() {
                return new PeriodicUpdatesManager(this.f18122e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f18123i.m26168b(Reflection.m19809b(Configurations.class), null), (Bus) this.f18123i.m26168b(Reflection.m19809b(Bus.class), null), (SettingsManager) this.f18123i.m26168b(Reflection.m19809b(SettingsManager.class), null), (PeriodicUpdateJobFactory) this.f18123i.m26168b(Reflection.m19809b(PeriodicUpdateJobFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$J0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ld2/c;", "a", "()Ld2/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class J0 extends Lambda implements InterfaceC0107a<AppStoreDetector> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18124e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J0(C7566g c7566g) {
                super(0);
                this.f18124e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppStoreDetector invoke() {
                return new AppStoreDetectorImpl(this.f18124e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$J1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk2/f;", "a", "()Lk2/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class J1 extends Lambda implements InterfaceC0107a<FlmPlatformEnvironment> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f18125e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18126i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J1(BaseRespawnConfigurator baseRespawnConfigurator, C7566g c7566g) {
                super(0);
                this.f18125e = baseRespawnConfigurator;
                this.f18126i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmPlatformEnvironment invoke() {
                return this.f18125e.m21198I(this.f18126i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$K */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LY0/c;", "a", "()LY0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class K extends Lambda implements InterfaceC0107a<PeriodicStatisticsMergeManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18127e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18128i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18127e = c7566g;
                this.f18128i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicStatisticsMergeManager invoke() {
                return new PeriodicStatisticsMergeManager(this.f18127e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f18128i.m26168b(Reflection.m19809b(Configurations.class), null), (PeriodicStatisticsMergeJobFactory) this.f18128i.m26168b(Reflection.m19809b(PeriodicStatisticsMergeJobFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$K0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH2/a;", "a", "()LH2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class K0 extends Lambda implements InterfaceC0107a<ResolveApplicationId> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18129e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K0(C7566g c7566g) {
                super(0);
                this.f18129e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ResolveApplicationId invoke() {
                return new ResolveApplicationIdImpl(this.f18129e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$K1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo1/d;", "a", "()Lo1/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class K1 extends Lambda implements InterfaceC0107a<CompaniesDataProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18130e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18130e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CompaniesDataProvider invoke() {
                return new CompaniesDataProvider((DescriptionsSource) this.f18130e.m26168b(Reflection.m19809b(DescriptionsSource.class), null), (StatisticsDataResolver) this.f18130e.m26168b(Reflection.m19809b(StatisticsDataResolver.class), null), (JsonSerializer2) this.f18130e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$L */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LD/b;", "a", "()LD/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class L extends Lambda implements InterfaceC0107a<PermissionsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18131e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18131e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PermissionsProvider invoke() {
                return new PermissionsProvider((FilteringPermissionsStorage) this.f18131e.m26168b(Reflection.m19809b(FilteringPermissionsStorage.class), null), (AppsProvider) this.f18131e.m26168b(Reflection.m19809b(AppsProvider.class), null), (Bus) this.f18131e.m26168b(Reflection.m19809b(Bus.class), null), (JsonSerializer2) this.f18131e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18131e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$L0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH/k;", "a", "()LH/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class L0 extends Lambda implements InterfaceC0107a<MagiskHelper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18132e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L0(C7566g c7566g) {
                super(0);
                this.f18132e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MagiskHelper invoke() {
                return new MagiskHelperImpl(this.f18132e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$L1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm0/g;", "a", "()Lm0/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class L1 extends Lambda implements InterfaceC0107a<FlmPresetMaterializer> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18133e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L1(C7566g c7566g) {
                super(0);
                this.f18133e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmPresetMaterializer invoke() {
                return new BundledFlmPresetMaterializer(this.f18133e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$M */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LE0/a;", "a", "()LE0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class M extends Lambda implements InterfaceC0107a<PlusManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18134e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18134e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManager invoke() {
                return new PlusManagerImpl((PlusSettingsStorage) this.f18134e.m26168b(Reflection.m19809b(PlusSettingsStorage.class), null), (PlusManagerBackendSupporter) this.f18134e.m26168b(Reflection.m19809b(PlusManagerBackendSupporter.class), null), (PlusManagerNotificationAssistant) this.f18134e.m26168b(Reflection.m19809b(PlusManagerNotificationAssistant.class), null), (EventsManager) this.f18134e.m26168b(Reflection.m19809b(EventsManager.class), null), (Bus) this.f18134e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18134e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$M0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/a;", "a", "()Lt1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class M0 extends Lambda implements InterfaceC0107a<AutomationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18135e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18135e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationSettingsStorage invoke() {
                return new AutomationSettingsStorageImpl((PreferencesAdapter) this.f18135e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$M1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm0/a;", "a", "()Lm0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class M1 extends Lambda implements InterfaceC0107a<AppMigrationAdapterFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18136e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18137i;

            /* JADX INFO: renamed from: m1.d$c$M1$a */
            /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lk2/e;", "configuration", "Lk2/d;", "a", "(Lk2/e;)Lk2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<FlmConfigurationFactory, FlmAdapters> {

                /* JADX INFO: renamed from: e */
                public static final a f18138e = new a();

                public a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FlmAdapters invoke(FlmConfigurationFactory configuration) {
                    Intrinsics.m19859f(configuration, "configuration");
                    return FlmAdapters.INSTANCE.m19224a(configuration);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M1(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18136e = dIDependencyBundle;
                this.f18137i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppMigrationAdapterFactory invoke() {
                return new LiveAppMigrationAdapterFactory((InterfaceC6946g) this.f18136e.m26168b(Reflection.m19809b(InterfaceC6946g.class), null), this.f18137i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FlmPlatformEnvironment) this.f18136e.m26168b(Reflection.m19809b(FlmPlatformEnvironment.class), null), (FlmPresetMaterializer) this.f18136e.m26168b(Reflection.m19809b(FlmPresetMaterializer.class), null), a.f18138e);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$N */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI0/a;", "a", "()LI0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class N extends Lambda implements InterfaceC0107a<PrivateBrowserManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18139e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18140i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18139e = c7566g;
                this.f18140i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserManager invoke() {
                return new PrivateBrowserManagerImpl(this.f18139e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (PrivateBrowserSettingsStorage) this.f18140i.m26168b(Reflection.m19809b(PrivateBrowserSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$N0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/c;", "a", "()Lt1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class N0 extends Lambda implements InterfaceC0107a<ConflictCaseSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18141e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18141e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConflictCaseSettingsStorage invoke() {
                return new ConflictCaseSettingsStorageImpl((PreferencesAdapter) this.f18141e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$N1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ/g;", "a", "()LJ/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class N1 extends Lambda implements InterfaceC0107a<ImpExMigrationManagerFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18142e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18142e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExMigrationManagerFactory invoke() {
                return new ImpExMigrationManagerFactoryImpl((Bus) this.f18142e.m26168b(Reflection.m19809b(Bus.class), null), (IpcLocker) this.f18142e.m26168b(Reflection.m19809b(IpcLocker.class), null), (C6949j) this.f18142e.m26168b(Reflection.m19809b(C6949j.class), null), (AppTimelineProvider) this.f18142e.m26168b(Reflection.m19809b(AppTimelineProvider.class), null), (Threading) this.f18142e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$O */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz2/l;", "a", "()Lz2/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class O extends Lambda implements InterfaceC0107a<PrivateDnsWatcher2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18143e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O(C7566g c7566g) {
                super(0);
                this.f18143e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateDnsWatcher2 invoke() {
                return new PrivateDnsWatcherImpl(this.f18143e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$O0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/v;", "a", "()Lt1/v;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class O0 extends Lambda implements InterfaceC0107a<FirewallSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18144e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18144e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallSettingsStorage invoke() {
                return new FirewallSettingsStorageImpl((PreferencesAdapter) this.f18144e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18144e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$O1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt4/c;", "a", "()Lt4/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class O1 extends Lambda implements InterfaceC0107a<BuildAuthenticity> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18145e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public O1(C7566g c7566g) {
                super(0);
                this.f18145e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BuildAuthenticity invoke() {
                return new DexChecksumBuildAuthenticity(this.f18145e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), "/serial.txt");
            }
        }

        /* JADX INFO: renamed from: m1.d$c$P */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz2/f;", "a", "()Lz2/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class P extends Lambda implements InterfaceC0107a<PrivateDnsConflictManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18146e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18146e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateDnsConflictManager invoke() {
                return new PrivateDnsConflictManagerImpl((PrivateDnsWatcher2) this.f18146e.m26168b(Reflection.m19809b(PrivateDnsWatcher2.class), null), (ProtectionManager) this.f18146e.m26168b(Reflection.m19809b(ProtectionManager.class), null), (ProtectionSettingsManager) this.f18146e.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null), new PrivateDnsConflictNotificationPresenter((NotificationManager) this.f18146e.m26168b(Reflection.m19809b(NotificationManager.class), null)), (Bus) this.f18146e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18146e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$P0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/B;", "a", "()Lt1/B;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class P0 extends Lambda implements InterfaceC0107a<HttpsFilteringSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18147e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f18148i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P0(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f18147e = dIDependencyBundle;
                this.f18148i = baseRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringSettingsStorage invoke() {
                return new HttpsFilteringSettingsStorageImpl((PreferencesAdapter) this.f18147e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), this.f18148i.m21197H(this.f18147e, "encrypted-certificates"), (JsonSerializer2) this.f18147e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$P1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm/a;", "a", "()Lm/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class P1 extends Lambda implements InterfaceC0107a<AndroidPermissionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18149e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public P1(C7566g c7566g) {
                super(0);
                this.f18149e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AndroidPermissionManager invoke() {
                return new AndroidPermissionManagerImpl(this.f18149e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Q */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN0/c;", "a", "()LN0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Q extends Lambda implements InterfaceC0107a<PauseAutoResumeTrigger> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18150e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18151i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18150e = c7566g;
                this.f18151i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PauseAutoResumeTrigger invoke() {
                return new PauseAutoResumeTrigger(this.f18150e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (DeviceScreenStateAssistant) this.f18151i.m26168b(Reflection.m19809b(DeviceScreenStateAssistant.class), null), (Bus) this.f18151i.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18151i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Q0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/p;", "a", "()Lt1/p;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Q0 extends Lambda implements InterfaceC0107a<FilteringPermissionsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18152e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18152e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringPermissionsStorage invoke() {
                return new FilteringPermissionsStorageImpl((PreferencesAdapter) this.f18152e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18152e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Q1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager;", "a", "()Lcom/adguard/android/management/ApplicationLifecycleManager;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Q1 extends Lambda implements InterfaceC0107a<ApplicationLifecycleManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18153e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Q1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18153e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationLifecycleManager invoke() {
                return new ApplicationLifecycleManager((Bus) this.f18153e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18153e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$R */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/h;", "a", "()Ls1/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class R extends Lambda implements InterfaceC0107a<Links> {

            /* JADX INFO: renamed from: e */
            public static final R f18154e = new R();

            public R() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Links invoke() {
                return new DefaultLinks();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$R0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/D;", "a", "()Lt1/D;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class R0 extends Lambda implements InterfaceC0107a<IntegrationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18155e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18155e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IntegrationSettingsStorage invoke() {
                return new IntegrationSettingsStorageImpl((PreferencesAdapter) this.f18155e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$R1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Li/d;", "a", "()Li/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class R1 extends Lambda implements InterfaceC0107a<ApplicationUpdateManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18156e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18157i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public R1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18156e = c7566g;
                this.f18157i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationUpdateManager invoke() {
                return new ApplicationUpdateManager(this.f18156e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Links) this.f18157i.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18157i.m26168b(Reflection.m19809b(SettingsManager.class), null), (NotificationManager) this.f18157i.m26168b(Reflection.m19809b(NotificationManager.class), null), (Configurations) this.f18157i.m26168b(Reflection.m19809b(Configurations.class), null), (Localization) this.f18157i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18157i.m26168b(Reflection.m19809b(Bus.class), null), (HttpClient) this.f18157i.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18157i.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18157i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$S */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lj0/a;", "a", "()Lj0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class S extends Lambda implements InterfaceC0107a<ProcessInfoProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18158e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S(C7566g c7566g) {
                super(0);
                this.f18158e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessInfoProvider invoke() {
                return new ProcessInfoProvider(this.f18158e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$S0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB/a;", "a", "()LB/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class S0 extends Lambda implements InterfaceC0107a<FilteringDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final S0 f18159e = new S0();

            public S0() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringDataResolver invoke() {
                return new FilteringDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$S1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/a;", "a", "()Lh/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class S1 extends Lambda implements InterfaceC0107a<ApplicationExitManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18160e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public S1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18160e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationExitManager invoke() {
                return new ApplicationExitManagerImpl((BatteryManager) this.f18160e.m26168b(Reflection.m19809b(BatteryManager.class), null), (ProtectionManager) this.f18160e.m26168b(Reflection.m19809b(ProtectionManager.class), null), (StatisticsManager) this.f18160e.m26168b(Reflection.m19809b(StatisticsManager.class), null), (FilteringLogManager) this.f18160e.m26168b(Reflection.m19809b(FilteringLogManager.class), null), (NotificationManager) this.f18160e.m26168b(Reflection.m19809b(NotificationManager.class), null), (Threading) this.f18160e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$T */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK0/a;", "a", "()LK0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class T extends Lambda implements InterfaceC0107a<ProcessManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18161e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T(C7566g c7566g) {
                super(0);
                this.f18161e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessManager invoke() {
                return new ProcessManagerImpl(this.f18161e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$T0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/F;", "a", "()Lt1/F;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class T0 extends Lambda implements InterfaceC0107a<LocalizationSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18162e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18162e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocalizationSettingsStorage invoke() {
                return new LocalizationSettingsStorageImpl((PreferencesAdapter) this.f18162e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18162e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$T1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/d;", "a", "()Lh/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class T1 extends Lambda implements InterfaceC0107a<AppsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18163e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18164i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public T1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18163e = c7566g;
                this.f18164i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppsProvider invoke() {
                return new AppsProvider(this.f18163e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (MemCache) this.f18164i.m26168b(Reflection.m19809b(MemCache.class), null), (Bus) this.f18164i.m26168b(Reflection.m19809b(Bus.class), null), (LocalizedContextProvider) this.f18164i.m26168b(Reflection.m19809b(LocaleSwitchAssistant2.class), null), (Threading) this.f18164i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$U */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LL0/a;", "a", "()LL0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class U extends Lambda implements InterfaceC0107a<PromotionCampaignFactory> {

            /* JADX INFO: renamed from: e */
            public static final U f18165e = new U();

            public U() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromotionCampaignFactory invoke() {
                return new PromotionCampaignFactory();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$U0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/J;", "a", "()Lt1/J;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class U0 extends Lambda implements InterfaceC0107a<OutboundProxySettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18166e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18166e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final OutboundProxySettingsStorage invoke() {
                return new OutboundProxySettingsStorageImpl((PreferencesAdapter) this.f18166e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18166e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$U1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/l;", "a", "()Lh/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class U1 extends Lambda implements InterfaceC0107a<ManagedAppsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18167e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public U1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18167e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ManagedAppsProvider invoke() {
                return (ManagedAppsProvider) this.f18167e.m26168b(Reflection.m19809b(AppsProvider.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$V */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LL0/b;", "a", "()LL0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class V extends Lambda implements InterfaceC0107a<PromotionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18168e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18168e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromotionManager invoke() {
                return new PromotionManagerImpl((Links) this.f18168e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18168e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Configurations) this.f18168e.m26168b(Reflection.m19809b(Configurations.class), null), (Localization) this.f18168e.m26168b(Reflection.m19809b(Localization.class), null), (PromotionCampaignFactory) this.f18168e.m26168b(Reflection.m19809b(PromotionCampaignFactory.class), null), (HttpClient) this.f18168e.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18168e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$V0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/P;", "a", "()Lt1/P;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class V0 extends Lambda implements InterfaceC0107a<ProtectionSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18169e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public V0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18169e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsStorage invoke() {
                return new ProtectionSettingsStorageImpl((PreferencesAdapter) this.f18169e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18169e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (InterfaceC6790a) this.f18169e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$V1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/a;", "a", "()Ls1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class V1 extends Lambda implements InterfaceC0107a<Configurations> {

            /* JADX INFO: renamed from: e */
            public static final V1 f18170e = new V1();

            public V1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configurations invoke() {
                return new DefaultConfigurations();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$W */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN0/g;", "a", "()LN0/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class W extends Lambda implements InterfaceC0107a<ProtectionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18171e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18172i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18171e = dIDependencyBundle;
                this.f18172i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionManager invoke() {
                return new ProtectionManager((Localization) this.f18171e.m26168b(Reflection.m19809b(Localization.class), null), this.f18172i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f18171e.m26168b(Reflection.m19809b(Configurations.class), null), (ProcessInfoProvider) this.f18171e.m26168b(Reflection.m19809b(ProcessInfoProvider.class), null), (FilteringManager) this.f18171e.m26168b(Reflection.m19809b(FilteringManager.class), null), (HttpsFilteringManager) this.f18171e.m26168b(Reflection.m19809b(HttpsFilteringManager.class), null), (DnsFilteringManager) this.f18171e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (DevSettingsManager) this.f18171e.m26168b(Reflection.m19809b(DevSettingsManager.class), null), (OutboundProxyManager) this.f18171e.m26168b(Reflection.m19809b(OutboundProxyManager.class), null), (AppsProvider) this.f18171e.m26168b(Reflection.m19809b(AppsProvider.class), null), (NotificationManager) this.f18171e.m26168b(Reflection.m19809b(NotificationManager.class), null), (FilteringLogManager) this.f18171e.m26168b(Reflection.m19809b(FilteringLogManager.class), null), (StatisticsManager) this.f18171e.m26168b(Reflection.m19809b(StatisticsManager.class), null), (FirewallManager) this.f18171e.m26168b(Reflection.m19809b(FirewallManager.class), null), (ExtensionsManager3) this.f18171e.m26168b(Reflection.m19809b(ExtensionsManager3.class), null), (SettingsManager) this.f18171e.m26168b(Reflection.m19809b(SettingsManager.class), null), (ProtectionSettingsManager) this.f18171e.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null), (VpnSettingsManager) this.f18171e.m26168b(Reflection.m19809b(VpnSettingsManager.class), null), (PlusManager) this.f18171e.m26168b(Reflection.m19809b(PlusManager.class), null), (AutomationManager) this.f18171e.m26168b(Reflection.m19809b(AutomationManager.class), null), (IntegrationManager) this.f18171e.m26168b(Reflection.m19809b(IntegrationManager.class), null), (RoutingManager) this.f18171e.m26168b(Reflection.m19809b(RoutingManager.class), null), (BatteryManager) this.f18171e.m26168b(Reflection.m19809b(BatteryManager.class), null), (BrowsersManager) this.f18171e.m26168b(Reflection.m19809b(BrowsersManager.class), null), (Bus) this.f18171e.m26168b(Reflection.m19809b(Bus.class), null), (PauseAutoResumeTrigger) this.f18171e.m26168b(Reflection.m19809b(PauseAutoResumeTrigger.class), null), (VpnSocketProtectorHolder) this.f18171e.m26168b(Reflection.m19809b(VpnSocketProtectorHolder.class), null), (InterfaceC7168a) this.f18171e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (JsonSerializer2) this.f18171e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18171e.m26168b(Reflection.m19809b(Threading.class), null), (ConnectionIdFinderHolder) this.f18171e.m26168b(Reflection.m19809b(ConnectionIdFinderHolder.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$W0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/S;", "a", "()Lt1/S;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class W0 extends Lambda implements InterfaceC0107a<SamsungPaySettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18173e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18173e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPaySettingsStorage invoke() {
                return new SamsungPaySettingsStorageImpl((PreferencesAdapter) this.f18173e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$W1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lj/a;", "a", "()Lj/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class W1 extends Lambda implements InterfaceC0107a<ApplySettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18174e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18174e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplySettingsManager invoke() {
                return new ApplySettingsManager((DnsFilteringManager) this.f18174e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (FilteringManager) this.f18174e.m26168b(Reflection.m19809b(FilteringManager.class), null), (PlusManager) this.f18174e.m26168b(Reflection.m19809b(PlusManager.class), null), (DistributionManager) this.f18174e.m26168b(Reflection.m19809b(DistributionManager.class), null), (JsonSerializer2) this.f18174e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$X */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Li0/f;", "a", "()Li0/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class X extends Lambda implements InterfaceC0107a<ProtectionRestartDecision> {

            /* JADX INFO: renamed from: e */
            public static final X f18175e = new X();

            public X() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionRestartDecision invoke() {
                return new DefaultProtectionRestartDecision();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$X0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/n;", "a", "()Lt1/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class X0 extends Lambda implements InterfaceC0107a<ExtensionsSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18176e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18176e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsSettingsStorage invoke() {
                return new ExtensionsSettingsStorageImpl((PreferencesAdapter) this.f18176e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18176e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (InterfaceC6790a) this.f18176e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$X1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk/b;", "a", "()Lk/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class X1 extends Lambda implements InterfaceC0107a<AutomationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18177e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18178i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public X1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18177e = c7566g;
                this.f18178i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutomationManager invoke() {
                return new AutomationManagerImpl(this.f18177e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f18178i.m26168b(Reflection.m19809b(NotificationManager.class), null), (AutomationSettingsStorage) this.f18178i.m26168b(Reflection.m19809b(AutomationSettingsStorage.class), null), (Threading) this.f18178i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Y */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN0/h;", "a", "()LN0/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Y extends Lambda implements InterfaceC0107a<ProtectionStarter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18179e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18179e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionStarter invoke() {
                return (ProtectionStarter) this.f18179e.m26168b(Reflection.m19809b(ProtectionManager.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Y0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/r;", "a", "()Lt1/r;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Y0 extends Lambda implements InterfaceC0107a<FilteringSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18180e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18180e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringSettingsStorage invoke() {
                return new FilteringSettingsStorageImpl((PreferencesAdapter) this.f18180e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Y1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ln/a;", "a", "()Ln/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Y1 extends Lambda implements InterfaceC0107a<BatteryManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18181e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18182i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Y1(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18181e = c7566g;
                this.f18182i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BatteryManager invoke() {
                return new BatteryManager(this.f18181e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (BatteryStatisticsStorage) this.f18182i.m26168b(Reflection.m19809b(BatteryStatisticsStorage.class), null), (ApplicationLifecycleManager) this.f18182i.m26168b(Reflection.m19809b(ApplicationLifecycleManager.class), null), (ConnectivityManager) this.f18182i.m26168b(Reflection.m19809b(ConnectivityManager.class), null), (Bus) this.f18182i.m26168b(Reflection.m19809b(Bus.class), null), (HttpDataUsage2) this.f18182i.m26168b(Reflection.m19809b(HttpDataUsage2.class), null), (Threading) this.f18182i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Z */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LS0/b;", "a", "()LS0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Z extends Lambda implements InterfaceC0107a<ProtectionSettingsManagerAssistant> {

            /* JADX INFO: renamed from: e */
            public static final Z f18183e = new Z();

            public Z() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsManagerAssistant invoke() {
                return new ProtectionSettingsManagerAssistantImpl();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Z0 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/t;", "a", "()Lt1/t;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Z0 extends Lambda implements InterfaceC0107a<FiltersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18184e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Z0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18184e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersStorage invoke() {
                return new FiltersStorageImpl((PreferencesAdapter) this.f18184e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18184e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$Z1 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp/a;", "a", "()Lp/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Z1 extends Lambda implements InterfaceC0107a<BrowsersManager> {

            /* JADX INFO: renamed from: e */
            public static final Z1 f18185e = new Z1();

            public Z1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrowsersManager invoke() {
                return new BrowsersManager();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$a, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LJ2/a;", "a", "()LJ2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7992a extends Lambda implements InterfaceC0107a<DeviceScreenStateAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18186e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18187i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7992a(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18186e = c7566g;
                this.f18187i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeviceScreenStateAssistant invoke() {
                return new DeviceScreenStateAssistant(this.f18186e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f18187i.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$a0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LS0/a;", "a", "()LS0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7993a0 extends Lambda implements InterfaceC0107a<ProtectionSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18188e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7993a0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18188e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionSettingsManager invoke() {
                return new ProtectionSettingsManagerImpl((ProtectionSettingsStorage) this.f18188e.m26168b(Reflection.m19809b(ProtectionSettingsStorage.class), null), (SettingsManager) this.f18188e.m26168b(Reflection.m19809b(SettingsManager.class), null), (ProtectionSettingsManagerAssistant) this.f18188e.m26168b(Reflection.m19809b(ProtectionSettingsManagerAssistant.class), null), (Bus) this.f18188e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18188e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$a1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/l;", "a", "()Lt1/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7994a1 extends Lambda implements InterfaceC0107a<DnsSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18189e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7994a1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18189e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsSettingsStorage invoke() {
                return new DnsSettingsStorageImpl((PreferencesAdapter) this.f18189e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18189e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$a2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lq/b;", "a", "()Lq/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a2 extends Lambda implements InterfaceC0107a<ConflictCaseManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18190e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18191i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a2(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18190e = c7566g;
                this.f18191i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConflictCaseManager invoke() {
                return new ConflictCaseManagerImpl(this.f18190e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (NotificationManager) this.f18191i.m26168b(Reflection.m19809b(NotificationManager.class), null), (AppsProvider) this.f18191i.m26168b(Reflection.m19809b(AppsProvider.class), null), (ConflictCaseSettingsStorage) this.f18191i.m26168b(Reflection.m19809b(ConflictCaseSettingsStorage.class), null), (Links) this.f18191i.m26168b(Reflection.m19809b(Links.class), null), (ProtectionSettingsManager) this.f18191i.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null), (Localization) this.f18191i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18191i.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18191i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lv/a;", "a", "()Lv/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7995b extends Lambda implements InterfaceC0107a<DistributionManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18192e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7995b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18192e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DistributionManager invoke() {
                return new DistributionManagerImpl((DistributionSettingsStorage) this.f18192e.m26168b(Reflection.m19809b(DistributionSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$b0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lc1/h;", "a", "()Lc1/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7996b0 extends Lambda implements InterfaceC0107a<RoutingManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18193e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7996b0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18193e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoutingManager invoke() {
                return new RoutingManager((InterfaceC7168a) this.f18193e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$b1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/i;", "a", "()Lt1/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7997b1 extends Lambda implements InterfaceC0107a<DnsFiltersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18194e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7997b1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18194e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFiltersStorage invoke() {
                return new DnsFiltersStorageImpl((PreferencesAdapter) this.f18194e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18194e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$b2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI2/e;", "a", "()LI2/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b2 extends Lambda implements InterfaceC0107a<ConnectivityManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18195e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18196i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b2(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18195e = c7566g;
                this.f18196i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectivityManager invoke() {
                return new ConnectivityManager(this.f18195e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f18196i.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18196i.m26168b(Reflection.m19809b(Threading.class), null), null, 8, null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK2/d;", "a", "()LK2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7829c extends Lambda implements InterfaceC0107a<DnsServersManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18197e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7829c(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18197e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsServersManager invoke() {
                return new DnsServersManager((DnsServersStorage) this.f18197e.m26168b(Reflection.m19809b(DnsServersStorage.class), null), (DnsValidator) this.f18197e.m26168b(Reflection.m19809b(DnsValidator.class), null), (Threading) this.f18197e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$c0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB/d;", "a", "()LB/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7998c0 extends Lambda implements InterfaceC0107a<InitialSafeBrowsingUpdateAssistant> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18198e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7998c0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18198e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InitialSafeBrowsingUpdateAssistant invoke() {
                return new InitialSafeBrowsingUpdateAssistantImpl((UpdateManager2) this.f18198e.m26168b(Reflection.m19809b(UpdateManager2.class), null), (Bus) this.f18198e.m26168b(Reflection.m19809b(Bus.class), null), (SettingsManager) this.f18198e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Threading) this.f18198e.m26168b(Reflection.m19809b(Threading.class), null), false, 16, null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$c1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/e;", "a", "()Ls1/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7999c1 extends Lambda implements InterfaceC0107a<DnsProvidersSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18199e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7999c1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18199e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsProvidersSource invoke() {
                return new PresetDnsProvidersSource((DnsServersDataResolver) this.f18199e.m26168b(Reflection.m19809b(DnsServersDataResolver.class), null), (JsonSerializer2) this.f18199e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$c2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI2/h;", "a", "()LI2/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c2 extends Lambda implements InterfaceC0107a<ConnectivityStateProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18200e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c2(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18200e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ConnectivityStateProvider invoke() {
                return (ConnectivityStateProvider) this.f18200e.m26168b(Reflection.m19809b(ConnectivityManager.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lw/b;", "a", "()Lw/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8000d extends Lambda implements InterfaceC0107a<DnsFilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18201e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18202i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8000d(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18201e = c7566g;
                this.f18202i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilteringManager invoke() {
                return new DnsFilteringManagerImpl(this.f18201e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (DnsSettingsStorage) this.f18202i.m26168b(Reflection.m19809b(DnsSettingsStorage.class), null), (DnsFiltersStorage) this.f18202i.m26168b(Reflection.m19809b(DnsFiltersStorage.class), null), (DnsServersStorage) this.f18202i.m26168b(Reflection.m19809b(DnsServersStorage.class), null), (AutomationManager) this.f18202i.m26168b(Reflection.m19809b(AutomationManager.class), null), (Localization) this.f18202i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18202i.m26168b(Reflection.m19809b(Bus.class), null), (DnsServersManager) this.f18202i.m26168b(Reflection.m19809b(DnsServersManager.class), null), (FlmFilterCrudDelegate) this.f18202i.m26168b(Reflection.m19809b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f18202i.m26168b(Reflection.m19809b(FlmUpdateDelegate.class), null), (LocalVpnRoutingProvider) this.f18202i.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null), (DnsValidator) this.f18202i.m26168b(Reflection.m19809b(DnsValidator.class), null), (Threading) this.f18202i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$d0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT0/a;", "a", "()LT0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8001d0 extends Lambda implements InterfaceC0107a<SamsungPayManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18203e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18204i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8001d0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18203e = c7566g;
                this.f18204i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SamsungPayManager invoke() {
                return new SamsungPayManagerImpl(this.f18203e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPaySettingsStorage) this.f18204i.m26168b(Reflection.m19809b(SamsungPaySettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$d1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ld1/a;", "a", "()Ld1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8002d1 extends Lambda implements InterfaceC0107a<UiSettingsDataResolver> {

            /* JADX INFO: renamed from: e */
            public static final C8002d1 f18205e = new C8002d1();

            public C8002d1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsDataResolver invoke() {
                return new UiSettingsDataResolverImpl();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$d2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls/a;", "a", "()Ls/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d2 extends Lambda implements InterfaceC0107a<CrashReportingManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18206e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18207i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d2(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18206e = dIDependencyBundle;
                this.f18207i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CrashReportingManager invoke() {
                return new CrashReportingManager(new CrashReportingManagerStorageImpl((DevSettingsStorage) this.f18206e.m26168b(Reflection.m19809b(DevSettingsStorage.class), null), (SettingsManager) this.f18206e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Configurations) this.f18206e.m26168b(Reflection.m19809b(Configurations.class), null), (InterfaceC7058a) this.f18206e.m26168b(Reflection.m19809b(InterfaceC7058a.class), null)), new SentryApiImpl(this.f18207i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String()), this.f18207i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f18206e.m26168b(Reflection.m19809b(Bus.class), null), (Configurations) this.f18206e.m26168b(Reflection.m19809b(Configurations.class), null), (BuildAuthenticity) this.f18206e.m26168b(Reflection.m19809b(BuildAuthenticity.class), null), (Threading) this.f18206e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN2/b;", "a", "()LN2/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8003e extends Lambda implements InterfaceC0107a<ExperimentManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18208e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8003e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18208e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentManager invoke() {
                return new ExperimentManager((ExperimentSlotConfig) this.f18208e.m26168b(Reflection.m19809b(ExperimentSlotConfig.class), null), (ExperimentStorage) this.f18208e.m26168b(Reflection.m19809b(ExperimentStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$e0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LU0/a;", "a", "()LU0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8004e0 extends Lambda implements InterfaceC0107a<SettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18209e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8004e0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18209e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SettingsManager invoke() {
                return new SettingsManagerImpl((GeneralSettingsStorage) this.f18209e.m26168b(Reflection.m19809b(GeneralSettingsStorage.class), null), (Configurations) this.f18209e.m26168b(Reflection.m19809b(Configurations.class), null), (DistributionManager) this.f18209e.m26168b(Reflection.m19809b(DistributionManager.class), null), (Localization) this.f18209e.m26168b(Reflection.m19809b(Localization.class), null), (ResolveApplicationId) this.f18209e.m26168b(Reflection.m19809b(ResolveApplicationId.class), null), (BuildAuthenticity) this.f18209e.m26168b(Reflection.m19809b(BuildAuthenticity.class), null), (JsonSerializer2) this.f18209e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$e1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/f;", "a", "()Ls1/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8005e1 extends Lambda implements InterfaceC0107a<FilterLocalizationsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18210e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8005e1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18210e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterLocalizationsSource invoke() {
                return new PresetFilterLocalizationsSource((JsonSerializer2) this.f18210e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$e2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lu/a;", "a", "()Lu/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e2 extends Lambda implements InterfaceC0107a<DeviceManager> {

            /* JADX INFO: renamed from: e */
            public static final e2 f18211e = new e2();

            public e2() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeviceManager invoke() {
                return new DeviceManager();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz/b;", "a", "()Lz/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8006f extends Lambda implements InterfaceC0107a<ProtectionExperiment> {

            /* JADX INFO: renamed from: e */
            public static final C8006f f18212e = new C8006f();

            public C8006f() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProtectionExperiment invoke() {
                return new ProtectionExperiment();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$f0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LW0/d;", "a", "()LW0/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8007f0 extends Lambda implements InterfaceC0107a<StatisticsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18213e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8007f0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18213e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsManager invoke() {
                return new StatisticsManager((ConnectivityManager) this.f18213e.m26168b(Reflection.m19809b(ConnectivityManager.class), null), (BrowsersManager) this.f18213e.m26168b(Reflection.m19809b(BrowsersManager.class), null), (StatisticsStorage) this.f18213e.m26168b(Reflection.m19809b(StatisticsStorage.class), null), (StatisticsDataResolver) this.f18213e.m26168b(Reflection.m19809b(StatisticsDataResolver.class), null), (Links) this.f18213e.m26168b(Reflection.m19809b(Links.class), null), (DatabaseAdapter) this.f18213e.m26168b(Reflection.m19809b(DatabaseAdapter.class), null), (CompaniesDataProvider) this.f18213e.m26168b(Reflection.m19809b(CompaniesDataProvider.class), null), (Localization) this.f18213e.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18213e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18213e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$f1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/d;", "a", "()Ls1/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8008f1 extends Lambda implements InterfaceC0107a<DnsFilterLocalizationsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18214e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8008f1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18214e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsFilterLocalizationsSource invoke() {
                return new PresetDnsFilterLocalizationsSource((JsonSerializer2) this.f18214e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$f2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt/a;", "a", "()Lt/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f2 extends Lambda implements InterfaceC0107a<DevSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18215e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f2(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18215e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DevSettingsManager invoke() {
                return new DevSettingsManager((DevSettingsStorage) this.f18215e.m26168b(Reflection.m19809b(DevSettingsStorage.class), null), (Configurations) this.f18215e.m26168b(Reflection.m19809b(Configurations.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz/a;", "a", "()Lz/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8009g extends Lambda implements InterfaceC0107a<HomeBasicLevelExperiment> {

            /* JADX INFO: renamed from: e */
            public static final C8009g f18216e = new C8009g();

            public C8009g() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeBasicLevelExperiment invoke() {
                return new HomeBasicLevelExperiment();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$g0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager;", "a", "()Lcom/adguard/android/management/SupportManager;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8010g0 extends Lambda implements InterfaceC0107a<SupportManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18217e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18218i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8010g0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18217e = c7566g;
                this.f18218i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportManager invoke() {
                return new SupportManager(this.f18217e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Links) this.f18218i.m26168b(Reflection.m19809b(Links.class), null), (SupportFeedbackStorage) this.f18218i.m26168b(Reflection.m19809b(SupportFeedbackStorage.class), null), (SettingsManager) this.f18218i.m26168b(Reflection.m19809b(SettingsManager.class), null), (LogDataManager) this.f18218i.m26168b(Reflection.m19809b(LogDataManager.class), null), (Configurations) this.f18218i.m26168b(Reflection.m19809b(Configurations.class), null), (Localization) this.f18218i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18218i.m26168b(Reflection.m19809b(Bus.class), null), (HttpClient) this.f18218i.m26168b(Reflection.m19809b(HttpClient.class), null), (Threading) this.f18218i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$g1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK2/f;", "a", "()LK2/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8011g1 extends Lambda implements InterfaceC0107a<DnsServersStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18219e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8011g1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18219e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsServersStorage invoke() {
                return new DnsServersSettingsStorageImpl((PreferencesAdapter) this.f18219e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18219e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (DnsProvidersSource) this.f18219e.m26168b(Reflection.m19809b(DnsProvidersSource.class), null), (DnsServersDataResolver) this.f18219e.m26168b(Reflection.m19809b(DnsServersDataResolver.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$g2 */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk3/a;", "a", "()Lk3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g2 extends Lambda implements InterfaceC0107a<DatabaseAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseInfo f18220e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18221i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g2(DatabaseInfo databaseInfo, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18220e = databaseInfo;
                this.f18221i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DatabaseAdapter invoke() {
                DatabaseAdapterImpl databaseAdapterImpl = new DatabaseAdapterImpl(this.f18220e, (InterfaceC6790a) this.f18221i.m26168b(Reflection.m19809b(InterfaceC6790a.class), null), (SystemCallConfiguration) this.f18221i.m26168b(Reflection.m19809b(SystemCallConfiguration.class), null), (Threading) this.f18221i.m26168b(Reflection.m19809b(Threading.class), null));
                CompaniesDataProvider companiesDataProvider = (CompaniesDataProvider) this.f18221i.m26168b(Reflection.m19809b(CompaniesDataProvider.class), null);
                return new DatabaseAdapterInitDecorator(databaseAdapterImpl, companiesDataProvider.m22451e(), companiesDataProvider.m22452f(), (Threading) this.f18221i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN2/c;", "a", "()LN2/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8012h extends Lambda implements InterfaceC0107a<ExperimentSlotConfig> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18222e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8012h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18222e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentSlotConfig invoke() {
                return new ExperimentSlotConfig(null, (ProductExperiment) this.f18222e.m26168b(Reflection.m19809b(ProtectionExperiment.class), null), (ProductExperiment) this.f18222e.m26168b(Reflection.m19809b(HomeBasicLevelExperiment.class), null), 5);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$h0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ld1/c;", "a", "()Ld1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8013h0 extends Lambda implements InterfaceC0107a<UiSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18223e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8013h0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18223e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsManager invoke() {
                return new UiSettingsManagerImpl((UiSettingsStorage) this.f18223e.m26168b(Reflection.m19809b(UiSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$h1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/Y;", "a", "()Lt1/Y;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8014h1 extends Lambda implements InterfaceC0107a<VpnServiceSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18224e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8014h1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18224e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnServiceSettingsStorage invoke() {
                return new VpnServiceSettingsStorageImpl((PreferencesAdapter) this.f18224e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LN2/e;", "a", "()LN2/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8015i extends Lambda implements InterfaceC0107a<ExperimentStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18225e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8015i(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18225e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExperimentStorage invoke() {
                return new ExperimentStorageImpl((PreferencesAdapter) this.f18225e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$i0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LG/a;", "a", "()LG/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8016i0 extends Lambda implements InterfaceC0107a<HomeStoryCardsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18226e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8016i0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18226e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeStoryCardsManager invoke() {
                return new HomeStoryCardsManagerImpl((HomeStoryCardsStorage) this.f18226e.m26168b(Reflection.m19809b(HomeStoryCardsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$i1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/W;", "a", "()Lt1/W;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8017i1 extends Lambda implements InterfaceC0107a<UiSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18227e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8017i1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18227e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UiSettingsStorage invoke() {
                return new UiSettingsStorageImpl((PreferencesAdapter) this.f18227e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18227e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM2/s;", "a", "()LM2/s;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8018j extends Lambda implements InterfaceC0107a<EventsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18228e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8018j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18228e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsManager invoke() {
                return new EventsManagerImpl((EventsPropertiesProvider) this.f18228e.m26168b(Reflection.m19809b(EventsPropertiesProvider.class), null), (EventsDataSource) this.f18228e.m26168b(Reflection.m19809b(EventsDataSource.class), null), (EventsSender) this.f18228e.m26168b(Reflection.m19809b(EventsSender.class), null), (Threading) this.f18228e.m26168b(Reflection.m19809b(Threading.class), null), (ExperimentSource) this.f18228e.m26168b(Reflection.m19809b(ExperimentManager.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$j0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm0/i;", "a", "()Lm0/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8019j0 extends Lambda implements InterfaceC0107a<MigrationOutcomeKeeper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18229e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f18230i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C7566g f18231j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8019j0(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator, C7566g c7566g) {
                super(0);
                this.f18229e = dIDependencyBundle;
                this.f18230i = baseRespawnConfigurator;
                this.f18231j = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MigrationOutcomeKeeper invoke() {
                return new MigrationOutcomeKeeperImpl(((InterfaceC6946g) this.f18229e.m26168b(Reflection.m19809b(InterfaceC6946g.class), null)).mo21177a(new AbstractC7007c.a(this.f18230i.getRequisite().getPrefsName(), this.f18231j.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String())));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$j1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/z;", "a", "()Lt1/z;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8020j1 extends Lambda implements InterfaceC0107a<HomeStoryCardsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18232e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8020j1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18232e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HomeStoryCardsStorage invoke() {
                return new HomeStoryCardsStorageImpl((PreferencesAdapter) this.f18232e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18232e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LA4/a;", "a", "()LA4/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8021k extends Lambda implements InterfaceC0107a<C0037a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18233e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8021k(C7566g c7566g) {
                super(0);
                this.f18233e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C0037a invoke() {
                return new C0037a(this.f18233e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$k0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Le1/d;", "a", "()Le1/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8022k0 extends Lambda implements InterfaceC0107a<UpdateManager2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18234e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8022k0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18234e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdateManager2 invoke() {
                return new UpdateManager2((Bus) this.f18234e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18234e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$k1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/N;", "a", "()Lt1/N;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8023k1 extends Lambda implements InterfaceC0107a<PrivateBrowserSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18235e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8023k1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18235e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PrivateBrowserSettingsStorage invoke() {
                return new PrivateBrowserSettingsStorageImpl((PreferencesAdapter) this.f18235e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$l, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LA/f;", "a", "()LA/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8024l extends Lambda implements InterfaceC0107a<ExtensionsManager3> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18236e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18237i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8024l(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18236e = c7566g;
                this.f18237i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionsManager3 invoke() {
                return new ExtensionsManagerImpl(this.f18236e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (ExtensionsSettingsStorage) this.f18237i.m26168b(Reflection.m19809b(ExtensionsSettingsStorage.class), null), (ConnectivityManager) this.f18237i.m26168b(Reflection.m19809b(ConnectivityManager.class), null), (InterfaceC7168a) this.f18237i.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (Bus) this.f18237i.m26168b(Reflection.m19809b(Bus.class), null), (ImpExDataConverter) this.f18237i.m26168b(Reflection.m19809b(ImpExDataConverter.class), null), (HttpClient) this.f18237i.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18237i.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (Threading) this.f18237i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$l0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk/d;", "a", "()Lk/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8025l0 extends Lambda implements InterfaceC0107a<UpdatesAutomatableModule> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18238e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18239i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8025l0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18238e = c7566g;
                this.f18239i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UpdatesAutomatableModule invoke() {
                return new UpdatesAutomatableModule(this.f18238e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (UpdateManager2) this.f18239i.m26168b(Reflection.m19809b(UpdateManager2.class), null), (FilteringManager) this.f18239i.m26168b(Reflection.m19809b(FilteringManager.class), null), (AutomationManager) this.f18239i.m26168b(Reflection.m19809b(AutomationManager.class), null), (DnsFilteringManager) this.f18239i.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (ExtensionsManager3) this.f18239i.m26168b(Reflection.m19809b(ExtensionsManager3.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$l1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/e;", "a", "()Lt1/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8026l1 extends Lambda implements InterfaceC0107a<DevSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18240e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8026l1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18240e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DevSettingsStorage invoke() {
                return new DevSettingsStorageImpl((PreferencesAdapter) this.f18240e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$m, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LE/c;", "a", "()LE/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8027m extends Lambda implements InterfaceC0107a<FilterAppsStore> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18241e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8027m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18241e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterAppsStore invoke() {
                return new FilterAppsStoreImpl((FilteringLogStorage) this.f18241e.m26168b(Reflection.m19809b(FilteringLogStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$m0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lf1/a;", "a", "()Lf1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8028m0 extends Lambda implements InterfaceC0107a<VpnSettingsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18242e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8028m0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18242e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnSettingsManager invoke() {
                return new VpnSettingsManagerImpl((VpnServiceSettingsStorage) this.f18242e.m26168b(Reflection.m19809b(VpnServiceSettingsStorage.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$m1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/a0;", "a", "()Lt1/a0;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8029m1 extends Lambda implements InterfaceC0107a<WidgetSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18243e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8029m1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18243e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WidgetSettingsStorage invoke() {
                return new WidgetSettingsStorageImpl((PreferencesAdapter) this.f18243e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18243e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$n, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LE/l;", "a", "()LE/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8030n extends Lambda implements InterfaceC0107a<FilteringLogManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18244e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8030n(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18244e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogManager invoke() {
                return new FilteringLogManager((FilteringLogStorage) this.f18244e.m26168b(Reflection.m19809b(FilteringLogStorage.class), null), (Bus) this.f18244e.m26168b(Reflection.m19809b(Bus.class), null), (Configurations) this.f18244e.m26168b(Reflection.m19809b(Configurations.class), null), (InterfaceC7168a) this.f18244e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (AndroidZipperFactory) this.f18244e.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null), (ManagedAppsProvider) this.f18244e.m26168b(Reflection.m19809b(ManagedAppsProvider.class), null), (JsonSerializer2) this.f18244e.m26168b(Reflection.m19809b(JsonSerializer2.class), null), (FilterAppsStore) this.f18244e.m26168b(Reflection.m19809b(FilterAppsStore.class), null), (Threading) this.f18244e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$n0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/a;", "a", "()Lo3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8031n0 extends Lambda implements InterfaceC0107a<InterfaceC6790a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC6790a f18245e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8031n0(InterfaceC6790a interfaceC6790a) {
                super(0);
                this.f18245e = interfaceC6790a;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC6790a invoke() {
                return this.f18245e;
            }
        }

        /* JADX INFO: renamed from: m1.d$c$n1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp1/d;", "a", "()Lp1/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8032n1 extends Lambda implements InterfaceC0107a<FilteringLogStorageImpl> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18246e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8032n1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18246e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogStorageImpl invoke() {
                return new FilteringLogStorageImpl((PreferencesAdapter) this.f18246e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (DatabaseAdapter) this.f18246e.m26168b(Reflection.m19809b(DatabaseAdapter.class), null), (JsonSerializer2) this.f18246e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$o, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LE/k;", "a", "()LE/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8033o extends Lambda implements InterfaceC0107a<FilteringLogFilterSettings> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18247e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8033o(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18247e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogFilterSettings invoke() {
                return (FilteringLogFilterSettings) this.f18247e.m26168b(Reflection.m19809b(FilteringLogManager.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$o0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh/e;", "a", "()Lh/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8034o0 extends Lambda implements InterfaceC0107a<CRLiteManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18248e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8034o0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18248e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CRLiteManager invoke() {
                return new CRLiteManager((DevSettingsStorage) this.f18248e.m26168b(Reflection.m19809b(DevSettingsStorage.class), null), (HttpClient) this.f18248e.m26168b(Reflection.m19809b(HttpClient.class), null), (Threading) this.f18248e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$o1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT2/b;", "a", "()LT2/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8035o1 extends Lambda implements InterfaceC0107a<HttpClientConfiguration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18249e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8035o1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18249e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClientConfiguration invoke() {
                Configurations configurations = (Configurations) this.f18249e.m26168b(Reflection.m19809b(Configurations.class), null);
                return new HttpClientConfiguration(configurations.getAppName(), configurations.getAppVersion());
            }
        }

        /* JADX INFO: renamed from: m1.d$c$p, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a;", "a", "()Lcom/adguard/android/management/filtering/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8036p extends Lambda implements InterfaceC0107a<FilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18250e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18251i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8036p(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18250e = c7566g;
                this.f18251i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringManager invoke() {
                return new FilteringManagerImpl(this.f18250e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FilteringSettingsStorage) this.f18251i.m26168b(Reflection.m19809b(FilteringSettingsStorage.class), null), (FiltersStorage) this.f18251i.m26168b(Reflection.m19809b(FiltersStorage.class), null), (PermissionsProvider) this.f18251i.m26168b(Reflection.m19809b(PermissionsProvider.class), null), (AppsProvider) this.f18251i.m26168b(Reflection.m19809b(AppsProvider.class), null), (Localization) this.f18251i.m26168b(Reflection.m19809b(Localization.class), null), (Bus) this.f18251i.m26168b(Reflection.m19809b(Bus.class), null), (FlmFilterCrudDelegate) this.f18251i.m26168b(Reflection.m19809b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f18251i.m26168b(Reflection.m19809b(FlmUpdateDelegate.class), null), (HttpClient) this.f18251i.m26168b(Reflection.m19809b(HttpClient.class), null), (Threading) this.f18251i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$p0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lr3/b;", "a", "()Lr3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8037p0 extends Lambda implements InterfaceC0107a<PreferencesAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f18252e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18253i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C7566g f18254j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8037p0(BaseRespawnConfigurator baseRespawnConfigurator, DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18252e = baseRespawnConfigurator;
                this.f18253i = dIDependencyBundle;
                this.f18254j = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesAdapter invoke() {
                return this.f18252e.mo8361r(this.f18253i, this.f18254j);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$p1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp1/c;", "a", "()Lp1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8038p1 extends Lambda implements InterfaceC0107a<FilteringLogStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18255e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8038p1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18255e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogStorage invoke() {
                return (FilteringLogStorage) this.f18255e.m26168b(Reflection.m19809b(FilteringLogStorageImpl.class), null);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$q, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Le1/a;", "a", "()Le1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8039q extends Lambda implements InterfaceC0107a<FiltersUpdater> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18256e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18257i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8039q(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18256e = c7566g;
                this.f18257i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FiltersUpdater invoke() {
                return new FiltersUpdater(this.f18256e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (FlmFilterCrudDelegate) this.f18257i.m26168b(Reflection.m19809b(FlmFilterCrudDelegate.class), null), (FlmUpdateDelegate) this.f18257i.m26168b(Reflection.m19809b(FlmUpdateDelegate.class), null), (LocalizationManager) this.f18257i.m26168b(Reflection.m19809b(LocalizationManager.class), null), (FilteringManager) this.f18257i.m26168b(Reflection.m19809b(FilteringManager.class), null), (DnsFilteringManager) this.f18257i.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18257i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$q0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm1/a;", "a", "()Lm1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8040q0 extends Lambda implements InterfaceC0107a<ApplicationSpawnAwaiter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f18258e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8040q0(BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f18258e = baseRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ApplicationSpawnAwaiter invoke() {
                return new ApplicationSpawnAwaiterImpl(this.f18258e);
            }
        }

        /* JADX INFO: renamed from: m1.d$c$q1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp1/e;", "a", "()Lp1/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8041q1 extends Lambda implements InterfaceC0107a<StatisticsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18259e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8041q1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18259e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StatisticsStorage invoke() {
                return new StatisticsStorageImpl((DatabaseAdapter) this.f18259e.m26168b(Reflection.m19809b(DatabaseAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$r, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk2/d;", "a", "()Lk2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8042r extends Lambda implements InterfaceC0107a<FlmAdapters> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18260e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18261i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8042r(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18260e = dIDependencyBundle;
                this.f18261i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmAdapters invoke() {
                Links links = (Links) this.f18260e.m26168b(Reflection.m19809b(Links.class), null);
                FlmPlatformEnvironment flmPlatformEnvironment = (FlmPlatformEnvironment) this.f18260e.m26168b(Reflection.m19809b(FlmPlatformEnvironment.class), null);
                new FlmBootstrapAfterMigration((MigrationManager) this.f18260e.m26168b(Reflection.m19809b(MigrationManager.class), null), new FlmBootstrapImpl(this.f18261i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), flmPlatformEnvironment)).mo453a();
                String strMo15081v = links.mo15081v();
                String strMo15072m = links.mo15072m();
                String strMo15074o = links.mo15074o();
                String strMo15059G = links.mo15059G();
                String language = Locale.getDefault().getLanguage();
                Intrinsics.m19858e(language, "getLanguage(...)");
                return FlmAdapters.INSTANCE.m19224a(new FlmConfigurationFactory(flmPlatformEnvironment, strMo15081v, strMo15072m, strMo15074o, strMo15059G, language));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$r0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LQ3/b;", "a", "()LQ3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8043r0 extends Lambda implements InterfaceC0107a<SymbioteCommander> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18262e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8043r0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18262e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SymbioteCommander invoke() {
                return new SymbioteCommander2((NotificationManager) this.f18262e.m26168b(Reflection.m19809b(NotificationManager.class), null), (FirewallManager) this.f18262e.m26168b(Reflection.m19809b(FirewallManager.class), null), (LocaleSwitchAssistant2) this.f18262e.m26168b(Reflection.m19809b(LocaleSwitchAssistant2.class), null), (Bus) this.f18262e.m26168b(Reflection.m19809b(Bus.class), null), (AppThemeResolver) this.f18262e.m26168b(Reflection.m19809b(AppThemeResolver.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$r1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp1/a;", "a", "()Lp1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8044r1 extends Lambda implements InterfaceC0107a<BatteryStatisticsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18263e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8044r1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18263e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BatteryStatisticsStorage invoke() {
                return new BatteryStatisticsStorageImpl((InterfaceC6790a) this.f18263e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$s, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC/d;", "a", "()LC/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8045s extends Lambda implements InterfaceC0107a<FlmFilterCrudDelegate> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18264e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8045s(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18264e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmFilterCrudDelegate invoke() {
                return new FlmFilterCrudDelegate((FlmAdapters) this.f18264e.m26168b(Reflection.m19809b(FlmAdapters.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$s0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT1/a;", "a", "()LT1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8046s0 extends Lambda implements InterfaceC0107a<PerAppLanguageManager2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18265e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18266i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8046s0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18265e = c7566g;
                this.f18266i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PerAppLanguageManager2 invoke() {
                return new PerAppLanguageManager2(this.f18265e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Configurations) this.f18266i.m26168b(Reflection.m19809b(Configurations.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$s1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp1/g;", "a", "()Lp1/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8047s1 extends Lambda implements InterfaceC0107a<SupportFeedbackStorage> {

            /* JADX INFO: renamed from: e */
            public static final C8047s1 f18267e = new C8047s1();

            public C8047s1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SupportFeedbackStorage invoke() {
                return new SupportFeedbackStorageImpl();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$t, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC/f;", "a", "()LC/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8048t extends Lambda implements InterfaceC0107a<FlmUpdateDelegate> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18268e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8048t(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18268e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FlmUpdateDelegate invoke() {
                return new FlmUpdateDelegate((FlmAdapters) this.f18268e.m26168b(Reflection.m19809b(FlmAdapters.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$t0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LR1/b;", "a", "()LR1/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8049t0 extends Lambda implements InterfaceC0107a<LocaleSwitchAssistant2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18269e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18270i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8049t0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18269e = c7566g;
                this.f18270i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocaleSwitchAssistant2 invoke() {
                return new LocaleSwitchAssistant2(this.f18269e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SettingsManager) this.f18270i.m26168b(Reflection.m19809b(SettingsManager.class), null), (Configurations) this.f18270i.m26168b(Reflection.m19809b(Configurations.class), null), (Localization) this.f18270i.m26168b(Reflection.m19809b(Localization.class), null), (PerAppLanguageManager2) this.f18270i.m26168b(Reflection.m19809b(PerAppLanguageManager2.class), null), (Bus) this.f18270i.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$t1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/g;", "a", "()Lt1/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8050t1 extends Lambda implements InterfaceC0107a<DistributionSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18271e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8050t1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18271e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DistributionSettingsStorage invoke() {
                return new DistributionSettingsStorageImpl((PreferencesAdapter) this.f18271e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$u, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF/x;", "a", "()LF/x;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8051u extends Lambda implements InterfaceC0107a<FirewallManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18272e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8051u(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18272e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirewallManager invoke() {
                return new FirewallManagerImpl((FirewallSettingsStorage) this.f18272e.m26168b(Reflection.m19809b(FirewallSettingsStorage.class), null), (ConnectivityStateProvider) this.f18272e.m26168b(Reflection.m19809b(ConnectivityStateProvider.class), null), (DeviceScreenStateAssistant) this.f18272e.m26168b(Reflection.m19809b(DeviceScreenStateAssistant.class), null), (NotificationManager) this.f18272e.m26168b(Reflection.m19809b(NotificationManager.class), null), (AppsProvider) this.f18272e.m26168b(Reflection.m19809b(AppsProvider.class), null), (ProcessManager) this.f18272e.m26168b(Reflection.m19809b(ProcessManager.class), null), (MemCache) this.f18272e.m26168b(Reflection.m19809b(MemCache.class), null), (Bus) this.f18272e.m26168b(Reflection.m19809b(Bus.class), null), (NotificationIntentFactory) this.f18272e.m26168b(Reflection.m19809b(NotificationIntentFactory.class), null), (Threading) this.f18272e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$u0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lt4/n;", "", "LA4/b;", "a", "()Lt4/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8052u0 extends Lambda implements InterfaceC0107a<MemCache<String, Icon>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18273e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8052u0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18273e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MemCache<String, Icon> invoke() {
                return new MemCache<>((MemCache.c) this.f18273e.m26168b(Reflection.m19809b(C0037a.class), null), (Threading) this.f18273e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$u1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK2/g;", "a", "()LK2/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8053u1 extends Lambda implements InterfaceC0107a<DnsValidator> {

            /* JADX INFO: renamed from: e */
            public static final C8053u1 f18274e = new C8053u1();

            public C8053u1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsValidator invoke() {
                return new AdGuardDnsValidator();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$v, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LO1/c;", "a", "()LO1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8054v extends Lambda implements InterfaceC0107a<SuggestionFetcher> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18275e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8054v(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18275e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SuggestionFetcher invoke() {
                return new DefaultSuggestionFetcher((HttpClient) this.f18275e.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18275e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$v0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LD0/a;", "a", "()LD0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8055v0 extends Lambda implements InterfaceC0107a<PeriodicUpdateJobFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18276e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8055v0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18276e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicUpdateJobFactory invoke() {
                return new PeriodicUpdateJobFactory((SettingsManager) this.f18276e.m26168b(Reflection.m19809b(SettingsManager.class), null), (FilteringManager) this.f18276e.m26168b(Reflection.m19809b(FilteringManager.class), null), (CRLiteManager) this.f18276e.m26168b(Reflection.m19809b(CRLiteManager.class), null), (UpdateManager2) this.f18276e.m26168b(Reflection.m19809b(UpdateManager2.class), null), (NotificationManager) this.f18276e.m26168b(Reflection.m19809b(NotificationManager.class), null), (NotificationIntentFactory) this.f18276e.m26168b(Reflection.m19809b(NotificationIntentFactory.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$v1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/L;", "a", "()Lt1/L;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8056v1 extends Lambda implements InterfaceC0107a<PlusSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18277e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8056v1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18277e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusSettingsStorage invoke() {
                return new PlusSettingsStorageImpl((PreferencesAdapter) this.f18277e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null), (JsonSerializer2) this.f18277e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$w, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH/g;", "a", "()LH/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8057w extends Lambda implements InterfaceC0107a<HttpsFilteringManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18278e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8057w(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18278e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpsFilteringManager invoke() {
                return new HttpsFilteringManagerImpl((HttpsFilteringSettingsStorage) this.f18278e.m26168b(Reflection.m19809b(HttpsFilteringSettingsStorage.class), null), (Configurations) this.f18278e.m26168b(Reflection.m19809b(Configurations.class), null), (ProcessInfoProvider) this.f18278e.m26168b(Reflection.m19809b(ProcessInfoProvider.class), null), (PermissionsProvider) this.f18278e.m26168b(Reflection.m19809b(PermissionsProvider.class), null), (AppsProvider) this.f18278e.m26168b(Reflection.m19809b(AppsProvider.class), null), (InterfaceC7168a) this.f18278e.m26168b(Reflection.m19809b(InterfaceC7168a.class), null), (Bus) this.f18278e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18278e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$w0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ll1/a$a;", "a", "()Ll1/a$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8058w0 extends Lambda implements InterfaceC0107a<CloseSystemDialogsReceiver.a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18279e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18280i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8058w0(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18279e = c7566g;
                this.f18280i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CloseSystemDialogsReceiver.a invoke() {
                return new CloseSystemDialogsReceiver.a(this.f18279e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (SamsungPayManager) this.f18280i.m26168b(Reflection.m19809b(SamsungPayManager.class), null), (Bus) this.f18280i.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$w1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt1/x;", "a", "()Lt1/x;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8059w1 extends Lambda implements InterfaceC0107a<GeneralSettingsStorage> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18281e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BaseRespawnConfigurator f18282i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8059w1(DIDependencyBundle dIDependencyBundle, BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f18281e = dIDependencyBundle;
                this.f18282i = baseRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GeneralSettingsStorage invoke() {
                PreferencesAdapter preferencesAdapter = (PreferencesAdapter) this.f18281e.m26168b(Reflection.m19809b(PreferencesAdapter.class), null);
                BaseRespawnConfigurator baseRespawnConfigurator = this.f18282i;
                return new GeneralSettingsStorageImpl(preferencesAdapter, baseRespawnConfigurator.m21197H(this.f18281e, "encrypted-" + baseRespawnConfigurator.getRequisite().getPrefsName()));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$x, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI/a;", "a", "()LI/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8060x extends Lambda implements InterfaceC0107a<IconsProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18283e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18284i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8060x(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18283e = c7566g;
                this.f18284i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IconsProvider invoke() {
                return new IconsProvider(this.f18283e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (MemCache) this.f18284i.m26168b(Reflection.m19809b(MemCache.class), null), (HttpClient) this.f18284i.m26168b(Reflection.m19809b(HttpClient.class), null), (Threading) this.f18284i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$x0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LY0/a;", "a", "()LY0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8061x0 extends Lambda implements InterfaceC0107a<PeriodicStatisticsMergeJobFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18285e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8061x0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18285e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PeriodicStatisticsMergeJobFactory invoke() {
                return new PeriodicStatisticsMergeJobFactory((StatisticsManager) this.f18285e.m26168b(Reflection.m19809b(StatisticsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$x1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK/a;", "a", "()LK/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8062x1 extends Lambda implements InterfaceC0107a<CategorizationAssistant> {

            /* JADX INFO: renamed from: e */
            public static final C8062x1 f18286e = new C8062x1();

            public C8062x1() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CategorizationAssistant invoke() {
                return new CategorizationAssistant2();
            }
        }

        /* JADX INFO: renamed from: m1.d$c$y, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh0/a;", "a", "()Lh0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8063y extends Lambda implements InterfaceC0107a<ImpExSettingsByLinkManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18287e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8063y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18287e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExSettingsByLinkManager invoke() {
                return new ImpExSettingsByLinkManagerImpl((DnsFilteringManager) this.f18287e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (FilteringManager) this.f18287e.m26168b(Reflection.m19809b(FilteringManager.class), null), (ExtensionsManager3) this.f18287e.m26168b(Reflection.m19809b(ExtensionsManager3.class), null), (ProtectionSettingsManager) this.f18287e.m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null), (HttpsFilteringManager) this.f18287e.m26168b(Reflection.m19809b(HttpsFilteringManager.class), null), (PlusManager) this.f18287e.m26168b(Reflection.m19809b(PlusManager.class), null), (Configurations) this.f18287e.m26168b(Reflection.m19809b(Configurations.class), null), (DistributionManager) this.f18287e.m26168b(Reflection.m19809b(DistributionManager.class), null), (Threading) this.f18287e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$y0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/a;", "a", "()LH0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8064y0 extends Lambda implements InterfaceC0107a<ActiveProtectionState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18288e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8064y0(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18288e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ActiveProtectionState invoke() {
                return new ActiveProtectionStateImpl((Bus) this.f18288e.m26168b(Reflection.m19809b(Bus.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$y1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM/b;", "a", "()LM/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8065y1 extends Lambda implements InterfaceC0107a<ImpExDataConverter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18289e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8065y1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18289e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImpExDataConverter invoke() {
                return new ImpExDataConverterImpl((JsonSerializer2) this.f18289e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$z, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Li0/c;", "a", "()Li0/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8066z extends Lambda implements InterfaceC0107a<IntegrationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18290e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18291i;

            /* JADX INFO: renamed from: m1.d$c$z$a */
            /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class a extends AdaptedFunctionReference implements InterfaceC0107a<ProtectionManager> {
                public a(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionManager invoke() {
                    return (ProtectionManager) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(ProtectionManager.class), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8066z(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18290e = c7566g;
                this.f18291i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IntegrationManager invoke() {
                return new IntegrationManagerImpl(this.f18290e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Bus) this.f18291i.m26168b(Reflection.m19809b(Bus.class), null), (IntegrationSettingsStorage) this.f18291i.m26168b(Reflection.m19809b(IntegrationSettingsStorage.class), null), new a(this.f18291i), (ProtectionRestartDecision) this.f18291i.m26168b(Reflection.m19809b(ProtectionRestartDecision.class), null), (Threading) this.f18291i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$z0, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/e;", "a", "()LH0/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8067z0 extends Lambda implements InterfaceC0107a<PlusManagerBackendSupporter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18292e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7566g f18293i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8067z0(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
                super(0);
                this.f18292e = dIDependencyBundle;
                this.f18293i = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PlusManagerBackendSupporter invoke() {
                return new PlusManagerBackendSupporterImpl((Links) this.f18292e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18292e.m26168b(Reflection.m19809b(SettingsManager.class), null), this.f18293i.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Localization) this.f18292e.m26168b(Reflection.m19809b(Localization.class), null), (ActiveProtectionState) this.f18292e.m26168b(Reflection.m19809b(ActiveProtectionState.class), null), (HttpClient) this.f18292e.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) this.f18292e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.d$c$z1, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo1/e;", "a", "()Lo1/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8068z1 extends Lambda implements InterfaceC0107a<DescriptionsSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18294e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8068z1(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18294e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DescriptionsSource invoke() {
                return new AssetDescriptionsSource((JsonSerializer2) this.f18294e.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m21207a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            InterfaceC6790a interfaceC6790aMo8354j = BaseRespawnConfigurator.this.mo8354j(inflate, it);
            DatabaseInfo databaseInfo = new DatabaseInfo(interfaceC6790aMo8354j.mo18832q().mo22546b("databases").mo22546b("base.db"));
            inflate.m26167a(Reflection.m19809b(CloseSystemDialogsReceiver.a.class), new C8058w0(it, inflate));
            inflate.m26167a(Reflection.m19809b(StatisticsDataResolver.class), H0.f18116e);
            inflate.m26167a(Reflection.m19809b(FilteringDataResolver.class), S0.f18159e);
            inflate.m26167a(Reflection.m19809b(UiSettingsDataResolver.class), C8002d1.f18205e);
            DnsServersModuleDi.m3301a(inflate);
            inflate.m26167a(Reflection.m19809b(HttpClientConfiguration.class), new C8035o1(inflate));
            inflate.m26167a(Reflection.m19809b(DescriptionsSource.class), new C8068z1(inflate));
            inflate.m26167a(Reflection.m19809b(CompaniesDataProvider.class), new K1(inflate));
            inflate.m26167a(Reflection.m19809b(Configurations.class), V1.f18170e);
            inflate.m26167a(Reflection.m19809b(DatabaseAdapter.class), new g2(databaseInfo, inflate));
            inflate.m26167a(Reflection.m19809b(C0037a.class), new C8021k(it));
            inflate.m26167a(Reflection.m19809b(SuggestionFetcher.class), new C8054v(inflate));
            inflate.m26167a(Reflection.m19809b(SuggestionProvider.class), new G(inflate));
            inflate.m26167a(Reflection.m19809b(Links.class), R.f18154e);
            inflate.m26167a(Reflection.m19809b(InitialSafeBrowsingUpdateAssistant.class), new C7998c0(inflate));
            inflate.m26167a(Reflection.m19809b(InterfaceC6790a.class), new C8031n0(interfaceC6790aMo8354j));
            inflate.m26167a(Reflection.m19809b(PerAppLanguageManager2.class), new C8046s0(it, inflate));
            inflate.m26167a(Reflection.m19809b(LocaleSwitchAssistant2.class), new C8049t0(it, inflate));
            inflate.m26167a(Reflection.m19809b(MemCache.class), new C8052u0(inflate));
            inflate.m26167a(Reflection.m19809b(PeriodicUpdateJobFactory.class), new C8055v0(inflate));
            inflate.m26167a(Reflection.m19809b(PeriodicStatisticsMergeJobFactory.class), new C8061x0(inflate));
            inflate.m26167a(Reflection.m19809b(ActiveProtectionState.class), new C8064y0(inflate));
            inflate.m26167a(Reflection.m19809b(PlusManagerBackendSupporter.class), new C8067z0(inflate, it));
            inflate.m26167a(Reflection.m19809b(PlusManagerNotificationAssistant.class), new A0(it, inflate));
            inflate.m26167a(Reflection.m19809b(ProtectionStateServiceSupporter.class), new B0(it, inflate));
            inflate.m26167a(Reflection.m19809b(SamsungPayService.C3592a.class), new C0(it, inflate));
            inflate.m26167a(Reflection.m19809b(WatchdogService.C3608a.class), new D0(it, inflate));
            inflate.m26167a(Reflection.m19809b(VpnSocketProtectorHolder.class), E0.f18104e);
            inflate.m26167a(Reflection.m19809b(ConnectionIdFinderHolder.class), F0.f18108e);
            inflate.m26167a(Reflection.m19809b(InterfaceC7168a.class), new G0(BaseRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(CRLiteManager.e.class), new I0(inflate));
            inflate.m26167a(Reflection.m19809b(AppStoreDetector.class), new J0(it));
            inflate.m26167a(Reflection.m19809b(ResolveApplicationId.class), new K0(it));
            inflate.m26167a(Reflection.m19809b(MagiskHelper.class), new L0(it));
            inflate.m26167a(Reflection.m19809b(AutomationSettingsStorage.class), new M0(inflate));
            inflate.m26167a(Reflection.m19809b(ConflictCaseSettingsStorage.class), new N0(inflate));
            inflate.m26167a(Reflection.m19809b(FirewallSettingsStorage.class), new O0(inflate));
            inflate.m26167a(Reflection.m19809b(HttpsFilteringSettingsStorage.class), new P0(inflate, BaseRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(FilteringPermissionsStorage.class), new Q0(inflate));
            inflate.m26167a(Reflection.m19809b(IntegrationSettingsStorage.class), new R0(inflate));
            inflate.m26167a(Reflection.m19809b(LocalizationSettingsStorage.class), new T0(inflate));
            inflate.m26167a(Reflection.m19809b(OutboundProxySettingsStorage.class), new U0(inflate));
            inflate.m26167a(Reflection.m19809b(ProtectionSettingsStorage.class), new V0(inflate));
            inflate.m26167a(Reflection.m19809b(SamsungPaySettingsStorage.class), new W0(inflate));
            inflate.m26167a(Reflection.m19809b(ExtensionsSettingsStorage.class), new X0(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringSettingsStorage.class), new Y0(inflate));
            inflate.m26167a(Reflection.m19809b(FiltersStorage.class), new Z0(inflate));
            inflate.m26167a(Reflection.m19809b(DnsSettingsStorage.class), new C7994a1(inflate));
            inflate.m26167a(Reflection.m19809b(DnsFiltersStorage.class), new C7997b1(inflate));
            inflate.m26167a(Reflection.m19809b(DnsProvidersSource.class), new C7999c1(inflate));
            inflate.m26167a(Reflection.m19809b(FilterLocalizationsSource.class), new C8005e1(inflate));
            inflate.m26167a(Reflection.m19809b(DnsFilterLocalizationsSource.class), new C8008f1(inflate));
            inflate.m26167a(Reflection.m19809b(DnsServersStorage.class), new C8011g1(inflate));
            inflate.m26167a(Reflection.m19809b(VpnServiceSettingsStorage.class), new C8014h1(inflate));
            inflate.m26167a(Reflection.m19809b(UiSettingsStorage.class), new C8017i1(inflate));
            inflate.m26167a(Reflection.m19809b(HomeStoryCardsStorage.class), new C8020j1(inflate));
            inflate.m26167a(Reflection.m19809b(PrivateBrowserSettingsStorage.class), new C8023k1(inflate));
            inflate.m26167a(Reflection.m19809b(DevSettingsStorage.class), new C8026l1(inflate));
            inflate.m26167a(Reflection.m19809b(WidgetSettingsStorage.class), new C8029m1(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringLogStorageImpl.class), new C8032n1(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringLogStorage.class), new C8038p1(inflate));
            inflate.m26167a(Reflection.m19809b(StatisticsStorage.class), new C8041q1(inflate));
            inflate.m26167a(Reflection.m19809b(BatteryStatisticsStorage.class), new C8044r1(inflate));
            inflate.m26167a(Reflection.m19809b(SupportFeedbackStorage.class), C8047s1.f18267e);
            inflate.m26167a(Reflection.m19809b(DistributionSettingsStorage.class), new C8050t1(inflate));
            inflate.m26167a(Reflection.m19809b(DnsValidator.class), C8053u1.f18274e);
            inflate.m26167a(Reflection.m19809b(PlusSettingsStorage.class), new C8056v1(inflate));
            inflate.m26167a(Reflection.m19809b(GeneralSettingsStorage.class), new C8059w1(inflate, BaseRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(CategorizationAssistant.class), C8062x1.f18286e);
            inflate.m26167a(Reflection.m19809b(ImpExDataConverter.class), new C8065y1(inflate));
            inflate.m26167a(Reflection.m19809b(ExportAssistant.class), new A1(inflate));
            inflate.m26167a(Reflection.m19809b(ImportAssistant.class), new B1(inflate));
            inflate.m26167a(Reflection.m19809b(TimelinePointIdentificationAssistant.class), new C1(inflate));
            inflate.m26167a(Reflection.m19809b(ImpExTimelineTerminalsProviderImpl.class), new D1(it, inflate));
            inflate.m26167a(Reflection.m19809b(ExportTimelineTerminalProvider.class), new E1(inflate));
            inflate.m26167a(Reflection.m19809b(ImportTimelineTerminalsProvider.class), new F1(inflate));
            inflate.m26167a(Reflection.m19809b(ImpExFileExtensionResolver.class), new G1(it));
            inflate.m26167a(Reflection.m19809b(ImpExMigrationStorageFactory.class), new H1(inflate));
            inflate.m26167a(Reflection.m19809b(AppTimelineProvider.class), new I1(it, inflate));
            inflate.m26167a(Reflection.m19809b(FlmPlatformEnvironment.class), new J1(BaseRespawnConfigurator.this, it));
            inflate.m26167a(Reflection.m19809b(FlmPresetMaterializer.class), new L1(it));
            inflate.m26167a(Reflection.m19809b(AppMigrationAdapterFactory.class), new M1(inflate, it));
            inflate.m26167a(Reflection.m19809b(ImpExMigrationManagerFactory.class), new N1(inflate));
            inflate.m26167a(Reflection.m19809b(BuildAuthenticity.class), new O1(it));
            inflate.m26167a(Reflection.m19809b(AndroidPermissionManager.class), new P1(it));
            inflate.m26167a(Reflection.m19809b(ApplicationLifecycleManager.class), new Q1(inflate));
            inflate.m26167a(Reflection.m19809b(ApplicationUpdateManager.class), new R1(it, inflate));
            inflate.m26167a(Reflection.m19809b(ApplicationExitManager.class), new S1(inflate));
            inflate.m26167a(Reflection.m19809b(AppsProvider.class), new T1(it, inflate));
            inflate.m26167a(Reflection.m19809b(ManagedAppsProvider.class), new U1(inflate));
            inflate.m26167a(Reflection.m19809b(ApplySettingsManager.class), new W1(inflate));
            inflate.m26167a(Reflection.m19809b(AutomationManager.class), new X1(it, inflate));
            inflate.m26167a(Reflection.m19809b(BatteryManager.class), new Y1(it, inflate));
            inflate.m26167a(Reflection.m19809b(BrowsersManager.class), Z1.f18185e);
            inflate.m26167a(Reflection.m19809b(ConflictCaseManager.class), new a2(it, inflate));
            inflate.m26167a(Reflection.m19809b(ConnectivityManager.class), new b2(it, inflate));
            inflate.m26167a(Reflection.m19809b(ConnectivityStateProvider.class), new c2(inflate));
            inflate.m26167a(Reflection.m19809b(CrashReportingManager.class), new d2(inflate, it));
            inflate.m26167a(Reflection.m19809b(DeviceManager.class), e2.f18211e);
            inflate.m26167a(Reflection.m19809b(DevSettingsManager.class), new f2(inflate));
            inflate.m26167a(Reflection.m19809b(DeviceScreenStateAssistant.class), new C7992a(it, inflate));
            inflate.m26167a(Reflection.m19809b(DistributionManager.class), new C7995b(inflate));
            inflate.m26167a(Reflection.m19809b(DnsServersManager.class), new C7829c(inflate));
            inflate.m26167a(Reflection.m19809b(DnsFilteringManager.class), new C8000d(it, inflate));
            inflate.m26167a(Reflection.m19809b(ExperimentManager.class), new C8003e(inflate));
            inflate.m26167a(Reflection.m19809b(ProtectionExperiment.class), C8006f.f18212e);
            inflate.m26167a(Reflection.m19809b(HomeBasicLevelExperiment.class), C8009g.f18216e);
            inflate.m26167a(Reflection.m19809b(ExperimentSlotConfig.class), new C8012h(inflate));
            inflate.m26167a(Reflection.m19809b(ExperimentStorage.class), new C8015i(inflate));
            inflate.m26167a(Reflection.m19809b(EventsManager.class), new C8018j(inflate));
            inflate.m26167a(Reflection.m19809b(ExtensionsManager3.class), new C8024l(it, inflate));
            inflate.m26167a(Reflection.m19809b(FilterAppsStore.class), new C8027m(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringLogManager.class), new C8030n(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringLogFilterSettings.class), new C8033o(inflate));
            inflate.m26167a(Reflection.m19809b(FilteringManager.class), new C8036p(it, inflate));
            inflate.m26167a(Reflection.m19809b(FiltersUpdater.class), new C8039q(it, inflate));
            inflate.m26167a(Reflection.m19809b(FlmAdapters.class), new C8042r(inflate, it));
            inflate.m26167a(Reflection.m19809b(FlmFilterCrudDelegate.class), new C8045s(inflate));
            inflate.m26167a(Reflection.m19809b(FlmUpdateDelegate.class), new C8048t(inflate));
            inflate.m26167a(Reflection.m19809b(FirewallManager.class), new C8051u(inflate));
            inflate.m26167a(Reflection.m19809b(HttpsFilteringManager.class), new C8057w(inflate));
            inflate.m26167a(Reflection.m19809b(IconsProvider.class), new C8060x(it, inflate));
            inflate.m26167a(Reflection.m19809b(ImpExSettingsByLinkManager.class), new C8063y(inflate));
            inflate.m26167a(Reflection.m19809b(IntegrationManager.class), new C8066z(it, inflate));
            inflate.m26167a(Reflection.m19809b(StorageImpExManager.class), new A(inflate));
            inflate.m26167a(Reflection.m19809b(LocalizationManager.class), new B(inflate));
            inflate.m26167a(Reflection.m19809b(LogDataManager.class), new C(inflate));
            inflate.m26167a(Reflection.m19809b(LogLevelManager.class), new D(inflate));
            inflate.m26167a(Reflection.m19809b(SlowDownNotificationManager.class), new E(inflate));
            inflate.m26167a(Reflection.m19809b(NotificationManager.class), new F(it, inflate));
            inflate.m26167a(Reflection.m19809b(OutboundProxyManager.class), new H(it, inflate));
            inflate.m26167a(Reflection.m19809b(PcapManager.class), new I(inflate));
            inflate.m26167a(Reflection.m19809b(PeriodicUpdatesManager.class), new J(it, inflate));
            inflate.m26167a(Reflection.m19809b(PeriodicStatisticsMergeManager.class), new K(it, inflate));
            inflate.m26167a(Reflection.m19809b(PermissionsProvider.class), new L(inflate));
            inflate.m26167a(Reflection.m19809b(PlusManager.class), new M(inflate));
            inflate.m26167a(Reflection.m19809b(PrivateBrowserManager.class), new N(it, inflate));
            inflate.m26167a(Reflection.m19809b(PrivateDnsWatcher2.class), new O(it));
            inflate.m26167a(Reflection.m19809b(PrivateDnsConflictManager.class), new P(inflate));
            inflate.m26167a(Reflection.m19809b(PauseAutoResumeTrigger.class), new Q(it, inflate));
            inflate.m26167a(Reflection.m19809b(ProcessInfoProvider.class), new S(it));
            inflate.m26167a(Reflection.m19809b(ProcessManager.class), new T(it));
            inflate.m26167a(Reflection.m19809b(PromotionCampaignFactory.class), U.f18165e);
            inflate.m26167a(Reflection.m19809b(PromotionManager.class), new V(inflate));
            inflate.m26167a(Reflection.m19809b(ProtectionManager.class), new W(inflate, it));
            inflate.m26167a(Reflection.m19809b(ProtectionRestartDecision.class), X.f18175e);
            inflate.m26167a(Reflection.m19809b(ProtectionStarter.class), new Y(inflate));
            inflate.m26167a(Reflection.m19809b(ProtectionSettingsManagerAssistant.class), Z.f18183e);
            inflate.m26167a(Reflection.m19809b(ProtectionSettingsManager.class), new C7993a0(inflate));
            inflate.m26167a(Reflection.m19809b(RoutingManager.class), new C7996b0(inflate));
            inflate.m26167a(Reflection.m19809b(SamsungPayManager.class), new C8001d0(it, inflate));
            inflate.m26167a(Reflection.m19809b(SettingsManager.class), new C8004e0(inflate));
            inflate.m26167a(Reflection.m19809b(StatisticsManager.class), new C8007f0(inflate));
            inflate.m26167a(Reflection.m19809b(SupportManager.class), new C8010g0(it, inflate));
            inflate.m26167a(Reflection.m19809b(UiSettingsManager.class), new C8013h0(inflate));
            inflate.m26167a(Reflection.m19809b(HomeStoryCardsManager.class), new C8016i0(inflate));
            inflate.m26167a(Reflection.m19809b(MigrationOutcomeKeeper.class), new C8019j0(inflate, BaseRespawnConfigurator.this, it));
            inflate.m26167a(Reflection.m19809b(UpdateManager2.class), new C8022k0(inflate));
            inflate.m26167a(Reflection.m19809b(UpdatesAutomatableModule.class), new C8025l0(it, inflate));
            inflate.m26167a(Reflection.m19809b(VpnSettingsManager.class), new C8028m0(inflate));
            inflate.m26167a(Reflection.m19809b(CRLiteManager.class), new C8034o0(inflate));
            inflate.m26167a(Reflection.m19809b(PreferencesAdapter.class), new C8037p0(BaseRespawnConfigurator.this, inflate, it));
            inflate.m26167a(Reflection.m19809b(ApplicationSpawnAwaiter.class), new C8040q0(BaseRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(SymbioteCommander.class), new C8043r0(inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m21207a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m1.d$d */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh3/c;", "it", "Lm6/E;", "a", "(Lh3/c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bus f18295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bus bus) {
            super(1);
            this.f18295e = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m21373a(StorageKey it) {
            Intrinsics.m19859f(it, "it");
            this.f18295e.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(it));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m21373a(storageKey);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m1.d$e */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005¨\u0006\u000f"}, m19802d2 = {"m1/d$e", "Lk2/f;", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "appVersion", DateTokenConverter.CONVERTER_KEY, "appName", "", "e", "()Ljava/util/List;", "compilerConditionalConstants", "f", "workingDirectory", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e implements FlmPlatformEnvironment {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AndroidFlmPlatformEnvironment f18296a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String appVersion = "0.0.0";

        public e(AndroidFlmPlatformEnvironment androidFlmPlatformEnvironment) {
            this.f18296a = androidFlmPlatformEnvironment;
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getAppVersion() {
            return this.appVersion;
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: d */
        public String getAppName() {
            return this.f18296a.getAppName();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: e */
        public List<String> mo19220e() {
            return this.f18296a.mo19220e();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: f */
        public String getWorkingDirectory() {
            return this.f18296a.getWorkingDirectory();
        }
    }

    /* JADX INFO: renamed from: m1.d$f */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m21374t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m21374t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: m1.d$g */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/a;", "Lm6/E;", "a", "(LX2/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<ListPrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Configurations f18298e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseRespawnConfigurator f18299i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f18300j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BuildAuthenticity f18301k;

        /* JADX INFO: renamed from: m1.d$g$a */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configurations f18302e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Configurations configurations) {
                super(0);
                this.f18302e = configurations;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "App version: " + this.f18302e.getAppVersion();
            }
        }

        /* JADX INFO: renamed from: m1.d$g$b */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BaseRespawnConfigurator f18303e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(BaseRespawnConfigurator baseRespawnConfigurator) {
                super(0);
                this.f18303e = baseRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                BaseRespawnConfigurator baseRespawnConfigurator = this.f18303e;
                CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
                Intrinsics.m19858e(coreLibsVersions, "getCoreLibsVersions(...)");
                return "CoreLibs versions: " + baseRespawnConfigurator.m21203N(coreLibsVersions);
            }
        }

        /* JADX INFO: renamed from: m1.d$g$c */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final c f18304e = new c();

            public c() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "DnsLibs versions: 2.10.2";
            }
        }

        /* JADX INFO: renamed from: m1.d$g$d */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final d f18305e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "MultiKit version: 4.0.24";
            }
        }

        /* JADX INFO: renamed from: m1.d$g$e */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class e extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f18306e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Context context) {
                super(0);
                this.f18306e = context;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                String strM24698b = Android2.m24698b(this.f18306e);
                if (strM24698b == null) {
                    strM24698b = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return "AdGuard APK size: " + strM24698b + " Mb";
            }
        }

        /* JADX INFO: renamed from: m1.d$g$f */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class f extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BuildAuthenticity f18307e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(BuildAuthenticity buildAuthenticity) {
                super(0);
                this.f18307e = buildAuthenticity;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "Serial codes matched: " + this.f18307e.mo24706a();
            }
        }

        /* JADX INFO: renamed from: m1.d$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class C7830g extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final C7830g f18308e = new C7830g();

            public C7830g() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "Device information: " + DeviceName.INSTANCE.m21839a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Configurations configurations, BaseRespawnConfigurator baseRespawnConfigurator, Context context, BuildAuthenticity buildAuthenticity) {
            super(1);
            this.f18298e = configurations;
            this.f18299i = baseRespawnConfigurator;
            this.f18300j = context;
            this.f18301k = buildAuthenticity;
        }

        /* JADX INFO: renamed from: a */
        public final void m21375a(ListPrinterPackager listPrinter) {
            Intrinsics.m19859f(listPrinter, "$this$listPrinter");
            listPrinter.m7507h("App information");
            listPrinter.m7486i(new a(this.f18298e));
            listPrinter.m7486i(new b(this.f18299i));
            listPrinter.m7486i(c.f18304e);
            listPrinter.m7486i(d.f18305e);
            listPrinter.m7486i(new e(this.f18300j));
            listPrinter.m7486i(new f(this.f18301k));
            listPrinter.m7486i(C7830g.f18308e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListPrinterPackager listPrinterPackager) {
            m21375a(listPrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m1.d$h */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f18309e = new h();

        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ProtectionManager) DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), null)).m4390V0();
        }
    }

    /* JADX INFO: renamed from: m1.d$i */
    /* JADX INFO: compiled from: BaseRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f18310e = new i();

        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ProtectionManager) DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), null)).m4390V0();
        }
    }

    public /* synthetic */ BaseRespawnConfigurator(Context context, Threading threading, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, threading, (i9 & 4) != 0 ? "base" : str);
    }

    /* JADX INFO: renamed from: H */
    public final PreferencesAdapter m21197H(DIDependencyBundle bundle, String prefsName) {
        return new PreferencesAdapterBootstrapDecorator(new EncryptedPreferencesAdapter(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), prefsName, new d((Bus) bundle.m26168b(Reflection.m19809b(Bus.class), null))), (StorageBootstrapper) bundle.m26168b(Reflection.m19809b(StorageBootstrapper.class), null), (Threading) bundle.m26168b(Reflection.m19809b(Threading.class), null));
    }

    /* JADX INFO: renamed from: I */
    public final FlmPlatformEnvironment m21198I(Context context) {
        AndroidFlmPlatformEnvironment androidFlmPlatformEnvironment = new AndroidFlmPlatformEnvironment(context);
        return androidFlmPlatformEnvironment.getAppVersion().length() > 0 ? androidFlmPlatformEnvironment : new e(androidFlmPlatformEnvironment);
    }

    /* JADX INFO: renamed from: J */
    public final void m21199J(Context context, Configurations configurations, BuildAuthenticity buildAuthenticity, Logger2 log) {
        p513X2.Function1.m7488a(new f(log), new g(configurations, this, context, buildAuthenticity));
    }

    /* JADX INFO: renamed from: K */
    public final void m21200K(Context context) {
        m21201L(context);
    }

    /* JADX INFO: renamed from: L */
    public final void m21201L(Context context) {
        DI di = DI.f21784a;
        PackageReceiver packageReceiver = new PackageReceiver((Bus) di.m26163f(Reflection.m19809b(Bus.class), null), (Threading) di.m26163f(Reflection.m19809b(Threading.class), null));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        intentFilter.addDataScheme("package");
        Unit unit = Unit.f18551a;
        ReceiverExtensions.m287a(context, packageReceiver, intentFilter, true);
        NotificationCancelledReceiver notificationCancelledReceiver = new NotificationCancelledReceiver((NotificationManager) di.m26163f(Reflection.m19809b(NotificationManager.class), null), (FirewallManager) di.m26163f(Reflection.m19809b(FirewallManager.class), null), (PlusManager) di.m26163f(Reflection.m19809b(PlusManager.class), null), (ApplicationUpdateManager) di.m26163f(Reflection.m19809b(ApplicationUpdateManager.class), null), (Threading) di.m26163f(Reflection.m19809b(Threading.class), null));
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.adguard.android.manager.notification.NOTIFICATION_CANCELLED");
        ReceiverExtensions.m287a(context, notificationCancelledReceiver, intentFilter2, false);
        FirewallNotificationReceiver firewallNotificationReceiver = new FirewallNotificationReceiver((FirewallManager) di.m26163f(Reflection.m19809b(FirewallManager.class), null), (Threading) di.m26163f(Reflection.m19809b(Threading.class), null));
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("Allow app temporary");
        intentFilter3.addAction("Mute app");
        ReceiverExtensions.m287a(context, firewallNotificationReceiver, intentFilter3, false);
        ScreenStateReceiver screenStateReceiver = new ScreenStateReceiver((Bus) di.m26163f(Reflection.m19809b(Bus.class), null));
        IntentFilter intentFilter4 = new IntentFilter();
        intentFilter4.addAction("android.intent.action.SCREEN_ON");
        intentFilter4.addAction("android.intent.action.SCREEN_OFF");
        ReceiverExtensions.m287a(context, screenStateReceiver, intentFilter4, true);
        SlowDownNotificationReceiver slowDownNotificationReceiver = new SlowDownNotificationReceiver((SlowDownNotificationManager) di.m26163f(Reflection.m19809b(SlowDownNotificationManager.class), null), (Bus) di.m26163f(Reflection.m19809b(Bus.class), null));
        IntentFilter intentFilter5 = new IntentFilter();
        intentFilter5.addAction("com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP");
        ReceiverExtensions.m287a(context, slowDownNotificationReceiver, intentFilter5, false);
        SystemLocaleChangeReceiver systemLocaleChangeReceiver = new SystemLocaleChangeReceiver((Configurations) di.m26163f(Reflection.m19809b(Configurations.class), null), (Bus) di.m26163f(Reflection.m19809b(Bus.class), null));
        IntentFilter intentFilter6 = new IntentFilter();
        intentFilter6.addAction("android.intent.action.LOCALE_CHANGED");
        ReceiverExtensions.m287a(context, systemLocaleChangeReceiver, intentFilter6, true);
        IntegrationReceiver integrationReceiver = new IntegrationReceiver((Bus) di.m26163f(Reflection.m19809b(Bus.class), null), (Threading) di.m26163f(Reflection.m19809b(Threading.class), null));
        IntentFilter intentFilter7 = new IntentFilter();
        intentFilter7.addAction("synchronize");
        ReceiverExtensions.m287a(context, integrationReceiver, intentFilter7, true);
    }

    /* JADX INFO: renamed from: N */
    public final String m21203N(CoreLibs.Versions versions) {
        return "[core=" + versions.core + " contentScript=" + versions.contentScript + " scriptletsLibrary=" + versions.scriptletsLibrary + " stealthScript=" + versions.stealthScript + " userScriptWrapper=" + versions.userScriptWrapper + "]";
    }

    @Override // p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: a */
    public void mo8389a() throws ExecutionException, InterruptedException {
        super.mo8389a();
        DI di = DI.f21784a;
        di.m26163f(Reflection.m19809b(CrashReportingManager.class), null);
        di.m26163f(Reflection.m19809b(FilteringManager.class), null);
        di.m26163f(Reflection.m19809b(BatteryManager.class), null);
        di.m26163f(Reflection.m19809b(IntegrationManager.class), null);
        di.m26163f(Reflection.m19809b(ApplicationLifecycleManager.class), null);
        di.m26163f(Reflection.m19809b(ProtectionStateServiceSupporter.class), null);
        di.m26163f(Reflection.m19809b(ConnectivityManager.class), null);
        di.m26163f(Reflection.m19809b(DatabaseAdapter.class), null);
        di.m26163f(Reflection.m19809b(DeviceScreenStateAssistant.class), null);
        di.m26163f(Reflection.m19809b(EventsManager.class), null);
        di.m26163f(Reflection.m19809b(WatchdogService.C3608a.class), null);
        ((PrivateDnsWatcher2) di.m26163f(Reflection.m19809b(PrivateDnsWatcher2.class), null)).start();
        di.m26163f(Reflection.m19809b(PrivateDnsConflictManager.class), null);
        di.m26163f(Reflection.m19809b(SlowDownNotificationManager.class), null);
        di.m26163f(Reflection.m19809b(NotificationManager.class), null);
        di.m26163f(Reflection.m19809b(AppsProvider.class), null);
        di.m26163f(Reflection.m19809b(SamsungPayService.C3592a.class), null);
        di.m26163f(Reflection.m19809b(CloseSystemDialogsReceiver.a.class), null);
        di.m26163f(Reflection.m19809b(FirewallManager.class), null);
        di.m26163f(Reflection.m19809b(ConflictCaseManager.class), null);
        ((FiltersUpdater) di.m26163f(Reflection.m19809b(FiltersUpdater.class), null)).m14467s(h.f18309e);
        ((FiltersUpdater) di.m26163f(Reflection.m19809b(FiltersUpdater.class), null)).m14468t(i.f18310e);
        di.m26163f(Reflection.m19809b(ProtectionSettingsManager.class), null);
        di.m26163f(Reflection.m19809b(UpdatesAutomatableModule.class), null);
        UpdateManager2 updateManager2 = (UpdateManager2) di.m26163f(Reflection.m19809b(UpdateManager2.class), null);
        FiltersUpdater filtersUpdater = (FiltersUpdater) di.m26163f(Reflection.m19809b(FiltersUpdater.class), null);
        ApplicationUpdateManager applicationUpdateManager = (ApplicationUpdateManager) di.m26163f(Reflection.m19809b(ApplicationUpdateManager.class), null);
        applicationUpdateManager.m15556r2();
        ExtensionsManager3 extensionsManager3 = (ExtensionsManager3) di.m26163f(Reflection.m19809b(ExtensionsManager3.class), null);
        FilteringManager filteringManager = (FilteringManager) di.m26163f(Reflection.m19809b(FilteringManager.class), null);
        CRLiteManager cRLiteManager = (CRLiteManager) di.m26163f(Reflection.m19809b(CRLiteManager.class), null);
        SettingsManager settingsManager = (SettingsManager) di.m26163f(Reflection.m19809b(SettingsManager.class), null);
        ((PlusManager) di.m26163f(Reflection.m19809b(PlusManager.class), null)).mo1112Z0(settingsManager);
        updateManager2.m5075b("filters-with-locales", filtersUpdater.getUpdatableFiltersWithLocalesModule());
        updateManager2.m5075b("dns-filters-with-locales", filtersUpdater.getUpdatableDnsFiltersWithLocalesModule());
        updateManager2.m5075b("filters-forced-with-locales", filtersUpdater.getUpdatableForcedFiltersWithLocalesModule());
        updateManager2.m5075b("dns-filters-forced-with-locales", filtersUpdater.getUpdatableForcedDnsFiltersWithLocalesModule());
        updateManager2.m5075b("filters", filtersUpdater.getUpdatableFiltersModule());
        updateManager2.m5075b("dns-filters", filtersUpdater.getUpdatableDnsFiltersModule());
        updateManager2.m5075b("application", applicationUpdateManager);
        updateManager2.m5075b("userscripts", extensionsManager3);
        updateManager2.m5075b("safebrowsing", filteringManager);
        updateManager2.m5075b("crlite", cRLiteManager);
        if (settingsManager.mo6428B()) {
            ((Bus) di.m26163f(Reflection.m19809b(Bus.class), null)).mo23020b(Reflection.m19809b(UpdateModulesOnAppInitializedEvent.class), new UpdateModulesOnAppInitializedEvent(Collections5.m22328p("filters", "dns-filters")));
        }
        di.m26163f(Reflection.m19809b(InitialSafeBrowsingUpdateAssistant.class), null);
        di.m26163f(Reflection.m19809b(CRLiteManager.e.class), null);
        PeriodicUpdatesManager periodicUpdatesManager = (PeriodicUpdatesManager) di.m26163f(Reflection.m19809b(PeriodicUpdatesManager.class), null);
        PeriodicUpdateJobId[] periodicUpdateJobIdArr = (PeriodicUpdateJobId[]) PeriodicUpdateJobId.getEntries().toArray(new PeriodicUpdateJobId[0]);
        periodicUpdatesManager.m4715b((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
        PeriodicUpdatesManager.Companion bVar = PeriodicUpdatesManager.INSTANCE;
        PeriodicUpdateJobId[] periodicUpdateJobIdArrM746b = bVar.m746b();
        periodicUpdatesManager.m4720g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArrM746b, periodicUpdateJobIdArrM746b.length));
        if (settingsManager.mo6428B()) {
            PeriodicUpdateJobId[] periodicUpdateJobIdArrM745a = bVar.m745a();
            periodicUpdatesManager.m4720g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArrM745a, periodicUpdateJobIdArrM745a.length));
        }
        PeriodicStatisticsMergeManager periodicStatisticsMergeManager = (PeriodicStatisticsMergeManager) di.m26163f(Reflection.m19809b(PeriodicStatisticsMergeManager.class), null);
        periodicStatisticsMergeManager.m8101h();
        periodicStatisticsMergeManager.m8102i();
        ((EventsManager) di.m26163f(Reflection.m19809b(EventsManager.class), null)).mo4041a();
        ((LocaleSwitchAssistant2) di.m26163f(Reflection.m19809b(LocaleSwitchAssistant2.class), null)).m5709n();
        m21200K(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
        m21202M();
    }

    @Override // p228Z2.AndroidRespawnConfigurator, p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo8351b() {
        super.mo8351b();
        DI.m26158h(DI.f21784a, getRequisite(), null, true, new b(), 2, null);
    }

    @Override // p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: c */
    public void mo8390c() {
        super.mo8390c();
        CoreLibs.checkCoreLibs();
    }

    @Override // p228Z2.AndroidRespawnConfigurator, p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo8352d() {
        super.mo8352d();
        DI.m26158h(DI.f21784a, getRequisite(), null, true, new c(), 2, null);
    }

    @Override // p228Z2.AndroidRespawnConfigurator, p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo8353e() {
        CoreLibsConfig.AppUpdateChannel appUpdateChannel;
        super.mo8353e();
        DI di = DI.f21784a;
        ((MigrationManager) di.m26163f(Reflection.m19809b(MigrationManager.class), null)).mo21185a();
        ((LoggerConfigurator2) di.m26163f(Reflection.m19809b(LoggerConfigurator2.class), null)).m15326f(((SettingsManager) di.m26163f(Reflection.m19809b(SettingsManager.class), null)).mo6430F());
        Configurations configurations = (Configurations) di.m26163f(Reflection.m19809b(Configurations.class), null);
        Context context = getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
        BuildAuthenticity buildAuthenticity = (BuildAuthenticity) di.m26163f(Reflection.m19809b(BuildAuthenticity.class), null);
        Logger2 logger2M1581a = LoggerFactory.f1319a.m1581a("BaseRespawnConfigurator");
        int i9 = a.f18080a[configurations.getDefaultUpdateChannel().ordinal()];
        if (i9 == 1) {
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.RELEASE;
        } else if (i9 == 2) {
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.BETA;
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            appUpdateChannel = CoreLibsConfig.AppUpdateChannel.NIGHTLY;
        }
        CoreLibs.init(context, new CoreLibsConfig(new File(context.getFilesDir(), CoreLibs.LIBNAME).toString(), configurations.getAppName(), configurations.getAppVersion(), appUpdateChannel, true, true));
        m21199J(context, configurations, buildAuthenticity, logger2M1581a);
        if (AndroidVersion.f18740a.m21837j()) {
            ZipPathValidator.clearCallback();
        }
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: g */
    public EventsDataSource mo8391g(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new AdGuardEventsDataSource((SettingsManager) bundle.m26168b(Reflection.m19809b(SettingsManager.class), null), (Localization) bundle.m26168b(Reflection.m19809b(Localization.class), null), (Configurations) bundle.m26168b(Reflection.m19809b(Configurations.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: h */
    public EventsPropertiesProvider mo8392h(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new AdGuardEventsPropertiesProvider((BuildAuthenticity) bundle.m26168b(Reflection.m19809b(BuildAuthenticity.class), null), (GeneralSettingsStorage) bundle.m26168b(Reflection.m19809b(GeneralSettingsStorage.class), null), (PlusSettingsStorage) bundle.m26168b(Reflection.m19809b(PlusSettingsStorage.class), null), (Bus) bundle.m26168b(Reflection.m19809b(Bus.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: i */
    public EventsSender mo8393i(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new AdGuardEventsSender((DevSettingsStorage) bundle.m26168b(Reflection.m19809b(DevSettingsStorage.class), null), (Links) bundle.m26168b(Reflection.m19809b(Links.class), null), (HttpClient) bundle.m26168b(Reflection.m19809b(HttpClient.class), null), (JsonSerializer2) bundle.m26168b(Reflection.m19809b(JsonSerializer2.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: p */
    public MigrationManager mo8394p(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        AppMigrationAdapterFactory appMigrationAdapterFactory = (AppMigrationAdapterFactory) bundle.m26168b(Reflection.m19809b(AppMigrationAdapterFactory.class), null);
        AppTimelineProvider appTimelineProvider = (AppTimelineProvider) bundle.m26168b(Reflection.m19809b(AppTimelineProvider.class), null);
        return new OutcomeRecordingMigrationManager(new MigrationManagerImpl((Bus) bundle.m26168b(Reflection.m19809b(Bus.class), null), (IpcLocker) bundle.m26168b(Reflection.m19809b(IpcLocker.class), null), (C6949j) bundle.m26168b(Reflection.m19809b(C6949j.class), null), appTimelineProvider.mo21165a(appMigrationAdapterFactory), appTimelineProvider.mo21166b(appMigrationAdapterFactory), new AndroidCleanSlateExecutor(requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), null, 2, null), (Threading) bundle.m26168b(Reflection.m19809b(Threading.class), null)), (MigrationOutcomeKeeper) bundle.m26168b(Reflection.m19809b(MigrationOutcomeKeeper.class), null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRespawnConfigurator(Context context, Threading threading, String name) {
        super(name, new C7566g("base", context), threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(name, "name");
        DI.f21784a.m26165i(KitDIRuntime.m22527a());
    }

    /* JADX INFO: renamed from: M */
    public final void m21202M() {
    }
}
