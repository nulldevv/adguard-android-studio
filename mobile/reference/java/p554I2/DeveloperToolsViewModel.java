package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.LogLevel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p020C.ExtensionsManager;
import p026C5.OptionalHolder;
import p032D1.Links;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p110L.StorageImpExManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p251Z0.SamsungPayManager;
import p262a1.SettingsManager;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p348h.LogLevelManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p502v.DevSettingsManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.s, reason: use source file name */
/* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 92\u00020\u0001:\u0002fDB\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020$¢\u0006\u0004\b'\u0010&J\u0015\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020$2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b4\u00102J\u0015\u00105\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b5\u00102J\u0015\u00106\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b6\u00102J\u0015\u00108\u001a\u00020$2\u0006\u00107\u001a\u00020/¢\u0006\u0004\b8\u00102J\u0015\u00109\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b9\u00102J\u0015\u0010:\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b:\u00102J\u0015\u0010;\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b;\u00102J\u0015\u0010<\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b<\u00102J\u0015\u0010=\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b=\u00102J\u001b\u0010A\u001a\u00020$2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020$2\u0006\u00103\u001a\u00020/¢\u0006\u0004\bC\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010TR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010WR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010XR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010YR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010ZR#\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\\0[8\u0006¢\u0006\f\n\u0004\b=\u0010^\u001a\u0004\bU\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010aR\u0014\u0010e\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010d¨\u0006g"}, m34209d2 = {"LI2/s;", "LM5/a;", "Lv/a;", "devSettingsManager", "La1/a;", "settingsManager", "LL/q;", "storageImpExManager", "LJ/i;", "httpsFilteringManager", "LZ0/a;", "samsungPayManager", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LI0/d;", "outboundProxyManager", "Ly/c;", "dnsFilteringManager", "LC/d;", "extensionsManager", "LK0/a;", "plusManager", "LD1/h;", "links", "Lh/g;", "logLevelManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lv/a;La1/a;LL/q;LJ/i;LZ0/a;LH/x;LQ0/a;Lcom/adguard/android/management/filtering/a;LI0/d;Ly/c;LC/d;LK0/a;LD1/h;Lh/g;LJ3/t;Lm3/N;)V", "Le7/E;", "m", "()V", "l", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "u", "(Lcom/adguard/android/storage/LogLevel;)V", "", "j", "()Ljava/lang/String;", "", "value", "z", "(Z)V", "enabled", "v", "x", "n", "state", "q", "s", "y", "t", "w", "p", "", "", "filterIds", "o", "(Ljava/util/List;)V", "r", "b", "Lv/a;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "LL/q;", "e", "LJ/i;", "f", "LZ0/a;", "g", "LH/x;", "h", "LQ0/a;", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "LI0/d;", "k", "Ly/c;", "LC/d;", "LK0/a;", "LD1/h;", "Lh/g;", "Lg5/l;", "LC5/b;", "LI2/s$b;", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeveloperToolsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DevSettingsManager devSettingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final StorageImpExManager storageImpExManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final LogLevelManager logLevelManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.s$b, reason: from toString */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b$\u0010.R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b3\u0010.R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u0010.R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b7\u0010.R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b:\u0010,\u001a\u0004\b8\u0010.R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b5\u0010.R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b;\u0010,\u001a\u0004\b;\u0010.R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b+\u0010.R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b(\u0010=R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b1\u0010.R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010)\u001a\u0004\b6\u0010\u001dR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010)\u001a\u0004\b:\u0010\u001d¨\u0006@"}, m34209d2 = {"LI2/s$b;", "", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "", "developerName", "", "writeHar", "showToastAfterProtectionRestart", "proxyEnabled", "userFiltersEnabled", "adBlockingEnabled", "dnsFilteringEnabled", "dnsUserFiltersEnabled", "usagePermission", "firewallEnabled", "fullFunctionalityAvailable", "extensionsEnabled", "trackingProtectionEnabled", "annoyancesEnabled", "", "Lp1/d;", "annoyances", "dnsProtectionEnabled", "filterPolicyUrl", "privacyUrl", "<init>", "(Lcom/adguard/android/storage/LogLevel;Ljava/lang/String;ZZZZZZZZZZZZZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/LogLevel;", "k", "()Lcom/adguard/android/storage/LogLevel;", "b", "Ljava/lang/String;", "getDeveloperName", "c", "Z", "q", "()Z", DateTokenConverter.CONVERTER_KEY, "getShowToastAfterProtectionRestart", "e", "m", "f", "p", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "o", "l", "n", "Ljava/util/List;", "()Ljava/util/List;", "r", "s", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final LogLevel logLevel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String developerName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean writeHar;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean showToastAfterProtectionRestart;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean proxyEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean userFiltersEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean dnsFilteringEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean dnsUserFiltersEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean usagePermission;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean extensionsEnabled;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean annoyancesEnabled;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> annoyances;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final String filterPolicyUrl;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(LogLevel logLevel, String developerName, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, List<? extends FilterWithMeta> annoyances, boolean z22, String filterPolicyUrl, String privacyUrl) {
            Intrinsics3.m34267g(logLevel, "logLevel");
            Intrinsics3.m34267g(developerName, "developerName");
            Intrinsics3.m34267g(annoyances, "annoyances");
            Intrinsics3.m34267g(filterPolicyUrl, "filterPolicyUrl");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            this.logLevel = logLevel;
            this.developerName = developerName;
            this.writeHar = z9;
            this.showToastAfterProtectionRestart = z10;
            this.proxyEnabled = z11;
            this.userFiltersEnabled = z12;
            this.adBlockingEnabled = z13;
            this.dnsFilteringEnabled = z14;
            this.dnsUserFiltersEnabled = z15;
            this.usagePermission = z16;
            this.firewallEnabled = z17;
            this.fullFunctionalityAvailable = z18;
            this.extensionsEnabled = z19;
            this.trackingProtectionEnabled = z20;
            this.annoyancesEnabled = z21;
            this.annoyances = annoyances;
            this.dnsProtectionEnabled = z22;
            this.filterPolicyUrl = filterPolicyUrl;
            this.privacyUrl = privacyUrl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b */
        public final List<FilterWithMeta> m6060b() {
            return this.annoyances;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getAnnoyancesEnabled() {
            return this.annoyancesEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDnsFilteringEnabled() {
            return this.dnsFilteringEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.logLevel == configuration.logLevel && Intrinsics3.m34262b(this.developerName, configuration.developerName) && this.writeHar == configuration.writeHar && this.showToastAfterProtectionRestart == configuration.showToastAfterProtectionRestart && this.proxyEnabled == configuration.proxyEnabled && this.userFiltersEnabled == configuration.userFiltersEnabled && this.adBlockingEnabled == configuration.adBlockingEnabled && this.dnsFilteringEnabled == configuration.dnsFilteringEnabled && this.dnsUserFiltersEnabled == configuration.dnsUserFiltersEnabled && this.usagePermission == configuration.usagePermission && this.firewallEnabled == configuration.firewallEnabled && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.extensionsEnabled == configuration.extensionsEnabled && this.trackingProtectionEnabled == configuration.trackingProtectionEnabled && this.annoyancesEnabled == configuration.annoyancesEnabled && Intrinsics3.m34262b(this.annoyances, configuration.annoyances) && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && Intrinsics3.m34262b(this.filterPolicyUrl, configuration.filterPolicyUrl) && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getDnsUserFiltersEnabled() {
            return this.dnsUserFiltersEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getExtensionsEnabled() {
            return this.extensionsEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getFilterPolicyUrl() {
            return this.filterPolicyUrl;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((this.logLevel.hashCode() * 31) + this.developerName.hashCode()) * 31) + Boolean.hashCode(this.writeHar)) * 31) + Boolean.hashCode(this.showToastAfterProtectionRestart)) * 31) + Boolean.hashCode(this.proxyEnabled)) * 31) + Boolean.hashCode(this.userFiltersEnabled)) * 31) + Boolean.hashCode(this.adBlockingEnabled)) * 31) + Boolean.hashCode(this.dnsFilteringEnabled)) * 31) + Boolean.hashCode(this.dnsUserFiltersEnabled)) * 31) + Boolean.hashCode(this.usagePermission)) * 31) + Boolean.hashCode(this.firewallEnabled)) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + Boolean.hashCode(this.extensionsEnabled)) * 31) + Boolean.hashCode(this.trackingProtectionEnabled)) * 31) + Boolean.hashCode(this.annoyancesEnabled)) * 31) + this.annoyances.hashCode()) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + this.filterPolicyUrl.hashCode()) * 31) + this.privacyUrl.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final LogLevel getLogLevel() {
            return this.logLevel;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getUsagePermission() {
            return this.usagePermission;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getUserFiltersEnabled() {
            return this.userFiltersEnabled;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getWriteHar() {
            return this.writeHar;
        }

        public String toString() {
            return "Configuration(logLevel=" + this.logLevel + ", developerName=" + this.developerName + ", writeHar=" + this.writeHar + ", showToastAfterProtectionRestart=" + this.showToastAfterProtectionRestart + ", proxyEnabled=" + this.proxyEnabled + ", userFiltersEnabled=" + this.userFiltersEnabled + ", adBlockingEnabled=" + this.adBlockingEnabled + ", dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", dnsUserFiltersEnabled=" + this.dnsUserFiltersEnabled + ", usagePermission=" + this.usagePermission + ", firewallEnabled=" + this.firewallEnabled + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", extensionsEnabled=" + this.extensionsEnabled + ", trackingProtectionEnabled=" + this.trackingProtectionEnabled + ", annoyancesEnabled=" + this.annoyancesEnabled + ", annoyances=" + this.annoyances + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", filterPolicyUrl=" + this.filterPolicyUrl + ", privacyUrl=" + this.privacyUrl + ")";
        }
    }

    /* JADX INFO: renamed from: I2.s$c */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$d */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5057i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f5057i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16528c6(this.f5057i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$e */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f5059i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Integer> list) {
            super(0);
            this.f5059i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16490L9(this.f5059i);
        }
    }

    /* JADX INFO: renamed from: I2.s$f */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5061i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f5061i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16484H7(this.f5061i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$g */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5063i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f5063i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.dnsFilteringManager.mo40113m5(this.f5063i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$h */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5065i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f5065i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.dnsFilteringManager.mo40053L6(this.f5065i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$i */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5067i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f5067i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.dnsFilteringManager.mo40107j2(this.f5067i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$j */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5069i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z9) {
            super(0);
            this.f5069i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.firewallManager.setEnabled(this.f5069i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$k */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LogLevel f5071i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LogLevel logLevel) {
            super(0);
            this.f5071i = logLevel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.logLevelManager.mo29425a(this.f5071i);
        }
    }

    /* JADX INFO: renamed from: I2.s$l */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5073i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z9) {
            super(0);
            this.f5073i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.outboundProxyManager.mo4584s8(this.f5073i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$m */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5075i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z9) {
            super(0);
            this.f5075i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16585ub(this.f5075i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$n */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5077i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9) {
            super(0);
            this.f5077i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16548j2(this.f5077i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$o */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5079i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z9) {
            super(0);
            this.f5079i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.extensionsManager.mo1034M8(this.f5079i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX INFO: renamed from: I2.s$p */
    /* JADX INFO: compiled from: DeveloperToolsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5081i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z9) {
            super(0);
            this.f5081i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsViewModel.this.filteringManager.mo16495P8(this.f5081i);
            DeveloperToolsViewModel.this.m6042m();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeveloperToolsViewModel(DevSettingsManager devSettingsManager, SettingsManager settingsManager, StorageImpExManager storageImpExManager, HttpsFilteringManager httpsFilteringManager, SamsungPayManager samsungPayManager, FirewallManager firewallManager, ProcessManager processManager, FilteringManager filteringManager, OutboundProxyManager outboundProxyManager, DnsFilteringManager dnsFilteringManager, ExtensionsManager extensionsManager, PlusManager plusManager, Links links, LogLevelManager logLevelManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(devSettingsManager, "devSettingsManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(storageImpExManager, "storageImpExManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(logLevelManager, "logLevelManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.devSettingsManager = devSettingsManager;
        this.settingsManager = settingsManager;
        this.storageImpExManager = storageImpExManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.samsungPayManager = samsungPayManager;
        this.firewallManager = firewallManager;
        this.processManager = processManager;
        this.filteringManager = filteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.extensionsManager = extensionsManager;
        this.plusManager = plusManager;
        this.links = links;
        this.logLevelManager = logLevelManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("developer_tools_view_model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m6042m() {
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        boolean zMo10118b = this.processManager.mo10118b();
        Set<Integer> setMo16568p7 = this.filteringManager.mo16568p7();
        List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(FilterGroup.Annoyances);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo16512X5) {
            if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (true ^ setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                arrayList2.add(obj2);
            }
        }
        this.configurationHolder.m1367e(new Configuration(this.settingsManager.mo14283l1(), this.devSettingsManager.m38815b(), this.filteringManager.mo16554k1(), this.devSettingsManager.m38816c(), this.outboundProxyManager.mo4575f0(), this.filteringManager.mo16530d(), this.filteringManager.mo16565p0(), this.dnsFilteringManager.mo40103i3(), this.dnsFilteringManager.mo40088d(), zMo10118b, this.firewallManager.mo4088G2() && zMo10118b, zM7806a, this.extensionsManager.mo1038V0() && zM7806a, this.filteringManager.mo16485I2(), this.filteringManager.mo16583u(), arrayList2, this.dnsFilteringManager.mo40089d2(), this.links.mo1652i(), this.links.mo1656m("developer_tools_view_model")));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: j */
    public final String m6043j() {
        return this.storageImpExManager.mo7331a();
    }

    /* JADX INFO: renamed from: k */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6044k() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: l */
    public final void m6045l() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: n */
    public final void m6046n(boolean enabled) {
        this.singleThread.mo34931d(new d(enabled));
    }

    /* JADX INFO: renamed from: o */
    public final void m6047o(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.singleThread.mo34931d(new e(filterIds));
    }

    /* JADX INFO: renamed from: p */
    public final void m6048p(boolean enabled) {
        this.singleThread.mo34931d(new f(enabled));
    }

    /* JADX INFO: renamed from: q */
    public final void m6049q(boolean state) {
        this.singleThread.mo34931d(new g(state));
    }

    /* JADX INFO: renamed from: r */
    public final void m6050r(boolean enabled) {
        this.singleThread.mo34931d(new h(enabled));
    }

    /* JADX INFO: renamed from: s */
    public final void m6051s(boolean enabled) {
        this.singleThread.mo34931d(new i(enabled));
    }

    /* JADX INFO: renamed from: t */
    public final void m6052t(boolean enabled) {
        this.singleThread.mo34931d(new j(enabled));
    }

    /* JADX INFO: renamed from: u */
    public final void m6053u(LogLevel logLevel) {
        Intrinsics3.m34267g(logLevel, "logLevel");
        this.singleThread.mo34931d(new k(logLevel));
    }

    /* JADX INFO: renamed from: v */
    public final void m6054v(boolean enabled) {
        this.singleThread.mo34931d(new l(enabled));
    }

    /* JADX INFO: renamed from: w */
    public final void m6055w(boolean enabled) {
        this.singleThread.mo34931d(new m(enabled));
    }

    /* JADX INFO: renamed from: x */
    public final void m6056x(boolean enabled) {
        this.singleThread.mo34931d(new n(enabled));
    }

    /* JADX INFO: renamed from: y */
    public final void m6057y(boolean enabled) {
        this.singleThread.mo34931d(new o(enabled));
    }

    /* JADX INFO: renamed from: z */
    public final void m6058z(boolean value) {
        this.singleThread.mo34931d(new p(value));
    }
}
