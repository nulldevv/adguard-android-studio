package p183S2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p032D1.Links;
import p050F.FilteringPermissionsBundle;
import p090J.HttpsFilteringChecker;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p131N0.FunctionalityAvailableStateChanged;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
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

/* JADX INFO: renamed from: S2.b, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 c2\u00020\u0001:\u0005BDFHMBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0016H\u0014¢\u0006\u0004\b'\u0010 J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010 J\u001d\u0010*\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b*\u0010+J/\u00100\u001a\u00020\u00162\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,2\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0016¢\u0006\u0004\b2\u0010 J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u00162\u0006\u00106\u001a\u00020#¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0016¢\u0006\u0004\b9\u0010 J\r\u0010:\u001a\u00020.¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR#\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0K0J8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010b\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006d"}, m34209d2 = {"LS2/b;", "Landroidx/lifecycle/ViewModel;", "LD1/h;", "links", "Lh/d;", "appsProvider", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ/i;", "httpsFilteringManager", "Lr/a;", "browsersManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LD1/h;Lh/d;LK0/a;Lcom/adguard/android/management/filtering/a;LJ/i;Lr/a;Lm3/e;Lm3/N;)V", "LJ/i$a;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "v", "(LJ/i$a;)V", "Lu1/f$b;", "x", "(Lu1/f$b;)V", "LN0/d;", "w", "(LN0/d;)V", "y", "()V", "", "uid", "", "t", "(I)Z", "u", "onCleared", "s", "filterHttpsTraffic", "o", "(IZ)V", "", "", "", "apps", "n", "(Ljava/util/Map;Z)V", "p", "LS2/b$h;", "z", "()LS2/b$h;", "enabled", "B", "(Z)V", "A", "r", "()Ljava/lang/String;", "a", "LD1/h;", "b", "Lh/d;", "c", "LK0/a;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "e", "LJ/i;", "f", "Lr/a;", "g", "Lm3/e;", "Lg5/l;", "LC5/b;", "LS2/b$g;", "h", "Lg5/l;", "q", "()Lg5/l;", "configurationLiveData", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "Lm3/L;", "j", "Lm3/L;", "singleThread", "LJ/h;", "k", "LJ/h;", "checker", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "subscriptions", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteredAppsViewModel extends ViewModel {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f9036n = LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsFilteredAppsViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public HttpsFilteringChecker checker;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: S2.b$a */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FunctionalityAvailableStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, HttpsFilteredAppsViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/FunctionalityAvailableStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10618b(FunctionalityAvailableStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsFilteredAppsViewModel) this.receiver).m10616w(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FunctionalityAvailableStateChanged functionalityAvailableStateChanged) {
            m10618b(functionalityAvailableStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S2.b$b */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<HttpsFilteringManager.a, Unit> {
        public b(Object obj) {
            super(1, obj, HttpsFilteredAppsViewModel.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/https/HttpsFilteringManager$AppsListChangeHandledEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10619b(HttpsFilteringManager.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsFilteredAppsViewModel) this.receiver).m10615v(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.a aVar) {
            m10619b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S2.b$c */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public c(Object obj) {
            super(1, obj, HttpsFilteredAppsViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10620b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsFilteredAppsViewModel) this.receiver).m10604x(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m10620b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: S2.b$d, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0018\u0010\u001e¨\u0006!"}, m34209d2 = {"LS2/b$d;", "", "", "uid", "", "Lh/d$d;", "apps", "", "trafficRoutingEnabled", "httpsAllowed", "functionalityAvailable", "<init>", "(ILjava/util/List;ZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "f", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> apps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean httpsAllowed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean functionalityAvailable;

        public AppGroupToShow(int i10, List<AppsProvider.d> apps, boolean z9, boolean z10, boolean z11) {
            Intrinsics3.m34267g(apps, "apps");
            this.uid = i10;
            this.apps = apps;
            this.trafficRoutingEnabled = z9;
            this.httpsAllowed = z10;
            this.functionalityAvailable = z11;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m10621a() {
            return this.apps;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getFunctionalityAvailable() {
            return this.functionalityAvailable;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getHttpsAllowed() {
            return this.httpsAllowed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppGroupToShow)) {
                return false;
            }
            AppGroupToShow appGroupToShow = (AppGroupToShow) other;
            return this.uid == appGroupToShow.uid && Intrinsics3.m34262b(this.apps, appGroupToShow.apps) && this.trafficRoutingEnabled == appGroupToShow.trafficRoutingEnabled && this.httpsAllowed == appGroupToShow.httpsAllowed && this.functionalityAvailable == appGroupToShow.functionalityAvailable;
        }

        /* JADX INFO: renamed from: f */
        public final void m10626f(boolean z9) {
            this.httpsAllowed = z9;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.uid) * 31) + this.apps.hashCode()) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.httpsAllowed)) * 31) + Boolean.hashCode(this.functionalityAvailable);
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", apps=" + this.apps + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", httpsAllowed=" + this.httpsAllowed + ", functionalityAvailable=" + this.functionalityAvailable + ")";
        }
    }

    /* JADX INFO: renamed from: S2.b$e, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"LS2/b$e;", "", "Lh/d$d;", "app", "", "trafficRoutingEnabled", "httpsAllowed", "functionalityAvailable", "<init>", "(Lh/d$d;ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/d$d;", "()Lh/d$d;", "b", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "c", "e", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AppsProvider.d app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean httpsAllowed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean functionalityAvailable;

        public AppToShow(AppsProvider.d app, boolean z9, boolean z10, boolean z11) {
            Intrinsics3.m34267g(app, "app");
            this.app = app;
            this.trafficRoutingEnabled = z9;
            this.httpsAllowed = z10;
            this.functionalityAvailable = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppsProvider.d getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getFunctionalityAvailable() {
            return this.functionalityAvailable;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getHttpsAllowed() {
            return this.httpsAllowed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: e */
        public final void m10631e(boolean z9) {
            this.httpsAllowed = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppToShow)) {
                return false;
            }
            AppToShow appToShow = (AppToShow) other;
            return Intrinsics3.m34262b(this.app, appToShow.app) && this.trafficRoutingEnabled == appToShow.trafficRoutingEnabled && this.httpsAllowed == appToShow.httpsAllowed && this.functionalityAvailable == appToShow.functionalityAvailable;
        }

        public int hashCode() {
            return (((((this.app.hashCode() * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.httpsAllowed)) * 31) + Boolean.hashCode(this.functionalityAvailable);
        }

        public String toString() {
            return "AppToShow(app=" + this.app + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", httpsAllowed=" + this.httpsAllowed + ", functionalityAvailable=" + this.functionalityAvailable + ")";
        }
    }

    /* JADX INFO: renamed from: S2.b$g, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u001b\u0010!¨\u0006\""}, m34209d2 = {"LS2/b$g;", "", "", "LS2/b$d;", "appGroups", "LS2/b$e;", "appsToShow", "", "httpsFilteringEnabled", "httpsCertificateInstalled", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;Ljava/util/List;ZZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Z", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppToShow> appsToShow;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean httpsCertificateInstalled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(List<AppGroupToShow> appGroups, List<AppToShow> appsToShow, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(appGroups, "appGroups");
            Intrinsics3.m34267g(appsToShow, "appsToShow");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.appGroups = appGroups;
            this.appsToShow = appsToShow;
            this.httpsFilteringEnabled = z9;
            this.httpsCertificateInstalled = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppGroupToShow> m10632a() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppToShow> m10633b() {
            return this.appsToShow;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getHttpsCertificateInstalled() {
            return this.httpsCertificateInstalled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.appGroups, configuration.appGroups) && Intrinsics3.m34262b(this.appsToShow, configuration.appsToShow) && this.httpsFilteringEnabled == configuration.httpsFilteringEnabled && this.httpsCertificateInstalled == configuration.httpsCertificateInstalled && this.colorStrategy == configuration.colorStrategy;
        }

        public int hashCode() {
            return (((((((this.appGroups.hashCode() * 31) + this.appsToShow.hashCode()) * 31) + Boolean.hashCode(this.httpsFilteringEnabled)) * 31) + Boolean.hashCode(this.httpsCertificateInstalled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(appGroups=" + this.appGroups + ", appsToShow=" + this.appsToShow + ", httpsFilteringEnabled=" + this.httpsFilteringEnabled + ", httpsCertificateInstalled=" + this.httpsCertificateInstalled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: S2.b$h, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, m34209d2 = {"LS2/b$h;", "", "", "Lh/d$d;", "appsToFilterHttpsTrafficSafely", "allAppsToFilterHttpsTraffic", "LS2/b$d;", "unsafeAppGroupsToShow", "LS2/b$e;", "unsafeAppsToShow", "", "unsafeAppsExist", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", DateTokenConverter.CONVERTER_KEY, "e", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DisabledAppsToFilterHttpsTraffic {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> appsToFilterHttpsTrafficSafely;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> allAppsToFilterHttpsTraffic;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> unsafeAppGroupsToShow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<AppToShow> unsafeAppsToShow;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean unsafeAppsExist;

        public DisabledAppsToFilterHttpsTraffic(List<AppsProvider.d> appsToFilterHttpsTrafficSafely, List<AppsProvider.d> allAppsToFilterHttpsTraffic, List<AppGroupToShow> unsafeAppGroupsToShow, List<AppToShow> unsafeAppsToShow, boolean z9) {
            Intrinsics3.m34267g(appsToFilterHttpsTrafficSafely, "appsToFilterHttpsTrafficSafely");
            Intrinsics3.m34267g(allAppsToFilterHttpsTraffic, "allAppsToFilterHttpsTraffic");
            Intrinsics3.m34267g(unsafeAppGroupsToShow, "unsafeAppGroupsToShow");
            Intrinsics3.m34267g(unsafeAppsToShow, "unsafeAppsToShow");
            this.appsToFilterHttpsTrafficSafely = appsToFilterHttpsTrafficSafely;
            this.allAppsToFilterHttpsTraffic = allAppsToFilterHttpsTraffic;
            this.unsafeAppGroupsToShow = unsafeAppGroupsToShow;
            this.unsafeAppsToShow = unsafeAppsToShow;
            this.unsafeAppsExist = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m10637a() {
            return this.allAppsToFilterHttpsTraffic;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppsProvider.d> m10638b() {
            return this.appsToFilterHttpsTrafficSafely;
        }

        /* JADX INFO: renamed from: c */
        public final List<AppGroupToShow> m10639c() {
            return this.unsafeAppGroupsToShow;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getUnsafeAppsExist() {
            return this.unsafeAppsExist;
        }

        /* JADX INFO: renamed from: e */
        public final List<AppToShow> m10641e() {
            return this.unsafeAppsToShow;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisabledAppsToFilterHttpsTraffic)) {
                return false;
            }
            DisabledAppsToFilterHttpsTraffic disabledAppsToFilterHttpsTraffic = (DisabledAppsToFilterHttpsTraffic) other;
            return Intrinsics3.m34262b(this.appsToFilterHttpsTrafficSafely, disabledAppsToFilterHttpsTraffic.appsToFilterHttpsTrafficSafely) && Intrinsics3.m34262b(this.allAppsToFilterHttpsTraffic, disabledAppsToFilterHttpsTraffic.allAppsToFilterHttpsTraffic) && Intrinsics3.m34262b(this.unsafeAppGroupsToShow, disabledAppsToFilterHttpsTraffic.unsafeAppGroupsToShow) && Intrinsics3.m34262b(this.unsafeAppsToShow, disabledAppsToFilterHttpsTraffic.unsafeAppsToShow) && this.unsafeAppsExist == disabledAppsToFilterHttpsTraffic.unsafeAppsExist;
        }

        public int hashCode() {
            return (((((((this.appsToFilterHttpsTrafficSafely.hashCode() * 31) + this.allAppsToFilterHttpsTraffic.hashCode()) * 31) + this.unsafeAppGroupsToShow.hashCode()) * 31) + this.unsafeAppsToShow.hashCode()) * 31) + Boolean.hashCode(this.unsafeAppsExist);
        }

        public String toString() {
            return "DisabledAppsToFilterHttpsTraffic(appsToFilterHttpsTrafficSafely=" + this.appsToFilterHttpsTrafficSafely + ", allAppsToFilterHttpsTraffic=" + this.allAppsToFilterHttpsTraffic + ", unsafeAppGroupsToShow=" + this.unsafeAppGroupsToShow + ", unsafeAppsToShow=" + this.unsafeAppsToShow + ", unsafeAppsExist=" + this.unsafeAppsExist + ")";
        }
    }

    /* JADX INFO: renamed from: S2.b$i */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<Integer, List<String>> f9068e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteredAppsViewModel f9069i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9070j;

        /* JADX INFO: renamed from: S2.b$i$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends String>, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f9071e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9) {
                super(1);
                this.f9071e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<String> it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f9071e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Map<Integer, ? extends List<String>> map, HttpsFilteredAppsViewModel httpsFilteredAppsViewModel, boolean z9) {
            super(0);
            this.f9068e = map;
            this.f9069i = httpsFilteredAppsViewModel;
            this.f9070j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, List<String>> map = this.f9068e;
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel = this.f9069i;
            boolean z9 = this.f9070j;
            Iterator<Map.Entry<Integer, List<String>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                httpsFilteredAppsViewModel.httpsFilteringManager.mo6566T6(it.next().getKey().intValue(), new a(z9)).m35048c();
                HttpsFilteringChecker httpsFilteringChecker = httpsFilteredAppsViewModel.checker;
                if (httpsFilteringChecker != null) {
                    httpsFilteringChecker.m6544e(httpsFilteredAppsViewModel.httpsFilteringManager.mo6549C1());
                }
            }
            this.f9069i.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$j */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9073i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9074j;

        /* JADX INFO: renamed from: S2.b$j$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends String>, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f9075e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9) {
                super(1);
                this.f9075e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<String> it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f9075e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i10, boolean z9) {
            super(0);
            this.f9073i = i10;
            this.f9074j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj;
            Object next;
            HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6566T6(this.f9073i, new a(this.f9074j)).m35048c();
            HttpsFilteringChecker httpsFilteringChecker = HttpsFilteredAppsViewModel.this.checker;
            if (httpsFilteringChecker != null) {
                httpsFilteringChecker.m6544e(HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6549C1());
            }
            Configuration configuration = (Configuration) HttpsFilteredAppsViewModel.this.configurationHolder.m1363a();
            if (configuration != null) {
                int i10 = this.f9073i;
                boolean z9 = this.f9074j;
                Iterator<T> it = configuration.m10632a().iterator();
                do {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((AppGroupToShow) next).getUid() != i10);
                AppGroupToShow appGroupToShow = (AppGroupToShow) next;
                if (appGroupToShow != null) {
                    appGroupToShow.m10626f(z9);
                    return;
                }
                for (Object obj2 : configuration.m10633b()) {
                    if (((AppToShow) obj2).getApp().getUid() == i10) {
                        obj = obj2;
                        break;
                    }
                }
                AppToShow appToShow = (AppToShow) obj;
                if (appToShow != null) {
                    appToShow.m10631e(z9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S2.b$k */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: S2.b$k$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends String>, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final a f9077e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<String> it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.FALSE;
            }
        }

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
            List<AppsProvider.d> listMo29372a = HttpsFilteredAppsViewModel.this.appsProvider.mo29372a(false);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo29372a, 10));
            Iterator<T> it = listMo29372a.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
            }
            HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6547B6(arrayList, a.f9077e).m35048c();
            HttpsFilteringChecker httpsFilteringChecker = HttpsFilteredAppsViewModel.this.checker;
            if (httpsFilteringChecker != null) {
                httpsFilteringChecker.m6544e(HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6549C1());
            }
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$l */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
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
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel = HttpsFilteredAppsViewModel.this;
            httpsFilteredAppsViewModel.checker = httpsFilteredAppsViewModel.httpsFilteringManager.mo6581m4();
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$m */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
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
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$n */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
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
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$o */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {
        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteredAppsViewModel.this.configurationHolder.m1366d();
            HttpsFilteredAppsViewModel.this.m10611q().postValue(HttpsFilteredAppsViewModel.this.configurationHolder);
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$p */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS2/b$h;", "a", "()LS2/b$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<DisabledAppsToFilterHttpsTraffic> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisabledAppsToFilterHttpsTraffic invoke() {
            ArrayList arrayList;
            boolean z9;
            boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(HttpsFilteredAppsViewModel.this.plusManager, null, null, 3, null));
            List<AppsProvider.d> listMo29372a = HttpsFilteredAppsViewModel.this.appsProvider.mo29372a(false);
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel = HttpsFilteredAppsViewModel.this;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listMo29372a) {
                AppsProvider.d dVar = (AppsProvider.d) obj;
                if (zM7806a || httpsFilteredAppsViewModel.browsersManager.m37695a(dVar.getPackageName())) {
                    arrayList2.add(obj);
                }
            }
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel2 = HttpsFilteredAppsViewModel.this;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (true ^ httpsFilteredAppsViewModel2.m10614t(((AppsProvider.d) obj2).getUid())) {
                    arrayList3.add(obj2);
                }
            }
            HttpsFilteringChecker httpsFilteringChecker = HttpsFilteredAppsViewModel.this.checker;
            if (httpsFilteringChecker == null || !httpsFilteringChecker.m6542b()) {
                List<String> listMo6572a4 = HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6572a4();
                arrayList = new ArrayList();
                for (Object obj3 : arrayList3) {
                    if (listMo6572a4.contains(((AppsProvider.d) obj3).getPackageName())) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                List<String> listMo6564S8 = HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6564S8();
                arrayList = new ArrayList();
                for (Object obj4 : arrayList3) {
                    if (!listMo6564S8.contains(((AppsProvider.d) obj4).getPackageName())) {
                        arrayList.add(obj4);
                    }
                }
            }
            ArrayList arrayList4 = arrayList;
            List listM28170D0 = _Collections.m28170D0(arrayList3, arrayList4);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj5 : listM28170D0) {
                Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj5).getUid());
                Object arrayList5 = linkedHashMap.get(numValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj5);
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
            ArrayList<AppsProvider.d> arrayList6 = (ArrayList) tuples.m27665b();
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel3 = HttpsFilteredAppsViewModel.this;
            ArrayList arrayList7 = new ArrayList(map.size());
            for (Map.Entry entry2 : map.entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                List list2 = (List) entry2.getValue();
                boolean zM10603u = httpsFilteredAppsViewModel3.m10603u(iIntValue2);
                boolean zM10614t = httpsFilteredAppsViewModel3.m10614t(iIntValue2);
                if (zM7806a) {
                    z9 = true;
                } else {
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (httpsFilteredAppsViewModel3.browsersManager.m37695a(((AppsProvider.d) it.next()).getPackageName())) {
                                    z9 = true;
                                }
                            }
                        }
                    }
                    z9 = false;
                }
                arrayList7.add(new AppGroupToShow(iIntValue2, list2, zM10603u, zM10614t, z9));
            }
            HttpsFilteredAppsViewModel httpsFilteredAppsViewModel4 = HttpsFilteredAppsViewModel.this;
            ArrayList arrayList8 = new ArrayList(Iterables2.m28635x(arrayList6, 10));
            for (AppsProvider.d dVar2 : arrayList6) {
                arrayList8.add(new AppToShow(dVar2, httpsFilteredAppsViewModel4.m10603u(dVar2.getUid()), httpsFilteredAppsViewModel4.m10614t(dVar2.getUid()), zM7806a || httpsFilteredAppsViewModel4.browsersManager.m37695a(dVar2.getPackageName())));
            }
            return new DisabledAppsToFilterHttpsTraffic(arrayList4, arrayList3, arrayList7, arrayList8, !listM28170D0.isEmpty());
        }
    }

    /* JADX INFO: renamed from: S2.b$q */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {
        public q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6578i7().m35048c();
            HttpsFilteringChecker httpsFilteringChecker = HttpsFilteredAppsViewModel.this.checker;
            if (httpsFilteringChecker != null) {
                httpsFilteringChecker.m6544e(HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6549C1());
            }
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    /* JADX INFO: renamed from: S2.b$r */
    /* JADX INFO: compiled from: HttpsFilteredAppsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9085i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z9) {
            super(0);
            this.f9085i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteredAppsViewModel.this.httpsFilteringManager.mo6563R7(this.f9085i);
            HttpsFilteredAppsViewModel.this.m10605y();
        }
    }

    public HttpsFilteredAppsViewModel(Links links, AppsProvider appsProvider, PlusManager plusManager, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, BrowsersManager browsersManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.appsProvider = appsProvider;
        this.plusManager = plusManager;
        this.filteringManager = filteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.browsersManager = browsersManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("https-filtered-apps");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FunctionalityAvailableStateChanged.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(HttpsFilteringManager.a.class), false, false, true, new b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new c(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final boolean m10603u(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m10604x(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        this.singleThread.mo34931d(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m10605y() {
        boolean z9;
        boolean z10 = false;
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        HttpsFilteringState httpsFilteringStateMo6546B4 = this.httpsFilteringManager.mo6546B4();
        boolean httpsFilteringEnabled = httpsFilteringStateMo6546B4.getHttpsFilteringEnabled();
        boolean zM6683d = httpsFilteringStateMo6546B4.m6683d();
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
        ArrayList<AppsProvider.d> arrayList2 = (ArrayList) tuples.m27665b();
        ArrayList arrayList3 = new ArrayList(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            List list2 = (List) entry2.getValue();
            boolean zM10603u = m10603u(iIntValue2);
            boolean zM10614t = m10614t(iIntValue2);
            if (zM7806a) {
                z9 = true;
            } else {
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (this.browsersManager.m37695a(((AppsProvider.d) it.next()).getPackageName())) {
                                z9 = true;
                            }
                        }
                    }
                }
                z9 = false;
            }
            arrayList3.add(new AppGroupToShow(iIntValue2, list2, zM10603u, zM10614t, z9));
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        for (AppsProvider.d dVar : arrayList2) {
            arrayList4.add(new AppToShow(dVar, m10603u(dVar.getUid()), m10614t(dVar.getUid()), zM7806a || this.browsersManager.m37695a(dVar.getPackageName())));
        }
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        if (httpsFilteringEnabled && zM6683d) {
            z10 = true;
        }
        optionalHolder.m1367e(new Configuration(arrayList3, arrayList4, httpsFilteringEnabled, zM6683d, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: A */
    public final void m10606A() {
        WorkExecutor2.m34992a(this.singleThread, new q()).m35048c();
    }

    /* JADX INFO: renamed from: B */
    public final void m10607B(boolean enabled) {
        this.singleThread.mo34931d(new r(enabled));
    }

    /* JADX INFO: renamed from: n */
    public final void m10608n(Map<Integer, ? extends List<String>> apps, boolean filterHttpsTraffic) {
        Intrinsics3.m34267g(apps, "apps");
        WorkExecutor2.m34992a(this.singleThread, new i(apps, this, filterHttpsTraffic)).m35048c();
    }

    /* JADX INFO: renamed from: o */
    public final void m10609o(int uid, boolean filterHttpsTraffic) {
        this.singleThread.mo34931d(new j(uid, filterHttpsTraffic));
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m10610p() {
        WorkExecutor2.m34992a(this.singleThread, new k()).m35048c();
    }

    /* JADX INFO: renamed from: q */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m10611q() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: r */
    public final String m10612r() {
        return this.links.mo1646e0();
    }

    /* JADX INFO: renamed from: s */
    public final void m10613s() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: t */
    public final boolean m10614t(int uid) {
        HttpsFilteringChecker httpsFilteringChecker = this.checker;
        if (httpsFilteringChecker != null) {
            return httpsFilteringChecker.m6543c(uid, false, false);
        }
        f9036n.warn("Checker for 'filter HTTPS traffic' doesn't exist'");
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final void m10615v(HttpsFilteringManager.a event) {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: w */
    public final void m10616w(FunctionalityAvailableStateChanged event) {
        this.singleThread.mo34931d(new n());
    }

    /* JADX INFO: renamed from: z */
    public final DisabledAppsToFilterHttpsTraffic m10617z() {
        return (DisabledAppsToFilterHttpsTraffic) WorkExecutor2.m34992a(this.singleThread, new p()).m35048c();
    }
}
