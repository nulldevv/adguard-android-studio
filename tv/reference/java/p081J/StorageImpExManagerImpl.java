package p081J;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Comparator;
import p000A.ExtensionsManager3;
import p016B6.InterfaceC0107a;
import p019C0.OutboundProxyManager;
import p037E0.PlusManager;
import p045F.FirewallManager;
import p063H.HttpsFilteringManager;
import p073I0.PrivateBrowserManager;
import p090K.CategorizationAssistant;
import p090K.ExportAssistant;
import p090K.ImportAssistant;
import p090K.TimelinePointIdentificationAssistant;
import p108M.ImpExFileExtension;
import p162S.FilteringLogImpexParamsApplier;
import p162S.FilteringLogImpexParamsProvider;
import p163S0.ProtectionSettingsManager;
import p172T0.SamsungPayManager;
import p181U0.SettingsManager;
import p281d1.UiSettingsManager;
import p300f0.CollectRequisiteExportResult;
import p300f0.ExportState;
import p300f0.RequisiteForExport;
import p301f1.VpnSettingsManager;
import p310g0.TimelineTerminal;
import p330i0.IntegrationManager;
import p349k.AutomationManager;
import p350k0.LocalizationManager;
import p376m6.Unit;
import p386n6._Collections;
import p402p2.SerialWorkExecutor;
import p409q.ConflictCaseManager;
import p416q6.Comparisons3;
import p431s1.Configurations;
import p443t3.InterfaceC7168a;
import p444t4.DateStringProvider;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J.p, reason: use source file name */
/* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bB\u0018\u0000 \u008c\u00012\u00020\u0001:\u0001IB\u0087\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u001f\u0010I\u001a\u00020H2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u00020K2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0016\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, m19802d2 = {"LJ/p;", "LJ/o;", "Ls1/a;", "configurations", "LU0/a;", "settingsManager", "LE0/a;", "plusManager", "Lk/b;", "automationManager", "Lq/b;", "conflictCaseManager", "LF/x;", "firewallManager", "LH/g;", "httpsFilteringManager", "Li0/c;", "integrationManager", "Lk0/a;", "localizationManager", "LC0/d;", "outboundProxyManager", "LS0/a;", "protectionSettingsManager", "LT0/a;", "samsungPayManager", "LA/f;", "extensionsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lw/b;", "dnsFilteringManager", "Ld1/c;", "uiSettingsManager", "Lf1/a;", "vpnSettingsManager", "LI0/a;", "privateBrowserManager", "LS/c;", "filteringLogImpexParamsProvider", "LS/b;", "filteringLogImpexParamsApplier", "Lt3/a;", "ufsAdapter", "Lp2/K;", "syncExecutor", "Lt4/g;", "dateProvider", "LK/a;", "categorizationAssistant", "LK/g;", "timelinePointIdentificationAssistant", "LK/e;", "importAssistant", "LK/c;", "exportAssistant", "LJ/e;", "fileExtensionResolver", "LJ/j;", "migrationStorageFactory", "LJ/g;", "migrationManagerFactory", "LJ/d;", "exportTerminalProvider", "LJ/n;", "importTerminalsProvider", "<init>", "(Ls1/a;LU0/a;LE0/a;Lk/b;Lq/b;LF/x;LH/g;Li0/c;Lk0/a;LC0/d;LS0/a;LT0/a;LA/f;Lcom/adguard/android/management/filtering/a;Lw/b;Ld1/c;Lf1/a;LI0/a;LS/c;LS/b;Lt3/a;Lp2/K;Lt4/g;LK/a;LK/g;LK/e;LK/c;LJ/e;LJ/j;LJ/g;LJ/d;LJ/n;)V", "Landroid/net/Uri;", "uri", "Lf0/c;", "requisiteForExport", "Lf0/b;", "b", "(Landroid/net/Uri;Lf0/c;)Lf0/b;", "Lf0/a;", "a", "(Landroid/net/Uri;)Lf0/a;", "Ls1/a;", "LU0/a;", "c", "LE0/a;", DateTokenConverter.CONVERTER_KEY, "Lk/b;", "e", "Lq/b;", "f", "LF/x;", "g", "LH/g;", "h", "Li0/c;", IntegerTokenConverter.CONVERTER_KEY, "Lk0/a;", "j", "LC0/d;", "k", "LS0/a;", "l", "LT0/a;", "m", "LA/f;", "n", "Lcom/adguard/android/management/filtering/a;", "o", "Lw/b;", "p", "Ld1/c;", "q", "Lf1/a;", "r", "LI0/a;", "s", "LS/c;", "t", "LS/b;", "u", "Lt3/a;", "v", "Lp2/K;", "w", "Lt4/g;", "x", "LK/a;", "y", "LK/g;", "z", "LK/e;", "A", "LK/c;", "B", "LJ/e;", "C", "LJ/j;", "D", "LJ/g;", "E", "LJ/d;", "F", "LJ/n;", "G", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StorageImpExManagerImpl implements StorageImpExManager {

    /* JADX INFO: renamed from: H */
    public static final Logger2 f2385H = LoggerFactory.f1319a.m1582b(Reflection.m19809b(StorageImpExManagerImpl.class));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final ExportAssistant exportAssistant;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final ImpExFileExtensionResolver fileExtensionResolver;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final ImpExMigrationStorageFactory migrationStorageFactory;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ImpExMigrationManagerFactory migrationManagerFactory;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final ExportTimelineTerminalProvider exportTerminalProvider;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ImportTimelineTerminalsProvider importTerminalsProvider;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ConflictCaseManager conflictCaseManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ExtensionsManager3 extensionsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final FilteringLogImpexParamsProvider filteringLogImpexParamsProvider;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final FilteringLogImpexParamsApplier filteringLogImpexParamsApplier;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final InterfaceC7168a ufsAdapter;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final SerialWorkExecutor syncExecutor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final DateStringProvider dateProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final CategorizationAssistant categorizationAssistant;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final TimelinePointIdentificationAssistant timelinePointIdentificationAssistant;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final ImportAssistant importAssistant;

    /* JADX INFO: renamed from: J.p$a */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f2418e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StorageImpExManagerImpl.f2385H.info("Storage ImpEx manager is initialized");
        }
    }

    /* JADX INFO: renamed from: J.p$c */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lf0/a;", "a", "()Lf0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<CollectRequisiteExportResult> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Uri f2419e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageImpExManagerImpl f2420i;

        /* JADX INFO: renamed from: J.p$c$a */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return Comparisons3.m23542d(Integer.valueOf(((Category) t9).ordinal()), Integer.valueOf(((Category) t10).ordinal()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Uri uri, StorageImpExManagerImpl storageImpExManagerImpl) {
            super(0);
            this.f2419e = uri;
            this.f2420i = storageImpExManagerImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CollectRequisiteExportResult invoke() {
            CollectRequisiteExportResult bVar = new CollectRequisiteExportResult.b("Exception is caught");
            Logger2 logger2 = StorageImpExManagerImpl.f2385H;
            Uri uri = this.f2419e;
            StorageImpExManagerImpl storageImpExManagerImpl = this.f2420i;
            try {
                StorageImpExManagerImpl.f2385H.info("Request 'collect the data to export' received");
                if (uri == null) {
                    bVar = CollectRequisiteExportResult.d.f13127b;
                } else {
                    ImpExFileExtensionResolver.Resolution resolutionMo2876a = storageImpExManagerImpl.fileExtensionResolver.mo2876a(uri);
                    ImpExFileExtension extension = resolutionMo2876a.getExtension();
                    if (extension == null) {
                        bVar = new CollectRequisiteExportResult.c(resolutionMo2876a.getDisplayName());
                    } else {
                        if (extension != ImpExFileExtension.Zip) {
                            extension = null;
                        }
                        if (extension == null) {
                            bVar = new CollectRequisiteExportResult.c(resolutionMo2876a.getDisplayName());
                        } else {
                            ImpExMigrationStorage impExMigrationStorageMo2880a = storageImpExManagerImpl.migrationStorageFactory.mo2880a();
                            DataToImpEx dataToImpExMo3206a = storageImpExManagerImpl.exportAssistant.mo3206a(storageImpExManagerImpl.settingsManager, storageImpExManagerImpl.plusManager, storageImpExManagerImpl.automationManager, storageImpExManagerImpl.conflictCaseManager, storageImpExManagerImpl.firewallManager, storageImpExManagerImpl.httpsFilteringManager, storageImpExManagerImpl.integrationManager, storageImpExManagerImpl.localizationManager, storageImpExManagerImpl.outboundProxyManager, storageImpExManagerImpl.protectionSettingsManager, storageImpExManagerImpl.samsungPayManager, storageImpExManagerImpl.extensionsManager, storageImpExManagerImpl.filteringManager, storageImpExManagerImpl.dnsFilteringManager, storageImpExManagerImpl.uiSettingsManager, storageImpExManagerImpl.vpnSettingsManager, storageImpExManagerImpl.privateBrowserManager, storageImpExManagerImpl.filteringLogImpexParamsProvider);
                            bVar = new CollectRequisiteExportResult.RequisiteIsCollected(new RequisiteForExport(impExMigrationStorageMo2880a, dataToImpExMo3206a, _Collections.m21906b1(_Collections.m21893S0(storageImpExManagerImpl.categorizationAssistant.mo3175b(dataToImpExMo3206a), new a()))));
                        }
                    }
                }
            } catch (Throwable th) {
                logger2.error("Unknown error occurred while collecting the data to import", th);
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: J.p$d */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lf0/b;", "a", "()Lf0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<ExportState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequisiteForExport f2422i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f2423j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RequisiteForExport requisiteForExport, Uri uri) {
            super(0);
            this.f2422i = requisiteForExport;
            this.f2423j = uri;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke() {
            StorageImpExManagerImpl.f2385H.info("Request 'export settings' received, let's start");
            TimelineTerminal timelineTerminalMo2875a = StorageImpExManagerImpl.this.exportTerminalProvider.mo2875a();
            if (timelineTerminalMo2875a == null) {
                return new ExportState.b("Actual Terminal is not found");
            }
            return StorageImpExManagerImpl.this.exportAssistant.mo3207b(this.f2423j, timelineTerminalMo2875a, StorageImpExManagerImpl.this.categorizationAssistant.mo3174a(this.f2422i.getDataToExport(), this.f2422i.m14795a()));
        }
    }

    public StorageImpExManagerImpl(Configurations configurations, SettingsManager settingsManager, PlusManager plusManager, AutomationManager automationManager, ConflictCaseManager conflictCaseManager, FirewallManager firewallManager, HttpsFilteringManager httpsFilteringManager, IntegrationManager integrationManager, LocalizationManager localizationManager, OutboundProxyManager outboundProxyManager, ProtectionSettingsManager protectionSettingsManager, SamsungPayManager samsungPayManager, ExtensionsManager3 extensionsManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, UiSettingsManager uiSettingsManager, VpnSettingsManager vpnSettingsManager, PrivateBrowserManager privateBrowserManager, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider, FilteringLogImpexParamsApplier filteringLogImpexParamsApplier, InterfaceC7168a ufsAdapter, SerialWorkExecutor syncExecutor, DateStringProvider dateProvider, CategorizationAssistant categorizationAssistant, TimelinePointIdentificationAssistant timelinePointIdentificationAssistant, ImportAssistant importAssistant, ExportAssistant exportAssistant, ImpExFileExtensionResolver fileExtensionResolver, ImpExMigrationStorageFactory migrationStorageFactory, ImpExMigrationManagerFactory migrationManagerFactory, ExportTimelineTerminalProvider exportTerminalProvider, ImportTimelineTerminalsProvider importTerminalsProvider) {
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(automationManager, "automationManager");
        Intrinsics.m19859f(conflictCaseManager, "conflictCaseManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(localizationManager, "localizationManager");
        Intrinsics.m19859f(outboundProxyManager, "outboundProxyManager");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(samsungPayManager, "samsungPayManager");
        Intrinsics.m19859f(extensionsManager, "extensionsManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(uiSettingsManager, "uiSettingsManager");
        Intrinsics.m19859f(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics.m19859f(privateBrowserManager, "privateBrowserManager");
        Intrinsics.m19859f(filteringLogImpexParamsProvider, "filteringLogImpexParamsProvider");
        Intrinsics.m19859f(filteringLogImpexParamsApplier, "filteringLogImpexParamsApplier");
        Intrinsics.m19859f(ufsAdapter, "ufsAdapter");
        Intrinsics.m19859f(syncExecutor, "syncExecutor");
        Intrinsics.m19859f(dateProvider, "dateProvider");
        Intrinsics.m19859f(categorizationAssistant, "categorizationAssistant");
        Intrinsics.m19859f(timelinePointIdentificationAssistant, "timelinePointIdentificationAssistant");
        Intrinsics.m19859f(importAssistant, "importAssistant");
        Intrinsics.m19859f(exportAssistant, "exportAssistant");
        Intrinsics.m19859f(fileExtensionResolver, "fileExtensionResolver");
        Intrinsics.m19859f(migrationStorageFactory, "migrationStorageFactory");
        Intrinsics.m19859f(migrationManagerFactory, "migrationManagerFactory");
        Intrinsics.m19859f(exportTerminalProvider, "exportTerminalProvider");
        Intrinsics.m19859f(importTerminalsProvider, "importTerminalsProvider");
        this.configurations = configurations;
        this.settingsManager = settingsManager;
        this.plusManager = plusManager;
        this.automationManager = automationManager;
        this.conflictCaseManager = conflictCaseManager;
        this.firewallManager = firewallManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.integrationManager = integrationManager;
        this.localizationManager = localizationManager;
        this.outboundProxyManager = outboundProxyManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.samsungPayManager = samsungPayManager;
        this.extensionsManager = extensionsManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.uiSettingsManager = uiSettingsManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.privateBrowserManager = privateBrowserManager;
        this.filteringLogImpexParamsProvider = filteringLogImpexParamsProvider;
        this.filteringLogImpexParamsApplier = filteringLogImpexParamsApplier;
        this.ufsAdapter = ufsAdapter;
        this.syncExecutor = syncExecutor;
        this.dateProvider = dateProvider;
        this.categorizationAssistant = categorizationAssistant;
        this.timelinePointIdentificationAssistant = timelinePointIdentificationAssistant;
        this.importAssistant = importAssistant;
        this.exportAssistant = exportAssistant;
        this.fileExtensionResolver = fileExtensionResolver;
        this.migrationStorageFactory = migrationStorageFactory;
        this.migrationManagerFactory = migrationManagerFactory;
        this.exportTerminalProvider = exportTerminalProvider;
        this.importTerminalsProvider = importTerminalsProvider;
        syncExecutor.mo22968b(a.f2418e);
    }

    @Override // p081J.StorageImpExManager
    /* JADX INFO: renamed from: a */
    public CollectRequisiteExportResult mo2881a(Uri uri) {
        CollectRequisiteExportResult collectRequisiteExportResult = (CollectRequisiteExportResult) this.syncExecutor.mo22968b(new c(uri, this));
        f2385H.info("Request 'collect the data to export' is processed, result: " + collectRequisiteExportResult.getExplanation());
        return collectRequisiteExportResult;
    }

    @Override // p081J.StorageImpExManager
    /* JADX INFO: renamed from: b */
    public ExportState mo2882b(Uri uri, RequisiteForExport requisiteForExport) {
        Intrinsics.m19859f(uri, "uri");
        Intrinsics.m19859f(requisiteForExport, "requisiteForExport");
        ExportState exportState = (ExportState) this.syncExecutor.mo22968b(new d(requisiteForExport, uri));
        f2385H.info("Request 'export settings' is processed, export state: " + exportState.getExplanation());
        return exportState;
    }
}
