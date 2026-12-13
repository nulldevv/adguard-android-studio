package p213V2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p050F.FilteringPermissionsBundle;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p100K.IconsProvider;
import p223W2.ChartPoints;
import p288c1.ApplicationStatistics;
import p288c1.CompanyRequestsStatisticsData;
import p288c1.LongPoints3;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p367i7.Comparisons;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p409m5.Points4;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V2.e, reason: use source file name */
/* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\b3579;=?ABW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J+\u0010&\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020\u001a0#¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010CR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0D8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bG\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010N¨\u0006P"}, m34209d2 = {"LV2/e;", "Landroidx/lifecycle/ViewModel;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lj1/c;", "uiSettingsManager", "Lc1/n;", "statisticsManager", "Lh/d;", "appsProvider", "LK/a;", "iconsProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ/i;", "httpsFilteringManager", "LI0/d;", "outboundProxyManager", "LH/x;", "firewallManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lj1/c;Lc1/n;Lh/d;LK/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lm3/N;)V", "", "packageName", "Le7/E;", "m", "(Ljava/lang/String;)V", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "n", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V", "Lc1/e;", "companyStatistic", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "l", "(Lc1/e;Lkotlin/jvm/functions/Function1;)V", "selectedDatePeriod", "", "startTimeForAllRequests", "Lz7/k;", "k", "(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;", "", "uid", "LV2/e$a;", IntegerTokenConverter.CONVERTER_KEY, "(I)LV2/e$a;", "a", "Landroid/content/Context;", "b", "Lj1/c;", "c", "Lc1/n;", DateTokenConverter.CONVERTER_KEY, "Lh/d;", "e", "LK/a;", "f", "Lcom/adguard/android/management/filtering/a;", "g", "LJ/i;", "h", "LI0/d;", "LH/x;", "Lg5/l;", "LC5/b;", "LV2/e$h;", "j", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f10814n = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApplicationStatisticsViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<h>> configurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final OptionalHolder<h> configurationHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: V2.e$a, reason: from toString */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0019¨\u0006\""}, m34209d2 = {"LV2/e$a;", "", "", "blockAdsAllowed", "filterTrafficAllowed", "filterHttpsTraffic", "processThroughOutboundProxyAllowed", "wifiAccessAllowed", "cellularAccessAllowed", "wifiAccessWhenScreenIsOffAllowed", "cellularAccessWhenScreenIsOffAllowed", "roamingAccessAllowed", "<init>", "(ZZZZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "e", "c", DateTokenConverter.CONVERTER_KEY, "f", "h", "g", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppManagementSettings {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean blockAdsAllowed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean filterTrafficAllowed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean filterHttpsTraffic;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean processThroughOutboundProxyAllowed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean wifiAccessAllowed;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean cellularAccessAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean wifiAccessWhenScreenIsOffAllowed;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean cellularAccessWhenScreenIsOffAllowed;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean roamingAccessAllowed;

        public AppManagementSettings(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
            this.blockAdsAllowed = z9;
            this.filterTrafficAllowed = z10;
            this.filterHttpsTraffic = z11;
            this.processThroughOutboundProxyAllowed = z12;
            this.wifiAccessAllowed = z13;
            this.cellularAccessAllowed = z14;
            this.wifiAccessWhenScreenIsOffAllowed = z15;
            this.cellularAccessWhenScreenIsOffAllowed = z16;
            this.roamingAccessAllowed = z17;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBlockAdsAllowed() {
            return this.blockAdsAllowed;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCellularAccessAllowed() {
            return this.cellularAccessAllowed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getCellularAccessWhenScreenIsOffAllowed() {
            return this.cellularAccessWhenScreenIsOffAllowed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFilterHttpsTraffic() {
            return this.filterHttpsTraffic;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFilterTrafficAllowed() {
            return this.filterTrafficAllowed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppManagementSettings)) {
                return false;
            }
            AppManagementSettings appManagementSettings = (AppManagementSettings) other;
            return this.blockAdsAllowed == appManagementSettings.blockAdsAllowed && this.filterTrafficAllowed == appManagementSettings.filterTrafficAllowed && this.filterHttpsTraffic == appManagementSettings.filterHttpsTraffic && this.processThroughOutboundProxyAllowed == appManagementSettings.processThroughOutboundProxyAllowed && this.wifiAccessAllowed == appManagementSettings.wifiAccessAllowed && this.cellularAccessAllowed == appManagementSettings.cellularAccessAllowed && this.wifiAccessWhenScreenIsOffAllowed == appManagementSettings.wifiAccessWhenScreenIsOffAllowed && this.cellularAccessWhenScreenIsOffAllowed == appManagementSettings.cellularAccessWhenScreenIsOffAllowed && this.roamingAccessAllowed == appManagementSettings.roamingAccessAllowed;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getProcessThroughOutboundProxyAllowed() {
            return this.processThroughOutboundProxyAllowed;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getRoamingAccessAllowed() {
            return this.roamingAccessAllowed;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getWifiAccessAllowed() {
            return this.wifiAccessAllowed;
        }

        public int hashCode() {
            return (((((((((((((((Boolean.hashCode(this.blockAdsAllowed) * 31) + Boolean.hashCode(this.filterTrafficAllowed)) * 31) + Boolean.hashCode(this.filterHttpsTraffic)) * 31) + Boolean.hashCode(this.processThroughOutboundProxyAllowed)) * 31) + Boolean.hashCode(this.wifiAccessAllowed)) * 31) + Boolean.hashCode(this.cellularAccessAllowed)) * 31) + Boolean.hashCode(this.wifiAccessWhenScreenIsOffAllowed)) * 31) + Boolean.hashCode(this.cellularAccessWhenScreenIsOffAllowed)) * 31) + Boolean.hashCode(this.roamingAccessAllowed);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getWifiAccessWhenScreenIsOffAllowed() {
            return this.wifiAccessWhenScreenIsOffAllowed;
        }

        public String toString() {
            return "AppManagementSettings(blockAdsAllowed=" + this.blockAdsAllowed + ", filterTrafficAllowed=" + this.filterTrafficAllowed + ", filterHttpsTraffic=" + this.filterHttpsTraffic + ", processThroughOutboundProxyAllowed=" + this.processThroughOutboundProxyAllowed + ", wifiAccessAllowed=" + this.wifiAccessAllowed + ", cellularAccessAllowed=" + this.cellularAccessAllowed + ", wifiAccessWhenScreenIsOffAllowed=" + this.wifiAccessWhenScreenIsOffAllowed + ", cellularAccessWhenScreenIsOffAllowed=" + this.cellularAccessWhenScreenIsOffAllowed + ", roamingAccessAllowed=" + this.roamingAccessAllowed + ")";
        }
    }

    /* JADX INFO: renamed from: V2.e$b */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR+\u0010(\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R+\u0010+\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R+\u0010-\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b,\u0010'R\u0017\u00102\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b)\u00101R+\u00104\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b3\u0010'R+\u00106\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b5\u0010'R+\u00107\u001a\u0016\u0012\b\u0012\u00060 j\u0002`!\u0012\u0004\u0012\u00020\"0\u001fj\u0002`#8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b/\u0010'R'\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u001fj\u0002`88\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b$\u0010'¨\u0006:"}, m34209d2 = {"LV2/e$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "packageName", "Lh/d$d;", "selectedApp", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lz7/k;", "chartTimeRangeForRequests", "LV2/e$a;", "appManagementSettings", "LV2/e$h;", "a", "(Landroid/content/Context;Ljava/lang/String;Lh/d$d;Lcom/adguard/android/storage/DatePeriod;Lz7/k;LV2/e$a;)LV2/e$h;", "", "Lc1/e;", "k", "()Ljava/util/List;", "", "l", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "LV2/e$e;", "LV2/e$e;", DateTokenConverter.CONVERTER_KEY, "()LV2/e$e;", "bundleForRequests", "Ljava/util/HashMap;", "", "Lcom/adguard/android/ui/viewmodel/statistics/support/TimeInMs;", "Lm5/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/ChartPoints;", "b", "Ljava/util/HashMap;", "h", "()Ljava/util/HashMap;", "chartPointsForRequestsBlockedAds", "c", IntegerTokenConverter.CONVERTER_KEY, "chartPointsForRequestsBlockedTrackers", "j", "chartPointsForRequestsTotalRequests", "LV2/e$c;", "e", "LV2/e$c;", "()LV2/e$c;", "bundleForDataUsage", "f", "chartPointsForDataUsageSaved", "g", "chartPointsForDataUsageSent", "chartPointsForDataUsageReceived", "Lcom/adguard/android/ui/viewmodel/statistics/support/DomainsWithCompanyData;", "bundleForCompanyStatisticsData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests = new BundleForRequests(0, 0, 0);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedAds = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedTrackers = new HashMap<>();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsTotalRequests = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage = new BundleForDataUsage(0, 0, 0);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSaved = new HashMap<>();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSent = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageReceived = new HashMap<>();

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final HashMap<String, CompanyRequestsStatisticsData> bundleForCompanyStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: V2.e$b$a */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Long.valueOf(((CompanyRequestsStatisticsData) t11).getTotalRequests()), Long.valueOf(((CompanyRequestsStatisticsData) t10).getTotalRequests()));
            }
        }

        /* JADX INFO: renamed from: a */
        public final h m12229a(Context context, String packageName, AppsProvider.d selectedApp, DatePeriod selectedDatePeriod, PrimitiveRanges3 chartTimeRangeForRequests, AppManagementSettings appManagementSettings) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(selectedApp, "selectedApp");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(chartTimeRangeForRequests, "chartTimeRangeForRequests");
            Intrinsics3.m34267g(appManagementSettings, "appManagementSettings");
            String str = selectedApp.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            Integer numM12240l = m12240l(context, packageName);
            BundleForRequests bundleForRequests = this.bundleForRequests;
            Collection<Points4> collectionValues = this.chartPointsForRequestsBlockedAds.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            Collection<Points4> collectionValues2 = this.chartPointsForRequestsBlockedTrackers.values();
            Intrinsics3.m34266f(collectionValues2, "<get-values>(...)");
            Collection<Points4> collectionValues3 = this.chartPointsForRequestsTotalRequests.values();
            Intrinsics3.m34266f(collectionValues3, "<get-values>(...)");
            BundleForRequestsCharts bundleForRequestsCharts = new BundleForRequestsCharts(collectionValues, collectionValues2, collectionValues3, chartTimeRangeForRequests);
            BundleForDataUsage bundleForDataUsage = this.bundleForDataUsage;
            Collection<Points4> collectionValues4 = this.chartPointsForDataUsageSaved.values();
            Intrinsics3.m34266f(collectionValues4, "<get-values>(...)");
            Collection<Points4> collectionValues5 = this.chartPointsForDataUsageSent.values();
            Intrinsics3.m34266f(collectionValues5, "<get-values>(...)");
            Collection<Points4> collectionValues6 = this.chartPointsForDataUsageReceived.values();
            Intrinsics3.m34266f(collectionValues6, "<get-values>(...)");
            return new h(packageName, str, numM12240l, null, selectedDatePeriod, bundleForRequests, bundleForRequestsCharts, bundleForDataUsage, new BundleForDataUsageCharts(collectionValues4, collectionValues5, collectionValues6, chartTimeRangeForRequests), m12239k(), this.bundleForCompanyStatisticsData.size() > 3, appManagementSettings);
        }

        /* JADX INFO: renamed from: b */
        public final HashMap<String, CompanyRequestsStatisticsData> m12230b() {
            return this.bundleForCompanyStatisticsData;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: e */
        public final HashMap<Long, Points4> m12233e() {
            return this.chartPointsForDataUsageReceived;
        }

        /* JADX INFO: renamed from: f */
        public final HashMap<Long, Points4> m12234f() {
            return this.chartPointsForDataUsageSaved;
        }

        /* JADX INFO: renamed from: g */
        public final HashMap<Long, Points4> m12235g() {
            return this.chartPointsForDataUsageSent;
        }

        /* JADX INFO: renamed from: h */
        public final HashMap<Long, Points4> m12236h() {
            return this.chartPointsForRequestsBlockedAds;
        }

        /* JADX INFO: renamed from: i */
        public final HashMap<Long, Points4> m12237i() {
            return this.chartPointsForRequestsBlockedTrackers;
        }

        /* JADX INFO: renamed from: j */
        public final HashMap<Long, Points4> m12238j() {
            return this.chartPointsForRequestsTotalRequests;
        }

        /* JADX INFO: renamed from: k */
        public final List<CompanyRequestsStatisticsData> m12239k() {
            HashMap<String, CompanyRequestsStatisticsData> map = this.bundleForCompanyStatisticsData;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<String, CompanyRequestsStatisticsData>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            return _Collections.m28187U0(_Collections.m28185S0(arrayList, new a()), 3);
        }

        /* JADX INFO: renamed from: l */
        public final Integer m12240l(Context context, String packageName) {
            PackageInfo packageInfo;
            ApplicationInfo applicationInfo;
            Logger2 logger2 = ApplicationStatisticsViewModel.f10814n;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            } catch (Throwable th) {
                logger2.error("Failed to get package info for package name: " + packageName, th);
                packageInfo = null;
            }
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                return null;
            }
            return Integer.valueOf(applicationInfo.uid);
        }
    }

    /* JADX INFO: renamed from: V2.e$c, reason: from toString */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LV2/e$c;", "", "", "saved", "received", "sent", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "e", "(J)V", DateTokenConverter.CONVERTER_KEY, "c", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long saved;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long received;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long sent;

        public BundleForDataUsage(long j10, long j11, long j12) {
            this.saved = j10;
            this.received = j11;
            this.sent = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        /* JADX INFO: renamed from: d */
        public final void m12244d(long j10) {
            this.received = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12245e(long j10) {
            this.saved = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsage)) {
                return false;
            }
            BundleForDataUsage bundleForDataUsage = (BundleForDataUsage) other;
            return this.saved == bundleForDataUsage.saved && this.received == bundleForDataUsage.received && this.sent == bundleForDataUsage.sent;
        }

        /* JADX INFO: renamed from: f */
        public final void m12246f(long j10) {
            this.sent = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.saved) * 31) + Long.hashCode(this.received)) * 31) + Long.hashCode(this.sent);
        }

        public String toString() {
            return "BundleForDataUsage(saved=" + this.saved + ", received=" + this.received + ", sent=" + this.sent + ")";
        }
    }

    /* JADX INFO: renamed from: V2.e$d, reason: from toString */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/e$d;", "", "", "Lm5/k;", "savedPoints", "uploadedPoints", "downloadedPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsageCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> savedPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> uploadedPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> downloadedPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForDataUsageCharts(Collection<Points4> savedPoints, Collection<Points4> uploadedPoints, Collection<Points4> downloadedPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(savedPoints, "savedPoints");
            Intrinsics3.m34267g(uploadedPoints, "uploadedPoints");
            Intrinsics3.m34267g(downloadedPoints, "downloadedPoints");
            Intrinsics3.m34267g(range, "range");
            this.savedPoints = savedPoints;
            this.uploadedPoints = uploadedPoints;
            this.downloadedPoints = downloadedPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12247a() {
            return this.downloadedPoints;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12249c() {
            return this.savedPoints;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12250d() {
            return this.uploadedPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsageCharts)) {
                return false;
            }
            BundleForDataUsageCharts bundleForDataUsageCharts = (BundleForDataUsageCharts) other;
            return Intrinsics3.m34262b(this.savedPoints, bundleForDataUsageCharts.savedPoints) && Intrinsics3.m34262b(this.uploadedPoints, bundleForDataUsageCharts.uploadedPoints) && Intrinsics3.m34262b(this.downloadedPoints, bundleForDataUsageCharts.downloadedPoints) && Intrinsics3.m34262b(this.range, bundleForDataUsageCharts.range);
        }

        public int hashCode() {
            return (((((this.savedPoints.hashCode() * 31) + this.uploadedPoints.hashCode()) * 31) + this.downloadedPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForDataUsageCharts(savedPoints=" + this.savedPoints + ", uploadedPoints=" + this.uploadedPoints + ", downloadedPoints=" + this.downloadedPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.e$e, reason: from toString */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m34209d2 = {"LV2/e$e;", "", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DateTokenConverter.CONVERTER_KEY, "(J)V", "b", "e", "c", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequests {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long blockedAds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long blockedTrackers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long totalRequests;

        public BundleForRequests(long j10, long j11, long j12) {
            this.blockedAds = j10;
            this.blockedTrackers = j11;
            this.totalRequests = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBlockedAds() {
            return this.blockedAds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBlockedTrackers() {
            return this.blockedTrackers;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }

        /* JADX INFO: renamed from: d */
        public final void m12254d(long j10) {
            this.blockedAds = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12255e(long j10) {
            this.blockedTrackers = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequests)) {
                return false;
            }
            BundleForRequests bundleForRequests = (BundleForRequests) other;
            return this.blockedAds == bundleForRequests.blockedAds && this.blockedTrackers == bundleForRequests.blockedTrackers && this.totalRequests == bundleForRequests.totalRequests;
        }

        /* JADX INFO: renamed from: f */
        public final void m12256f(long j10) {
            this.totalRequests = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.blockedAds) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
        }

        public String toString() {
            return "BundleForRequests(blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.e$f, reason: from toString */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/e$f;", "", "", "Lm5/k;", "blockedAdsPoints", "blockedTrackersPoints", "totalRequestsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequestsCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedAdsPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedTrackersPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> totalRequestsPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForRequestsCharts(Collection<Points4> blockedAdsPoints, Collection<Points4> blockedTrackersPoints, Collection<Points4> totalRequestsPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(blockedAdsPoints, "blockedAdsPoints");
            Intrinsics3.m34267g(blockedTrackersPoints, "blockedTrackersPoints");
            Intrinsics3.m34267g(totalRequestsPoints, "totalRequestsPoints");
            Intrinsics3.m34267g(range, "range");
            this.blockedAdsPoints = blockedAdsPoints;
            this.blockedTrackersPoints = blockedTrackersPoints;
            this.totalRequestsPoints = totalRequestsPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12257a() {
            return this.blockedAdsPoints;
        }

        /* JADX INFO: renamed from: b */
        public final Collection<Points4> m12258b() {
            return this.blockedTrackersPoints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12260d() {
            return this.totalRequestsPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequestsCharts)) {
                return false;
            }
            BundleForRequestsCharts bundleForRequestsCharts = (BundleForRequestsCharts) other;
            return Intrinsics3.m34262b(this.blockedAdsPoints, bundleForRequestsCharts.blockedAdsPoints) && Intrinsics3.m34262b(this.blockedTrackersPoints, bundleForRequestsCharts.blockedTrackersPoints) && Intrinsics3.m34262b(this.totalRequestsPoints, bundleForRequestsCharts.totalRequestsPoints) && Intrinsics3.m34262b(this.range, bundleForRequestsCharts.range);
        }

        public int hashCode() {
            return (((((this.blockedAdsPoints.hashCode() * 31) + this.blockedTrackersPoints.hashCode()) * 31) + this.totalRequestsPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForRequestsCharts(blockedAdsPoints=" + this.blockedAdsPoints + ", blockedTrackersPoints=" + this.blockedTrackersPoints + ", totalRequestsPoints=" + this.totalRequestsPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.e$h */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b$\u00101R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b'\u00102\u001a\u0004\b%\u00103R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b/\u00105R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\"\u00109\u001a\u0004\b\u001b\u0010:¨\u0006;"}, m34209d2 = {"LV2/e$h;", "", "", "packageName", "applicationName", "", "uid", "applicationDescription", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "LV2/e$e;", "bundleForRequests", "LV2/e$f;", "bundleForRequestsCharts", "LV2/e$c;", "bundleForDataUsage", "LV2/e$d;", "bundleForDataUsageCharts", "", "Lc1/e;", "companyStatisticsToShow", "", "showSeeMoreCompanies", "LV2/e$a;", "appManagementSettings", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;LV2/e$e;LV2/e$f;LV2/e$c;LV2/e$d;Ljava/util/List;ZLV2/e$a;)V", "a", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "b", "c", "Ljava/lang/Integer;", "l", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "e", "Lcom/adguard/android/storage/DatePeriod;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/DatePeriod;", "f", "LV2/e$e;", "()LV2/e$e;", "g", "LV2/e$f;", "()LV2/e$f;", "h", "LV2/e$c;", "()LV2/e$c;", "LV2/e$d;", "()LV2/e$d;", "Ljava/util/List;", "()Ljava/util/List;", "k", "Z", "()Z", "LV2/e$a;", "()LV2/e$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String applicationName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Integer uid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String applicationDescription;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DatePeriod datePeriod;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<CompanyRequestsStatisticsData> companyStatisticsToShow;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean showSeeMoreCompanies;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final AppManagementSettings appManagementSettings;

        public h(String packageName, String applicationName, Integer num, String str, DatePeriod datePeriod, BundleForRequests bundleForRequests, BundleForRequestsCharts bundleForRequestsCharts, BundleForDataUsage bundleForDataUsage, BundleForDataUsageCharts bundleForDataUsageCharts, List<CompanyRequestsStatisticsData> companyStatisticsToShow, boolean z9, AppManagementSettings appManagementSettings) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(applicationName, "applicationName");
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(companyStatisticsToShow, "companyStatisticsToShow");
            Intrinsics3.m34267g(appManagementSettings, "appManagementSettings");
            this.packageName = packageName;
            this.applicationName = applicationName;
            this.uid = num;
            this.applicationDescription = str;
            this.datePeriod = datePeriod;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.companyStatisticsToShow = companyStatisticsToShow;
            this.showSeeMoreCompanies = z9;
            this.appManagementSettings = appManagementSettings;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AppManagementSettings getAppManagementSettings() {
            return this.appManagementSettings;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getApplicationDescription() {
            return this.applicationDescription;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getApplicationName() {
            return this.applicationName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: h */
        public final List<CompanyRequestsStatisticsData> m12268h() {
            return this.companyStatisticsToShow;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final DatePeriod getDatePeriod() {
            return this.datePeriod;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getShowSeeMoreCompanies() {
            return this.showSeeMoreCompanies;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Integer getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: V2.e$i */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10871a;

        static {
            int[] iArr = new int[DatePeriod.values().length];
            try {
                iArr[DatePeriod.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DatePeriod.LastWeek.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DatePeriod.LastMonth.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DatePeriod.AllTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10871a = iArr;
        }
    }

    /* JADX INFO: renamed from: V2.e$j */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10873i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(0);
            this.f10873i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = ApplicationStatisticsViewModel.this.uiSettingsManager.mo32960F2();
            Object obj = null;
            List listM29432a = ManagedAppsProvider.a.m29432a(ApplicationStatisticsViewModel.this.appsProvider, false, 1, null);
            String str = this.f10873i;
            for (Object obj2 : listM29432a) {
                if (Intrinsics3.m34262b(((AppsProvider.d) obj2).getPackageName(), str)) {
                    obj = obj2;
                    break;
                }
            }
            AppsProvider.d dVar = (AppsProvider.d) obj;
            if (dVar == null) {
                ApplicationStatisticsViewModel applicationStatisticsViewModel = ApplicationStatisticsViewModel.this;
                applicationStatisticsViewModel.configurationHolder.m1366d();
                applicationStatisticsViewModel.m12215j().postValue(applicationStatisticsViewModel.configurationHolder);
                return;
            }
            b bVar = new b();
            Holder holder = new Holder(Long.valueOf(System.currentTimeMillis()));
            ApplicationStatistics applicationStatisticsM16139T = ApplicationStatisticsViewModel.this.statisticsManager.m16139T(DatePeriodExtensions.m28734b(datePeriodMo32960F2), this.f10873i);
            holder.m1362b(Long.valueOf(applicationStatisticsM16139T.getMinTime()));
            BundleForRequests bundleForRequests = bVar.getBundleForRequests();
            bundleForRequests.m12254d(applicationStatisticsM16139T.getAdsTrackersAndRequests().getFirst());
            bundleForRequests.m12255e(applicationStatisticsM16139T.getAdsTrackersAndRequests().getSecond());
            bundleForRequests.m12256f(applicationStatisticsM16139T.getAdsTrackersAndRequests().getThird());
            BundleForDataUsage bundleForDataUsage = bVar.getBundleForDataUsage();
            bundleForDataUsage.m12245e(applicationStatisticsM16139T.getDataUsage().getFirst());
            bundleForDataUsage.m12246f(applicationStatisticsM16139T.getDataUsage().getSecond());
            bundleForDataUsage.m12244d(applicationStatisticsM16139T.getDataUsage().getThird());
            for (LongPoints3 longPoints3 : applicationStatisticsM16139T.m16033b()) {
                ChartPoints.m12870a(bVar.m12236h(), longPoints3.getX(), longPoints3.getY1());
                ChartPoints.m12870a(bVar.m12237i(), longPoints3.getX(), longPoints3.getY2());
                ChartPoints.m12870a(bVar.m12238j(), longPoints3.getX(), longPoints3.getY3());
            }
            for (LongPoints3 longPoints4 : applicationStatisticsM16139T.m16034c()) {
                ChartPoints.m12870a(bVar.m12234f(), longPoints4.getX(), longPoints4.getY1());
                ChartPoints.m12870a(bVar.m12233e(), longPoints4.getX(), longPoints4.getY2());
                ChartPoints.m12870a(bVar.m12235g(), longPoints4.getX(), longPoints4.getY3());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (HashMap map : Collections4.m28627p(bVar.m12236h(), bVar.m12237i(), bVar.m12238j(), bVar.m12234f(), bVar.m12235g(), bVar.m12233e())) {
                if (map.size() < 2) {
                    ChartPoints.m12870a(map, jCurrentTimeMillis, 0L);
                }
            }
            for (Map.Entry<String, CompanyRequestsStatisticsData> entry : applicationStatisticsM16139T.m16035d().entrySet()) {
                bVar.m12230b().put(entry.getKey(), entry.getValue());
            }
            ApplicationStatisticsViewModel.this.configurationHolder.m1367e(bVar.m12229a(ApplicationStatisticsViewModel.this.context, this.f10873i, dVar, datePeriodMo32960F2, ApplicationStatisticsViewModel.this.m12216k(datePeriodMo32960F2, ((Number) holder.m1361a()).longValue()), ApplicationStatisticsViewModel.this.m12214i(dVar.getUid())));
            ApplicationStatisticsViewModel.this.m12215j().postValue(ApplicationStatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.e$k */
    /* JADX INFO: compiled from: ApplicationStatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f10875i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10876j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DatePeriod datePeriod, String str) {
            super(0);
            this.f10875i = datePeriod;
            this.f10876j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ApplicationStatisticsViewModel.this.uiSettingsManager.mo32979T(this.f10875i);
            ApplicationStatisticsViewModel.this.m12218m(this.f10876j);
        }
    }

    public ApplicationStatisticsViewModel(Context context, UiSettingsManager uiSettingsManager, StatisticsManager statisticsManager, AppsProvider appsProvider, IconsProvider iconsProvider, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, OutboundProxyManager outboundProxyManager, FirewallManager firewallManager, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.uiSettingsManager = uiSettingsManager;
        this.statisticsManager = statisticsManager;
        this.appsProvider = appsProvider;
        this.iconsProvider = iconsProvider;
        this.filteringManager = filteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.firewallManager = firewallManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("application-statistics");
    }

    /* JADX INFO: renamed from: i */
    public final AppManagementSettings m12214i(int uid) {
        Boolean blockAds;
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        return new AppManagementSettings((filteringPermissionsBundle == null || (blockAds = filteringPermissionsBundle.getBlockAds()) == null) ? true : blockAds.booleanValue(), filteringPermissionsBundle != null ? filteringPermissionsBundle.m3062j() : true, this.httpsFilteringManager.mo6581m4().m6543c(uid, false, false), this.outboundProxyManager.mo4570S4(uid), this.firewallManager.mo4090J8(uid), this.firewallManager.mo4093N4(uid), this.firewallManager.mo4114gb(uid), this.firewallManager.mo4098R6(uid), this.firewallManager.mo4107Z4(uid));
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<OptionalHolder<h>> m12215j() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final PrimitiveRanges3 m12216k(DatePeriod selectedDatePeriod, long startTimeForAllRequests) {
        int i10 = i.f10871a[selectedDatePeriod.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return DatePeriodExtensions.m28734b(selectedDatePeriod).m7719d();
        }
        if (i10 == 4) {
            return new PrimitiveRanges3(startTimeForAllRequests, System.currentTimeMillis());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l */
    public final void m12217l(CompanyRequestsStatisticsData companyStatistic, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyStatistic, "companyStatistic");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyStatistic.getCompany().getName(), companyStatistic.getIconUrl(), block);
    }

    /* JADX INFO: renamed from: m */
    public final void m12218m(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        this.singleThread.mo34931d(new j(packageName));
    }

    /* JADX INFO: renamed from: n */
    public final void m12219n(DatePeriod datePeriod, String packageName) {
        Intrinsics3.m34267g(datePeriod, "datePeriod");
        Intrinsics3.m34267g(packageName, "packageName");
        this.singleThread.mo34931d(new k(datePeriod, packageName));
    }
}
