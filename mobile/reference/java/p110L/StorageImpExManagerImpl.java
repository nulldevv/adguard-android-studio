package p110L;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Comparator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p016B5.FileType;
import p020C.ExtensionsManager;
import p032D1.Configurations;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p101K0.PlusManager;
import p120M.CategorizationAssistant;
import p120M.ExportAssistant;
import p120M.ImportAssistant;
import p120M.TimelinePointIdentificationAssistant;
import p141O0.PrivateBrowserManager;
import p160Q.ImpExFileExtension;
import p220W.FilteringLogImpexParamsApplier;
import p220W.FilteringLogImpexParamsProvider;
import p241Y0.ProtectionSettingsManager;
import p251Z0.SamsungPayManager;
import p262a1.SettingsManager;
import p323e7.Unit;
import p334f7._Collections;
import p367i7.Comparisons;
import p371j0.CollectRequisiteExportResult;
import p371j0.CollectRequisiteImportResult;
import p371j0.ExportState;
import p371j0.RequisiteForExport;
import p371j0.RequisiteForImport;
import p372j1.UiSettingsManager;
import p382k0.TimelineTerminal;
import p394l1.VpnSettingsManager;
import p403m.AutomationManager;
import p407m3.SerialWorkExecutor;
import p415n0.IntegrationManager;
import p419n4.MigrationState;
import p437p0.LocalizationManager;
import p452q4.InterfaceC9980a;
import p469s.ConflictCaseManager;
import p488t7.InterfaceC10177a;
import p530x5.DateStringProvider;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L.r, reason: use source file name */
/* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b?\u0018\u0000 \u0095\u00012\u00020\u0001:\u0001YB\u0087\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010L\u001a\u00020K2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020N2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020Q2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020T2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020N2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020N2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\b[\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010]R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010^R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010_R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010`R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010aR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010bR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0096\u0001"}, m34209d2 = {"LL/r;", "LL/q;", "LD1/a;", "configurations", "La1/a;", "settingsManager", "LK0/a;", "plusManager", "Lm/b;", "automationManager", "Ls/b;", "conflictCaseManager", "LH/x;", "firewallManager", "LJ/i;", "httpsFilteringManager", "Ln0/b;", "integrationManager", "Lp0/a;", "localizationManager", "LI0/d;", "outboundProxyManager", "LY0/c;", "protectionSettingsManager", "LZ0/a;", "samsungPayManager", "LC/d;", "extensionsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "Lj1/c;", "uiSettingsManager", "Ll1/a;", "vpnSettingsManager", "LO0/a;", "privateBrowserManager", "LW/c;", "filteringLogImpexParamsProvider", "LW/b;", "filteringLogImpexParamsApplier", "Lq4/a;", "ufsAdapter", "Lm3/L;", "syncExecutor", "Lx5/g;", "dateProvider", "LM/a;", "categorizationAssistant", "LM/g;", "timelinePointIdentificationAssistant", "LM/e;", "importAssistant", "LM/c;", "exportAssistant", "LL/f;", "fileExtensionResolver", "LL/k;", "migrationStorageFactory", "LL/h;", "migrationManagerFactory", "LL/e;", "exportTerminalProvider", "LL/o;", "importTerminalsProvider", "<init>", "(LD1/a;La1/a;LK0/a;Lm/b;Ls/b;LH/x;LJ/i;Ln0/b;Lp0/a;LI0/d;LY0/c;LZ0/a;LC/d;Lcom/adguard/android/management/filtering/a;Ly/c;Lj1/c;Ll1/a;LO0/a;LW/c;LW/b;Lq4/a;Lm3/L;Lx5/g;LM/a;LM/g;LM/e;LM/c;LL/f;LL/k;LL/h;LL/e;LL/o;)V", "", "a", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "Lj0/d;", "requisiteForExport", "Lj0/c;", "g", "(Landroid/net/Uri;Lj0/d;)Lj0/c;", "Le7/E;", "e", "(Landroid/net/Uri;)V", "Lj0/a;", "c", "(Landroid/net/Uri;)Lj0/a;", "Lj0/b;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Lj0/b;", "Lj0/e;", "requisite", "b", "(Lj0/e;)V", "f", "LD1/a;", "La1/a;", "LK0/a;", "Lm/b;", "Ls/b;", "LH/x;", "LJ/i;", "h", "Ln0/b;", IntegerTokenConverter.CONVERTER_KEY, "Lp0/a;", "j", "LI0/d;", "k", "LY0/c;", "l", "LZ0/a;", "m", "LC/d;", "n", "Lcom/adguard/android/management/filtering/a;", "o", "Ly/c;", "p", "Lj1/c;", "q", "Ll1/a;", "r", "LO0/a;", "s", "LW/c;", "t", "LW/b;", "u", "Lq4/a;", "v", "Lm3/L;", "w", "Lx5/g;", "x", "LM/a;", "y", "LM/g;", "z", "LM/e;", "A", "LM/c;", "B", "LL/f;", "C", "LL/k;", "D", "LL/h;", "E", "LL/e;", "F", "LL/o;", "G", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StorageImpExManagerImpl implements StorageImpExManager {

    /* JADX INFO: renamed from: H */
    public static final Logger2 f6217H = LoggerFactory.f756a.m1215b(Reflection.m34216b(StorageImpExManagerImpl.class));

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
    public final ExtensionsManager extensionsManager;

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
    public final InterfaceC9980a ufsAdapter;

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

    /* JADX INFO: renamed from: L.r$a */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f6250e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StorageImpExManagerImpl.f6217H.info("Storage ImpEx manager is initialized");
        }
    }

    /* JADX INFO: renamed from: L.r$c */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RequisiteForImport f6251e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RequisiteForImport requisiteForImport) {
            super(0);
            this.f6251e = requisiteForImport;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f6251e.getStorage().mo7322a();
        }
    }

    /* JADX INFO: renamed from: L.r$d */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj0/a;", "a", "()Lj0/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<CollectRequisiteExportResult> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Uri f6252e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageImpExManagerImpl f6253i;

        /* JADX INFO: renamed from: L.r$d$a */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Integer.valueOf(((Category) t10).ordinal()), Integer.valueOf(((Category) t11).ordinal()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri, StorageImpExManagerImpl storageImpExManagerImpl) {
            super(0);
            this.f6252e = uri;
            this.f6253i = storageImpExManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CollectRequisiteExportResult invoke() {
            CollectRequisiteExportResult bVar = new CollectRequisiteExportResult.b("Exception is caught");
            Logger2 logger2 = StorageImpExManagerImpl.f6217H;
            Uri uri = this.f6252e;
            StorageImpExManagerImpl storageImpExManagerImpl = this.f6253i;
            try {
                StorageImpExManagerImpl.f6217H.info("Request 'collect the data to export' received");
                if (uri == null) {
                    bVar = CollectRequisiteExportResult.d.f35980b;
                } else {
                    ImpExFileExtensionResolver.Resolution resolutionMo7317a = storageImpExManagerImpl.fileExtensionResolver.mo7317a(uri);
                    ImpExFileExtension extension = resolutionMo7317a.getExtension();
                    if (extension == null) {
                        bVar = new CollectRequisiteExportResult.c(resolutionMo7317a.getDisplayName());
                    } else {
                        if (extension != ImpExFileExtension.Zip) {
                            extension = null;
                        }
                        if (extension == null) {
                            bVar = new CollectRequisiteExportResult.c(resolutionMo7317a.getDisplayName());
                        } else {
                            ImpExMigrationStorage impExMigrationStorageMo7324a = storageImpExManagerImpl.migrationStorageFactory.mo7324a();
                            DataToImpEx dataToImpExMo7762b = storageImpExManagerImpl.exportAssistant.mo7762b(storageImpExManagerImpl.settingsManager, storageImpExManagerImpl.plusManager, storageImpExManagerImpl.automationManager, storageImpExManagerImpl.conflictCaseManager, storageImpExManagerImpl.firewallManager, storageImpExManagerImpl.httpsFilteringManager, storageImpExManagerImpl.integrationManager, storageImpExManagerImpl.localizationManager, storageImpExManagerImpl.outboundProxyManager, storageImpExManagerImpl.protectionSettingsManager, storageImpExManagerImpl.samsungPayManager, storageImpExManagerImpl.extensionsManager, storageImpExManagerImpl.filteringManager, storageImpExManagerImpl.dnsFilteringManager, storageImpExManagerImpl.uiSettingsManager, storageImpExManagerImpl.vpnSettingsManager, storageImpExManagerImpl.privateBrowserManager, storageImpExManagerImpl.filteringLogImpexParamsProvider);
                            bVar = new CollectRequisiteExportResult.RequisiteIsCollected(new RequisiteForExport(impExMigrationStorageMo7324a, dataToImpExMo7762b, _Collections.m28198b1(_Collections.m28185S0(storageImpExManagerImpl.categorizationAssistant.mo7730b(dataToImpExMo7762b), new a()))));
                        }
                    }
                }
            } catch (Throwable th) {
                logger2.error("Unknown error occurred while collecting the data to import", th);
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: L.r$e */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj0/b;", "a", "()Lj0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<CollectRequisiteImportResult> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Uri f6254e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageImpExManagerImpl f6255i;

        /* JADX INFO: renamed from: L.r$e$a */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Integer.valueOf(((Category) t10).ordinal()), Integer.valueOf(((Category) t11).ordinal()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri, StorageImpExManagerImpl storageImpExManagerImpl) {
            super(0);
            this.f6254e = uri;
            this.f6255i = storageImpExManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CollectRequisiteImportResult invoke() {
            CollectRequisiteImportResult cVar;
            CollectRequisiteImportResult.c cVar2 = new CollectRequisiteImportResult.c("Exception is caught");
            Logger2 logger2 = StorageImpExManagerImpl.f6217H;
            Uri uri = this.f6254e;
            StorageImpExManagerImpl storageImpExManagerImpl = this.f6255i;
            try {
                StorageImpExManagerImpl.f6217H.info("Request 'collect the data to import' received");
                if (uri == null) {
                    return CollectRequisiteImportResult.f.f35984b;
                }
                ImpExFileExtensionResolver.Resolution resolutionMo7317a = storageImpExManagerImpl.fileExtensionResolver.mo7317a(uri);
                ImpExFileExtension extension = resolutionMo7317a.getExtension();
                if (extension == null) {
                    cVar = new CollectRequisiteImportResult.d(resolutionMo7317a.getDisplayName());
                } else {
                    Integer numMo7797a = storageImpExManagerImpl.timelinePointIdentificationAssistant.mo7797a(storageImpExManagerImpl.ufsAdapter, uri, extension, storageImpExManagerImpl.importTerminalsProvider.mo7326b());
                    if (numMo7797a == null) {
                        return CollectRequisiteImportResult.a.f35982b;
                    }
                    int iIntValue = numMo7797a.intValue();
                    TimelineTerminal timelineTerminalMo7325a = storageImpExManagerImpl.importTerminalsProvider.mo7325a(iIntValue);
                    if (timelineTerminalMo7325a == null) {
                        cVar = new CollectRequisiteImportResult.e(iIntValue);
                    } else {
                        ImpExMigrationStorage impExMigrationStorageMo33256a = timelineTerminalMo7325a.mo33256a(uri);
                        if (impExMigrationStorageMo33256a == null) {
                            cVar = new CollectRequisiteImportResult.c("The Cross-Dimensional ImpEx space is not loaded");
                        } else {
                            MigrationState.a aVarMo35393a = storageImpExManagerImpl.migrationManagerFactory.mo7321a(impExMigrationStorageMo33256a).mo35393a();
                            if (aVarMo35393a instanceof MigrationState.a.e) {
                                cVar = new CollectRequisiteImportResult.e(iIntValue);
                            } else {
                                if (!(aVarMo35393a instanceof MigrationState.a.b)) {
                                    if (!(aVarMo35393a instanceof MigrationState.a.d)) {
                                        if (aVarMo35393a instanceof MigrationState.a.C11616a) {
                                            cVar = new CollectRequisiteImportResult.c("The migration is failed");
                                        } else {
                                            boolean z9 = aVarMo35393a instanceof MigrationState.a.c;
                                        }
                                    }
                                    DataToImpEx dataToImpExMo7772a = storageImpExManagerImpl.importAssistant.mo7772a(impExMigrationStorageMo33256a);
                                    return new CollectRequisiteImportResult.RequisiteIsCollected(new RequisiteForImport(impExMigrationStorageMo33256a, dataToImpExMo7772a, _Collections.m28198b1(_Collections.m28185S0(storageImpExManagerImpl.categorizationAssistant.mo7730b(dataToImpExMo7772a), new a()))));
                                }
                                cVar = new CollectRequisiteImportResult.c("There is no Timeline in the Migration manager");
                            }
                        }
                    }
                }
                return cVar;
            } catch (Throwable th) {
                logger2.error("Unknown error occurred while collecting the data to import", th);
                return cVar2;
            }
        }
    }

    /* JADX INFO: renamed from: L.r$f */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lj0/c;", "a", "()Lj0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<ExportState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequisiteForExport f6257i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f6258j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(RequisiteForExport requisiteForExport, Uri uri) {
            super(0);
            this.f6257i = requisiteForExport;
            this.f6258j = uri;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke() {
            StorageImpExManagerImpl.f6217H.info("Request 'export settings' received, let's start");
            TimelineTerminal timelineTerminalMo7316c = StorageImpExManagerImpl.this.exportTerminalProvider.mo7316c();
            if (timelineTerminalMo7316c == null) {
                return new ExportState.b("Actual Terminal is not found");
            }
            return StorageImpExManagerImpl.this.exportAssistant.mo7761a(this.f6258j, timelineTerminalMo7316c, StorageImpExManagerImpl.this.categorizationAssistant.mo7729a(this.f6257i.getDataToExport(), this.f6257i.m32948a()));
        }
    }

    /* JADX INFO: renamed from: L.r$g */
    /* JADX INFO: compiled from: StorageImpExManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequisiteForImport f6260i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RequisiteForImport requisiteForImport) {
            super(0);
            this.f6260i = requisiteForImport;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StorageImpExManagerImpl.this.importAssistant.mo7773b(StorageImpExManagerImpl.this.categorizationAssistant.mo7729a(this.f6260i.getDataToImport(), this.f6260i.m32951a()), StorageImpExManagerImpl.this.settingsManager, StorageImpExManagerImpl.this.plusManager, StorageImpExManagerImpl.this.automationManager, StorageImpExManagerImpl.this.conflictCaseManager, StorageImpExManagerImpl.this.firewallManager, StorageImpExManagerImpl.this.httpsFilteringManager, StorageImpExManagerImpl.this.integrationManager, StorageImpExManagerImpl.this.localizationManager, StorageImpExManagerImpl.this.outboundProxyManager, StorageImpExManagerImpl.this.protectionSettingsManager, StorageImpExManagerImpl.this.samsungPayManager, StorageImpExManagerImpl.this.extensionsManager, StorageImpExManagerImpl.this.filteringManager, StorageImpExManagerImpl.this.dnsFilteringManager, StorageImpExManagerImpl.this.vpnSettingsManager, StorageImpExManagerImpl.this.uiSettingsManager, StorageImpExManagerImpl.this.privateBrowserManager, StorageImpExManagerImpl.this.filteringLogImpexParamsApplier);
            this.f6260i.getStorage().mo7322a();
        }
    }

    public StorageImpExManagerImpl(Configurations configurations, SettingsManager settingsManager, PlusManager plusManager, AutomationManager automationManager, ConflictCaseManager conflictCaseManager, FirewallManager firewallManager, HttpsFilteringManager httpsFilteringManager, IntegrationManager integrationManager, LocalizationManager localizationManager, OutboundProxyManager outboundProxyManager, ProtectionSettingsManager protectionSettingsManager, SamsungPayManager samsungPayManager, ExtensionsManager extensionsManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, UiSettingsManager uiSettingsManager, VpnSettingsManager vpnSettingsManager, PrivateBrowserManager privateBrowserManager, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider, FilteringLogImpexParamsApplier filteringLogImpexParamsApplier, InterfaceC9980a ufsAdapter, SerialWorkExecutor syncExecutor, DateStringProvider dateProvider, CategorizationAssistant categorizationAssistant, TimelinePointIdentificationAssistant timelinePointIdentificationAssistant, ImportAssistant importAssistant, ExportAssistant exportAssistant, ImpExFileExtensionResolver fileExtensionResolver, ImpExMigrationStorageFactory migrationStorageFactory, ImpExMigrationManagerFactory migrationManagerFactory, ExportTimelineTerminalProvider exportTerminalProvider, ImportTimelineTerminalsProvider importTerminalsProvider) {
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(conflictCaseManager, "conflictCaseManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(filteringLogImpexParamsProvider, "filteringLogImpexParamsProvider");
        Intrinsics3.m34267g(filteringLogImpexParamsApplier, "filteringLogImpexParamsApplier");
        Intrinsics3.m34267g(ufsAdapter, "ufsAdapter");
        Intrinsics3.m34267g(syncExecutor, "syncExecutor");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        Intrinsics3.m34267g(categorizationAssistant, "categorizationAssistant");
        Intrinsics3.m34267g(timelinePointIdentificationAssistant, "timelinePointIdentificationAssistant");
        Intrinsics3.m34267g(importAssistant, "importAssistant");
        Intrinsics3.m34267g(exportAssistant, "exportAssistant");
        Intrinsics3.m34267g(fileExtensionResolver, "fileExtensionResolver");
        Intrinsics3.m34267g(migrationStorageFactory, "migrationStorageFactory");
        Intrinsics3.m34267g(migrationManagerFactory, "migrationManagerFactory");
        Intrinsics3.m34267g(exportTerminalProvider, "exportTerminalProvider");
        Intrinsics3.m34267g(importTerminalsProvider, "importTerminalsProvider");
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
        syncExecutor.mo34949b(a.f6250e);
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: a */
    public String mo7331a() {
        String str = "adguard_settings_" + this.configurations.getAppVersion() + "_" + this.dateProvider.mo39888a("ddMM_HHmmss") + FileType.Zip.getExtensionWithDot();
        Intrinsics3.m34266f(str, "toString(...)");
        return str;
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: b */
    public void mo7332b(RequisiteForImport requisite) {
        Intrinsics3.m34267g(requisite, "requisite");
        this.syncExecutor.mo34949b(new g(requisite));
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: c */
    public CollectRequisiteExportResult mo7333c(Uri uri) {
        CollectRequisiteExportResult collectRequisiteExportResult = (CollectRequisiteExportResult) this.syncExecutor.mo34949b(new d(uri, this));
        f6217H.info("Request 'collect the data to export' is processed, result: " + collectRequisiteExportResult.getExplanation());
        return collectRequisiteExportResult;
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: d */
    public CollectRequisiteImportResult mo7334d(Uri uri) {
        CollectRequisiteImportResult collectRequisiteImportResult = (CollectRequisiteImportResult) this.syncExecutor.mo34949b(new e(uri, this));
        f6217H.info("Request 'collect the data to import' is processed, result: " + collectRequisiteImportResult.getExplanation());
        return collectRequisiteImportResult;
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: e */
    public void mo7335e(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        this.ufsAdapter.mo9415l(uri);
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: f */
    public void mo7336f(RequisiteForImport requisite) {
        Intrinsics3.m34267g(requisite, "requisite");
        this.syncExecutor.mo34949b(new c(requisite));
    }

    @Override // p110L.StorageImpExManager
    /* JADX INFO: renamed from: g */
    public ExportState mo7337g(Uri uri, RequisiteForExport requisiteForExport) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(requisiteForExport, "requisiteForExport");
        ExportState exportState = (ExportState) this.syncExecutor.mo34949b(new f(requisiteForExport, uri));
        f6217H.info("Request 'export settings' is processed, export state: " + exportState.getExplanation());
        return exportState;
    }
}
