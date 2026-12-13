package p554I2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.FilteringExclusion;
import p050F.FilteringPermissionsBundle;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p086I5.RootState;
import p086I5.Scp343;
import p090J.HttpsFilteringChecker;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p131N0.FunctionalityAvailableStateChanged;
import p139N8.StringsJVM;
import p288c1.Statistics3;
import p288c1.StatisticsManager;
import p319e3.IntegrationInfo;
import p323e7.Unit;
import p334f7._Collections;
import p337g.AppExtensions;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p372j1.UiSettingsManager;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p440p3.Subscription2;
import p458r.BrowsersManager;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.i, reason: use source file name */
/* JADX INFO: compiled from: AppDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u00020\u0001:\u0007IKMOQSUBw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\"H\u0014¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\"2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b.\u0010(J\u0015\u00100\u001a\u00020\"2\u0006\u0010/\u001a\u00020)¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\"2\u0006\u00102\u001a\u00020)¢\u0006\u0004\b3\u00101J\u0015\u00105\u001a\u00020\"2\u0006\u00104\u001a\u00020)¢\u0006\u0004\b5\u00101J\u0015\u00107\u001a\u00020\"2\u0006\u00106\u001a\u00020)¢\u0006\u0004\b7\u00101J5\u0010=\u001a\u00020\"2\u0006\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020)2\u0006\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020)¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bD\u0010+J\u0017\u0010E\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bE\u0010+J\u0017\u0010G\u001a\u00020F2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010_R\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020a0`8\u0006¢\u0006\f\n\u0004\bB\u0010b\u001a\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010gR\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010iR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010lR$\u0010r\u001a\u0012\u0012\u0004\u0012\u00020o0nj\b\u0012\u0004\u0012\u00020o`p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010q¨\u0006s"}, m34209d2 = {"LI2/i;", "LM5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lr/a;", "browsersManager", "LI0/d;", "outboundProxyManager", "Ln0/b;", "integrationManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LK0/a;", "plusManager", "LH/x;", "firewallManager", "Lh/d;", "appsProvider", "LJ/i;", "httpsFilteringManager", "Lc1/n;", "statisticsManager", "Lj1/c;", "uiSettingsManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lr/a;LI0/d;Ln0/b;Lcom/adguard/android/management/filtering/a;LK0/a;LH/x;Lh/d;LJ/i;Lc1/n;Lj1/c;Lm3/e;LJ3/t;Lm3/N;)V", "LN0/d;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "u", "(LN0/d;)V", "", "uid", "v", "(I)V", "", "s", "(I)Z", "onCleared", "()V", "q", "processThroughOutboundProxy", "z", "(Z)V", "filterTrafficAllowed", "y", "blockAds", "x", "filterHttpsTraffic", "m", "routing", "filtering", "httpsFiltering", "proxyRouting", "firewall", "w", "(ZZZZZ)V", "", "packageName", "LI2/i$c;", "n", "(Landroid/content/Context;Ljava/lang/String;)LI2/i$c;", "t", "r", "Lc1/j;", "o", "(Ljava/lang/String;)Lc1/j;", "b", "Landroid/content/Context;", "c", "Lr/a;", DateTokenConverter.CONVERTER_KEY, "LI0/d;", "e", "Ln0/b;", "f", "Lcom/adguard/android/management/filtering/a;", "g", "LK0/a;", "h", "LH/x;", IntegerTokenConverter.CONVERTER_KEY, "Lh/d;", "j", "LJ/i;", "k", "Lc1/n;", "l", "Lj1/c;", "Lm3/e;", "Lg5/l;", "LI2/i$e;", "Lg5/l;", "p", "()Lg5/l;", "configurationLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/lang/String;", "Ljava/lang/Integer;", "LJ/h;", "LJ/h;", "checker", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppDetailsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: u */
    public static final Logger2 f4738u = LoggerFactory.f756a.m1215b(Reflection.m34216b(AppDetailsViewModel.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final RealTimeLiveData<e> configurationLiveData;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String packageName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Integer uid;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public HttpsFilteringChecker checker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.i$a */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FunctionalityAvailableStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, AppDetailsViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/FunctionalityAvailableStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5766b(FunctionalityAvailableStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppDetailsViewModel) this.receiver).m5753u(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FunctionalityAvailableStateChanged functionalityAvailableStateChanged) {
            m5766b(functionalityAvailableStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.i$b */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/i$b;", "", "<init>", "()V", "a", "LI2/i$b$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: I2.i$b$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$b$a;", "LI2/i$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f4757a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1324259187;
            }

            public String toString() {
                return "DisabledByDefault";
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.i$c, reason: from toString */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m34209d2 = {"LI2/i$c;", "", "", "uid", "targetSdk", "category", "", "versionName", "packageName", "", "buildVersion", "<init>", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", DateTokenConverter.CONVERTER_KEY, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "f", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int targetSdk;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer category;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String versionName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long buildVersion;

        public AppInfo(int i10, int i11, Integer num, String versionName, String packageName, long j10) {
            Intrinsics3.m34267g(versionName, "versionName");
            Intrinsics3.m34267g(packageName, "packageName");
            this.uid = i10;
            this.targetSdk = i11;
            this.category = num;
            this.versionName = versionName;
            this.packageName = packageName;
            this.buildVersion = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBuildVersion() {
            return this.buildVersion;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTargetSdk() {
            return this.targetSdk;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppInfo)) {
                return false;
            }
            AppInfo appInfo = (AppInfo) other;
            return this.uid == appInfo.uid && this.targetSdk == appInfo.targetSdk && Intrinsics3.m34262b(this.category, appInfo.category) && Intrinsics3.m34262b(this.versionName, appInfo.versionName) && Intrinsics3.m34262b(this.packageName, appInfo.packageName) && this.buildVersion == appInfo.buildVersion;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.uid) * 31) + Integer.hashCode(this.targetSdk)) * 31;
            Integer num = this.category;
            return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.versionName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + Long.hashCode(this.buildVersion);
        }

        public String toString() {
            return "AppInfo(uid=" + this.uid + ", targetSdk=" + this.targetSdk + ", category=" + this.category + ", versionName=" + this.versionName + ", packageName=" + this.packageName + ", buildVersion=" + this.buildVersion + ")";
        }
    }

    /* JADX INFO: renamed from: I2.i$e */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LI2/i$e;", "", "<init>", "()V", "a", "b", "LI2/i$e$a;", "LI2/i$e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class e {

        /* JADX INFO: renamed from: I2.i$e$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/i$e$a;", "LI2/i$e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public static final a f4764a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.i$e$b */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b1\u0010)R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b2\u0010)R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b/\u0010)R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b7\u0010$R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b6\u0010)R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b4\u0010)R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b%\u00109R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\b3\u0010>R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b!\u0010AR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b1\u0010B\u001a\u0004\b?\u0010CR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b2\u0010D\u001a\u0004\b*\u0010E¨\u0006F"}, m34209d2 = {"LI2/i$e$b;", "LI2/i$e;", "", "packageName", "appName", "", "processThroughOutboundProxyAllowed", "blockAdsAllowed", "filterTrafficAllowed", "filterHttpsTraffic", "functionalityAvailable", "wifiAccessAllowed", "cellularAccessAllowed", "wifiAccessWhenScreenIsOffAllowed", "cellularAccessWhenScreenIsOffAllowed", "roamingAccessAllowed", "packageNameForIcon", "outboundProxyEnabled", "integrationEnabled", "LI2/i$c;", "appInfo", "LI2/i$g;", "summaryWarning", "LI2/i$f;", "httpsFilteringWarning", "LI2/i$b;", "adBlockingWarning", "LI2/i$h;", "trafficFilteringWarning", "Lc1/j;", "appStatistics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZZZZZZZZLjava/lang/String;ZZLI2/i$c;LI2/i$g;LI2/i$f;LI2/i$b;LI2/i$h;Lc1/j;)V", "a", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "b", "c", "Z", "p", "()Z", DateTokenConverter.CONVERTER_KEY, "e", IntegerTokenConverter.CONVERTER_KEY, "f", "h", "g", "j", "t", "u", "k", "l", "q", "m", "o", "LI2/i$c;", "()LI2/i$c;", "LI2/i$g;", "r", "()LI2/i$g;", "LI2/i$f;", "()LI2/i$f;", "s", "LI2/i$b;", "()LI2/i$b;", "LI2/i$h;", "()LI2/i$h;", "Lc1/j;", "()Lc1/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String packageName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final String appName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean processThroughOutboundProxyAllowed;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean blockAdsAllowed;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final boolean filterTrafficAllowed;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final boolean filterHttpsTraffic;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final boolean functionalityAvailable;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final boolean wifiAccessAllowed;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            public final boolean cellularAccessAllowed;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            public final boolean wifiAccessWhenScreenIsOffAllowed;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            public final boolean cellularAccessWhenScreenIsOffAllowed;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            public final boolean roamingAccessAllowed;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            public final String packageNameForIcon;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            public final boolean outboundProxyEnabled;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            public final boolean integrationEnabled;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            public final AppInfo appInfo;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            public final g summaryWarning;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            public final f httpsFilteringWarning;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            public final b adBlockingWarning;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata */
            public final h trafficFilteringWarning;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata */
            public final Statistics3 appStatistics;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String packageName, String appName, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, String str, boolean z19, boolean z20, AppInfo appInfo, g gVar, f fVar, b bVar, h hVar, Statistics3 appStatistics) {
                super(null);
                Intrinsics3.m34267g(packageName, "packageName");
                Intrinsics3.m34267g(appName, "appName");
                Intrinsics3.m34267g(appStatistics, "appStatistics");
                this.packageName = packageName;
                this.appName = appName;
                this.processThroughOutboundProxyAllowed = z9;
                this.blockAdsAllowed = z10;
                this.filterTrafficAllowed = z11;
                this.filterHttpsTraffic = z12;
                this.functionalityAvailable = z13;
                this.wifiAccessAllowed = z14;
                this.cellularAccessAllowed = z15;
                this.wifiAccessWhenScreenIsOffAllowed = z16;
                this.cellularAccessWhenScreenIsOffAllowed = z17;
                this.roamingAccessAllowed = z18;
                this.packageNameForIcon = str;
                this.outboundProxyEnabled = z19;
                this.integrationEnabled = z20;
                this.appInfo = appInfo;
                this.summaryWarning = gVar;
                this.httpsFilteringWarning = fVar;
                this.adBlockingWarning = bVar;
                this.trafficFilteringWarning = hVar;
                this.appStatistics = appStatistics;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final b getAdBlockingWarning() {
                return this.adBlockingWarning;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final AppInfo getAppInfo() {
                return this.appInfo;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getAppName() {
                return this.appName;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Statistics3 getAppStatistics() {
                return this.appStatistics;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getBlockAdsAllowed() {
                return this.blockAdsAllowed;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getCellularAccessAllowed() {
                return this.cellularAccessAllowed;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final boolean getCellularAccessWhenScreenIsOffAllowed() {
                return this.cellularAccessWhenScreenIsOffAllowed;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getFilterHttpsTraffic() {
                return this.filterHttpsTraffic;
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final boolean getFilterTrafficAllowed() {
                return this.filterTrafficAllowed;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final boolean getFunctionalityAvailable() {
                return this.functionalityAvailable;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final f getHttpsFilteringWarning() {
                return this.httpsFilteringWarning;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final boolean getIntegrationEnabled() {
                return this.integrationEnabled;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final boolean getOutboundProxyEnabled() {
                return this.outboundProxyEnabled;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getPackageNameForIcon() {
                return this.packageNameForIcon;
            }

            /* JADX INFO: renamed from: p, reason: from getter */
            public final boolean getProcessThroughOutboundProxyAllowed() {
                return this.processThroughOutboundProxyAllowed;
            }

            /* JADX INFO: renamed from: q, reason: from getter */
            public final boolean getRoamingAccessAllowed() {
                return this.roamingAccessAllowed;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final g getSummaryWarning() {
                return this.summaryWarning;
            }

            /* JADX INFO: renamed from: s, reason: from getter */
            public final h getTrafficFilteringWarning() {
                return this.trafficFilteringWarning;
            }

            /* JADX INFO: renamed from: t, reason: from getter */
            public final boolean getWifiAccessAllowed() {
                return this.wifiAccessAllowed;
            }

            /* JADX INFO: renamed from: u, reason: from getter */
            public final boolean getWifiAccessWhenScreenIsOffAllowed() {
                return this.wifiAccessWhenScreenIsOffAllowed;
            }
        }

        public e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.i$f */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m34209d2 = {"LI2/i$f;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LI2/i$f$a;", "LI2/i$f$b;", "LI2/i$f$c;", "LI2/i$f$d;", "LI2/i$f$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class f {

        /* JADX INFO: renamed from: I2.i$f$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/i$f$a;", "LI2/i$f;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String url) {
                super(null);
                Intrinsics3.m34267g(url, "url");
                this.url = url;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: renamed from: I2.i$f$b */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$f$b;", "LI2/i$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends f {

            /* JADX INFO: renamed from: a */
            public static final b f4787a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1677621682;
            }

            public String toString() {
                return "ExclusionWithoutPublicIssue";
            }
        }

        /* JADX INFO: renamed from: I2.i$f$c */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$f$c;", "LI2/i$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c extends f {

            /* JADX INFO: renamed from: a */
            public static final c f4788a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -482515069;
            }

            public String toString() {
                return "HttpsFilteringDisabled";
            }
        }

        /* JADX INFO: renamed from: I2.i$f$d */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$f$d;", "LI2/i$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class d extends f {

            /* JADX INFO: renamed from: a */
            public static final d f4789a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 1232759554;
            }

            public String toString() {
                return "NotRootedDevice";
            }
        }

        /* JADX INFO: renamed from: I2.i$f$e */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$f$e;", "LI2/i$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class e extends f {

            /* JADX INFO: renamed from: a */
            public static final e f4790a = new e();

            public e() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return 2115366832;
            }

            public String toString() {
                return "RootedDeviceNoCertificateInSystemStorage";
            }
        }

        public f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.i$g */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LI2/i$g;", "", "<init>", "()V", "a", "b", "LI2/i$g$a;", "LI2/i$g$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class g {

        /* JADX INFO: renamed from: I2.i$g$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/i$g$a;", "LI2/i$g;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String url) {
                super(null);
                Intrinsics3.m34267g(url, "url");
                this.url = url;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: renamed from: I2.i$g$b */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$g$b;", "LI2/i$g;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends g {

            /* JADX INFO: renamed from: a */
            public static final b f4792a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -930169207;
            }

            public String toString() {
                return "WithoutPublicIssue";
            }
        }

        public g() {
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.i$h */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/i$h;", "", "<init>", "()V", "a", "LI2/i$h$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class h {

        /* JADX INFO: renamed from: I2.i$h$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/i$h$a;", "LI2/i$h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends h {

            /* JADX INFO: renamed from: a */
            public static final a f4793a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -924602120;
            }

            public String toString() {
                return "DisabledByDefault";
            }
        }

        public h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.i$i */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4795i;

        /* JADX INFO: renamed from: I2.i$i$a */
        /* JADX INFO: compiled from: AppDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends String>, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f4796e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9) {
                super(1);
                this.f4796e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<String> it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f4796e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f4795i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
                boolean z9 = this.f4795i;
                appDetailsViewModel.httpsFilteringManager.mo6566T6(num.intValue(), new a(z9)).m35048c();
                HttpsFilteringChecker httpsFilteringChecker = appDetailsViewModel.checker;
                if (httpsFilteringChecker != null) {
                    httpsFilteringChecker.m6544e(appDetailsViewModel.httpsFilteringManager.mo6549C1());
                }
            }
        }
    }

    /* JADX INFO: renamed from: I2.i$j */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4798i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i10) {
            super(0);
            this.f4798i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
            appDetailsViewModel.checker = appDetailsViewModel.httpsFilteringManager.mo6581m4();
            AppDetailsViewModel.this.m5754v(this.f4798i);
            AppDetailsViewModel.this.uid = Integer.valueOf(this.f4798i);
        }
    }

    /* JADX INFO: renamed from: I2.i$k */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                AppDetailsViewModel.this.m5754v(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: I2.i$l */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4801i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4802j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f4803k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f4804l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ boolean f4805m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
            super(0);
            this.f4801i = z9;
            this.f4802j = z10;
            this.f4803k = z11;
            this.f4804l = z12;
            this.f4805m = z13;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                boolean z9 = this.f4801i;
                AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
                boolean z10 = this.f4802j;
                boolean z11 = this.f4803k;
                boolean z12 = this.f4804l;
                boolean z13 = this.f4805m;
                int iIntValue = num.intValue();
                if (z9) {
                    appDetailsViewModel.filteringManager.mo16531d7(iIntValue).m35048c();
                }
                if (z10) {
                    appDetailsViewModel.filteringManager.mo16500Q6(iIntValue).m35048c();
                }
                if (z11) {
                    appDetailsViewModel.httpsFilteringManager.mo6583p8(iIntValue).m35048c();
                    HttpsFilteringChecker httpsFilteringChecker = appDetailsViewModel.checker;
                    if (httpsFilteringChecker != null) {
                        httpsFilteringChecker.m6544e(appDetailsViewModel.httpsFilteringManager.mo6549C1());
                    }
                }
                if (z12) {
                    appDetailsViewModel.outboundProxyManager.mo4572V8(iIntValue).m35048c();
                }
                if (z13) {
                    appDetailsViewModel.firewallManager.mo4103U6(iIntValue, null).m35048c();
                    appDetailsViewModel.firewallManager.mo4099T7(iIntValue, null).m35048c();
                    appDetailsViewModel.firewallManager.mo4112e5(iIntValue, null).m35048c();
                    appDetailsViewModel.firewallManager.mo4115k7(iIntValue, null).m35048c();
                    appDetailsViewModel.firewallManager.mo4108Z5(iIntValue, null).m35048c();
                }
                appDetailsViewModel.m5754v(iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: I2.i$m */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4807i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z9) {
            super(0);
            this.f4807i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
                boolean z9 = this.f4807i;
                appDetailsViewModel.filteringManager.mo16582t6(num.intValue(), z9).m35048c();
            }
        }
    }

    /* JADX INFO: renamed from: I2.i$n */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4809i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9) {
            super(0);
            this.f4809i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
                boolean z9 = this.f4809i;
                int iIntValue = num.intValue();
                appDetailsViewModel.filteringManager.mo16493O5(iIntValue, z9).m35048c();
                appDetailsViewModel.m5754v(iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: I2.i$o */
    /* JADX INFO: compiled from: AppDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4811i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z9) {
            super(0);
            this.f4811i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = AppDetailsViewModel.this.uid;
            if (num != null) {
                AppDetailsViewModel appDetailsViewModel = AppDetailsViewModel.this;
                boolean z9 = this.f4811i;
                appDetailsViewModel.outboundProxyManager.mo4579j9(num.intValue(), z9).m35048c();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDetailsViewModel(Context context, BrowsersManager browsersManager, OutboundProxyManager outboundProxyManager, IntegrationManager integrationManager, FilteringManager filteringManager, PlusManager plusManager, FirewallManager firewallManager, AppsProvider appsProvider, HttpsFilteringManager httpsFilteringManager, StatisticsManager statisticsManager, UiSettingsManager uiSettingsManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.browsersManager = browsersManager;
        this.outboundProxyManager = outboundProxyManager;
        this.integrationManager = integrationManager;
        this.filteringManager = filteringManager;
        this.plusManager = plusManager;
        this.firewallManager = firewallManager;
        this.appsProvider = appsProvider;
        this.httpsFilteringManager = httpsFilteringManager;
        this.statisticsManager = statisticsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("app-details");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FunctionalityAvailableStateChanged.class), false, false, true, new a(this)));
    }

    /* JADX INFO: renamed from: s */
    private final boolean m5752s(int uid) {
        HttpsFilteringChecker httpsFilteringChecker = this.checker;
        if (httpsFilteringChecker != null) {
            return httpsFilteringChecker.m6543c(uid, false, false);
        }
        f4738u.warn("Checker for 'filter HTTPS traffic' doesn't exist'");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m5753u(FunctionalityAvailableStateChanged event) {
        this.singleThread.mo34931d(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m5754v(int uid) {
        String str;
        g aVar;
        g aVar2;
        f aVar3 = null;
        List listM29432a = ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM29432a) {
            if (((AppsProvider.d) obj).getUid() == uid) {
                arrayList.add(obj);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList);
        if (list == null) {
            this.configurationLiveData.postValue(e.a.f4764a);
            return;
        }
        String packageName = ((AppsProvider.d) _Collections.m28214l0(list)).getPackageName();
        this.packageName = packageName;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            String packageName2 = ((AppsProvider.d) it.next()).getPackageName();
            while (it.hasNext()) {
                String packageName3 = ((AppsProvider.d) it.next()).getPackageName();
                if (packageName2.compareTo(packageName3) > 0) {
                    packageName2 = packageName3;
                }
            }
            str = packageName2;
        } else {
            str = null;
        }
        boolean z9 = this.browsersManager.m37695a(packageName) || PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        HttpsFilteringState httpsFilteringStateMo6546B4 = this.httpsFilteringManager.mo6546B4();
        FilteringExclusion filteringExclusionMo6548B8 = this.httpsFilteringManager.mo6548B8(packageName);
        FilteringExclusion filteringExclusionMo16489L8 = this.filteringManager.mo16489L8(packageName);
        FilteringExclusion filteringExclusionMo16505Sa = this.filteringManager.mo16505Sa(packageName);
        boolean zMo6595y7 = this.httpsFilteringManager.mo6595y7(packageName);
        RootState rootStateM6357f = Scp343.f5406a.m6357f();
        b.a aVar4 = filteringExclusionMo16505Sa != null ? b.a.f4757a : null;
        h.a aVar5 = filteringExclusionMo16489L8 != null ? h.a.f4793a : null;
        if (filteringExclusionMo16489L8 != null) {
            String publicIssueUrl = filteringExclusionMo16489L8.getPublicIssueUrl();
            if (publicIssueUrl == null || StringsJVM.m8997y(publicIssueUrl)) {
                aVar2 = g.b.f4792a;
                aVar = aVar2;
            } else {
                aVar = new g.a(filteringExclusionMo16489L8.getPublicIssueUrl());
            }
        } else if (filteringExclusionMo16505Sa != null) {
            String publicIssueUrl2 = filteringExclusionMo16505Sa.getPublicIssueUrl();
            aVar2 = (publicIssueUrl2 == null || StringsJVM.m8997y(publicIssueUrl2)) ? g.b.f4792a : new g.a(filteringExclusionMo16505Sa.getPublicIssueUrl());
            aVar = aVar2;
        } else {
            aVar = null;
        }
        if (!httpsFilteringStateMo6546B4.getHttpsFilteringEnabled() || !httpsFilteringStateMo6546B4.m6683d()) {
            aVar3 = f.c.f4788a;
        } else if (filteringExclusionMo6548B8 != null) {
            String publicIssueUrl3 = filteringExclusionMo6548B8.getPublicIssueUrl();
            aVar3 = (publicIssueUrl3 == null || StringsJVM.m8997y(publicIssueUrl3)) ? f.b.f4787a : new f.a(filteringExclusionMo6548B8.getPublicIssueUrl());
        } else if (!zMo6595y7) {
            if (rootStateM6357f instanceof RootState.a) {
                aVar3 = f.d.f4789a;
            } else if (!httpsFilteringStateMo6546B4.m6681b()) {
                aVar3 = f.e.f4790a;
            }
        }
        this.configurationLiveData.postValue(new e.b(packageName, AppExtensions.m28726a(list, this.context), this.outboundProxyManager.mo4570S4(uid), m5760r(uid) && z9, m5761t(uid), m5752s(uid), z9, this.firewallManager.mo4090J8(uid), this.firewallManager.mo4093N4(uid), this.firewallManager.mo4114gb(uid), this.firewallManager.mo4098R6(uid), this.firewallManager.mo4107Z4(uid), str, this.outboundProxyManager.mo4575f0(), Intrinsics3.m34262b(this.integrationManager.m35323d5(), IntegrationInfo.d.f31186b), m5756n(this.context, packageName), aVar, aVar3, aVar4, aVar5, m5757o(packageName)));
    }

    /* JADX INFO: renamed from: m */
    public final void m5755m(boolean filterHttpsTraffic) {
        this.singleThread.mo34931d(new i(filterHttpsTraffic));
    }

    /* JADX INFO: renamed from: n */
    public final AppInfo m5756n(Context context, String packageName) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        String str;
        Logger2 logger2 = f4738u;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (Throwable th) {
            logger2.error("Failed to get package info for package name: " + packageName, th);
            packageInfo = null;
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (str = packageInfo.versionName) == null) {
            return null;
        }
        return new AppInfo(applicationInfo.uid, applicationInfo.targetSdkVersion, Integer.valueOf(applicationInfo.category), str, packageName, packageInfo.getLongVersionCode());
    }

    /* JADX INFO: renamed from: o */
    public final Statistics3 m5757o(String packageName) {
        return this.statisticsManager.m16139T(DatePeriodExtensions.m28734b(this.uiSettingsManager.mo32960F2()), packageName).getAdsTrackersAndRequests();
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final RealTimeLiveData<e> m5758p() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: q */
    public final void m5759q(int uid) {
        this.singleThread.mo34931d(new j(uid));
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5760r(int uid) {
        Boolean blockAds;
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle == null || (blockAds = filteringPermissionsBundle.getBlockAds()) == null) {
            return true;
        }
        return blockAds.booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m5761t(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m5762w(boolean routing, boolean filtering, boolean httpsFiltering, boolean proxyRouting, boolean firewall) {
        this.singleThread.mo34931d(new l(routing, filtering, httpsFiltering, proxyRouting, firewall));
    }

    /* JADX INFO: renamed from: x */
    public final void m5763x(boolean blockAds) {
        this.singleThread.mo34931d(new m(blockAds));
    }

    /* JADX INFO: renamed from: y */
    public final void m5764y(boolean filterTrafficAllowed) {
        this.singleThread.mo34931d(new n(filterTrafficAllowed));
    }

    /* JADX INFO: renamed from: z */
    public final void m5765z(boolean processThroughOutboundProxy) {
        this.singleThread.mo34931d(new o(processThroughOutboundProxy));
    }
}
