package p554I2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p050F.FilteringPermissionsBundle;
import p081I0.OutboundProxyManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p319e3.IntegrationInfo;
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
import p415n0.IntegrationManager;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p493u1.SystemLocaleChangeReceiver;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.l, reason: use source file name */
/* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0003/13B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u0012J\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012J\u0015\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010!\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u001fJ\u0017\u0010*\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020706058\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u000207068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010=R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010@R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020C0Bj\b\u0012\u0004\u0012\u00020C`D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010E¨\u0006G"}, m34209d2 = {"LI2/l;", "Landroidx/lifecycle/ViewModel;", "Lh/d;", "appsProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LI0/d;", "outboundProxyManager", "Ln0/b;", "integrationManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Lh/d;Lcom/adguard/android/management/filtering/a;LI0/d;Ln0/b;Lm3/e;Lm3/N;)V", "Le7/E;", "p", "()V", "onCleared", "k", "", "uid", "", "processThroughOutboundProxy", "g", "(IZ)V", IntegerTokenConverter.CONVERTER_KEY, "h", "enabled", "q", "(Z)V", "LI0/d$a;", NotificationCompat.CATEGORY_EVENT, "n", "(LI0/d$a;)V", "Lu1/f$b;", "o", "(Lu1/f$b;)V", "l", "(I)Z", "r", "m", "a", "Lh/d;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LI0/d;", DateTokenConverter.CONVERTER_KEY, "Ln0/b;", "e", "Lm3/e;", "Lg5/l;", "LC5/b;", "LI2/l$e;", "f", "Lg5/l;", "j", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsOperatingThroughOutboundProxyViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.l$a */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<OutboundProxyManager.a, Unit> {
        public a(Object obj) {
            super(1, obj, AppsOperatingThroughOutboundProxyViewModel.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/outboundproxy/OutboundProxyManager$AppsListChangeHandledEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5948b(OutboundProxyManager.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsOperatingThroughOutboundProxyViewModel) this.receiver).m5944n(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OutboundProxyManager.a aVar) {
            m5948b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.l$b */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public b(Object obj) {
            super(1, obj, AppsOperatingThroughOutboundProxyViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5949b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsOperatingThroughOutboundProxyViewModel) this.receiver).m5945o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m5949b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.l$c, reason: from toString */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"LI2/l$c;", "", "", "uid", "", "Lh/d$d;", "apps", "", "trafficRoutingEnabled", "operatingThroughOutboundProxyAllowed", "<init>", "(ILjava/util/List;ZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Z", "()Z", "setOperatingThroughOutboundProxyAllowed", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> apps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean operatingThroughOutboundProxyAllowed;

        public AppGroupToShow(int i10, List<AppsProvider.d> apps, boolean z9, boolean z10) {
            Intrinsics3.m34267g(apps, "apps");
            this.uid = i10;
            this.apps = apps;
            this.trafficRoutingEnabled = z9;
            this.operatingThroughOutboundProxyAllowed = z10;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m5950a() {
            return this.apps;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getOperatingThroughOutboundProxyAllowed() {
            return this.operatingThroughOutboundProxyAllowed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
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
            return this.uid == appGroupToShow.uid && Intrinsics3.m34262b(this.apps, appGroupToShow.apps) && this.trafficRoutingEnabled == appGroupToShow.trafficRoutingEnabled && this.operatingThroughOutboundProxyAllowed == appGroupToShow.operatingThroughOutboundProxyAllowed;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.uid) * 31) + this.apps.hashCode()) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.operatingThroughOutboundProxyAllowed);
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", apps=" + this.apps + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", operatingThroughOutboundProxyAllowed=" + this.operatingThroughOutboundProxyAllowed + ")";
        }
    }

    /* JADX INFO: renamed from: I2.l$d, reason: from toString */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"LI2/l$d;", "", "Lh/d$d;", "app", "", "trafficRoutingEnabled", "operatingThroughOutboundProxyAllowed", "<init>", "(Lh/d$d;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/d$d;", "()Lh/d$d;", "b", "Z", "c", "()Z", DateTokenConverter.CONVERTER_KEY, "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AppsProvider.d app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean operatingThroughOutboundProxyAllowed;

        public AppToShow(AppsProvider.d app, boolean z9, boolean z10) {
            Intrinsics3.m34267g(app, "app");
            this.app = app;
            this.trafficRoutingEnabled = z9;
            this.operatingThroughOutboundProxyAllowed = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppsProvider.d getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getOperatingThroughOutboundProxyAllowed() {
            return this.operatingThroughOutboundProxyAllowed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: d */
        public final void m5957d(boolean z9) {
            this.operatingThroughOutboundProxyAllowed = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppToShow)) {
                return false;
            }
            AppToShow appToShow = (AppToShow) other;
            return Intrinsics3.m34262b(this.app, appToShow.app) && this.trafficRoutingEnabled == appToShow.trafficRoutingEnabled && this.operatingThroughOutboundProxyAllowed == appToShow.operatingThroughOutboundProxyAllowed;
        }

        public int hashCode() {
            return (((this.app.hashCode() * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + Boolean.hashCode(this.operatingThroughOutboundProxyAllowed);
        }

        public String toString() {
            return "AppToShow(app=" + this.app + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", operatingThroughOutboundProxyAllowed=" + this.operatingThroughOutboundProxyAllowed + ")";
        }
    }

    /* JADX INFO: renamed from: I2.l$e, reason: from toString */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u001b\u0010!¨\u0006\""}, m34209d2 = {"LI2/l$e;", "", "", "LI2/l$c;", "appGroups", "LI2/l$d;", "appsToShow", "", "outboundProxyEnabled", "integrationEnabled", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;Ljava/util/List;ZZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Z", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppToShow> appsToShow;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean outboundProxyEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean integrationEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(List<AppGroupToShow> appGroups, List<AppToShow> appsToShow, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(appGroups, "appGroups");
            Intrinsics3.m34267g(appsToShow, "appsToShow");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.appGroups = appGroups;
            this.appsToShow = appsToShow;
            this.outboundProxyEnabled = z9;
            this.integrationEnabled = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppGroupToShow> m5958a() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppToShow> m5959b() {
            return this.appsToShow;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIntegrationEnabled() {
            return this.integrationEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getOutboundProxyEnabled() {
            return this.outboundProxyEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.appGroups, configuration.appGroups) && Intrinsics3.m34262b(this.appsToShow, configuration.appsToShow) && this.outboundProxyEnabled == configuration.outboundProxyEnabled && this.integrationEnabled == configuration.integrationEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        public int hashCode() {
            return (((((((this.appGroups.hashCode() * 31) + this.appsToShow.hashCode()) * 31) + Boolean.hashCode(this.outboundProxyEnabled)) * 31) + Boolean.hashCode(this.integrationEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(appGroups=" + this.appGroups + ", appsToShow=" + this.appsToShow + ", outboundProxyEnabled=" + this.outboundProxyEnabled + ", integrationEnabled=" + this.integrationEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.l$f */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4946i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4947j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10, boolean z9) {
            super(0);
            this.f4946i = i10;
            this.f4947j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            AppsOperatingThroughOutboundProxyViewModel.this.outboundProxyManager.mo4579j9(this.f4946i, this.f4947j).m35048c();
            Configuration configuration = (Configuration) AppsOperatingThroughOutboundProxyViewModel.this.configurationHolder.m1363a();
            if (configuration != null) {
                boolean z9 = this.f4947j;
                int i10 = this.f4946i;
                Iterator<T> it = configuration.m5959b().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((AppToShow) next).getApp().getUid() != i10);
                AppToShow appToShow = (AppToShow) next;
                if (appToShow == null) {
                    return;
                }
                appToShow.m5957d(z9);
            }
        }
    }

    /* JADX INFO: renamed from: I2.l$g */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsOperatingThroughOutboundProxyViewModel.this.m5947r(false);
        }
    }

    /* JADX INFO: renamed from: I2.l$h */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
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
            AppsOperatingThroughOutboundProxyViewModel.this.m5947r(true);
        }
    }

    /* JADX INFO: renamed from: I2.l$i */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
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
            AppsOperatingThroughOutboundProxyViewModel.this.m5936p();
        }
    }

    /* JADX INFO: renamed from: I2.l$j */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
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
            AppsOperatingThroughOutboundProxyViewModel.this.m5936p();
        }
    }

    /* JADX INFO: renamed from: I2.l$k */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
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
            AppsOperatingThroughOutboundProxyViewModel.this.configurationHolder.m1366d();
            AppsOperatingThroughOutboundProxyViewModel.this.m5940j().postValue(AppsOperatingThroughOutboundProxyViewModel.this.configurationHolder);
            AppsOperatingThroughOutboundProxyViewModel.this.m5936p();
        }
    }

    /* JADX INFO: renamed from: I2.l$l */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4954i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z9) {
            super(0);
            this.f4954i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsOperatingThroughOutboundProxyViewModel.this.outboundProxyManager.mo4584s8(this.f4954i);
            AppsOperatingThroughOutboundProxyViewModel.this.m5936p();
        }
    }

    public AppsOperatingThroughOutboundProxyViewModel(AppsProvider appsProvider, FilteringManager filteringManager, OutboundProxyManager outboundProxyManager, IntegrationManager integrationManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.appsProvider = appsProvider;
        this.filteringManager = filteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.integrationManager = integrationManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("operating-through-outbound-proxy-apps");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(OutboundProxyManager.a.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new b(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m5936p() {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        boolean zMo4575f0 = this.outboundProxyManager.mo4575f0();
        boolean zM34262b = Intrinsics3.m34262b(this.integrationManager.m35323d5(), IntegrationInfo.d.f31186b);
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
            arrayList3.add(new AppGroupToShow(iIntValue2, (List) entry2.getValue(), m5943m(iIntValue2), m5942l(iIntValue2)));
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        for (AppsProvider.d dVar : arrayList2) {
            arrayList4.add(new AppToShow(dVar, m5943m(dVar.getUid()), m5942l(dVar.getUid())));
        }
        this.configurationHolder.m1367e(new Configuration(arrayList3, arrayList4, zMo4575f0, zM34262b, ViewColorStrategyExtensions.m13529j(zMo4575f0 || zM34262b)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: g */
    public final void m5937g(int uid, boolean processThroughOutboundProxy) {
        this.singleThread.mo34931d(new f(uid, processThroughOutboundProxy));
    }

    /* JADX INFO: renamed from: h */
    public final void m5938h() {
        WorkExecutor2.m34992a(this.singleThread, new g()).m35048c();
    }

    /* JADX INFO: renamed from: i */
    public final void m5939i() {
        WorkExecutor2.m34992a(this.singleThread, new h()).m35048c();
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5940j() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final void m5941k() {
        this.singleThread.mo34931d(new i());
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5942l(int uid) {
        return this.outboundProxyManager.mo4570S4(uid);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5943m(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m5944n(OutboundProxyManager.a event) {
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: o */
    public final void m5945o(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        this.singleThread.mo34931d(new k());
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m5946q(boolean enabled) {
        this.singleThread.mo34931d(new l(enabled));
    }

    /* JADX INFO: renamed from: r */
    public final void m5947r(boolean processThroughOutboundProxy) {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo29372a, 10));
        Iterator<T> it = listMo29372a.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
        }
        this.outboundProxyManager.mo4571S6(arrayList, processThroughOutboundProxy).m35048c();
        m5936p();
    }
}
