package p469s;

import android.content.Context;
import android.content.Intent;
import android.os.LocaleList;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.NotificationWebsiteRedirectionActivity;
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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.Links;
import p042E1.ConflictCaseSettingsStorage;
import p056F5.Localization;
import p056F5.LocalizationExtensions;
import p060G.FilteringLogUpdatedEvent;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p095J4.NotificationBuilderPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p139N8.StringsJVM;
import p180S.ConflictCaseSettingsImpExData;
import p191T0.StateInfo;
import p241Y0.ProtectionSettingsManager;
import p315e.C7986b;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.Sets2;
import p334f7._Arrays;
import p334f7._Collections;
import p334f7._Sets;
import p348h.AppsProvider;
import p365i5.TextHolder;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p558S4.NotificationId;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s.c, reason: use source file name */
/* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u007f2\u00020\u0001:\u0003OQSBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J+\u0010)\u001a\u00020(2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J!\u00107\u001a\u0004\u0018\u0001062\u0006\u00103\u001a\u00020\u00172\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\b\u0012\u0004\u0012\u0002060\u0016H\u0002¢\u0006\u0004\b9\u0010:J'\u0010<\u001a\u00020\u00192\u0016\u0010;\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001060\u0016\"\u0004\u0018\u000106H\u0002¢\u0006\u0004\b<\u0010=J)\u0010B\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00172\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bB\u0010CJ7\u0010F\u001a\u0014\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00190D2\u0006\u0010@\u001a\u00020?2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\u0002¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u0004\u0018\u00010\u0017*\u000206H\u0002¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00020\u0017*\u00020?H\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u00020\u0017*\u00020?2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170%H\u0002¢\u0006\u0004\bL\u0010MJ\u0013\u0010N\u001a\u00020\u0017*\u00020?H\u0002¢\u0006\u0004\bN\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00170%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002060]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010`R2\u0010p\u001a\u001e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020l0kj\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020l`m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR0\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00170\"8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}¨\u0006\u0080\u0001"}, m34209d2 = {"Ls/c;", "Ls/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LG0/c;", "notificationManager", "Lh/d;", "appsProvider", "LE1/c;", "storage", "LD1/h;", "links", "LY0/c;", "protectionSettingsManager", "LF5/f;", "localization", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LG0/c;Lh/d;LE1/c;LD1/h;LY0/c;LF5/f;Lm3/e;Lm3/N;)V", "", "", "packageNames", "Le7/E;", "U7", "([Ljava/lang/String;)V", "LS/c;", "Ab", "()LS/c;", "params", "xb", "(LS/c;)V", "", "Bb", "(Landroid/content/Context;)Ljava/util/Set;", "", "excludeCodes", "locales", "", "zb", "(Ljava/util/List;Ljava/util/Set;)Z", "LG/o;", NotificationCompat.CATEGORY_EVENT, "Jb", "(LG/o;)V", "LT0/i;", "stateInfo", "Kb", "(LT0/i;)V", "browser", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Ls/a;", "Gb", "(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Ls/a;", "Hb", "()[Ls/a;", "case", "Ib", "([Ls/a;)V", "caseDescription", "Ls/d;", "notificationKey", "packageName", "Mb", "(Ljava/lang/String;Ls/d;Ljava/lang/String;)V", "Lkotlin/Function2;", "LJ4/a;", "yb", "(Ls/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;", "Lb", "(Ls/a;)Ljava/lang/String;", "Fb", "(Ls/d;)Ljava/lang/String;", "Eb", "(Ls/d;Ljava/util/List;)Ljava/lang/String;", "Cb", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LG0/c;", "e", "Lh/d;", "f", "LE1/c;", "g", "LD1/h;", "h", "LY0/c;", IntegerTokenConverter.CONVERTER_KEY, "LF5/f;", "", "Ls/a$c;", "j", "Ljava/util/Map;", "preDefinedCasesForUnsupportedBrowsers", "k", "Ljava/util/List;", "samsungPayLanguagesCodes", "Ls/c$c;", "l", "Ls/c$c;", "assistant", "m", "preDefinedCasesForConflictApplications", "Ljava/util/HashMap;", "Ls/c$e;", "Lkotlin/collections/HashMap;", "n", "Ljava/util/HashMap;", "notificationKeysWithInfo", "Lm3/L;", "o", "Lm3/L;", "notificationsExecutor", "Ls/e;", "p", "Ls/e;", "state", "value", "Db", "()Ljava/util/Set;", "setShownNotificationUniqueIds", "(Ljava/util/Set;)V", "shownNotificationUniqueIds", "q", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConflictCaseManagerImpl implements ConflictCaseManager {

    /* JADX INFO: renamed from: r */
    public static final Logger2 f39610r = LoggerFactory.f756a.m1215b(Reflection.m34216b(ConflictCaseManager.class));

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
    public State5 state;

    /* JADX INFO: renamed from: s.c$a */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FilteringLogUpdatedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, ConflictCaseManagerImpl.class, "onFilteringLogUpdatedEvent", "onFilteringLogUpdatedEvent(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m37854b(FilteringLogUpdatedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ConflictCaseManagerImpl) this.receiver).m37847Jb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringLogUpdatedEvent filteringLogUpdatedEvent) {
            m37854b(filteringLogUpdatedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: s.c$b */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public b(Object obj) {
            super(1, obj, ConflictCaseManagerImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m37855b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ConflictCaseManagerImpl) this.receiver).m37848Kb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m37855b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: s.c$c */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m34209d2 = {"Ls/c$c;", "", "<init>", "()V", "", "", "a", "()Ljava/util/Set;", "defaultShownNotificationUniqueIds", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {
        /* JADX INFO: renamed from: a */
        public final Set<String> m37856a() {
            return Sets2.m28321d();
        }
    }

    /* JADX INFO: renamed from: s.c$e, reason: from toString */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Ls/c$e;", "", "LS4/e;", "notificationId", "", "", "packageNames", "<init>", "(LS4/e;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS4/e;", "()LS4/e;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class NotificationInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final NotificationId notificationId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Set<String> packageNames;

        public NotificationInfo(NotificationId notificationId, Set<String> packageNames) {
            Intrinsics3.m34267g(notificationId, "notificationId");
            Intrinsics3.m34267g(packageNames, "packageNames");
            this.notificationId = notificationId;
            this.packageNames = packageNames;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NotificationId getNotificationId() {
            return this.notificationId;
        }

        /* JADX INFO: renamed from: b */
        public final Set<String> m37858b() {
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
            return Intrinsics3.m34262b(this.notificationId, notificationInfo.notificationId) && Intrinsics3.m34262b(this.packageNames, notificationInfo.packageNames);
        }

        public int hashCode() {
            return (this.notificationId.hashCode() * 31) + this.packageNames.hashCode();
        }

        public String toString() {
            return "NotificationInfo(notificationId=" + this.notificationId + ", packageNames=" + this.packageNames + ")";
        }
    }

    /* JADX INFO: renamed from: s.c$f */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39627a;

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
            f39627a = iArr;
        }
    }

    /* JADX INFO: renamed from: s.c$g */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NotificationKey f39629i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f39630j;

        /* JADX INFO: renamed from: s.c$g$a */
        /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f39631e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConflictCaseManagerImpl f39632i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ NotificationKey f39633j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Set<String> f39634k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, ConflictCaseManagerImpl conflictCaseManagerImpl, NotificationKey notificationKey, Set<String> set) {
                super(2);
                this.f39631e = context;
                this.f39632i = conflictCaseManagerImpl;
                this.f39633j = notificationKey;
                this.f39634k = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m37860a(PendingIntentPackager onClick, Context it) {
                Intrinsics3.m34267g(onClick, "$this$onClick");
                Intrinsics3.m34267g(it, "it");
                onClick.m7190g(268435456);
                Intent intentPutExtra = new Intent(this.f39631e, (Class<?>) NotificationWebsiteRedirectionActivity.class).putExtra("url", this.f39632i.m37840Cb(this.f39633j));
                Set<String> set = this.f39634k;
                if (!set.isEmpty()) {
                    intentPutExtra.putExtra("extra_package_name", (String[]) set.toArray(new String[0]));
                }
                onClick.m7191h(intentPutExtra);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                m37860a(pendingIntentPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(NotificationKey notificationKey, Set<String> set) {
            super(2);
            this.f39629i = notificationKey;
            this.f39630j = set;
        }

        /* JADX INFO: renamed from: a */
        public final void m37859a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
            Intrinsics3.m34267g(context, "context");
            notificationBuilderPackager.getTitle().m29802h(ConflictCaseManagerImpl.this.m37843Fb(this.f39629i));
            TextHolder message = notificationBuilderPackager.getMessage();
            ConflictCaseManagerImpl conflictCaseManagerImpl = ConflictCaseManagerImpl.this;
            NotificationKey notificationKey = this.f39629i;
            Set<String> set = this.f39630j;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(conflictCaseManagerImpl.appsProvider.m29375m((String) it.next()));
            }
            message.m29802h(conflictCaseManagerImpl.m37842Eb(notificationKey, arrayList));
            notificationBuilderPackager.m6847t(true);
            notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m29800g(C7986b.f27303x);
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new a(context, ConflictCaseManagerImpl.this, this.f39629i, this.f39630j));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m37859a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: s.c$h */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogUpdatedEvent f39636i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FilteringLogUpdatedEvent filteringLogUpdatedEvent) {
            super(0);
            this.f39636i = filteringLogUpdatedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConflictCases conflictCasesM37844Gb;
            if (ConflictCaseManagerImpl.this.state == State5.Standby || (conflictCasesM37844Gb = ConflictCaseManagerImpl.this.m37844Gb(this.f39636i.getPackageName(), ConflictCaseManagerImpl.this.protectionSettingsManager.mo13726w3())) == null) {
                return;
            }
            ConflictCaseManagerImpl.this.m37846Ib(conflictCasesM37844Gb);
        }
    }

    /* JADX INFO: renamed from: s.c$i */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f39637e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConflictCaseManagerImpl f39638i;

        /* JADX INFO: renamed from: s.c$i$a */
        /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f39639a;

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
                f39639a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(StateInfo stateInfo, ConflictCaseManagerImpl conflictCaseManagerImpl) {
            super(0);
            this.f39637e = stateInfo;
            this.f39638i = conflictCaseManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i10 = a.f39639a[this.f39637e.getState().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 5) {
                    return;
                }
                this.f39638i.state = State5.Watching;
                ConflictCaseManagerImpl conflictCaseManagerImpl = this.f39638i;
                ConflictCases[] conflictCasesArrM37845Hb = conflictCaseManagerImpl.m37845Hb();
                conflictCaseManagerImpl.m37846Ib((ConflictCases[]) Arrays.copyOf(conflictCasesArrM37845Hb, conflictCasesArrM37845Hb.length));
                return;
            }
            this.f39638i.state = State5.Standby;
            Collection collectionValues = this.f39638i.notificationKeysWithInfo.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            ConflictCaseManagerImpl conflictCaseManagerImpl2 = this.f39638i;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                conflictCaseManagerImpl2.notificationManager.m10791k(((NotificationInfo) it.next()).getNotificationId());
            }
            this.f39638i.notificationKeysWithInfo.clear();
        }
    }

    /* JADX INFO: renamed from: s.c$j */
    /* JADX INFO: compiled from: ConflictCaseManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String[] f39640e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConflictCaseManagerImpl f39641i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String[] strArr, ConflictCaseManagerImpl conflictCaseManagerImpl) {
            super(0);
            this.f39640e = strArr;
            this.f39641i = conflictCaseManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConflictCaseManagerImpl.f39610r.debug("Add " + _Arrays.m28497e0(this.f39640e, ",", null, null, 0, null, null, 62, null) + " to the shown notifications");
            this.f39641i.storage.mo2530b(_Sets.m28331n(this.f39641i.m37841Db(), this.f39640e));
        }
    }

    public ConflictCaseManagerImpl(Context context, NotificationManager notificationManager, AppsProvider appsProvider, ConflictCaseSettingsStorage storage, Links links, ProtectionSettingsManager protectionSettingsManager, Localization localization, Bus bus, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.appsProvider = appsProvider;
        this.storage = storage;
        this.links = links;
        this.protectionSettingsManager = protectionSettingsManager;
        this.localization = localization;
        SuspiciousApp.c cVar = SuspiciousApp.c.f39645b;
        Tuples tuplesM27680a = Tuples3.m27680a(cVar.getPackageName(), new ConflictCases.c(cVar, null, 2, null));
        SuspiciousApp.d dVar = SuspiciousApp.d.f39646b;
        Tuples tuplesM27680a2 = Tuples3.m27680a(dVar.getPackageName(), new ConflictCases.c(dVar, null, 2, null));
        SuspiciousApp.n nVar = SuspiciousApp.n.f39656b;
        Tuples tuplesM27680a3 = Tuples3.m27680a(nVar.getPackageName(), new ConflictCases.c(nVar, null, 2, null));
        SuspiciousApp.o oVar = SuspiciousApp.o.f39657b;
        Tuples tuplesM27680a4 = Tuples3.m27680a(oVar.getPackageName(), new ConflictCases.c(oVar, null, 2, null));
        SuspiciousApp.l lVar = SuspiciousApp.l.f39654b;
        Tuples tuplesM27680a5 = Tuples3.m27680a(lVar.getPackageName(), new ConflictCases.c(lVar, null, 2, null));
        SuspiciousApp.m mVar = SuspiciousApp.m.f39655b;
        Tuples tuplesM27680a6 = Tuples3.m27680a(mVar.getPackageName(), new ConflictCases.c(mVar, null, 2, null));
        SuspiciousApp.g gVar = SuspiciousApp.g.f39649b;
        Tuples tuplesM27680a7 = Tuples3.m27680a(gVar.getPackageName(), new ConflictCases.c(gVar, null, 2, null));
        SuspiciousApp.f fVar = SuspiciousApp.f.f39648b;
        Tuples tuplesM27680a8 = Tuples3.m27680a(fVar.getPackageName(), new ConflictCases.c(fVar, null, 2, null));
        SuspiciousApp.a aVar = SuspiciousApp.a.f39643b;
        String packageName = aVar.getPackageName();
        RoutingMode routingMode = RoutingMode.ManualProxy;
        Tuples tuplesM27680a9 = Tuples3.m27680a(packageName, new ConflictCases.c(aVar, routingMode));
        SuspiciousApp.b bVar = SuspiciousApp.b.f39644b;
        this.preDefinedCasesForUnsupportedBrowsers = Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, tuplesM27680a4, tuplesM27680a5, tuplesM27680a6, tuplesM27680a7, tuplesM27680a8, tuplesM27680a9, Tuples3.m27680a(bVar.getPackageName(), new ConflictCases.c(bVar, routingMode)));
        List<String> listM28627p = Collections4.m28627p("ko", "ko-KR");
        this.samsungPayLanguagesCodes = listM28627p;
        this.assistant = new c();
        SuspiciousApp.k kVar = SuspiciousApp.k.f39653b;
        String packageName2 = kVar.getPackageName();
        RoutingMode routingMode2 = RoutingMode.LocalVpn;
        Tuples tuplesM27680a10 = Tuples3.m27680a(packageName2, new ConflictCases.a(kVar, routingMode2));
        SuspiciousApp.e eVar = SuspiciousApp.e.f39647b;
        Tuples tuplesM27680a11 = Tuples3.m27680a(eVar.getPackageName(), new ConflictCases.a(eVar, routingMode2));
        SuspiciousApp.h hVar = SuspiciousApp.h.f39650b;
        Tuples tuplesM27680a12 = Tuples3.m27680a(hVar.getPackageName(), new ConflictCases.b(hVar, routingMode2, listM28627p));
        SuspiciousApp.j jVar = SuspiciousApp.j.f39652b;
        Tuples tuplesM27680a13 = Tuples3.m27680a(jVar.getPackageName(), new ConflictCases.b(jVar, routingMode2, listM28627p));
        SuspiciousApp.i iVar = SuspiciousApp.i.f39651b;
        this.preDefinedCasesForConflictApplications = Maps2.m28281k(tuplesM27680a10, tuplesM27680a11, tuplesM27680a12, tuplesM27680a13, Tuples3.m27680a(iVar.getPackageName(), new ConflictCases.b(iVar, routingMode2, listM28627p)));
        this.notificationKeysWithInfo = new HashMap<>();
        this.notificationsExecutor = threading.mo34954b("conflict-notifications");
        this.state = State5.Standby;
        bus.mo35002b(Reflection.m34216b(FilteringLogUpdatedEvent.class), false, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new b(this));
        f39610r.info("Conflict Case manager is initialized");
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: Ab, reason: merged with bridge method [inline-methods] */
    public ConflictCaseSettingsImpExData mo1066sb() {
        return new ConflictCaseSettingsImpExData(this.storage.mo2529a());
    }

    /* JADX INFO: renamed from: Bb */
    public Set<String> m37839Bb(Context context) {
        Intrinsics3.m34267g(context, "context");
        HashSet hashSetM28190X0 = _Collections.m28190X0(LocalizationExtensions.m3189a(this.localization, context, f39610r));
        hashSetM28190X0.add(this.localization.m3187a().getLanguage());
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (!(!locales.isEmpty())) {
            locales = null;
        }
        if (locales != null) {
            hashSetM28190X0.add(locales.get(0).getLanguage());
        }
        return hashSetM28190X0;
    }

    /* JADX INFO: renamed from: Cb */
    public final String m37840Cb(NotificationKey notificationKey) {
        int i10 = f.f39627a[notificationKey.ordinal()];
        if (i10 == 1) {
            return this.links.mo1622L();
        }
        if (i10 == 2) {
            return this.links.mo1617G();
        }
        if (i10 == 3) {
            return this.links.mo1659p();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: Db */
    public final Set<String> m37841Db() {
        Set<String> setMo2529a = this.storage.mo2529a();
        return setMo2529a == null ? this.assistant.m37856a() : setMo2529a;
    }

    /* JADX INFO: renamed from: Eb */
    public final String m37842Eb(NotificationKey notificationKey, List<String> list) {
        String string;
        int i10 = f.f39627a[notificationKey.ordinal()];
        if (i10 == 1) {
            string = this.context.getString(C7996l.f29597Z4, _Collections.m28223u0(list, ", ", null, null, 0, null, null, 62, null));
        } else if (i10 == 2) {
            string = this.context.getString(C7996l.f29640a5);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.context.getString(C7996l.f29768d5, _Collections.m28223u0(list, ", ", null, null, 0, null, null, 62, null));
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: Fb */
    public final String m37843Fb(NotificationKey notificationKey) {
        String string;
        int i10 = f.f39627a[notificationKey.ordinal()];
        if (i10 == 1) {
            string = this.context.getString(C7996l.f29725c5);
        } else if (i10 == 2) {
            string = this.context.getString(C7996l.f29683b5);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.context.getString(C7996l.f29811e5);
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: Gb */
    public final ConflictCases m37844Gb(String browser, RoutingMode routingMode) {
        if (m37841Db().contains(browser)) {
            f39610r.debug("App conflict notification for " + browser + " was shown earlier");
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
    /* JADX INFO: renamed from: Hb */
    public final ConflictCases[] m37845Hb() {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        ArrayList arrayList = new ArrayList();
        for (AppsProvider.d dVar : listMo29372a) {
            ConflictCases conflictCases = null;
            if (m37841Db().contains(dVar.getPackageName())) {
                f39610r.debug("App conflict notification for " + dVar.getPackageName() + " was shown earlier");
            } else {
                ConflictCases conflictCases2 = this.preDefinedCasesForConflictApplications.get(dVar.getPackageName());
                if (conflictCases2 instanceof ConflictCases.a) {
                    ConflictCases.a aVar = (ConflictCases.a) conflictCases2;
                    if (aVar.getRoutingMode() == null || aVar.getRoutingMode() == this.protectionSettingsManager.mo13726w3()) {
                        conflictCases = conflictCases2;
                    }
                } else if (conflictCases2 instanceof ConflictCases.b) {
                    ConflictCases.b bVar = (ConflictCases.b) conflictCases2;
                    if ((bVar.getRoutingMode() == null || bVar.getRoutingMode() == this.protectionSettingsManager.mo13726w3()) && m37853zb(bVar.m37815c(), m37839Bb(this.context))) {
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

    /* JADX INFO: renamed from: Ib */
    public final void m37846Ib(ConflictCases... conflictCasesArr) {
        for (ConflictCases conflictCases : _Arrays.m28464G(conflictCasesArr)) {
            m37850Mb(conflictCases.getDescription(), conflictCases.getNotificationKey(), m37849Lb(conflictCases));
        }
    }

    /* JADX INFO: renamed from: Jb */
    public final void m37847Jb(FilteringLogUpdatedEvent event) {
        this.notificationsExecutor.mo34931d(new h(event));
    }

    /* JADX INFO: renamed from: Kb */
    public final void m37848Kb(StateInfo stateInfo) {
        this.notificationsExecutor.mo34931d(new i(stateInfo, this));
    }

    /* JADX INFO: renamed from: Lb */
    public final String m37849Lb(ConflictCases conflictCases) {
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

    /* JADX INFO: renamed from: Mb */
    public final void m37850Mb(String caseDescription, NotificationKey notificationKey, String packageName) {
        Set<String> hashSet;
        f39610r.debug("The conflict case '" + caseDescription + "' is occurred, let's show the notification");
        NotificationInfo notificationInfo = this.notificationKeysWithInfo.get(notificationKey);
        if (notificationInfo == null || (hashSet = notificationInfo.m37858b()) == null) {
            hashSet = new HashSet<>();
        }
        if (packageName != null) {
            hashSet.add(packageName);
        }
        Function2<NotificationBuilderPackager, Context, Unit> function2M37852yb = m37852yb(notificationKey, hashSet);
        NotificationInfo notificationInfo2 = this.notificationKeysWithInfo.get(notificationKey);
        if (notificationInfo2 == null) {
            this.notificationKeysWithInfo.put(notificationKey, new NotificationInfo(NotificationManager2.a.m10818b(this.notificationManager, ChannelInfo.AppConflict, function2M37852yb, null, 4, null), hashSet));
        } else {
            NotificationManager2.a.m10819c(this.notificationManager, ChannelInfo.AppConflict, notificationInfo2.getNotificationId(), function2M37852yb, null, 8, null);
        }
    }

    @Override // p469s.ConflictCaseManager
    /* JADX INFO: renamed from: U7 */
    public void mo37820U7(String[] packageNames) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.notificationsExecutor.mo34931d(new j(packageNames, this));
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: xb, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(ConflictCaseSettingsImpExData params) {
        Intrinsics3.m34267g(params, "params");
        Set<String> setM10546b = params.m10546b();
        if (setM10546b != null) {
            this.storage.mo2530b(setM10546b);
        }
    }

    /* JADX INFO: renamed from: yb */
    public final Function2<NotificationBuilderPackager, Context, Unit> m37852yb(NotificationKey notificationKey, Set<String> packageNames) {
        return new g(notificationKey, packageNames);
    }

    /* JADX INFO: renamed from: zb */
    public boolean m37853zb(List<String> excludeCodes, Set<String> locales) {
        Intrinsics3.m34267g(excludeCodes, "excludeCodes");
        Intrinsics3.m34267g(locales, "locales");
        if ((excludeCodes instanceof Collection) && excludeCodes.isEmpty()) {
            return false;
        }
        for (String str : excludeCodes) {
            if (!(locales instanceof Collection) || !locales.isEmpty()) {
                Iterator<T> it = locales.iterator();
                while (it.hasNext()) {
                    if (StringsJVM.m8996x((String) it.next(), str, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
