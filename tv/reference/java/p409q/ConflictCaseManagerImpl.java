package p409q;

import android.content.Context;
import android.content.Intent;
import android.os.LocaleList;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.activity.NotificationWebsiteRedirectionActivity;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p014B4.Localization;
import p014B4.LocalizationExtensions;
import p016B6.InterfaceC0107a;
import p036E.FilteringLogUpdatedEvent;
import p085J3.NotificationBuilderPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p118N0.StateInfo;
import p126O.ConflictCaseSettingsImpExData;
import p163S0.ProtectionSettingsManager;
import p197V7.StringsJVM;
import p289e.C5307b;
import p289e.C5315j;
import p294e4.TextHolder;
import p319h.AppsProvider;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.Sets2;
import p386n6._Arrays;
import p386n6._Collections;
import p386n6._Sets;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p441t1.ConflictCaseSettingsStorage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.NotificationId;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q.c, reason: use source file name */
/* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 |2\u00020\u0001:\u0003LNPBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020#0&H\u0002¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u00182\u0016\u0010)\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0&\"\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b0\u00101J7\u00106\u001a\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018042\u0006\u0010.\u001a\u00020-2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f02H\u0002¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u0004\u0018\u00010\u001f*\u00020#H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\u001f*\u00020-H\u0002¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u001f*\u00020-2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f0<H\u0002¢\u0006\u0004\b=\u0010>J\u0013\u0010?\u001a\u00020\u001f*\u00020-H\u0002¢\u0006\u0004\b?\u0010;J\u001d\u0010@\u001a\u00020\u00182\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f0&H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\bE\u0010FJ+\u0010J\u001a\u00020I2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0<2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001f02H\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR \u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u001f0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020#0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010]R2\u0010m\u001a\u001e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020i0hj\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020i`j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR0\u0010{\u001a\b\u0012\u0004\u0012\u00020\u001f022\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001f028B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006}"}, m19802d2 = {"Lq/c;", "Lq/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LB0/c;", "notificationManager", "Lh/d;", "appsProvider", "Lt1/c;", "storage", "Ls1/h;", "links", "LS0/a;", "protectionSettingsManager", "LB4/f;", "localization", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LB0/c;Lh/d;Lt1/c;Ls1/h;LS0/a;LB4/f;Lp2/e;Lp2/M;)V", "LE/m;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "r2", "(LE/m;)V", "LN0/i;", "stateInfo", "s2", "(LN0/i;)V", "", "browser", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lq/a;", "o2", "(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;", "", "p2", "()[Lq/a;", "case", "q2", "([Lq/a;)V", "caseDescription", "Lq/d;", "notificationKey", "packageName", "u2", "(Ljava/lang/String;Lq/d;Ljava/lang/String;)V", "", "packageNames", "Lkotlin/Function2;", "LJ3/a;", "g2", "(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;", "t2", "(Lq/a;)Ljava/lang/String;", "n2", "(Lq/d;)Ljava/lang/String;", "", "m2", "(Lq/d;Ljava/util/List;)Ljava/lang/String;", "k2", "m1", "([Ljava/lang/String;)V", "LO/b;", "i2", "()LO/b;", "j2", "(Landroid/content/Context;)Ljava/util/Set;", "excludeCodes", "locales", "", "h2", "(Ljava/util/List;Ljava/util/Set;)Z", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LB0/c;", "e", "Lh/d;", "f", "Lt1/c;", "g", "Ls1/h;", "h", "LS0/a;", IntegerTokenConverter.CONVERTER_KEY, "LB4/f;", "", "Lq/a$c;", "j", "Ljava/util/Map;", "preDefinedCasesForUnsupportedBrowsers", "k", "Ljava/util/List;", "samsungPayLanguagesCodes", "Lq/c$c;", "l", "Lq/c$c;", "assistant", "m", "preDefinedCasesForConflictApplications", "Ljava/util/HashMap;", "Lq/c$e;", "Lkotlin/collections/HashMap;", "n", "Ljava/util/HashMap;", "notificationKeysWithInfo", "Lp2/K;", "o", "Lp2/K;", "notificationsExecutor", "Lq/e;", "p", "Lq/e;", "state", "value", "l2", "()Ljava/util/Set;", "setShownNotificationUniqueIds", "(Ljava/util/Set;)V", "shownNotificationUniqueIds", "q", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConflictCaseManagerImpl implements ConflictCaseManager {

    /* JADX INFO: renamed from: r */
    public static final Logger2 f19538r = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ConflictCaseManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ConflictCaseSettingsStorage storage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Map<String, ConflictCases.c> preDefinedCasesForUnsupportedBrowsers;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final List<String> samsungPayLanguagesCodes;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final c assistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Map<String, ConflictCases> preDefinedCasesForConflictApplications;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public HashMap<NotificationKey, NotificationInfo> notificationKeysWithInfo;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor notificationsExecutor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public State3 state;

    /* JADX INFO: renamed from: q.c$a */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FilteringLogUpdatedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, ConflictCaseManagerImpl.class, "onFilteringLogUpdatedEvent", "onFilteringLogUpdatedEvent(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringLogUpdatedEvent filteringLogUpdatedEvent) {
            m23277t(filteringLogUpdatedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23277t(FilteringLogUpdatedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ConflictCaseManagerImpl) this.receiver).m23273r2(p9);
        }
    }

    /* JADX INFO: renamed from: q.c$b */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public b(Object obj) {
            super(1, obj, ConflictCaseManagerImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m23278t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23278t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ConflictCaseManagerImpl) this.receiver).m23274s2(p9);
        }
    }

    /* JADX INFO: renamed from: q.c$c */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m19802d2 = {"Lq/c$c;", "", "<init>", "()V", "", "", "a", "()Ljava/util/Set;", "defaultShownNotificationUniqueIds", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {
        /* JADX INFO: renamed from: a */
        public final Set<String> m23279a() {
            return Sets2.m22029d();
        }
    }

    /* JADX INFO: renamed from: q.c$e, reason: from toString */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Lq/c$e;", "", "LP3/e;", "notificationId", "", "", "packageNames", "<init>", "(LP3/e;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP3/e;", "()LP3/e;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class NotificationInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final NotificationId notificationId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Set<String> packageNames;

        public NotificationInfo(NotificationId notificationId, Set<String> packageNames) {
            Intrinsics.m19859f(notificationId, "notificationId");
            Intrinsics.m19859f(packageNames, "packageNames");
            this.notificationId = notificationId;
            this.packageNames = packageNames;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NotificationId getNotificationId() {
            return this.notificationId;
        }

        /* JADX INFO: renamed from: b */
        public final Set<String> m23281b() {
            return this.packageNames;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationInfo)) {
                return false;
            }
            NotificationInfo notificationInfo = (NotificationInfo) other;
            return Intrinsics.m19854a(this.notificationId, notificationInfo.notificationId) && Intrinsics.m19854a(this.packageNames, notificationInfo.packageNames);
        }

        public int hashCode() {
            return (this.notificationId.hashCode() * 31) + this.packageNames.hashCode();
        }

        public String toString() {
            return "NotificationInfo(notificationId=" + this.notificationId + ", packageNames=" + this.packageNames + ")";
        }
    }

    /* JADX INFO: renamed from: q.c$f */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19555a;

        static {
            int[] iArr = new int[NotificationKey.values().length];
            try {
                iArr[NotificationKey.ConflictApplications.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationKey.ConflictSamsungPayApplications.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NotificationKey.UnsupportedBrowsers.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19555a = iArr;
        }
    }

    /* JADX INFO: renamed from: q.c$g */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationKey f19557i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f19558j;

        /* JADX INFO: renamed from: q.c$g$a */
        /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19559e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConflictCaseManagerImpl f19560i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ NotificationKey f19561j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Set<String> f19562k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, ConflictCaseManagerImpl conflictCaseManagerImpl, NotificationKey notificationKey, Set<String> set) {
                super(2);
                this.f19559e = context;
                this.f19560i = conflictCaseManagerImpl;
                this.f19561j = notificationKey;
                this.f19562k = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m23283a(PendingIntentPackager onClick, Context it) {
                Intrinsics.m19859f(onClick, "$this$onClick");
                Intrinsics.m19859f(it, "it");
                onClick.m3318g(268435456);
                Intent intentPutExtra = new Intent(this.f19559e, (Class<?>) NotificationWebsiteRedirectionActivity.class).putExtra("url", this.f19560i.m23266k2(this.f19561j));
                Set<String> set = this.f19562k;
                if (!set.isEmpty()) {
                    intentPutExtra.putExtra("extra_package_name", (String[]) set.toArray(new String[0]));
                }
                onClick.m3319h(intentPutExtra);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                m23283a(pendingIntentPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(NotificationKey notificationKey, Set<String> set) {
            super(2);
            this.f19557i = notificationKey;
            this.f19558j = set;
        }

        /* JADX INFO: renamed from: a */
        public final void m23282a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
            Intrinsics.m19859f(context, "context");
            notificationBuilderPackager.getTitle().m14502g(ConflictCaseManagerImpl.this.m23269n2(this.f19557i));
            TextHolder message = notificationBuilderPackager.getMessage();
            ConflictCaseManagerImpl conflictCaseManagerImpl = ConflictCaseManagerImpl.this;
            NotificationKey notificationKey = this.f19557i;
            Set<String> set = this.f19558j;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(conflictCaseManagerImpl.appsProvider.m15270m((String) it.next()));
            }
            message.m14502g(conflictCaseManagerImpl.m23268m2(notificationKey, arrayList));
            notificationBuilderPackager.m2938t(true);
            notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m14500f(C5307b.f12197f);
            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new a(context, ConflictCaseManagerImpl.this, this.f19557i, this.f19558j));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m23282a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q.c$h */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogUpdatedEvent f19564i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FilteringLogUpdatedEvent filteringLogUpdatedEvent) {
            super(0);
            this.f19564i = filteringLogUpdatedEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConflictCases conflictCasesM23270o2;
            if (ConflictCaseManagerImpl.this.state == State3.Standby || (conflictCasesM23270o2 = ConflictCaseManagerImpl.this.m23270o2(this.f19564i.getPackageName(), ConflictCaseManagerImpl.this.protectionSettingsManager.mo5914q0())) == null) {
                return;
            }
            ConflictCaseManagerImpl.this.m23272q2(conflictCasesM23270o2);
        }
    }

    /* JADX INFO: renamed from: q.c$i */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f19565e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConflictCaseManagerImpl f19566i;

        /* JADX INFO: renamed from: q.c$i$a */
        /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19567a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f19567a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(StateInfo stateInfo, ConflictCaseManagerImpl conflictCaseManagerImpl) {
            super(0);
            this.f19565e = stateInfo;
            this.f19566i = conflictCaseManagerImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i9 = a.f19567a[this.f19565e.getState().ordinal()];
            if (i9 != 1 && i9 != 2) {
                if (i9 != 5) {
                    return;
                }
                this.f19566i.state = State3.Watching;
                ConflictCaseManagerImpl conflictCaseManagerImpl = this.f19566i;
                ConflictCases[] conflictCasesArrM23271p2 = conflictCaseManagerImpl.m23271p2();
                conflictCaseManagerImpl.m23272q2((ConflictCases[]) Arrays.copyOf(conflictCasesArrM23271p2, conflictCasesArrM23271p2.length));
                return;
            }
            this.f19566i.state = State3.Standby;
            Collection collectionValues = this.f19566i.notificationKeysWithInfo.values();
            Intrinsics.m19858e(collectionValues, "<get-values>(...)");
            ConflictCaseManagerImpl conflictCaseManagerImpl2 = this.f19566i;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                conflictCaseManagerImpl2.notificationManager.m5095k(((NotificationInfo) it.next()).getNotificationId());
            }
            this.f19566i.notificationKeysWithInfo.clear();
        }
    }

    /* JADX INFO: renamed from: q.c$j */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String[] f19568e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConflictCaseManagerImpl f19569i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String[] strArr, ConflictCaseManagerImpl conflictCaseManagerImpl) {
            super(0);
            this.f19568e = strArr;
            this.f19569i = conflictCaseManagerImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConflictCaseManagerImpl.f19538r.debug("Add " + _Arrays.m22195b0(this.f19568e, ",", null, null, 0, null, null, 62, null) + " to the shown notifications");
            this.f19569i.storage.mo24463b(_Sets.m22039n(this.f19569i.m23267l2(), this.f19568e));
        }
    }

    public ConflictCaseManagerImpl(Context context, NotificationManager notificationManager, AppsProvider appsProvider, ConflictCaseSettingsStorage storage, Links links, ProtectionSettingsManager protectionSettingsManager, Localization localization, Bus bus, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.appsProvider = appsProvider;
        this.storage = storage;
        this.links = links;
        this.protectionSettingsManager = protectionSettingsManager;
        this.localization = localization;
        SuspiciousApp.c cVar = SuspiciousApp.c.f19573b;
        Tuples tuplesM21624a = Tuples3.m21624a(cVar.getPackageName(), new ConflictCases.c(cVar, null, 2, null));
        SuspiciousApp.d dVar = SuspiciousApp.d.f19574b;
        Tuples tuplesM21624a2 = Tuples3.m21624a(dVar.getPackageName(), new ConflictCases.c(dVar, null, 2, null));
        SuspiciousApp.n nVar = SuspiciousApp.n.f19584b;
        Tuples tuplesM21624a3 = Tuples3.m21624a(nVar.getPackageName(), new ConflictCases.c(nVar, null, 2, null));
        SuspiciousApp.o oVar = SuspiciousApp.o.f19585b;
        Tuples tuplesM21624a4 = Tuples3.m21624a(oVar.getPackageName(), new ConflictCases.c(oVar, null, 2, null));
        SuspiciousApp.l lVar = SuspiciousApp.l.f19582b;
        Tuples tuplesM21624a5 = Tuples3.m21624a(lVar.getPackageName(), new ConflictCases.c(lVar, null, 2, null));
        SuspiciousApp.m mVar = SuspiciousApp.m.f19583b;
        Tuples tuplesM21624a6 = Tuples3.m21624a(mVar.getPackageName(), new ConflictCases.c(mVar, null, 2, null));
        SuspiciousApp.g gVar = SuspiciousApp.g.f19577b;
        Tuples tuplesM21624a7 = Tuples3.m21624a(gVar.getPackageName(), new ConflictCases.c(gVar, null, 2, null));
        SuspiciousApp.f fVar = SuspiciousApp.f.f19576b;
        Tuples tuplesM21624a8 = Tuples3.m21624a(fVar.getPackageName(), new ConflictCases.c(fVar, null, 2, null));
        SuspiciousApp.a aVar = SuspiciousApp.a.f19571b;
        String packageName = aVar.getPackageName();
        RoutingMode routingMode = RoutingMode.ManualProxy;
        Tuples tuplesM21624a9 = Tuples3.m21624a(packageName, new ConflictCases.c(aVar, routingMode));
        SuspiciousApp.b bVar = SuspiciousApp.b.f19572b;
        this.preDefinedCasesForUnsupportedBrowsers = Maps2.m21989k(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, tuplesM21624a4, tuplesM21624a5, tuplesM21624a6, tuplesM21624a7, tuplesM21624a8, tuplesM21624a9, Tuples3.m21624a(bVar.getPackageName(), new ConflictCases.c(bVar, routingMode)));
        List<String> listM22328p = Collections5.m22328p("ko", "ko-KR");
        this.samsungPayLanguagesCodes = listM22328p;
        this.assistant = new c();
        SuspiciousApp.k kVar = SuspiciousApp.k.f19581b;
        String packageName2 = kVar.getPackageName();
        RoutingMode routingMode2 = RoutingMode.LocalVpn;
        Tuples tuplesM21624a10 = Tuples3.m21624a(packageName2, new ConflictCases.a(kVar, routingMode2));
        SuspiciousApp.e eVar = SuspiciousApp.e.f19575b;
        Tuples tuplesM21624a11 = Tuples3.m21624a(eVar.getPackageName(), new ConflictCases.a(eVar, routingMode2));
        SuspiciousApp.h hVar = SuspiciousApp.h.f19578b;
        Tuples tuplesM21624a12 = Tuples3.m21624a(hVar.getPackageName(), new ConflictCases.b(hVar, routingMode2, listM22328p));
        SuspiciousApp.j jVar = SuspiciousApp.j.f19580b;
        Tuples tuplesM21624a13 = Tuples3.m21624a(jVar.getPackageName(), new ConflictCases.b(jVar, routingMode2, listM22328p));
        SuspiciousApp.i iVar = SuspiciousApp.i.f19579b;
        this.preDefinedCasesForConflictApplications = Maps2.m21989k(tuplesM21624a10, tuplesM21624a11, tuplesM21624a12, tuplesM21624a13, Tuples3.m21624a(iVar.getPackageName(), new ConflictCases.b(iVar, routingMode2, listM22328p)));
        this.notificationKeysWithInfo = new HashMap<>();
        this.notificationsExecutor = threading.mo22973b("conflict-notifications");
        this.state = State3.Standby;
        bus.mo23021c(Reflection.m19809b(FilteringLogUpdatedEvent.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new b(this));
        f19538r.info("Conflict Case manager is initialized");
    }

    /* JADX INFO: renamed from: g2 */
    public final Function2<NotificationBuilderPackager, Context, Unit> m23262g2(NotificationKey notificationKey, Set<String> packageNames) {
        return new g(notificationKey, packageNames);
    }

    /* JADX INFO: renamed from: h2 */
    public boolean m23263h2(List<String> excludeCodes, Set<String> locales) {
        Intrinsics.m19859f(excludeCodes, "excludeCodes");
        Intrinsics.m19859f(locales, "locales");
        if ((excludeCodes instanceof Collection) && excludeCodes.isEmpty()) {
            return false;
        }
        for (String str : excludeCodes) {
            if (!(locales instanceof Collection) || !locales.isEmpty()) {
                Iterator<T> it = locales.iterator();
                while (it.hasNext()) {
                    if (StringsJVM.m7142x((String) it.next(), str, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: i2, reason: merged with bridge method [inline-methods] */
    public ConflictCaseSettingsImpExData mo44P1() {
        return new ConflictCaseSettingsImpExData(this.storage.mo24462a());
    }

    /* JADX INFO: renamed from: j2 */
    public Set<String> m23265j2(Context context) {
        Intrinsics.m19859f(context, "context");
        HashSet hashSetM21898X0 = _Collections.m21898X0(LocalizationExtensions.m371a(this.localization, context, f19538r));
        hashSetM21898X0.add(this.localization.m369a().getLanguage());
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (!(!locales.isEmpty())) {
            locales = null;
        }
        if (locales != null) {
            hashSetM21898X0.add(locales.get(0).getLanguage());
        }
        return hashSetM21898X0;
    }

    /* JADX INFO: renamed from: k2 */
    public final String m23266k2(NotificationKey notificationKey) {
        int i9 = f.f19555a[notificationKey.ordinal()];
        if (i9 == 1) {
            return this.links.mo15084y();
        }
        if (i9 == 2) {
            return this.links.mo15080u();
        }
        if (i9 == 3) {
            return this.links.mo15069j();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l2 */
    public final Set<String> m23267l2() {
        Set<String> setMo24462a = this.storage.mo24462a();
        return setMo24462a == null ? this.assistant.m23279a() : setMo24462a;
    }

    @Override // p409q.ConflictCaseManager
    /* JADX INFO: renamed from: m1 */
    public void mo23244m1(String[] packageNames) {
        Intrinsics.m19859f(packageNames, "packageNames");
        this.notificationsExecutor.mo22949a(new j(packageNames, this));
    }

    /* JADX INFO: renamed from: m2 */
    public final String m23268m2(NotificationKey notificationKey, List<String> list) {
        String string;
        int i9 = f.f19555a[notificationKey.ordinal()];
        if (i9 == 1) {
            string = this.context.getString(C5315j.f12556H, _Collections.m21932v0(list, ", ", null, null, 0, null, null, 62, null));
        } else if (i9 == 2) {
            string = this.context.getString(C5315j.f12562I);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.context.getString(C5315j.f12580L, _Collections.m21932v0(list, ", ", null, null, 0, null, null, 62, null));
        }
        Intrinsics.m19856c(string);
        return string;
    }

    /* JADX INFO: renamed from: n2 */
    public final String m23269n2(NotificationKey notificationKey) {
        String string;
        int i9 = f.f19555a[notificationKey.ordinal()];
        if (i9 == 1) {
            string = this.context.getString(C5315j.f12574K);
        } else if (i9 == 2) {
            string = this.context.getString(C5315j.f12568J);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.context.getString(C5315j.f12586M);
        }
        Intrinsics.m19856c(string);
        return string;
    }

    /* JADX INFO: renamed from: o2 */
    public final ConflictCases m23270o2(String browser, RoutingMode routingMode) {
        if (m23267l2().contains(browser)) {
            f19538r.debug("App conflict notification for " + browser + " was shown earlier");
            return null;
        }
        ConflictCases.c cVar = this.preDefinedCasesForUnsupportedBrowsers.get(browser);
        if (cVar == null) {
            return null;
        }
        if (cVar.getRoutingMode() == null || cVar.getRoutingMode() == routingMode) {
            return cVar;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX INFO: renamed from: p2 */
    public final ConflictCases[] m23271p2() {
        List<AppsProvider.d> listMo15267a = this.appsProvider.mo15267a(false);
        ArrayList arrayList = new ArrayList();
        for (AppsProvider.d dVar : listMo15267a) {
            ConflictCases conflictCases = null;
            if (m23267l2().contains(dVar.getPackageName())) {
                f19538r.debug("App conflict notification for " + dVar.getPackageName() + " was shown earlier");
            } else {
                ConflictCases conflictCases2 = this.preDefinedCasesForConflictApplications.get(dVar.getPackageName());
                if (conflictCases2 instanceof ConflictCases.a) {
                    ConflictCases.a aVar = (ConflictCases.a) conflictCases2;
                    if (aVar.getRoutingMode() == null || aVar.getRoutingMode() == this.protectionSettingsManager.mo5914q0()) {
                        conflictCases = conflictCases2;
                    }
                } else if (conflictCases2 instanceof ConflictCases.b) {
                    ConflictCases.b bVar = (ConflictCases.b) conflictCases2;
                    if ((bVar.getRoutingMode() == null || bVar.getRoutingMode() == this.protectionSettingsManager.mo5914q0()) && m23263h2(bVar.m23239c(), m23265j2(this.context))) {
                        conflictCases = conflictCases2;
                    }
                }
            }
            if (conflictCases != null) {
                arrayList.add(conflictCases);
            }
        }
        return (ConflictCases[]) arrayList.toArray(new ConflictCases[0]);
    }

    /* JADX INFO: renamed from: q2 */
    public final void m23272q2(ConflictCases... conflictCasesArr) {
        for (ConflictCases conflictCases : _Arrays.m22170G(conflictCasesArr)) {
            m23276u2(conflictCases.getDescription(), conflictCases.getNotificationKey(), m23275t2(conflictCases));
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m23273r2(FilteringLogUpdatedEvent event) {
        this.notificationsExecutor.mo22949a(new h(event));
    }

    /* JADX INFO: renamed from: s2 */
    public final void m23274s2(StateInfo stateInfo) {
        this.notificationsExecutor.mo22949a(new i(stateInfo, this));
    }

    /* JADX INFO: renamed from: t2 */
    public final String m23275t2(ConflictCases conflictCases) {
        if (conflictCases instanceof ConflictCases.c) {
            return ((ConflictCases.c) conflictCases).getSuspiciousApp().getPackageName();
        }
        if (conflictCases instanceof ConflictCases.a) {
            return ((ConflictCases.a) conflictCases).getSuspiciousApp().getPackageName();
        }
        if (conflictCases instanceof ConflictCases.b) {
            return ((ConflictCases.b) conflictCases).getSuspiciousApp().getPackageName();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: u2 */
    public final void m23276u2(String caseDescription, NotificationKey notificationKey, String packageName) {
        Set<String> hashSet;
        f19538r.debug("The conflict case '" + caseDescription + "' is occurred, let's show the notification");
        NotificationInfo notificationInfo = this.notificationKeysWithInfo.get(notificationKey);
        if (notificationInfo == null || (hashSet = notificationInfo.m23281b()) == null) {
            hashSet = new HashSet<>();
        }
        if (packageName != null) {
            hashSet.add(packageName);
        }
        Function2<NotificationBuilderPackager, Context, Unit> function2M23262g2 = m23262g2(notificationKey, hashSet);
        NotificationInfo notificationInfo2 = this.notificationKeysWithInfo.get(notificationKey);
        if (notificationInfo2 == null) {
            this.notificationKeysWithInfo.put(notificationKey, new NotificationInfo(NotificationManager2.a.m5122b(this.notificationManager, ChannelInfo.AppConflict, function2M23262g2, null, 4, null), hashSet));
        } else {
            NotificationManager2.a.m5123c(this.notificationManager, ChannelInfo.AppConflict, notificationInfo2.getNotificationId(), function2M23262g2, null, 8, null);
        }
    }
}
