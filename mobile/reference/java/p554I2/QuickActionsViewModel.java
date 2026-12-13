package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p032D1.Links;
import p050F.FilteringPermissionsBundle;
import p070H.CustomFirewallRuleBundle;
import p070H.FirewallManager;
import p070H.FirewallNotificationRule;
import p070H.GlobalFirewallRule;
import p070H.NetworkActivityEvent;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p367i7.Comparisons;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p528x3.MapExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.W, reason: use source file name */
/* JADX INFO: compiled from: QuickActionsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 o2\u00020\u0001:\u0005JLNPRBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00162\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J)\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u001fH\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(*\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J'\u00103\u001a\u00020!*\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010\u001f2\u0006\u00102\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0016H\u0014¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0016¢\u0006\u0004\b7\u00106J\u0015\u00109\u001a\u00020\u00162\u0006\u00108\u001a\u00020,¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0016¢\u0006\u0004\b;\u00106J\r\u0010<\u001a\u00020\u0016¢\u0006\u0004\b<\u00106J\u001d\u0010?\u001a\u00020\u00162\u0006\u00102\u001a\u0002002\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0016¢\u0006\u0004\bA\u00106J\u001d\u0010C\u001a\u00020\u00162\u0006\u00102\u001a\u0002002\u0006\u0010B\u001a\u00020!¢\u0006\u0004\bC\u0010DJ\u001d\u0010G\u001a\u00020\u00162\u0006\u00102\u001a\u0002002\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u0016¢\u0006\u0004\bI\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR#\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0W0V8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u00108\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010n\u001a\u0012\u0012\u0004\u0012\u00020j0ij\b\u0012\u0004\u0012\u00020j`k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006p"}, m34209d2 = {"LI2/W;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LH/x;", "firewallManager", "Lh/d;", "appsProvider", "LQ0/a;", "processManager", "Lm3/e;", "bus", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;LH/x;Lh/d;LQ0/a;Lm3/e;LD1/h;LJ3/t;Lm3/N;)V", "LH/x$c;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "y", "(LH/x$c;)V", "Ljava/util/HashMap;", "LH/C;", "", "Lkotlin/collections/HashMap;", "w", "()Ljava/util/HashMap;", "", "networkActivities", "", "resetCounter", "A", "(Ljava/util/Map;Z)V", "usageAccess", "C", "(Z)V", "", "LI2/W$f;", "s", "(Ljava/util/Map;)Ljava/util/List;", "LI2/W$b;", "accessFilter", "u", "(Ljava/util/List;LI2/W$b;)Ljava/util/List;", "", "LF/a;", "uid", "x", "(Ljava/util/Map;I)Z", "onCleared", "()V", "r", "filter", "t", "(LI2/W$b;)V", "z", "B", "LI2/W$c;", "currentState", "q", "(ILI2/W$c;)V", "E", "enabled", "F", "(IZ)V", "", "packageName", "p", "(ILjava/lang/String;)V", "D", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LH/x;", DateTokenConverter.CONVERTER_KEY, "Lh/d;", "e", "LQ0/a;", "f", "Lm3/e;", "g", "LD1/h;", "Lg5/l;", "LC5/b;", "LI2/W$e;", "h", "Lg5/l;", "v", "()Lg5/l;", "liveData", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "wholeConfigurationHolder", "j", "filteredConfigurationHolder", "k", "LI2/W$b;", "Lm3/L;", "l", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class QuickActionsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> liveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> wholeConfigurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> filteredConfigurationHolder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public b filter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: I2.W$a */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FirewallManager.c, Unit> {
        public a(Object obj) {
            super(1, obj, QuickActionsViewModel.class, "onNetworkActivityUpdatedEvent", "onNetworkActivityUpdatedEvent(Lcom/adguard/android/management/firewall/FirewallManager$NetworkActivityEventsUpdatedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5309b(FirewallManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((QuickActionsViewModel) this.receiver).m5307y(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FirewallManager.c cVar) {
            m5309b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.W$b */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/W$b;", "", "<init>", "(Ljava/lang/String;I)V", "Blocked", "Allowed", "All", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        Blocked,
        Allowed,
        All;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.W$c */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"LI2/W$c;", "", "", "hasAccess", "<init>", "(Ljava/lang/String;IZ)V", "Z", "getHasAccess", "()Z", "HasNoAccessToWiFiDueToGlobalRule", "HasNoAccessToCellularDueToGlobalRule", "HasAccessToWiFiDueToGlobalRule", "HasAccessToCellularDueToGlobalRule", "HasNoAccessToWiFiDueToCustomRule", "HasNoAccessToCellularDueToCustomRule", "HasAccessToWiFiDueToCustomRule", "HasAccessToCellularDueToCustomRule", "HasAccessToCellularDueToTemporarilyUnblock", "HasAccessToWiFiDueToTemporarilyUnblock", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        HasNoAccessToWiFiDueToGlobalRule(false),
        HasNoAccessToCellularDueToGlobalRule(false),
        HasAccessToWiFiDueToGlobalRule(true),
        HasAccessToCellularDueToGlobalRule(true),
        HasNoAccessToWiFiDueToCustomRule(false),
        HasNoAccessToCellularDueToCustomRule(false),
        HasAccessToWiFiDueToCustomRule(true),
        HasAccessToCellularDueToCustomRule(true),
        HasAccessToCellularDueToTemporarilyUnblock(true),
        HasAccessToWiFiDueToTemporarilyUnblock(true);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final boolean hasAccess;

        c(boolean z9) {
            this.hasAccess = z9;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public final boolean getHasAccess() {
            return this.hasAccess;
        }
    }

    /* JADX INFO: renamed from: I2.W$e, reason: from toString */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0014R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u001f\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010#R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010#R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0012¨\u0006'"}, m34209d2 = {"LI2/W$e;", "", "LX4/a;", "headerColorStrategy", "", "LI2/W$f;", "cardInfos", "", "newActionCardsCount", "", "firewallProtectionEnabled", "customFirewallRulesEnabled", "usageAccessGiven", "", "privacyUrl", "<init>", "(LX4/a;Ljava/util/List;IZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LX4/a;", DateTokenConverter.CONVERTER_KEY, "()LX4/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "I", "e", "Z", "()Z", "f", "g", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ColorStrategy headerColorStrategy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<QuickActionCardInfo> cardInfos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int newActionCardsCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean firewallProtectionEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean customFirewallRulesEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean usageAccessGiven;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        public Configuration(ColorStrategy headerColorStrategy, List<QuickActionCardInfo> cardInfos, int i10, boolean z9, boolean z10, boolean z11, String privacyUrl) {
            Intrinsics3.m34267g(headerColorStrategy, "headerColorStrategy");
            Intrinsics3.m34267g(cardInfos, "cardInfos");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            this.headerColorStrategy = headerColorStrategy;
            this.cardInfos = cardInfos;
            this.newActionCardsCount = i10;
            this.firewallProtectionEnabled = z9;
            this.customFirewallRulesEnabled = z10;
            this.usageAccessGiven = z11;
            this.privacyUrl = privacyUrl;
        }

        /* JADX INFO: renamed from: a */
        public final List<QuickActionCardInfo> m5310a() {
            return this.cardInfos;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCustomFirewallRulesEnabled() {
            return this.customFirewallRulesEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFirewallProtectionEnabled() {
            return this.firewallProtectionEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ColorStrategy getHeaderColorStrategy() {
            return this.headerColorStrategy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getNewActionCardsCount() {
            return this.newActionCardsCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.headerColorStrategy == configuration.headerColorStrategy && Intrinsics3.m34262b(this.cardInfos, configuration.cardInfos) && this.newActionCardsCount == configuration.newActionCardsCount && this.firewallProtectionEnabled == configuration.firewallProtectionEnabled && this.customFirewallRulesEnabled == configuration.customFirewallRulesEnabled && this.usageAccessGiven == configuration.usageAccessGiven && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getUsageAccessGiven() {
            return this.usageAccessGiven;
        }

        public int hashCode() {
            return (((((((((((this.headerColorStrategy.hashCode() * 31) + this.cardInfos.hashCode()) * 31) + Integer.hashCode(this.newActionCardsCount)) * 31) + Boolean.hashCode(this.firewallProtectionEnabled)) * 31) + Boolean.hashCode(this.customFirewallRulesEnabled)) * 31) + Boolean.hashCode(this.usageAccessGiven)) * 31) + this.privacyUrl.hashCode();
        }

        public String toString() {
            return "Configuration(headerColorStrategy=" + this.headerColorStrategy + ", cardInfos=" + this.cardInfos + ", newActionCardsCount=" + this.newActionCardsCount + ", firewallProtectionEnabled=" + this.firewallProtectionEnabled + ", customFirewallRulesEnabled=" + this.customFirewallRulesEnabled + ", usageAccessGiven=" + this.usageAccessGiven + ", privacyUrl=" + this.privacyUrl + ")";
        }
    }

    /* JADX INFO: renamed from: I2.W$f, reason: from toString */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b\"\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b(\u0010.R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b/\u0010.¨\u00060"}, m34209d2 = {"LI2/W$f;", "", "LH/C;", "activity", "", "timeStamp", "", "", "appNames", "packageName", "LI2/W$c;", "firewallState", "LX4/a;", "colorStrategy", "", "notificationEnabled", "isTemporaryAllowed", "<init>", "(LH/C;JLjava/util/List;Ljava/lang/String;LI2/W$c;LX4/a;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LH/C;", "()LH/C;", "b", "J", "g", "()J", "c", "Ljava/util/List;", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "e", "LI2/W$c;", "()LI2/W$c;", "LX4/a;", "()LX4/a;", "Z", "()Z", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class QuickActionCardInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final NetworkActivityEvent activity;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long timeStamp;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> appNames;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final c firewallState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean notificationEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean isTemporaryAllowed;

        public QuickActionCardInfo(NetworkActivityEvent activity, long j10, List<String> appNames, String packageName, c firewallState, ColorStrategy colorStrategy, boolean z9, boolean z10) {
            Intrinsics3.m34267g(activity, "activity");
            Intrinsics3.m34267g(appNames, "appNames");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(firewallState, "firewallState");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.activity = activity;
            this.timeStamp = j10;
            this.appNames = appNames;
            this.packageName = packageName;
            this.firewallState = firewallState;
            this.colorStrategy = colorStrategy;
            this.notificationEnabled = z9;
            this.isTemporaryAllowed = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NetworkActivityEvent getActivity() {
            return this.activity;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m5318b() {
            return this.appNames;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getFirewallState() {
            return this.firewallState;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getNotificationEnabled() {
            return this.notificationEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickActionCardInfo)) {
                return false;
            }
            QuickActionCardInfo quickActionCardInfo = (QuickActionCardInfo) other;
            return Intrinsics3.m34262b(this.activity, quickActionCardInfo.activity) && this.timeStamp == quickActionCardInfo.timeStamp && Intrinsics3.m34262b(this.appNames, quickActionCardInfo.appNames) && Intrinsics3.m34262b(this.packageName, quickActionCardInfo.packageName) && this.firewallState == quickActionCardInfo.firewallState && this.colorStrategy == quickActionCardInfo.colorStrategy && this.notificationEnabled == quickActionCardInfo.notificationEnabled && this.isTemporaryAllowed == quickActionCardInfo.isTemporaryAllowed;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final long getTimeStamp() {
            return this.timeStamp;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsTemporaryAllowed() {
            return this.isTemporaryAllowed;
        }

        public int hashCode() {
            return (((((((((((((this.activity.hashCode() * 31) + Long.hashCode(this.timeStamp)) * 31) + this.appNames.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.firewallState.hashCode()) * 31) + this.colorStrategy.hashCode()) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + Boolean.hashCode(this.isTemporaryAllowed);
        }

        public String toString() {
            return "QuickActionCardInfo(activity=" + this.activity + ", timeStamp=" + this.timeStamp + ", appNames=" + this.appNames + ", packageName=" + this.packageName + ", firewallState=" + this.firewallState + ", colorStrategy=" + this.colorStrategy + ", notificationEnabled=" + this.notificationEnabled + ", isTemporaryAllowed=" + this.isTemporaryAllowed + ")";
        }
    }

    /* JADX INFO: renamed from: I2.W$g */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4193a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f4194b;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.Any.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.WiFi.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.Cellular.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4193a = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[b.Blocked.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[b.Allowed.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f4194b = iArr2;
        }
    }

    /* JADX INFO: renamed from: I2.W$h */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4196i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f4197j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, int i10) {
            super(0);
            this.f4196i = str;
            this.f4197j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsViewModel.this.firewallManager.mo4085D5(this.f4196i, this.f4197j);
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), false);
        }
    }

    /* JADX INFO: renamed from: I2.W$i */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ c f4198e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ QuickActionsViewModel f4199i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f4200j;

        /* JADX INFO: renamed from: I2.W$i$a */
        /* JADX INFO: compiled from: QuickActionsViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f4201a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.HasNoAccessToWiFiDueToCustomRule.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.HasNoAccessToWiFiDueToGlobalRule.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.HasAccessToWiFiDueToGlobalRule.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.HasAccessToWiFiDueToCustomRule.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.HasNoAccessToCellularDueToGlobalRule.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[c.HasNoAccessToCellularDueToCustomRule.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[c.HasAccessToCellularDueToGlobalRule.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[c.HasAccessToCellularDueToCustomRule.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[c.HasAccessToCellularDueToTemporarilyUnblock.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[c.HasAccessToWiFiDueToTemporarilyUnblock.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f4201a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(c cVar, QuickActionsViewModel quickActionsViewModel, int i10) {
            super(0);
            this.f4198e = cVar;
            this.f4199i = quickActionsViewModel;
            this.f4200j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            switch (a.f4201a[this.f4198e.ordinal()]) {
                case 1:
                case 2:
                    this.f4199i.firewallManager.mo4103U6(this.f4200j, Boolean.TRUE).m35048c();
                    break;
                case 3:
                case 4:
                    this.f4199i.firewallManager.mo4103U6(this.f4200j, Boolean.FALSE).m35048c();
                    break;
                case 5:
                case 6:
                    this.f4199i.firewallManager.mo4112e5(this.f4200j, Boolean.TRUE).m35048c();
                    break;
                case 7:
                case 8:
                    this.f4199i.firewallManager.mo4112e5(this.f4200j, Boolean.FALSE).m35048c();
                    break;
                case 9:
                case 10:
                    this.f4199i.firewallManager.mo4124y8(this.f4200j);
                    break;
            }
            Map<NetworkActivityEvent, Long> mapM5306w = this.f4199i.m5306w();
            if (mapM5306w == null) {
                mapM5306w = this.f4199i.firewallManager.mo4087F8();
            }
            this.f4199i.m5293A(mapM5306w, false);
        }
    }

    /* JADX INFO: renamed from: I2.W$j */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(((QuickActionCardInfo) t11).getTimeStamp()), Long.valueOf(((QuickActionCardInfo) t10).getTimeStamp()));
        }
    }

    /* JADX INFO: renamed from: I2.W$k */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "LH/z;", "<anonymous parameter 1>", "", "a", "(ILH/z;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<Integer, FirewallNotificationRule, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NetworkActivityEvent f4202e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(NetworkActivityEvent networkActivityEvent) {
            super(2);
            this.f4202e = networkActivityEvent;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m5325a(int i10, FirewallNotificationRule firewallNotificationRule) {
            Intrinsics3.m34267g(firewallNotificationRule, "<anonymous parameter 1>");
            return Boolean.valueOf(i10 == this.f4202e.getUid());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, FirewallNotificationRule firewallNotificationRule) {
            return m5325a(num.intValue(), firewallNotificationRule);
        }
    }

    /* JADX INFO: renamed from: I2.W$l */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ b f4204i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(b bVar) {
            super(0);
            this.f4204i = bVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsViewModel.this.filter = this.f4204i;
            HashMap mapM5306w = QuickActionsViewModel.this.m5306w();
            if (mapM5306w != null) {
                QuickActionsViewModel.this.m5293A(mapM5306w, false);
            }
        }
    }

    /* JADX INFO: renamed from: I2.W$m */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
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
            Configuration configuration;
            Configuration configuration2 = (Configuration) QuickActionsViewModel.this.filteredConfigurationHolder.m1363a();
            if (configuration2 == null || (configuration = (Configuration) QuickActionsViewModel.this.wholeConfigurationHolder.m1363a()) == null) {
                return;
            }
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            List listM5302s = quickActionsViewModel.m5302s(quickActionsViewModel.firewallManager.mo4087F8());
            QuickActionsViewModel quickActionsViewModel2 = QuickActionsViewModel.this;
            List listM5304u = quickActionsViewModel2.m5304u(listM5302s, quickActionsViewModel2.filter);
            boolean zMo10118b = QuickActionsViewModel.this.processManager.mo10118b();
            boolean zMo4088G2 = QuickActionsViewModel.this.firewallManager.mo4088G2();
            boolean zMo4106Y2 = QuickActionsViewModel.this.firewallManager.mo4106Y2();
            ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4106Y2);
            String strMo1656m = QuickActionsViewModel.this.links.mo1656m("quick_actions_view_model");
            Integer numValueOf = Integer.valueOf(listM5304u.size() - configuration2.m5310a().size());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            QuickActionsViewModel.this.wholeConfigurationHolder.m1367e(new Configuration(colorStrategyM13529j, listM5302s, numValueOf != null ? numValueOf.intValue() : configuration.getNewActionCardsCount(), zMo4088G2, zMo4106Y2, zMo10118b, strMo1656m));
            QuickActionsViewModel.this.m5295C(zMo10118b);
            if (numValueOf == null) {
                QuickActionsViewModel.this.filteredConfigurationHolder.m1367e(new Configuration(colorStrategyM13529j, configuration2.m5310a(), configuration2.getNewActionCardsCount(), zMo4088G2, zMo4106Y2, zMo10118b, strMo1656m));
            } else {
                QuickActionsViewModel.this.filteredConfigurationHolder.m1367e(new Configuration(colorStrategyM13529j, configuration2.m5310a(), numValueOf.intValue(), zMo4088G2, zMo4106Y2, zMo10118b, strMo1656m));
                QuickActionsViewModel.this.m5305v().postValue(QuickActionsViewModel.this.filteredConfigurationHolder);
            }
        }
    }

    /* JADX INFO: renamed from: I2.W$n */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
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
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), false);
        }
    }

    /* JADX INFO: renamed from: I2.W$o */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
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
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), true);
        }
    }

    /* JADX INFO: renamed from: I2.W$p */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsViewModel.this.firewallManager.mo4122ua(true);
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), false);
        }
    }

    /* JADX INFO: renamed from: I2.W$q */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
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
            QuickActionsViewModel.this.firewallManager.setEnabled(true);
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), false);
        }
    }

    /* JADX INFO: renamed from: I2.W$r */
    /* JADX INFO: compiled from: QuickActionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4211i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4212j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i10, boolean z9) {
            super(0);
            this.f4211i = i10;
            this.f4212j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsViewModel.this.firewallManager.mo4092M6(this.f4211i, this.f4212j).m35048c();
            QuickActionsViewModel.this.firewallManager.mo4096P7(this.f4211i);
            QuickActionsViewModel quickActionsViewModel = QuickActionsViewModel.this;
            quickActionsViewModel.m5293A(quickActionsViewModel.firewallManager.mo4087F8(), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickActionsViewModel(FilteringManager filteringManager, FirewallManager firewallManager, AppsProvider appsProvider, ProcessManager processManager, Bus bus, Links links, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.firewallManager = firewallManager;
        this.appsProvider = appsProvider;
        this.processManager = processManager;
        this.bus = bus;
        this.links = links;
        this.liveData = new RealTimeLiveData<>();
        this.wholeConfigurationHolder = new OptionalHolder<>(null, 1, null);
        this.filteredConfigurationHolder = new OptionalHolder<>(null, 1, null);
        this.filter = b.All;
        this.singleThread = threading.mo34954b("quick_actions_view_model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FirewallManager.c.class), false, false, true, new a(this)));
    }

    /* JADX INFO: renamed from: x */
    private final boolean m5292x(Map<Integer, FilteringPermissionsBundle> map, int i10) {
        FilteringPermissionsBundle filteringPermissionsBundle = map.get(Integer.valueOf(i10));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: A */
    public final void m5293A(Map<NetworkActivityEvent, Long> networkActivities, boolean resetCounter) {
        Configuration configurationM1363a;
        List<QuickActionCardInfo> listM5302s = m5302s(networkActivities);
        boolean z9 = false;
        int newActionCardsCount = (resetCounter || (configurationM1363a = this.wholeConfigurationHolder.m1363a()) == null) ? 0 : configurationM1363a.getNewActionCardsCount();
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
        if (zMo10118b && zMo4088G2 && zMo4106Y2) {
            z9 = true;
        }
        ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(z9);
        String strMo1656m = this.links.mo1656m("quick_actions_view_model");
        m5295C(zMo10118b);
        this.wholeConfigurationHolder.m1367e(new Configuration(colorStrategyM13529j, listM5302s, newActionCardsCount, zMo4088G2, zMo4106Y2, zMo10118b, strMo1656m));
        this.filteredConfigurationHolder.m1367e(new Configuration(colorStrategyM13529j, m5304u(listM5302s, this.filter), newActionCardsCount, zMo4088G2, zMo4106Y2, zMo10118b, strMo1656m));
        this.liveData.postValue(this.filteredConfigurationHolder);
    }

    /* JADX INFO: renamed from: B */
    public final void m5294B() {
        this.singleThread.mo34931d(new o());
    }

    /* JADX INFO: renamed from: C */
    public final void m5295C(boolean usageAccess) {
        Configuration configurationM1363a;
        OptionalHolder<Configuration> value = this.liveData.getValue();
        if (value == null || (configurationM1363a = value.m1363a()) == null || configurationM1363a.getUsageAccessGiven() || !usageAccess) {
            return;
        }
        m7880a(EventName2.FirewallActivated, EventRefererPage.QuickActionsFirewallScreen);
    }

    /* JADX INFO: renamed from: D */
    public final void m5296D() {
        this.singleThread.mo34931d(new p());
    }

    /* JADX INFO: renamed from: E */
    public final void m5297E() {
        this.singleThread.mo34931d(new q());
    }

    /* JADX INFO: renamed from: F */
    public final void m5298F(int uid, boolean enabled) {
        this.singleThread.mo34931d(new r(uid, enabled));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        super.onCleared();
    }

    /* JADX INFO: renamed from: p */
    public final void m5299p(int uid, String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        this.singleThread.mo34931d(new h(packageName, uid));
    }

    /* JADX INFO: renamed from: q */
    public final void m5300q(int uid, c currentState) {
        Intrinsics3.m34267g(currentState, "currentState");
        this.singleThread.mo34931d(new i(currentState, this, uid));
    }

    /* JADX INFO: renamed from: r */
    public final void m5301r() {
        this.firewallManager.mo4091L5();
        m5293A(this.firewallManager.mo4087F8(), true);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c6  */
    /* JADX INFO: renamed from: s */
    public final List<QuickActionCardInfo> m5302s(Map<NetworkActivityEvent, Long> networkActivities) {
        Map<Integer, FilteringPermissionsBundle> map;
        HashMap map2;
        QuickActionCardInfo quickActionCardInfo;
        List list;
        c cVar;
        FirewallNotificationRule firewallNotificationRule;
        QuickActionsViewModel quickActionsViewModel = this;
        List<AppsProvider.d> listMo29372a = quickActionsViewModel.appsProvider.mo29372a(false);
        HashMap map3 = new HashMap();
        for (AppsProvider.d dVar : listMo29372a) {
            Integer numValueOf = Integer.valueOf(dVar.getUid());
            Object arrayList = map3.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map3.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(Tuples3.m27680a(dVar.getPackageName(), dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
        }
        Map<Integer, FilteringPermissionsBundle> mapMo16469C1 = quickActionsViewModel.filteringManager.mo16469C1();
        Map<Integer, CustomFirewallRuleBundle> mapMo4126z8 = quickActionsViewModel.firewallManager.mo4126z8();
        GlobalFirewallRule globalFirewallRule = new GlobalFirewallRule(quickActionsViewModel.firewallManager.mo4117lb(), quickActionsViewModel.firewallManager.mo4086D9(), quickActionsViewModel.firewallManager.mo4097R5(), quickActionsViewModel.firewallManager.mo4125z4(), quickActionsViewModel.firewallManager.mo4121u5());
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<NetworkActivityEvent, Long> entry : networkActivities.entrySet()) {
            NetworkActivityEvent key = entry.getKey();
            long jLongValue = entry.getValue().longValue();
            List list2 = (List) map3.get(Integer.valueOf(key.getUid()));
            if (list2 == null || (list = (List) CollectionExtensions.m39815b(list2)) == null) {
                map = mapMo16469C1;
                map2 = map3;
                quickActionCardInfo = null;
            } else {
                Intrinsics3.m34264d(list);
                if (quickActionsViewModel.m5292x(mapMo16469C1, key.getUid())) {
                    CustomFirewallRuleBundle customFirewallRuleBundle = mapMo4126z8.get(Integer.valueOf(key.getUid()));
                    Map<Integer, FirewallNotificationRule> mapMo4089H6 = quickActionsViewModel.firewallManager.mo4089H6();
                    boolean zMo4118m7 = quickActionsViewModel.firewallManager.mo4118m7(key.getUid());
                    boolean zMo4106Y2 = quickActionsViewModel.firewallManager.mo4106Y2();
                    boolean zMo4095O1 = quickActionsViewModel.firewallManager.mo4095O1();
                    boolean zMo10118b = quickActionsViewModel.processManager.mo10118b();
                    map = mapMo16469C1;
                    boolean zMo4088G2 = quickActionsViewModel.firewallManager.mo4088G2();
                    int i10 = g.f4193a[key.getNetworkType().ordinal()];
                    map2 = map3;
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (zMo4118m7) {
                                cVar = c.HasAccessToCellularDueToTemporarilyUnblock;
                            } else if (zMo4106Y2 && customFirewallRuleBundle != null && Intrinsics3.m34262b(customFirewallRuleBundle.getInternetOnCellularIsAllowed(), Boolean.TRUE)) {
                                cVar = c.HasAccessToCellularDueToCustomRule;
                            } else if (zMo4106Y2 && customFirewallRuleBundle != null && Intrinsics3.m34262b(customFirewallRuleBundle.getInternetOnCellularIsAllowed(), Boolean.FALSE)) {
                                cVar = c.HasNoAccessToCellularDueToCustomRule;
                            } else {
                                cVar = ((zMo4095O1 && globalFirewallRule.getInternetOnCellularIsAllowed()) || !zMo4095O1 || globalFirewallRule.getInternetOnCellularIsAllowed()) ? c.HasAccessToCellularDueToGlobalRule : c.HasNoAccessToCellularDueToGlobalRule;
                            }
                        } else if (zMo4118m7) {
                            cVar = c.HasAccessToWiFiDueToTemporarilyUnblock;
                        } else if (zMo4106Y2 && customFirewallRuleBundle != null && Intrinsics3.m34262b(customFirewallRuleBundle.getInternetOnWiFiIsAllowed(), Boolean.TRUE)) {
                            cVar = c.HasAccessToWiFiDueToCustomRule;
                        } else if (zMo4106Y2 && customFirewallRuleBundle != null && Intrinsics3.m34262b(customFirewallRuleBundle.getInternetOnWiFiIsAllowed(), Boolean.FALSE)) {
                            cVar = c.HasNoAccessToWiFiDueToCustomRule;
                        } else {
                            cVar = ((zMo4095O1 && globalFirewallRule.getInternetOnWiFiIsAllowed()) || !zMo4095O1 || globalFirewallRule.getInternetOnWiFiIsAllowed()) ? c.HasAccessToWiFiDueToGlobalRule : c.HasNoAccessToWiFiDueToGlobalRule;
                        }
                        c cVar2 = cVar;
                        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList3.add((String) ((Tuples) it.next()).m27667d());
                        }
                        String str = (String) ((Tuples) _Collections.m28214l0(list)).m27666c();
                        ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4106Y2);
                        Map.Entry entryM39827a = MapExtensions.m39827a(mapMo4089H6, new k(key));
                        quickActionCardInfo = new QuickActionCardInfo(key, jLongValue, arrayList3, str, cVar2, colorStrategyM13529j, (entryM39827a == null || (firewallNotificationRule = (FirewallNotificationRule) entryM39827a.getValue()) == null) ? true : firewallNotificationRule.getNotificationEnabled(), zMo4118m7);
                    }
                } else {
                    map = mapMo16469C1;
                    map2 = map3;
                }
                quickActionCardInfo = null;
            }
            if (quickActionCardInfo != null) {
                arrayList2.add(quickActionCardInfo);
            }
            quickActionsViewModel = this;
            mapMo16469C1 = map;
            map3 = map2;
        }
        return _Collections.m28185S0(arrayList2, new j());
    }

    /* JADX INFO: renamed from: t */
    public final void m5303t(b filter) {
        Intrinsics3.m34267g(filter, "filter");
        this.singleThread.mo34931d(new l(filter));
    }

    /* JADX INFO: renamed from: u */
    public final List<QuickActionCardInfo> m5304u(List<QuickActionCardInfo> list, b bVar) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            QuickActionCardInfo quickActionCardInfo = (QuickActionCardInfo) obj;
            int i10 = g.f4194b[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (quickActionCardInfo.getFirewallState().getHasAccess()) {
                    }
                } else if (!quickActionCardInfo.getFirewallState().getHasAccess()) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5305v() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: w */
    public final HashMap<NetworkActivityEvent, Long> m5306w() {
        List<QuickActionCardInfo> listM5310a;
        Configuration configurationM1363a = this.wholeConfigurationHolder.m1363a();
        if (configurationM1363a == null || (listM5310a = configurationM1363a.m5310a()) == null) {
            return null;
        }
        HashMap<NetworkActivityEvent, Long> map = new HashMap<>();
        for (QuickActionCardInfo quickActionCardInfo : listM5310a) {
            map.put(quickActionCardInfo.getActivity(), Long.valueOf(quickActionCardInfo.getTimeStamp()));
        }
        return map;
    }

    /* JADX INFO: renamed from: y */
    public final void m5307y(FirewallManager.c event) {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: z */
    public final void m5308z() {
        this.singleThread.mo34931d(new n());
    }
}
