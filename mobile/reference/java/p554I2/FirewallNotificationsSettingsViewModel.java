package p554I2;

import android.content.Context;
import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p032D1.Links;
import p050F.FilteringPermissionsBundle;
import p070H.FirewallManager;
import p070H.FirewallNotificationRule;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p337g.AppExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p367i7.Comparisons;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.MapExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.D, reason: use source file name */
/* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0005F0246BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0016J\u0015\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0019¢\u0006\u0004\b#\u0010\u001cJ\r\u0010$\u001a\u00020\u0014¢\u0006\u0004\b$\u0010\u0016J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b'\u0010&J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00109R#\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0:8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010D¨\u0006G"}, m34209d2 = {"LI2/D;", "LM5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LH/x;", "firewallManager", "Lh/d;", "appsProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LQ0/a;", "processManager", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LH/x;Lh/d;Lcom/adguard/android/management/filtering/a;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V", "Le7/E;", "m", "()V", "", "uid", "", "opened", "n", "(IZ)V", "j", "(I)Z", "l", "enabled", "q", "(Z)V", "p", "o", "k", "(I)V", "f", "LI2/D$a;", "g", "(I)LI2/D$a;", "", "", "packageNames", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/lang/String;", "b", "Landroid/content/Context;", "c", "LH/x;", DateTokenConverter.CONVERTER_KEY, "Lh/d;", "e", "Lcom/adguard/android/management/filtering/a;", "LQ0/a;", "LD1/h;", "Landroidx/lifecycle/MutableLiveData;", "LC5/b;", "LI2/D$e;", "h", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallNotificationsSettingsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.D$a, reason: from toString */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u0019\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010%R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b&\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(R\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010$\u001a\u0004\b#\u0010%\"\u0004\b)\u0010*¨\u0006+"}, m34209d2 = {"LI2/D$a;", "", "", "uid", "", Action.NAME_ATTRIBUTE, "", "packageNames", "LI2/D$b;", "appsInGroup", "", "notificationEnabled", "trafficRoutingEnabled", "LX4/a;", "colorStrategy", "opened", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;ZZLX4/a;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "h", "b", "Ljava/lang/String;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "e", "Z", "()Z", "g", "LX4/a;", "()LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> packageNames;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<AppInGroupToShow> appsInGroup;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean notificationEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public boolean opened;

        public AppGroupToShow(int i10, String name, List<String> packageNames, List<AppInGroupToShow> appsInGroup, boolean z9, boolean z10, ColorStrategy colorStrategy, boolean z11) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageNames, "packageNames");
            Intrinsics3.m34267g(appsInGroup, "appsInGroup");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.uid = i10;
            this.name = name;
            this.packageNames = packageNames;
            this.appsInGroup = appsInGroup;
            this.notificationEnabled = z9;
            this.trafficRoutingEnabled = z10;
            this.colorStrategy = colorStrategy;
            this.opened = z11;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppInGroupToShow> m4747a() {
            return this.appsInGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getNotificationEnabled() {
            return this.notificationEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getOpened() {
            return this.opened;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppGroupToShow)) {
                return false;
            }
            AppGroupToShow appGroupToShow = (AppGroupToShow) other;
            return this.uid == appGroupToShow.uid && Intrinsics3.m34262b(this.name, appGroupToShow.name) && Intrinsics3.m34262b(this.packageNames, appGroupToShow.packageNames) && Intrinsics3.m34262b(this.appsInGroup, appGroupToShow.appsInGroup) && this.notificationEnabled == appGroupToShow.notificationEnabled && this.trafficRoutingEnabled == appGroupToShow.trafficRoutingEnabled && this.colorStrategy == appGroupToShow.colorStrategy && this.opened == appGroupToShow.opened;
        }

        /* JADX INFO: renamed from: f */
        public final List<String> m4752f() {
            return this.packageNames;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.uid) * 31) + this.name.hashCode()) * 31) + this.packageNames.hashCode()) * 31) + this.appsInGroup.hashCode()) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + this.colorStrategy.hashCode()) * 31) + Boolean.hashCode(this.opened);
        }

        /* JADX INFO: renamed from: i */
        public final void m4755i(boolean z9) {
            this.opened = z9;
        }

        public String toString() {
            return "AppGroupToShow(uid=" + this.uid + ", name=" + this.name + ", packageNames=" + this.packageNames + ", appsInGroup=" + this.appsInGroup + ", notificationEnabled=" + this.notificationEnabled + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", colorStrategy=" + this.colorStrategy + ", opened=" + this.opened + ")";
        }
    }

    /* JADX INFO: renamed from: I2.D$b, reason: from toString */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/D$b;", "", "", Action.NAME_ATTRIBUTE, "packageName", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;Ljava/lang/String;LX4/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppInGroupToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public AppInGroupToShow(String name, String packageName, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.name = name;
            this.packageName = packageName;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppInGroupToShow)) {
                return false;
            }
            AppInGroupToShow appInGroupToShow = (AppInGroupToShow) other;
            return Intrinsics3.m34262b(this.name, appInGroupToShow.name) && Intrinsics3.m34262b(this.packageName, appInGroupToShow.packageName) && this.colorStrategy == appInGroupToShow.colorStrategy;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "AppInGroupToShow(name=" + this.name + ", packageName=" + this.packageName + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.D$c, reason: from toString */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m34209d2 = {"LI2/D$c;", "", "", "uid", "", Action.NAME_ATTRIBUTE, "packageName", "", "notificationEnabled", "trafficRoutingEnabled", "LX4/a;", "colorStrategy", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZZLX4/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "e", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean notificationEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public AppToShow(int i10, String name, String packageName, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.uid = i10;
            this.name = name;
            this.packageName = packageName;
            this.notificationEnabled = z9;
            this.trafficRoutingEnabled = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getNotificationEnabled() {
            return this.notificationEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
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
            return this.uid == appToShow.uid && Intrinsics3.m34262b(this.name, appToShow.name) && Intrinsics3.m34262b(this.packageName, appToShow.packageName) && this.notificationEnabled == appToShow.notificationEnabled && this.trafficRoutingEnabled == appToShow.trafficRoutingEnabled && this.colorStrategy == appToShow.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.uid) * 31) + this.name.hashCode()) * 31) + this.packageName.hashCode()) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + Boolean.hashCode(this.trafficRoutingEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "AppToShow(uid=" + this.uid + ", name=" + this.name + ", packageName=" + this.packageName + ", notificationEnabled=" + this.notificationEnabled + ", trafficRoutingEnabled=" + this.trafficRoutingEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.D$e, reason: from toString */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001f\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010\u0012R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b\u0019\u0010&¨\u0006'"}, m34209d2 = {"LI2/D$e;", "", "", "usageAccessProvided", "firewallEnabled", "notificationsEnabled", "LX4/a;", "colorStrategy", "", "privacyUrl", "", "LI2/D$c;", "apps", "LI2/D$a;", "appGroups", "<init>", "(ZZZLX4/a;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "g", "()Z", "b", DateTokenConverter.CONVERTER_KEY, "c", "e", "LX4/a;", "()LX4/a;", "Ljava/lang/String;", "f", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean usageAccessProvided;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean notificationsEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<AppToShow> apps;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final List<AppGroupToShow> appGroups;

        public Configuration(boolean z9, boolean z10, boolean z11, ColorStrategy colorStrategy, String privacyUrl, List<AppToShow> apps, List<AppGroupToShow> appGroups) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(appGroups, "appGroups");
            this.usageAccessProvided = z9;
            this.firewallEnabled = z10;
            this.notificationsEnabled = z11;
            this.colorStrategy = colorStrategy;
            this.privacyUrl = privacyUrl;
            this.apps = apps;
            this.appGroups = appGroups;
        }

        /* JADX INFO: renamed from: a */
        public final List<AppGroupToShow> m4765a() {
            return this.appGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppToShow> m4766b() {
            return this.apps;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getNotificationsEnabled() {
            return this.notificationsEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.usageAccessProvided == configuration.usageAccessProvided && this.firewallEnabled == configuration.firewallEnabled && this.notificationsEnabled == configuration.notificationsEnabled && this.colorStrategy == configuration.colorStrategy && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl) && Intrinsics3.m34262b(this.apps, configuration.apps) && Intrinsics3.m34262b(this.appGroups, configuration.appGroups);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getUsageAccessProvided() {
            return this.usageAccessProvided;
        }

        public int hashCode() {
            return (((((((((((Boolean.hashCode(this.usageAccessProvided) * 31) + Boolean.hashCode(this.firewallEnabled)) * 31) + Boolean.hashCode(this.notificationsEnabled)) * 31) + this.colorStrategy.hashCode()) * 31) + this.privacyUrl.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.appGroups.hashCode();
        }

        public String toString() {
            return "Configuration(usageAccessProvided=" + this.usageAccessProvided + ", firewallEnabled=" + this.firewallEnabled + ", notificationsEnabled=" + this.notificationsEnabled + ", colorStrategy=" + this.colorStrategy + ", privacyUrl=" + this.privacyUrl + ", apps=" + this.apps + ", appGroups=" + this.appGroups + ")";
        }
    }

    /* JADX INFO: renamed from: I2.D$f */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3613i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f3613i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsViewModel.this.m4737n(this.f3613i, false);
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX INFO: renamed from: I2.D$g */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3615i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10) {
            super(0);
            this.f3615i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsViewModel.this.m4737n(this.f3615i, true);
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX INFO: renamed from: I2.D$h */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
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
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX INFO: renamed from: I2.D$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((AppToShow) t10).getName(), ((AppToShow) t11).getName());
        }
    }

    /* JADX INFO: renamed from: I2.D$j */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((AppGroupToShow) t10).getName(), ((AppGroupToShow) t11).getName());
        }
    }

    /* JADX INFO: renamed from: I2.D$k */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "LH/z;", "<anonymous parameter 1>", "", "a", "(ILH/z;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<Integer, FirewallNotificationRule, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f3617e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10) {
            super(2);
            this.f3617e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m4772a(int i10, FirewallNotificationRule firewallNotificationRule) {
            Intrinsics3.m34267g(firewallNotificationRule, "<anonymous parameter 1>");
            return Boolean.valueOf(i10 == this.f3617e);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, FirewallNotificationRule firewallNotificationRule) {
            return m4772a(num.intValue(), firewallNotificationRule);
        }
    }

    /* JADX INFO: renamed from: I2.D$l */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "LH/z;", "<anonymous parameter 1>", "", "a", "(ILH/z;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<Integer, FirewallNotificationRule, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f3618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10) {
            super(2);
            this.f3618e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m4773a(int i10, FirewallNotificationRule firewallNotificationRule) {
            Intrinsics3.m34267g(firewallNotificationRule, "<anonymous parameter 1>");
            return Boolean.valueOf(i10 == this.f3618e);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, FirewallNotificationRule firewallNotificationRule) {
            return m4773a(num.intValue(), firewallNotificationRule);
        }
    }

    /* JADX INFO: renamed from: I2.D$m */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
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
            FirewallNotificationsSettingsViewModel.this.firewallManager.setEnabled(true);
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX INFO: renamed from: I2.D$n */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3621i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f3622j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i10, boolean z9) {
            super(0);
            this.f3621i = i10;
            this.f3622j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsViewModel.this.firewallManager.mo4092M6(this.f3621i, this.f3622j).m35048c();
            FirewallNotificationsSettingsViewModel.this.firewallManager.mo4096P7(this.f3621i);
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX INFO: renamed from: I2.D$o */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3624i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z9) {
            super(0);
            this.f3624i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsViewModel.this.firewallManager.mo4120pa(this.f3624i);
            FirewallNotificationsSettingsViewModel.this.m4736m();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirewallNotificationsSettingsViewModel(Context context, FirewallManager firewallManager, AppsProvider appsProvider, FilteringManager filteringManager, ProcessManager processManager, Links links, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.firewallManager = firewallManager;
        this.appsProvider = appsProvider;
        this.filteringManager = filteringManager;
        this.processManager = processManager;
        this.links = links;
        this.configurationLiveData = new RealTimeLiveData();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("firewall_notifications_view_model");
    }

    /* JADX INFO: renamed from: j */
    private final boolean m4735j(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m4736m() {
        Iterator<Map.Entry<Integer, List<String>>> it;
        FirewallNotificationRule firewallNotificationRule;
        FirewallNotificationRule firewallNotificationRule2;
        Configuration configurationM1363a;
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4084D2 = this.firewallManager.mo4084D2();
        Map<Integer, List<String>> mapM29385w = this.appsProvider.m29385w(false);
        Map<Integer, FirewallNotificationRule> mapMo4089H6 = this.firewallManager.mo4089H6();
        boolean zMo10118b = this.processManager.mo10118b();
        OptionalHolder<Configuration> value = this.configurationLiveData.getValue();
        if (value != null && (configurationM1363a = value.m1363a()) != null && !configurationM1363a.getUsageAccessProvided() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.NotificationsFirewallScreen);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<Integer, List<String>>> it2 = mapM29385w.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Integer, List<String>> next = it2.next();
            int iIntValue = next.getKey().intValue();
            List<String> value2 = next.getValue();
            boolean zM4735j = m4735j(iIntValue);
            if (value2.size() > 1) {
                String strM28727b = (iIntValue == 0 || iIntValue == 1000) ? AppExtensions.m28727b(iIntValue, this.context, value2) : m4741i(value2);
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(value2, 10));
                Iterator it3 = value2.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    Iterator<Map.Entry<Integer, List<String>>> it4 = it2;
                    arrayList3.add(new AppInGroupToShow(this.appsProvider.m29375m(str), str, ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4084D2 && zM4735j)));
                    it3 = it3;
                    it2 = it4;
                }
                it = it2;
                Map.Entry entryM39827a = MapExtensions.m39827a(mapMo4089H6, new k(iIntValue));
                boolean notificationEnabled = (entryM39827a == null || (firewallNotificationRule2 = (FirewallNotificationRule) entryM39827a.getValue()) == null) ? true : firewallNotificationRule2.getNotificationEnabled();
                ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4084D2 && zM4735j);
                AppGroupToShow appGroupToShowM4739g = m4739g(iIntValue);
                arrayList2.add(new AppGroupToShow(iIntValue, strM28727b, value2, arrayList3, notificationEnabled, zM4735j, colorStrategyM13529j, appGroupToShowM4739g != null ? appGroupToShowM4739g.getOpened() : false));
            } else {
                it = it2;
                String strM29375m = this.appsProvider.m29375m((String) _Collections.m28214l0(value2));
                String str2 = (String) _Collections.m28214l0(value2);
                Map.Entry entryM39827a2 = MapExtensions.m39827a(mapMo4089H6, new l(iIntValue));
                arrayList.add(new AppToShow(iIntValue, strM29375m, str2, (entryM39827a2 == null || (firewallNotificationRule = (FirewallNotificationRule) entryM39827a2.getValue()) == null) ? true : firewallNotificationRule.getNotificationEnabled(), zM4735j, ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4084D2 && zM4735j)));
            }
            it2 = it;
        }
        this.configurationHolder.m1367e(new Configuration(zMo10118b, zMo10118b && zMo4088G2, zMo4084D2, ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4084D2), this.links.mo1656m("firewall_notifications_view_model"), _Collections.m28185S0(arrayList, new i()), _Collections.m28185S0(arrayList2, new j())));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m4737n(int uid, boolean opened) {
        AppGroupToShow appGroupToShowM4739g = m4739g(uid);
        if (appGroupToShowM4739g == null) {
            return;
        }
        appGroupToShowM4739g.m4755i(opened);
    }

    /* JADX INFO: renamed from: f */
    public final void m4738f(int uid) {
        this.singleThread.mo34931d(new f(uid));
    }

    /* JADX INFO: renamed from: g */
    public final AppGroupToShow m4739g(int uid) {
        List<AppGroupToShow> listM4765a;
        Configuration configurationM1363a = this.configurationHolder.m1363a();
        Object obj = null;
        if (configurationM1363a == null || (listM4765a = configurationM1363a.m4765a()) == null) {
            return null;
        }
        for (Object obj2 : listM4765a) {
            if (((AppGroupToShow) obj2).getUid() == uid) {
                obj = obj2;
                break;
            }
        }
        return (AppGroupToShow) obj;
    }

    /* JADX INFO: renamed from: h */
    public final MutableLiveData<OptionalHolder<Configuration>> m4740h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final String m4741i(List<String> packageNames) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(packageNames, 10));
        Iterator<T> it = packageNames.iterator();
        while (it.hasNext()) {
            arrayList.add(this.appsProvider.m29375m((String) it.next()));
        }
        return _Collections.m28223u0(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m4742k(int uid) {
        this.singleThread.mo34931d(new g(uid));
    }

    /* JADX INFO: renamed from: l */
    public final void m4743l() {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: renamed from: o */
    public final void m4744o() {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: p */
    public final void m4745p(int uid, boolean enabled) {
        this.singleThread.mo34931d(new n(uid, enabled));
    }

    /* JADX INFO: renamed from: q */
    public final void m4746q(boolean enabled) {
        this.singleThread.mo34931d(new o(enabled));
    }
}
