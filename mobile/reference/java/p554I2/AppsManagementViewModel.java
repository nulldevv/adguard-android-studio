package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p050F.FilteringPermissionsBundle;
import p070H.AbstractC0687A;
import p070H.AbstractC0711v;
import p070H.AbstractC0712w;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p440p3.Subscription2;
import p458r.BrowsersManager;
import p488t7.InterfaceC10177a;
import p493u1.SystemLocaleChangeReceiver;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.k, reason: use source file name */
/* JADX INFO: compiled from: AppsManagementViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0005OQSUWBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010$J\u0017\u0010'\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010$J\u0017\u0010(\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010$J\u0017\u0010)\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010$J\u000f\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020/*\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010!\u001a\u00020 2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u000202*\u00020-2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001aH\u0014¢\u0006\u0004\b5\u0010+J\r\u00106\u001a\u00020\u001a¢\u0006\u0004\b6\u0010+J\r\u00107\u001a\u00020\u001a¢\u0006\u0004\b7\u0010+J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J#\u0010=\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020 0,2\u0006\u0010<\u001a\u00020\"¢\u0006\u0004\b=\u0010>J#\u0010?\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020 0,2\u0006\u0010<\u001a\u00020\"¢\u0006\u0004\b?\u0010>J#\u0010A\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020 0,2\u0006\u0010@\u001a\u00020\"¢\u0006\u0004\bA\u0010>J\r\u0010B\u001a\u00020\u001a¢\u0006\u0004\bB\u0010+J\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ5\u0010K\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R#\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0^0]8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010q\u001a\u0012\u0012\u0004\u0012\u00020m0lj\b\u0012\u0004\u0012\u00020m`n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006r"}, m34209d2 = {"LI2/k;", "LM5/a;", "LK0/a;", "plusManager", "Lh/d;", "appsProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ/i;", "httpsFilteringManager", "LI0/d;", "outboundProxyManager", "LH/x;", "firewallManager", "Lr/a;", "browsersManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lh/d;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lr/a;Lm3/e;LJ3/t;Lm3/N;)V", "Lcom/adguard/android/management/filtering/a$a;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "D", "(Lcom/adguard/android/management/filtering/a$a;)V", "Lu1/f$b;", "E", "(Lu1/f$b;)V", "", "uid", "", "x", "(I)Z", "C", "y", "A", "B", "z", "F", "()V", "", "Lh/d$d;", "fullFunctionalityAvailable", "LI2/k$c;", "K", "(Ljava/util/List;IZ)LI2/k$c;", "LI2/k$d;", "L", "(Lh/d$d;Z)LI2/k$d;", "onCleared", "w", "t", "LI2/k$f;", "G", "()LI2/k$f;", "uids", "filterTrafficAllowed", "s", "(Ljava/util/List;Z)V", "J", "blockAdsAllowed", "r", "u", "LI2/k$g;", "H", "()LI2/k$g;", "resetRouting", "resetFiltering", "resetHttpsFiltering", "resetProxy", "resetFirewall", "I", "(ZZZZZ)V", "b", "LK0/a;", "c", "Lh/d;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "e", "LJ/i;", "f", "LI0/d;", "g", "LH/x;", "h", "Lr/a;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/e;", "Lg5/l;", "LC5/b;", "LI2/k$e;", "j", "Lg5/l;", "v", "()Lg5/l;", "configurationLiveData", "k", "LC5/b;", "configurationHolder", "Lm3/L;", "l", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsManagementViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.k$a */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FilteringManager.a, Unit> {
        public a(Object obj) {
            super(1, obj, AppsManagementViewModel.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/filtering/FilteringManager$AppsListChangeHandledEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5895b(FilteringManager.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsManagementViewModel) this.receiver).m5881D(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringManager.a aVar) {
            m5895b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.k$b */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public b(Object obj) {
            super(1, obj, AppsManagementViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5896b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsManagementViewModel) this.receiver).m5860E(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m5896b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.k$c, reason: from toString */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(\"\u0004\b+\u0010,R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b\u001b\u0010(R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b!\u0010(\"\u0004\b.\u0010,R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b-\u0010(R\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b%\u0010(¨\u00060"}, m34209d2 = {"LI2/k$c;", "", "", "uid", "", "Lh/d$d;", "apps", "LX4/a;", "iconColorStrategy", "", "trafficRoutingEnabled", "blockAdsAllowed", "adBlockingEnabled", "filterTrafficAllowed", "httpsFilteringEnabled", "proxyEnabled", "firewallEnabled", "<init>", "(ILjava/util/List;LX4/a;ZZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", IntegerTokenConverter.CONVERTER_KEY, "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "LX4/a;", "f", "()LX4/a;", DateTokenConverter.CONVERTER_KEY, "Z", "h", "()Z", "e", "getBlockAdsAllowed", "setBlockAdsAllowed", "(Z)V", "g", "setFilterTrafficAllowed", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> apps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final ColorStrategy iconColorStrategy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public boolean blockAdsAllowed;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public boolean filterTrafficAllowed;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean proxyEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean firewallEnabled;

        public AppGroupToShow(int i10, List<AppsProvider.d> apps, ColorStrategy iconColorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(iconColorStrategy, "iconColorStrategy");
            this.uid = i10;
            this.apps = apps;
            this.iconColorStrategy = iconColorStrategy;
            this.trafficRoutingEnabled = z9;
            this.blockAdsAllowed = z10;
            this.adBlockingEnabled = z11;
            this.filterTrafficAllowed = z12;
            this.httpsFilteringEnabled = z13;
            this.proxyEnabled = z14;
            this.firewallEnabled = z15;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppsProvider.d> m5898b() {
            return this.apps;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFilterTrafficAllowed() {
            return this.filterTrafficAllowed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppGroupToShow)) {
                return false;
            }
            AppGroupToShow appGroupToShow = (AppGroupToShow) other;
            return this.uid == appGroupToShow.uid && Intrinsics3.m34262b(this.apps, appGroupToShow.apps) && this.iconColorStrategy == appGroupToShow.iconColorStrategy && this.trafficRoutingEnabled == appGroupToShow.trafficRoutingEnabled && this.blockAdsAllowed == appGroupToShow.blockAdsAllowed && this.adBlockingEnabled == appGroupToShow.adBlockingEnabled && this.filterTrafficAllowed == appGroupToShow.filterTrafficAllowed && this.httpsFilteringEnabled == appGroupToShow.httpsFilteringEnabled && this.proxyEnabled == appGroupToShow.proxyEnabled && this.firewallEnabled == appGroupToShow.firewallEnabled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ColorStrategy getIconColorStrategy() {
            return this.iconColorStrategy;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        public int hashCode() {
            return (((((((((((((((((Integer.hashCode(this.uid) * 31) + this.apps.hashCode()) * 31) + this.iconColorStrategy.hashCode()) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.blockAdsAllowed)) * 31) + Boolean.hashCode(this.adBlockingEnabled)) * 31) + Boolean.hashCode(this.filterTrafficAllowed)) * 31) + Boolean.hashCode(this.httpsFilteringEnabled)) * 31) + Boolean.hashCode(this.proxyEnabled)) * 31) + Boolean.hashCode(this.firewallEnabled);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", apps=" + this.apps + ", iconColorStrategy=" + this.iconColorStrategy + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", blockAdsAllowed=" + this.blockAdsAllowed + ", adBlockingEnabled=" + this.adBlockingEnabled + ", filterTrafficAllowed=" + this.filterTrafficAllowed + ", httpsFilteringEnabled=" + this.httpsFilteringEnabled + ", proxyEnabled=" + this.proxyEnabled + ", firewallEnabled=" + this.firewallEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: I2.k$d, reason: from toString */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#\"\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b\u0019\u0010#R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010!\u001a\u0004\b \u0010#\"\u0004\b)\u0010'R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b$\u0010#¨\u0006,"}, m34209d2 = {"LI2/k$d;", "", "Lh/d$d;", "app", "LX4/a;", "iconColorStrategy", "", "trafficRoutingEnabled", "blockAdsAllowed", "adBlockingEnabled", "filterTrafficAllowed", "httpsFilteringEnabled", "proxyEnabled", "firewallEnabled", "<init>", "(Lh/d$d;LX4/a;ZZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/d$d;", "b", "()Lh/d$d;", "LX4/a;", "f", "()LX4/a;", "c", "Z", "h", "()Z", DateTokenConverter.CONVERTER_KEY, "getBlockAdsAllowed", "setBlockAdsAllowed", "(Z)V", "e", "setFilterTrafficAllowed", "g", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AppsProvider.d app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final ColorStrategy iconColorStrategy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean blockAdsAllowed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public boolean filterTrafficAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean proxyEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean firewallEnabled;

        public AppToShow(AppsProvider.d app, ColorStrategy iconColorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            Intrinsics3.m34267g(app, "app");
            Intrinsics3.m34267g(iconColorStrategy, "iconColorStrategy");
            this.app = app;
            this.iconColorStrategy = iconColorStrategy;
            this.trafficRoutingEnabled = z9;
            this.blockAdsAllowed = z10;
            this.adBlockingEnabled = z11;
            this.filterTrafficAllowed = z12;
            this.httpsFilteringEnabled = z13;
            this.proxyEnabled = z14;
            this.firewallEnabled = z15;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AppsProvider.d getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFilterTrafficAllowed() {
            return this.filterTrafficAllowed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppToShow)) {
                return false;
            }
            AppToShow appToShow = (AppToShow) other;
            return Intrinsics3.m34262b(this.app, appToShow.app) && this.iconColorStrategy == appToShow.iconColorStrategy && this.trafficRoutingEnabled == appToShow.trafficRoutingEnabled && this.blockAdsAllowed == appToShow.blockAdsAllowed && this.adBlockingEnabled == appToShow.adBlockingEnabled && this.filterTrafficAllowed == appToShow.filterTrafficAllowed && this.httpsFilteringEnabled == appToShow.httpsFilteringEnabled && this.proxyEnabled == appToShow.proxyEnabled && this.firewallEnabled == appToShow.firewallEnabled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ColorStrategy getIconColorStrategy() {
            return this.iconColorStrategy;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        public int hashCode() {
            return (((((((((((((((this.app.hashCode() * 31) + this.iconColorStrategy.hashCode()) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.blockAdsAllowed)) * 31) + Boolean.hashCode(this.adBlockingEnabled)) * 31) + Boolean.hashCode(this.filterTrafficAllowed)) * 31) + Boolean.hashCode(this.httpsFilteringEnabled)) * 31) + Boolean.hashCode(this.proxyEnabled)) * 31) + Boolean.hashCode(this.firewallEnabled);
        }

        public String toString() {
            return "AppToShow(app=" + this.app + ", iconColorStrategy=" + this.iconColorStrategy + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", blockAdsAllowed=" + this.blockAdsAllowed + ", adBlockingEnabled=" + this.adBlockingEnabled + ", filterTrafficAllowed=" + this.filterTrafficAllowed + ", httpsFilteringEnabled=" + this.httpsFilteringEnabled + ", proxyEnabled=" + this.proxyEnabled + ", firewallEnabled=" + this.firewallEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: I2.k$e, reason: from toString */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m34209d2 = {"LI2/k$e;", "", "", "LI2/k$c;", "appGroups", "LI2/k$d;", "appsToShow", "", "fullFunctionalityAvailable", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;Ljava/util/List;ZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppToShow> appsToShow;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(List<AppGroupToShow> appGroups, List<AppToShow> appsToShow, boolean z9, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(appGroups, "appGroups");
            Intrinsics3.m34267g(appsToShow, "appsToShow");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.appGroups = appGroups;
            this.appsToShow = appsToShow;
            this.fullFunctionalityAvailable = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppGroupToShow> m5914a() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppToShow> m5915b() {
            return this.appsToShow;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.appGroups, configuration.appGroups) && Intrinsics3.m34262b(this.appsToShow, configuration.appsToShow) && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.colorStrategy == configuration.colorStrategy;
        }

        public int hashCode() {
            return (((((this.appGroups.hashCode() * 31) + this.appsToShow.hashCode()) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(appGroups=" + this.appGroups + ", appsToShow=" + this.appsToShow + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.k$f, reason: from toString */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, m34209d2 = {"LI2/k$f;", "", "", "Lh/d$d;", "appsToBlockAdsSafely", "allAppsToFilterHttpsTraffic", "LI2/k$c;", "unsafeAppGroupsToShow", "LI2/k$d;", "unsafeAppsToShow", "", "unsafeAppsExist", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", DateTokenConverter.CONVERTER_KEY, "e", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DisabledAppsToBlockAds {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> appsToBlockAdsSafely;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> allAppsToFilterHttpsTraffic;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> unsafeAppGroupsToShow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<AppToShow> unsafeAppsToShow;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean unsafeAppsExist;

        public DisabledAppsToBlockAds(List<AppsProvider.d> appsToBlockAdsSafely, List<AppsProvider.d> allAppsToFilterHttpsTraffic, List<AppGroupToShow> unsafeAppGroupsToShow, List<AppToShow> unsafeAppsToShow, boolean z9) {
            Intrinsics3.m34267g(appsToBlockAdsSafely, "appsToBlockAdsSafely");
            Intrinsics3.m34267g(allAppsToFilterHttpsTraffic, "allAppsToFilterHttpsTraffic");
            Intrinsics3.m34267g(unsafeAppGroupsToShow, "unsafeAppGroupsToShow");
            Intrinsics3.m34267g(unsafeAppsToShow, "unsafeAppsToShow");
            this.appsToBlockAdsSafely = appsToBlockAdsSafely;
            this.allAppsToFilterHttpsTraffic = allAppsToFilterHttpsTraffic;
            this.unsafeAppGroupsToShow = unsafeAppGroupsToShow;
            this.unsafeAppsToShow = unsafeAppsToShow;
            this.unsafeAppsExist = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m5918a() {
            return this.allAppsToFilterHttpsTraffic;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppsProvider.d> m5919b() {
            return this.appsToBlockAdsSafely;
        }

        /* JADX INFO: renamed from: c */
        public final List<AppGroupToShow> m5920c() {
            return this.unsafeAppGroupsToShow;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getUnsafeAppsExist() {
            return this.unsafeAppsExist;
        }

        /* JADX INFO: renamed from: e */
        public final List<AppToShow> m5922e() {
            return this.unsafeAppsToShow;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisabledAppsToBlockAds)) {
                return false;
            }
            DisabledAppsToBlockAds disabledAppsToBlockAds = (DisabledAppsToBlockAds) other;
            return Intrinsics3.m34262b(this.appsToBlockAdsSafely, disabledAppsToBlockAds.appsToBlockAdsSafely) && Intrinsics3.m34262b(this.allAppsToFilterHttpsTraffic, disabledAppsToBlockAds.allAppsToFilterHttpsTraffic) && Intrinsics3.m34262b(this.unsafeAppGroupsToShow, disabledAppsToBlockAds.unsafeAppGroupsToShow) && Intrinsics3.m34262b(this.unsafeAppsToShow, disabledAppsToBlockAds.unsafeAppsToShow) && this.unsafeAppsExist == disabledAppsToBlockAds.unsafeAppsExist;
        }

        public int hashCode() {
            return (((((((this.appsToBlockAdsSafely.hashCode() * 31) + this.allAppsToFilterHttpsTraffic.hashCode()) * 31) + this.unsafeAppGroupsToShow.hashCode()) * 31) + this.unsafeAppsToShow.hashCode()) * 31) + Boolean.hashCode(this.unsafeAppsExist);
        }

        public String toString() {
            return "DisabledAppsToBlockAds(appsToBlockAdsSafely=" + this.appsToBlockAdsSafely + ", allAppsToFilterHttpsTraffic=" + this.allAppsToFilterHttpsTraffic + ", unsafeAppGroupsToShow=" + this.unsafeAppGroupsToShow + ", unsafeAppsToShow=" + this.unsafeAppsToShow + ", unsafeAppsExist=" + this.unsafeAppsExist + ")";
        }
    }

    /* JADX INFO: renamed from: I2.k$g, reason: from toString */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, m34209d2 = {"LI2/k$g;", "", "", "Lh/d$d;", "appsToFilterTrafficSafely", "allAppsToFilterHttpsTraffic", "LI2/k$c;", "unsafeAppGroupsToShow", "LI2/k$d;", "unsafeAppsToShow", "", "unsafeAppsExist", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", DateTokenConverter.CONVERTER_KEY, "e", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DisabledAppsToFilterTraffic {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> appsToFilterTrafficSafely;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> allAppsToFilterHttpsTraffic;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> unsafeAppGroupsToShow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<AppToShow> unsafeAppsToShow;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean unsafeAppsExist;

        public DisabledAppsToFilterTraffic(List<AppsProvider.d> appsToFilterTrafficSafely, List<AppsProvider.d> allAppsToFilterHttpsTraffic, List<AppGroupToShow> unsafeAppGroupsToShow, List<AppToShow> unsafeAppsToShow, boolean z9) {
            Intrinsics3.m34267g(appsToFilterTrafficSafely, "appsToFilterTrafficSafely");
            Intrinsics3.m34267g(allAppsToFilterHttpsTraffic, "allAppsToFilterHttpsTraffic");
            Intrinsics3.m34267g(unsafeAppGroupsToShow, "unsafeAppGroupsToShow");
            Intrinsics3.m34267g(unsafeAppsToShow, "unsafeAppsToShow");
            this.appsToFilterTrafficSafely = appsToFilterTrafficSafely;
            this.allAppsToFilterHttpsTraffic = allAppsToFilterHttpsTraffic;
            this.unsafeAppGroupsToShow = unsafeAppGroupsToShow;
            this.unsafeAppsToShow = unsafeAppsToShow;
            this.unsafeAppsExist = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m5923a() {
            return this.allAppsToFilterHttpsTraffic;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppsProvider.d> m5924b() {
            return this.appsToFilterTrafficSafely;
        }

        /* JADX INFO: renamed from: c */
        public final List<AppGroupToShow> m5925c() {
            return this.unsafeAppGroupsToShow;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getUnsafeAppsExist() {
            return this.unsafeAppsExist;
        }

        /* JADX INFO: renamed from: e */
        public final List<AppToShow> m5927e() {
            return this.unsafeAppsToShow;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisabledAppsToFilterTraffic)) {
                return false;
            }
            DisabledAppsToFilterTraffic disabledAppsToFilterTraffic = (DisabledAppsToFilterTraffic) other;
            return Intrinsics3.m34262b(this.appsToFilterTrafficSafely, disabledAppsToFilterTraffic.appsToFilterTrafficSafely) && Intrinsics3.m34262b(this.allAppsToFilterHttpsTraffic, disabledAppsToFilterTraffic.allAppsToFilterHttpsTraffic) && Intrinsics3.m34262b(this.unsafeAppGroupsToShow, disabledAppsToFilterTraffic.unsafeAppGroupsToShow) && Intrinsics3.m34262b(this.unsafeAppsToShow, disabledAppsToFilterTraffic.unsafeAppsToShow) && this.unsafeAppsExist == disabledAppsToFilterTraffic.unsafeAppsExist;
        }

        public int hashCode() {
            return (((((((this.appsToFilterTrafficSafely.hashCode() * 31) + this.allAppsToFilterHttpsTraffic.hashCode()) * 31) + this.unsafeAppGroupsToShow.hashCode()) * 31) + this.unsafeAppsToShow.hashCode()) * 31) + Boolean.hashCode(this.unsafeAppsExist);
        }

        public String toString() {
            return "DisabledAppsToFilterTraffic(appsToFilterTrafficSafely=" + this.appsToFilterTrafficSafely + ", allAppsToFilterHttpsTraffic=" + this.allAppsToFilterHttpsTraffic + ", unsafeAppGroupsToShow=" + this.unsafeAppGroupsToShow + ", unsafeAppsToShow=" + this.unsafeAppsToShow + ", unsafeAppsExist=" + this.unsafeAppsExist + ")";
        }
    }

    /* JADX INFO: renamed from: I2.k$h */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f4903i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4904j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<Integer> list, boolean z9) {
            super(0);
            this.f4903i = list;
            this.f4904j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.filteringManager.mo16567p5(this.f4903i, this.f4904j).m35048c();
        }
    }

    /* JADX INFO: renamed from: I2.k$i */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f4906i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4907j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<Integer> list, boolean z9) {
            super(0);
            this.f4906i = list;
            this.f4907j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.filteringManager.mo16588w7(this.f4906i, this.f4907j).m35048c();
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$j */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<AppsProvider.d> listMo29372a = AppsManagementViewModel.this.appsProvider.mo29372a(false);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo29372a, 10));
            Iterator<T> it = listMo29372a.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
            }
            AppsManagementViewModel.this.filteringManager.mo16567p5(arrayList, false).m35048c();
        }
    }

    /* JADX INFO: renamed from: I2.k$k */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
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
            List<AppsProvider.d> listMo29372a = AppsManagementViewModel.this.appsProvider.mo29372a(false);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo29372a, 10));
            Iterator<T> it = listMo29372a.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
            }
            AppsManagementViewModel.this.filteringManager.mo16588w7(arrayList, false).m35048c();
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$l */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$m */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {
        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$n */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {
        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.configurationHolder.m1366d();
            AppsManagementViewModel.this.m5892v().postValue(AppsManagementViewModel.this.configurationHolder);
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$o */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/k$f;", "a", "()LI2/k$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<DisabledAppsToBlockAds> {
        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisabledAppsToBlockAds invoke() {
            boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(AppsManagementViewModel.this.plusManager, null, null, 3, null));
            List<String> listMo16539g9 = AppsManagementViewModel.this.filteringManager.mo16539g9();
            List<AppsProvider.d> listMo29372a = AppsManagementViewModel.this.appsProvider.mo29372a(false);
            AppsManagementViewModel appsManagementViewModel = AppsManagementViewModel.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo29372a) {
                AppsProvider.d dVar = (AppsProvider.d) obj;
                if (zM7806a || appsManagementViewModel.browsersManager.m37695a(dVar.getPackageName())) {
                    arrayList.add(obj);
                }
            }
            AppsManagementViewModel appsManagementViewModel2 = AppsManagementViewModel.this;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (true ^ appsManagementViewModel2.m5877x(((AppsProvider.d) obj2).getUid())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (!listMo16539g9.contains(((AppsProvider.d) obj3).getPackageName())) {
                    arrayList3.add(obj3);
                }
            }
            List listM28170D0 = _Collections.m28170D0(arrayList2, arrayList3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : listM28170D0) {
                Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj4).getUid());
                Object arrayList4 = linkedHashMap.get(numValueOf);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList4);
                }
                ((List) arrayList4).add(obj4);
            }
            Tuples tuples = new Tuples(new HashMap(), new ArrayList());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                List list = (List) entry.getValue();
                if (list.size() > 1) {
                    ((Map) tuples.m27666c()).put(Integer.valueOf(iIntValue), list);
                } else if (list.size() == 1) {
                    ((ArrayList) tuples.m27667d()).add(_Collections.m28214l0(list));
                }
            }
            HashMap map = (HashMap) tuples.m27664a();
            ArrayList arrayList5 = (ArrayList) tuples.m27665b();
            AppsManagementViewModel appsManagementViewModel3 = AppsManagementViewModel.this;
            ArrayList arrayList6 = new ArrayList(map.size());
            for (Map.Entry entry2 : map.entrySet()) {
                arrayList6.add(appsManagementViewModel3.m5886K((List) entry2.getValue(), ((Number) entry2.getKey()).intValue(), zM7806a));
            }
            AppsManagementViewModel appsManagementViewModel4 = AppsManagementViewModel.this;
            ArrayList arrayList7 = new ArrayList(Iterables2.m28635x(arrayList5, 10));
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                arrayList7.add(appsManagementViewModel4.m5887L((AppsProvider.d) it.next(), zM7806a));
            }
            return new DisabledAppsToBlockAds(arrayList3, arrayList2, arrayList6, arrayList7, !listM28170D0.isEmpty());
        }
    }

    /* JADX INFO: renamed from: I2.k$p */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/k$g;", "a", "()LI2/k$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<DisabledAppsToFilterTraffic> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisabledAppsToFilterTraffic invoke() {
            boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(AppsManagementViewModel.this.plusManager, null, null, 3, null));
            List<String> listMo16524bb = AppsManagementViewModel.this.filteringManager.mo16524bb();
            List<AppsProvider.d> listMo29372a = AppsManagementViewModel.this.appsProvider.mo29372a(false);
            AppsManagementViewModel appsManagementViewModel = AppsManagementViewModel.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo29372a) {
                if (true ^ appsManagementViewModel.m5878y(((AppsProvider.d) obj).getUid())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                AppsProvider.d dVar = (AppsProvider.d) obj2;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listMo29372a) {
                    if (listMo16524bb.contains(((AppsProvider.d) obj3).getPackageName())) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
                }
                if (!arrayList4.contains(Integer.valueOf(dVar.getUid()))) {
                    arrayList2.add(obj2);
                }
            }
            List listM28170D0 = _Collections.m28170D0(arrayList, arrayList2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : listM28170D0) {
                Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj4).getUid());
                Object arrayList5 = linkedHashMap.get(numValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj4);
            }
            Tuples tuples = new Tuples(new HashMap(), new ArrayList());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                List list = (List) entry.getValue();
                if (list.size() > 1) {
                    ((Map) tuples.m27666c()).put(Integer.valueOf(iIntValue), list);
                } else if (list.size() == 1) {
                    ((ArrayList) tuples.m27667d()).add(_Collections.m28214l0(list));
                }
            }
            HashMap map = (HashMap) tuples.m27664a();
            ArrayList arrayList6 = (ArrayList) tuples.m27665b();
            AppsManagementViewModel appsManagementViewModel2 = AppsManagementViewModel.this;
            ArrayList arrayList7 = new ArrayList(map.size());
            for (Map.Entry entry2 : map.entrySet()) {
                arrayList7.add(appsManagementViewModel2.m5886K((List) entry2.getValue(), ((Number) entry2.getKey()).intValue(), zM7806a));
            }
            AppsManagementViewModel appsManagementViewModel3 = AppsManagementViewModel.this;
            ArrayList arrayList8 = new ArrayList(Iterables2.m28635x(arrayList6, 10));
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                arrayList8.add(appsManagementViewModel3.m5887L((AppsProvider.d) it2.next(), zM7806a));
            }
            return new DisabledAppsToFilterTraffic(arrayList2, arrayList, arrayList7, arrayList8, !listM28170D0.isEmpty());
        }
    }

    /* JADX INFO: renamed from: I2.k$q */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f4915e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsManagementViewModel f4916i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4917j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f4918k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f4919l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ boolean f4920m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z9, AppsManagementViewModel appsManagementViewModel, boolean z10, boolean z11, boolean z12, boolean z13) {
            super(0);
            this.f4915e = z9;
            this.f4916i = appsManagementViewModel;
            this.f4917j = z10;
            this.f4918k = z11;
            this.f4919l = z12;
            this.f4920m = z13;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f4915e) {
                this.f4916i.filteringManager.mo16511X4().m35048c();
            }
            if (this.f4917j) {
                this.f4916i.filteringManager.mo16577s9().m35048c();
            }
            if (this.f4918k) {
                this.f4916i.httpsFilteringManager.mo6578i7().m35048c();
            }
            if (this.f4919l) {
                this.f4916i.outboundProxyManager.mo4577f6().m35048c();
            }
            if (this.f4920m) {
                this.f4916i.firewallManager.mo4104V9();
            }
            this.f4916i.m5861F();
        }
    }

    /* JADX INFO: renamed from: I2.k$r */
    /* JADX INFO: compiled from: AppsManagementViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f4922i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4923j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(List<Integer> list, boolean z9) {
            super(0);
            this.f4922i = list;
            this.f4923j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementViewModel.this.filteringManager.mo16588w7(this.f4922i, this.f4923j).m35048c();
            AppsManagementViewModel.this.m5861F();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsManagementViewModel(PlusManager plusManager, AppsProvider appsProvider, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, OutboundProxyManager outboundProxyManager, FirewallManager firewallManager, BrowsersManager browsersManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.appsProvider = appsProvider;
        this.filteringManager = filteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.firewallManager = firewallManager;
        this.browsersManager = browsersManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("apps-management");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FilteringManager.a.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new b(this)));
    }

    /* JADX INFO: renamed from: C */
    private final boolean m5859C(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m5860E(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        this.singleThread.mo34931d(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m5861F() {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listMo29372a) {
            Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj).getUid());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Tuples tuples = new Tuples(new HashMap(), new ArrayList());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            if (list.size() > 1) {
                ((Map) tuples.m27666c()).put(Integer.valueOf(iIntValue), list);
            } else if (list.size() == 1) {
                ((ArrayList) tuples.m27667d()).add(_Collections.m28214l0(list));
            }
        }
        HashMap map = (HashMap) tuples.m27664a();
        ArrayList arrayList2 = (ArrayList) tuples.m27665b();
        ArrayList arrayList3 = new ArrayList(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            arrayList3.add(m5886K((List) entry2.getValue(), ((Number) entry2.getKey()).intValue(), zM7806a));
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList4.add(m5887L((AppsProvider.d) it.next(), zM7806a));
        }
        this.configurationHolder.m1367e(new Configuration(arrayList3, arrayList4, zM7806a, ViewColorStrategyExtensions.m13529j(zM7806a)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final boolean m5877x(int uid) {
        Boolean blockAds;
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle == null || (blockAds = filteringPermissionsBundle.getBlockAds()) == null) {
            return true;
        }
        return blockAds.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final boolean m5878y(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m5879A(int uid) {
        return this.httpsFilteringManager.mo6581m4().m6543c(uid, false, false);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m5880B(int uid) {
        return this.outboundProxyManager.mo4570S4(uid);
    }

    /* JADX INFO: renamed from: D */
    public final void m5881D(FilteringManager.a event) {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: G */
    public final DisabledAppsToBlockAds m5882G() {
        return (DisabledAppsToBlockAds) WorkExecutor2.m34992a(this.singleThread, new o()).m35048c();
    }

    /* JADX INFO: renamed from: H */
    public final DisabledAppsToFilterTraffic m5883H() {
        return (DisabledAppsToFilterTraffic) WorkExecutor2.m34992a(this.singleThread, new p()).m35048c();
    }

    /* JADX INFO: renamed from: I */
    public final void m5884I(boolean resetRouting, boolean resetFiltering, boolean resetHttpsFiltering, boolean resetProxy, boolean resetFirewall) {
        WorkExecutor2.m34992a(this.singleThread, new q(resetRouting, this, resetFiltering, resetHttpsFiltering, resetProxy, resetFirewall)).m35048c();
    }

    /* JADX INFO: renamed from: J */
    public final void m5885J(List<Integer> uids, boolean filterTrafficAllowed) {
        Intrinsics3.m34267g(uids, "uids");
        this.singleThread.mo34931d(new r(uids, filterTrafficAllowed));
    }

    /* JADX INFO: renamed from: K */
    public final AppGroupToShow m5886K(List<AppsProvider.d> list, int i10, boolean z9) {
        boolean z10;
        if (z9) {
            z10 = true;
        } else {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (this.browsersManager.m37695a(((AppsProvider.d) it.next()).getPackageName())) {
                            z10 = true;
                        }
                    }
                }
            }
            z10 = false;
        }
        boolean zM5859C = m5859C(i10);
        return new AppGroupToShow(i10, list, ViewColorStrategyExtensions.m13529j(zM5859C), zM5859C, z10, m5877x(i10) && z10, m5878y(i10), m5879A(i10), m5880B(i10), m5894z(i10));
    }

    /* JADX INFO: renamed from: L */
    public final AppToShow m5887L(AppsProvider.d dVar, boolean z9) {
        boolean z10 = z9 || this.browsersManager.m37695a(dVar.getPackageName());
        boolean zM5859C = m5859C(dVar.getUid());
        return new AppToShow(dVar, ViewColorStrategyExtensions.m13529j(zM5859C), zM5859C, z10, m5877x(dVar.getUid()) && z10, m5878y(dVar.getUid()), m5879A(dVar.getUid()), m5880B(dVar.getUid()), m5894z(dVar.getUid()));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: r */
    public final void m5888r(List<Integer> uids, boolean blockAdsAllowed) {
        Intrinsics3.m34267g(uids, "uids");
        WorkExecutor2.m34992a(this.singleThread, new h(uids, blockAdsAllowed)).m35048c();
    }

    /* JADX INFO: renamed from: s */
    public final void m5889s(List<Integer> uids, boolean filterTrafficAllowed) {
        Intrinsics3.m34267g(uids, "uids");
        WorkExecutor2.m34992a(this.singleThread, new i(uids, filterTrafficAllowed)).m35048c();
    }

    /* JADX INFO: renamed from: t */
    public final void m5890t() {
        WorkExecutor2.m34992a(this.singleThread, new j()).m35048c();
    }

    /* JADX INFO: renamed from: u */
    public final void m5891u() {
        WorkExecutor2.m34992a(this.singleThread, new k()).m35048c();
    }

    /* JADX INFO: renamed from: v */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5892v() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: w */
    public final void m5893w() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: z */
    public final boolean m5894z(int uid) {
        AbstractC0687A abstractC0687AMo4109Z6 = this.firewallManager.mo4109Z6(uid);
        if (abstractC0687AMo4109Z6 instanceof AbstractC0712w) {
            return false;
        }
        if ((abstractC0687AMo4109Z6 instanceof AbstractC0711v) || abstractC0687AMo4109Z6 == null) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
