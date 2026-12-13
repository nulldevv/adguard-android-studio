package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026C5.Holder;
import p032D1.Links;
import p050F.FilteringPermissionsBundle;
import p070H.CustomFirewallRuleBundle;
import p070H.FirewallManager;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p362i2.FirewallIconsState;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p493u1.SystemLocaleChangeReceiver;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.B, reason: use source file name */
/* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 [2\u00020\u0001:\u0005LNPRTBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020#2\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b-\u0010.J\u0013\u00101\u001a\b\u0012\u0004\u0012\u0002000/¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d03¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u00162\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020#\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010=\u001a\u00020\u001dH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010F\u001a\u00020E*\u0002002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020C03H\u0002¢\u0006\u0004\bF\u0010GJ'\u0010H\u001a\u00020\u001d*\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020C032\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR#\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0W0V8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010aR$\u0010g\u001a\u0012\u0012\u0004\u0012\u00020d0cj\b\u0012\u0004\u0012\u00020d`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010f¨\u0006h"}, m34209d2 = {"LI2/B;", "LM5/a;", "Lh/d;", "appsProvider", "LH/x;", "firewallManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LQ0/a;", "processManager", "Lm3/e;", "bus", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lh/d;LH/x;Lcom/adguard/android/management/filtering/a;LQ0/a;Lm3/e;LD1/h;LJ3/t;Lm3/N;)V", "Lu1/f$b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "p", "(Lu1/f$b;)V", "onCleared", "()V", "A", "r", "", "w", "()Z", "enabled", "z", "(Z)V", "", "uid", "q", "(I)V", "j", "LH/u;", "x", "(I)LH/u;", "rule", "", IntegerTokenConverter.CONVERTER_KEY, "(ILH/u;)Ljava/lang/Object;", "", "Lh/d$d;", "v", "()Ljava/util/List;", "", "u", "()Ljava/util/Map;", "LH/x$a;", "o", "(LH/x$a;)V", "", "openedGroupUids", "s", "(Ljava/util/Set;)V", "opened", "y", "(IZ)V", "LI2/B$c;", "k", "(I)LI2/B$c;", "LF/a;", "filteringPermissions", "LI2/B$g;", "m", "(Lh/d$d;Ljava/util/Map;)LI2/B$g;", "n", "(Ljava/util/Map;I)Z", "b", "Lh/d;", "c", "LH/x;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "e", "LQ0/a;", "f", "Lm3/e;", "g", "LD1/h;", "Lg5/l;", "LC5/a;", "LI2/B$f;", "h", "Lg5/l;", "l", "()Lg5/l;", "appsLiveData", "LC5/a;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallAppRulesViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<Holder<Configuration>> appsLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Holder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.B$a */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FirewallManager.a, Unit> {
        public a(Object obj) {
            super(1, obj, FirewallAppRulesViewModel.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/firewall/FirewallManager$AppsListChangeHandledForAppRulesEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4679b(FirewallManager.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FirewallAppRulesViewModel) this.receiver).m4669o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FirewallManager.a aVar) {
            m4679b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.B$b */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public b(Object obj) {
            super(1, obj, FirewallAppRulesViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4680b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FirewallAppRulesViewModel) this.receiver).m4660p(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m4680b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.B$c, reason: from toString */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"LI2/B$c;", "", "", "uid", "", "Lh/d$d;", "apps", "LI2/B$g;", "firewallAppSettings", "", "opened", "<init>", "(ILjava/util/List;LI2/B$g;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "LI2/B$g;", "()LI2/B$g;", "Z", "()Z", "e", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppsProvider.d> apps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final FirewallAppSettings firewallAppSettings;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean opened;

        public AppGroupToShow(int i10, List<AppsProvider.d> apps, FirewallAppSettings firewallAppSettings, boolean z9) {
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(firewallAppSettings, "firewallAppSettings");
            this.uid = i10;
            this.apps = apps;
            this.firewallAppSettings = firewallAppSettings;
            this.opened = z9;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppsProvider.d> m4681a() {
            return this.apps;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FirewallAppSettings getFirewallAppSettings() {
            return this.firewallAppSettings;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getOpened() {
            return this.opened;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: e */
        public final void m4685e(boolean z9) {
            this.opened = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppGroupToShow)) {
                return false;
            }
            AppGroupToShow appGroupToShow = (AppGroupToShow) other;
            return this.uid == appGroupToShow.uid && Intrinsics3.m34262b(this.apps, appGroupToShow.apps) && Intrinsics3.m34262b(this.firewallAppSettings, appGroupToShow.firewallAppSettings) && this.opened == appGroupToShow.opened;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.uid) * 31) + this.apps.hashCode()) * 31) + this.firewallAppSettings.hashCode()) * 31) + Boolean.hashCode(this.opened);
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", apps=" + this.apps + ", firewallAppSettings=" + this.firewallAppSettings + ", opened=" + this.opened + ")";
        }
    }

    /* JADX INFO: renamed from: I2.B$d, reason: from toString */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/B$d;", "", "Lh/d$d;", "app", "LI2/B$g;", "firewallAppSettings", "<init>", "(Lh/d$d;LI2/B$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lh/d$d;", "()Lh/d$d;", "b", "LI2/B$g;", "()LI2/B$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final AppsProvider.d app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final FirewallAppSettings firewallAppSettings;

        public AppToShow(AppsProvider.d app, FirewallAppSettings firewallAppSettings) {
            Intrinsics3.m34267g(app, "app");
            Intrinsics3.m34267g(firewallAppSettings, "firewallAppSettings");
            this.app = app;
            this.firewallAppSettings = firewallAppSettings;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppsProvider.d getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FirewallAppSettings getFirewallAppSettings() {
            return this.firewallAppSettings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppToShow)) {
                return false;
            }
            AppToShow appToShow = (AppToShow) other;
            return Intrinsics3.m34262b(this.app, appToShow.app) && Intrinsics3.m34262b(this.firewallAppSettings, appToShow.firewallAppSettings);
        }

        public int hashCode() {
            return (this.app.hashCode() * 31) + this.firewallAppSettings.hashCode();
        }

        public String toString() {
            return "AppToShow(app=" + this.app + ", firewallAppSettings=" + this.firewallAppSettings + ")";
        }
    }

    /* JADX INFO: renamed from: I2.B$f, reason: from toString */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010Jb\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b$\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010\u0014¨\u0006*"}, m34209d2 = {"LI2/B$f;", "", "", "customFirewallRulesEnabled", "", "LI2/B$c;", "appGroups", "LI2/B$d;", "apps", "firewallProtectionEnabled", "usageAccessGiven", "LX4/a;", "colorStrategy", "", "privacyUrl", "<init>", "(ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;)V", "a", "(ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;)LI2/B$f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "f", "()Z", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "g", "e", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "Ljava/lang/String;", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean customFirewallRulesEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<AppToShow> apps;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean firewallProtectionEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean usageAccessGiven;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        public Configuration(boolean z9, List<AppGroupToShow> appGroups, List<AppToShow> apps, boolean z10, boolean z11, ColorStrategy colorStrategy, String privacyUrl) {
            Intrinsics3.m34267g(appGroups, "appGroups");
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            this.customFirewallRulesEnabled = z9;
            this.appGroups = appGroups;
            this.apps = apps;
            this.firewallProtectionEnabled = z10;
            this.usageAccessGiven = z11;
            this.colorStrategy = colorStrategy;
            this.privacyUrl = privacyUrl;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Configuration m4688b(Configuration configuration, boolean z9, List list, List list2, boolean z10, boolean z11, ColorStrategy colorStrategy, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z9 = configuration.customFirewallRulesEnabled;
            }
            if ((i10 & 2) != 0) {
                list = configuration.appGroups;
            }
            List list3 = list;
            if ((i10 & 4) != 0) {
                list2 = configuration.apps;
            }
            List list4 = list2;
            if ((i10 & 8) != 0) {
                z10 = configuration.firewallProtectionEnabled;
            }
            boolean z12 = z10;
            if ((i10 & 16) != 0) {
                z11 = configuration.usageAccessGiven;
            }
            boolean z13 = z11;
            if ((i10 & 32) != 0) {
                colorStrategy = configuration.colorStrategy;
            }
            ColorStrategy colorStrategy2 = colorStrategy;
            if ((i10 & 64) != 0) {
                str = configuration.privacyUrl;
            }
            return configuration.m4689a(z9, list3, list4, z12, z13, colorStrategy2, str);
        }

        /* JADX INFO: renamed from: a */
        public final Configuration m4689a(boolean customFirewallRulesEnabled, List<AppGroupToShow> appGroups, List<AppToShow> apps, boolean firewallProtectionEnabled, boolean usageAccessGiven, ColorStrategy colorStrategy, String privacyUrl) {
            Intrinsics3.m34267g(appGroups, "appGroups");
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            return new Configuration(customFirewallRulesEnabled, appGroups, apps, firewallProtectionEnabled, usageAccessGiven, colorStrategy, privacyUrl);
        }

        /* JADX INFO: renamed from: c */
        public final List<AppGroupToShow> m4690c() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: d */
        public final List<AppToShow> m4691d() {
            return this.apps;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.customFirewallRulesEnabled == configuration.customFirewallRulesEnabled && Intrinsics3.m34262b(this.appGroups, configuration.appGroups) && Intrinsics3.m34262b(this.apps, configuration.apps) && this.firewallProtectionEnabled == configuration.firewallProtectionEnabled && this.usageAccessGiven == configuration.usageAccessGiven && this.colorStrategy == configuration.colorStrategy && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getCustomFirewallRulesEnabled() {
            return this.customFirewallRulesEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getFirewallProtectionEnabled() {
            return this.firewallProtectionEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        public int hashCode() {
            return (((((((((((Boolean.hashCode(this.customFirewallRulesEnabled) * 31) + this.appGroups.hashCode()) * 31) + this.apps.hashCode()) * 31) + Boolean.hashCode(this.firewallProtectionEnabled)) * 31) + Boolean.hashCode(this.usageAccessGiven)) * 31) + this.colorStrategy.hashCode()) * 31) + this.privacyUrl.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getUsageAccessGiven() {
            return this.usageAccessGiven;
        }

        public String toString() {
            return "Configuration(customFirewallRulesEnabled=" + this.customFirewallRulesEnabled + ", appGroups=" + this.appGroups + ", apps=" + this.apps + ", firewallProtectionEnabled=" + this.firewallProtectionEnabled + ", usageAccessGiven=" + this.usageAccessGiven + ", colorStrategy=" + this.colorStrategy + ", privacyUrl=" + this.privacyUrl + ")";
        }
    }

    /* JADX INFO: renamed from: I2.B$g, reason: from toString */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0015\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, m34209d2 = {"LI2/B$g;", "", "", "trafficFilteringAllowed", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(ZLi2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "f", "()Z", "b", "Li2/j;", DateTokenConverter.CONVERTER_KEY, "()Li2/j;", "c", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FirewallAppSettings {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean trafficFilteringAllowed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForWifiInternetAccessState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForCellularInternetAccessState;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForRoamingInternetState;

        public FirewallAppSettings(boolean z9, FirewallIconsState iconForWifiInternetAccessState, FirewallIconsState iconForCellularInternetAccessState, FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForRoamingInternetState) {
            Intrinsics3.m34267g(iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
            Intrinsics3.m34267g(iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
            Intrinsics3.m34267g(iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForRoamingInternetState, "iconForRoamingInternetState");
            this.trafficFilteringAllowed = z9;
            this.iconForWifiInternetAccessState = iconForWifiInternetAccessState;
            this.iconForCellularInternetAccessState = iconForCellularInternetAccessState;
            this.iconForWifiInternetAccessWhenScreenTurnedOffState = iconForWifiInternetAccessWhenScreenTurnedOffState;
            this.iconForCellularInternetAccessWhenScreenTurnedOffState = iconForCellularInternetAccessWhenScreenTurnedOffState;
            this.iconForRoamingInternetState = iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessState() {
            return this.iconForCellularInternetAccessState;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessWhenScreenTurnedOffState() {
            return this.iconForCellularInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final FirewallIconsState getIconForRoamingInternetState() {
            return this.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessState() {
            return this.iconForWifiInternetAccessState;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessWhenScreenTurnedOffState() {
            return this.iconForWifiInternetAccessWhenScreenTurnedOffState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirewallAppSettings)) {
                return false;
            }
            FirewallAppSettings firewallAppSettings = (FirewallAppSettings) other;
            return this.trafficFilteringAllowed == firewallAppSettings.trafficFilteringAllowed && this.iconForWifiInternetAccessState == firewallAppSettings.iconForWifiInternetAccessState && this.iconForCellularInternetAccessState == firewallAppSettings.iconForCellularInternetAccessState && this.iconForWifiInternetAccessWhenScreenTurnedOffState == firewallAppSettings.iconForWifiInternetAccessWhenScreenTurnedOffState && this.iconForCellularInternetAccessWhenScreenTurnedOffState == firewallAppSettings.iconForCellularInternetAccessWhenScreenTurnedOffState && this.iconForRoamingInternetState == firewallAppSettings.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getTrafficFilteringAllowed() {
            return this.trafficFilteringAllowed;
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.trafficFilteringAllowed) * 31) + this.iconForWifiInternetAccessState.hashCode()) * 31) + this.iconForCellularInternetAccessState.hashCode()) * 31) + this.iconForWifiInternetAccessWhenScreenTurnedOffState.hashCode()) * 31) + this.iconForCellularInternetAccessWhenScreenTurnedOffState.hashCode()) * 31) + this.iconForRoamingInternetState.hashCode();
        }

        public String toString() {
            return "FirewallAppSettings(trafficFilteringAllowed=" + this.trafficFilteringAllowed + ", iconForWifiInternetAccessState=" + this.iconForWifiInternetAccessState + ", iconForCellularInternetAccessState=" + this.iconForCellularInternetAccessState + ", iconForWifiInternetAccessWhenScreenTurnedOffState=" + this.iconForWifiInternetAccessWhenScreenTurnedOffState + ", iconForCellularInternetAccessWhenScreenTurnedOffState=" + this.iconForCellularInternetAccessWhenScreenTurnedOffState + ", iconForRoamingInternetState=" + this.iconForRoamingInternetState + ")";
        }
    }

    /* JADX INFO: renamed from: I2.B$h */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3534i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10) {
            super(0);
            this.f3534i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallAppRulesViewModel.this.m4677y(this.f3534i, false);
            FirewallAppRulesViewModel.m4661t(FirewallAppRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: I2.B$i */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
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
            FirewallAppRulesViewModel.m4661t(FirewallAppRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: I2.B$j */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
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
            List<AppGroupToShow> listM4690c = ((Configuration) FirewallAppRulesViewModel.this.configurationHolder.m1361a()).m4690c();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM4690c) {
                if (((AppGroupToShow) obj).getOpened()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((AppGroupToShow) it.next()).getUid()));
            }
            Set setM28202d1 = _Collections.m28202d1(arrayList2);
            FirewallAppRulesViewModel.this.configurationHolder.m1362b(Configuration.m4688b((Configuration) FirewallAppRulesViewModel.this.configurationHolder.m1361a(), false, Collections4.m28624m(), Collections4.m28624m(), false, false, null, null, 121, null));
            FirewallAppRulesViewModel.this.m4666l().postValue(FirewallAppRulesViewModel.this.configurationHolder);
            FirewallAppRulesViewModel.this.m4672s(setM28202d1);
        }
    }

    /* JADX INFO: renamed from: I2.B$k */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3538i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10) {
            super(0);
            this.f3538i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallAppRulesViewModel.this.m4677y(this.f3538i, true);
            FirewallAppRulesViewModel.m4661t(FirewallAppRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: I2.B$l */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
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
            FirewallAppRulesViewModel.m4661t(FirewallAppRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: I2.B$m */
    /* JADX INFO: compiled from: FirewallAppRulesViewModel.kt */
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
            FirewallAppRulesViewModel.this.firewallManager.setEnabled(true);
            FirewallAppRulesViewModel.m4661t(FirewallAppRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirewallAppRulesViewModel(AppsProvider appsProvider, FirewallManager firewallManager, FilteringManager filteringManager, ProcessManager processManager, Bus bus, Links links, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.appsProvider = appsProvider;
        this.firewallManager = firewallManager;
        this.filteringManager = filteringManager;
        this.processManager = processManager;
        this.bus = bus;
        this.links = links;
        this.appsLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new Holder<>(new Configuration(firewallManager.mo4106Y2(), Collections4.m28624m(), Collections4.m28624m(), firewallManager.mo4088G2(), processManager.mo10118b(), ViewColorStrategyExtensions.m13529j(processManager.mo10118b() && firewallManager.mo4088G2() && firewallManager.mo4106Y2()), links.mo1656m("firewall_app_rules_view_model")));
        this.singleThread = threading.mo34954b("firewall_app_rules_view_model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FirewallManager.a.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new b(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m4660p(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        this.singleThread.mo34931d(new j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m4661t(FirewallAppRulesViewModel firewallAppRulesViewModel, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            set = null;
        }
        firewallAppRulesViewModel.m4672s(set);
    }

    /* JADX INFO: renamed from: A */
    public final void m4662A() {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: i */
    public final Object m4663i(int uid, CustomFirewallRuleBundle rule) {
        Intrinsics3.m34267g(rule, "rule");
        return this.firewallManager.mo4123y6(uid, rule);
    }

    /* JADX INFO: renamed from: j */
    public final void m4664j(int uid) {
        this.singleThread.mo34931d(new h(uid));
    }

    /* JADX INFO: renamed from: k */
    public final AppGroupToShow m4665k(int uid) {
        Object next;
        Iterator<T> it = this.configurationHolder.m1361a().m4690c().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((AppGroupToShow) next).getUid() == uid) {
                return (AppGroupToShow) next;
            }
        }
        next = null;
        return (AppGroupToShow) next;
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<Holder<Configuration>> m4666l() {
        return this.appsLiveData;
    }

    /* JADX INFO: renamed from: m */
    public final FirewallAppSettings m4667m(AppsProvider.d dVar, Map<Integer, FilteringPermissionsBundle> map) {
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zM4668n = m4668n(map, dVar.getUid());
        boolean z9 = zMo10118b && zMo4088G2 && zMo4106Y2 && zM4668n;
        FirewallIconsState.Companion companion = FirewallIconsState.INSTANCE;
        return new FirewallAppSettings(zM4668n, companion.m29790a(z9, this.firewallManager.mo4090J8(dVar.getUid())), companion.m29790a(z9, this.firewallManager.mo4093N4(dVar.getUid())), companion.m29790a(z9, this.firewallManager.mo4114gb(dVar.getUid())), companion.m29790a(z9, this.firewallManager.mo4098R6(dVar.getUid())), companion.m29790a(z9, this.firewallManager.mo4107Z4(dVar.getUid())));
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4668n(Map<Integer, FilteringPermissionsBundle> map, int i10) {
        FilteringPermissionsBundle filteringPermissionsBundle = map.get(Integer.valueOf(i10));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final void m4669o(FirewallManager.a event) {
        this.singleThread.mo34931d(new i());
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m4670q(int uid) {
        this.singleThread.mo34931d(new k(uid));
    }

    /* JADX INFO: renamed from: r */
    public final void m4671r() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: s */
    public final void m4672s(Set<Integer> openedGroupUids) {
        boolean opened;
        Configuration configurationM1361a;
        boolean z9 = false;
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        HashSet hashSetM28190X0 = _Collections.m28190X0(this.firewallManager.mo4126z8().keySet());
        Map<Integer, FilteringPermissionsBundle> mapMo16469C1 = this.filteringManager.mo16469C1();
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
        Holder<Configuration> value = this.appsLiveData.getValue();
        if (value != null && (configurationM1361a = value.m1361a()) != null && !configurationM1361a.getUsageAccessGiven() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.CustomFirewallRulesScreen);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listMo29372a) {
            if (hashSetM28190X0.contains(Integer.valueOf(((AppsProvider.d) obj).getUid()))) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj2).getUid());
            Object arrayList4 = linkedHashMap.get(numValueOf);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (List list : linkedHashMap.values()) {
            AppsProvider.d dVar = (AppsProvider.d) _Collections.m28216n0(list);
            if (dVar != null) {
                if (list.size() > 1) {
                    int uid = dVar.getUid();
                    FirewallAppSettings firewallAppSettingsM4667m = m4667m(dVar, mapMo16469C1);
                    int uid2 = dVar.getUid();
                    if (openedGroupUids != null) {
                        opened = openedGroupUids.contains(Integer.valueOf(uid2));
                    } else {
                        AppGroupToShow appGroupToShowM4665k = m4665k(uid2);
                        opened = appGroupToShowM4665k != null ? appGroupToShowM4665k.getOpened() : false;
                    }
                    arrayList.add(new AppGroupToShow(uid, list, firewallAppSettingsM4667m, opened));
                } else {
                    arrayList2.add(new AppToShow(dVar, m4667m(dVar, mapMo16469C1)));
                }
            }
        }
        Holder<Configuration> holder = this.configurationHolder;
        if (zMo10118b && zMo4088G2 && zMo4106Y2) {
            z9 = true;
        }
        holder.m1362b(new Configuration(zMo4106Y2, arrayList, arrayList2, zMo4088G2, zMo10118b, ViewColorStrategyExtensions.m13529j(z9), this.links.mo1656m("firewall_app_rules_view_model")));
        this.appsLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: u */
    public final Map<Integer, Boolean> m4673u() {
        Map<Integer, FilteringPermissionsBundle> mapMo16469C1 = this.filteringManager.mo16469C1();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(mapMo16469C1.size()));
        Iterator<T> it = mapMo16469C1.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(((FilteringPermissionsBundle) entry.getValue()).m3062j()));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: v */
    public final List<AppsProvider.d> m4674v() {
        HashSet hashSetM28190X0 = _Collections.m28190X0(this.firewallManager.mo4126z8().keySet());
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo29372a) {
            if (!hashSetM28190X0.contains(Integer.valueOf(((AppsProvider.d) obj).getUid()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4675w() {
        Configuration configurationM1361a;
        Configuration configurationM1361a2 = this.configurationHolder.m1361a();
        boolean z9 = false;
        if (configurationM1361a2.m4690c().isEmpty() && configurationM1361a2.m4691d().isEmpty()) {
            return false;
        }
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
        Holder<Configuration> value = this.appsLiveData.getValue();
        if (value != null && (configurationM1361a = value.m1361a()) != null && !configurationM1361a.getUsageAccessGiven() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.CustomFirewallRulesScreen);
        }
        Holder<Configuration> holder = this.configurationHolder;
        List listM28624m = Collections4.m28624m();
        List listM28624m2 = Collections4.m28624m();
        if (zMo10118b && zMo4088G2 && zMo4106Y2) {
            z9 = true;
        }
        holder.m1362b(new Configuration(zMo4106Y2, listM28624m, listM28624m2, zMo4088G2, zMo10118b, ViewColorStrategyExtensions.m13529j(z9), this.links.mo1656m("firewall_app_rules_view_model")));
        this.appsLiveData.postValue(this.configurationHolder);
        this.firewallManager.mo4104V9();
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final CustomFirewallRuleBundle m4676x(int uid) {
        return this.firewallManager.mo4116l5(uid);
    }

    /* JADX INFO: renamed from: y */
    public final void m4677y(int uid, boolean opened) {
        AppGroupToShow appGroupToShowM4665k = m4665k(uid);
        if (appGroupToShowM4665k == null) {
            return;
        }
        appGroupToShowM4665k.m4685e(opened);
    }

    /* JADX INFO: renamed from: z */
    public final void m4678z(boolean enabled) {
        this.firewallManager.mo4122ua(enabled);
        m4671r();
    }
}
