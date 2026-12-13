package p251b2;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p027D.FilteringPermissionsBundle;
import p263c4.RealTimeLiveData;
import p319h.AppsProvider;
import p361l1.SystemLocaleChangeReceiver;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Collections;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.e, reason: use source file name */
/* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0003\"$(B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0'0&8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00100R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00105¨\u00067"}, m19802d2 = {"Lb2/e;", "Landroidx/lifecycle/ViewModel;", "Lh/d;", "appsProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lh/d;Lcom/adguard/android/management/filtering/a;Lp2/e;Lp2/M;)V", "Lm6/E;", "onCleared", "()V", IntegerTokenConverter.CONVERTER_KEY, "", "uid", "", "enabled", "k", "(IZ)V", "j", "Ll1/f$b;", NotificationCompat.CATEGORY_EVENT, "h", "(Ll1/f$b;)V", "g", "(I)Z", "Lb2/e$d;", "e", "()Lb2/e$d;", "a", "Lh/d;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "Lp2/e;", "Lc4/h;", "Ly4/b;", DateTokenConverter.CONVERTER_KEY, "Lc4/h;", "f", "()Lc4/h;", "configurationLiveData", "Ly4/b;", "configurationHolder", "Lp2/K;", "Lp2/K;", "singleThread", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAppsManagementViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b2.e$a */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, TvAppsManagementViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m9775t(systemLocaleChangedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9775t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvAppsManagementViewModel) this.receiver).m9771h(p9);
        }
    }

    /* JADX INFO: renamed from: b2.e$b, reason: from toString */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"Lb2/e$b;", "", "", "uid", "", "Lh/d$d;", "apps", "", "trafficRoutingEnabled", "<init>", "(ILjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "Ljava/util/List;", "()Ljava/util/List;", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> apps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        public AppGroupToShow(int i9, List<AppsProvider.d> apps, boolean z9) {
            Intrinsics.m19859f(apps, "apps");
            this.uid = i9;
            this.apps = apps;
            this.trafficRoutingEnabled = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m9776a() {
            return this.apps;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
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
            return this.uid == appGroupToShow.uid && Intrinsics.m19854a(this.apps, appGroupToShow.apps) && this.trafficRoutingEnabled == appGroupToShow.trafficRoutingEnabled;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.uid) * 31) + this.apps.hashCode()) * 31) + Boolean.hashCode(this.trafficRoutingEnabled);
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", apps=" + this.apps + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: b2.e$c, reason: from toString */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Lb2/e$c;", "", "Lh/d$d;", "app", "", "trafficRoutingEnabled", "<init>", "(Lh/d$d;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/d$d;", "()Lh/d$d;", "b", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AppsProvider.d app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        public AppToShow(AppsProvider.d app, boolean z9) {
            Intrinsics.m19859f(app, "app");
            this.app = app;
            this.trafficRoutingEnabled = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppsProvider.d getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppToShow)) {
                return false;
            }
            AppToShow appToShow = (AppToShow) other;
            return Intrinsics.m19854a(this.app, appToShow.app) && this.trafficRoutingEnabled == appToShow.trafficRoutingEnabled;
        }

        public int hashCode() {
            return (this.app.hashCode() * 31) + Boolean.hashCode(this.trafficRoutingEnabled);
        }

        public String toString() {
            return "AppToShow(app=" + this.app + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: b2.e$d, reason: from toString */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lb2/e$d;", "", "", "Lb2/e$b;", "appGroups", "Lb2/e$c;", "apps", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppToShow> apps;

        public Configuration(List<AppGroupToShow> appGroups, List<AppToShow> apps) {
            Intrinsics.m19859f(appGroups, "appGroups");
            Intrinsics.m19859f(apps, "apps");
            this.appGroups = appGroups;
            this.apps = apps;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppGroupToShow> m9781a() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppToShow> m9782b() {
            return this.apps;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.m19854a(this.appGroups, configuration.appGroups) && Intrinsics.m19854a(this.apps, configuration.apps);
        }

        public int hashCode() {
            return (this.appGroups.hashCode() * 31) + this.apps.hashCode();
        }

        public String toString() {
            return "Configuration(appGroups=" + this.appGroups + ", apps=" + this.apps + ")";
        }
    }

    /* JADX INFO: renamed from: b2.e$e */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAppsManagementViewModel.this.configurationHolder.m26198c();
            TvAppsManagementViewModel.this.m9769f().postValue(TvAppsManagementViewModel.this.configurationHolder);
            TvAppsManagementViewModel.this.m9773j();
        }
    }

    /* JADX INFO: renamed from: b2.e$f */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAppsManagementViewModel.this.m9773j();
        }
    }

    /* JADX INFO: renamed from: b2.e$g */
    /* JADX INFO: compiled from: TvAppsManagementViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f8002i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f8003j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i9, boolean z9) {
            super(0);
            this.f8002i = i9;
            this.f8003j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAppsManagementViewModel.this.filteringManager.mo10478L0(this.f8002i, this.f8003j).m23065c();
            TvAppsManagementViewModel.this.m9773j();
        }
    }

    public TvAppsManagementViewModel(AppsProvider appsProvider, FilteringManager filteringManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.appsProvider = appsProvider;
        this.filteringManager = filteringManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-apps-management-vm");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new a(this)));
    }

    /* JADX INFO: renamed from: e */
    public final Configuration m9768e() {
        List<AppsProvider.d> listMo15267a = this.appsProvider.mo15267a(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listMo15267a) {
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
                ((Map) tuples.m21610c()).put(Integer.valueOf(iIntValue), list);
            } else if (list.size() == 1) {
                ((ArrayList) tuples.m21611d()).add(_Collections.m21923m0(list));
            }
        }
        HashMap map = (HashMap) tuples.m21608a();
        ArrayList<AppsProvider.d> arrayList2 = (ArrayList) tuples.m21609b();
        ArrayList arrayList3 = new ArrayList(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            arrayList3.add(new AppGroupToShow(iIntValue2, (List) entry2.getValue(), m9770g(iIntValue2)));
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
        for (AppsProvider.d dVar : arrayList2) {
            arrayList4.add(new AppToShow(dVar, m9770g(dVar.getUid())));
        }
        return new Configuration(arrayList3, arrayList4);
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9769f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9770g(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo10491h1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m681j();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m9771h(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        this.singleThread.mo22949a(new e());
    }

    /* JADX INFO: renamed from: i */
    public final void m9772i() {
        this.singleThread.mo22949a(new f());
    }

    /* JADX INFO: renamed from: j */
    public final void m9773j() {
        this.configurationHolder.m26199d(m9768e());
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: k */
    public final void m9774k(int uid, boolean enabled) {
        this.singleThread.mo22949a(new g(uid, enabled));
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }
}
