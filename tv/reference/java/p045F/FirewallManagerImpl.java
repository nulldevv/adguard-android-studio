package p045F;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p003A2.EnumExtensions;
import p003A2.MapExtensions;
import p005A4.Icon;
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p075I2.ConnectivityState3;
import p075I2.ConnectivityStateProvider;
import p084J2.DeviceScreenStateAssistant;
import p085J3.NotificationBuilderPackager;
import p091K0.ProcessManager;
import p094K3.ActionButtonPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p118N0.StateInfo;
import p146Q1.NotificationIntentFactory;
import p146Q1.NotificationRoute;
import p171T.FirewallSettingsImpExData;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5315j;
import p294e4.ColorHolder;
import p294e4.TextHolder;
import p319h.AppsProvider;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p391o1.PersistedFirewallNotificationRule;
import p391o1.PersistentCustomFirewallRuleBundle;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p441t1.FirewallSettingsStorage;
import p444t4.MemCache;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.NotificationId;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F.y, reason: use source file name */
/* JADX INFO: compiled from: FirewallManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ¯\u00012\u00020\u0001:\u0004WY[]Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020+\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020100H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020400H\u0002¢\u0006\u0004\b5\u00103J\u001f\u00107\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00106\u001a\u00020+H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010<\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J#\u0010A\u001a\u00020\u000f*\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010BJ\u0013\u0010C\u001a\u00020\u001c*\u00020:H\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020100H\u0016¢\u0006\u0004\bE\u00103J\u001f\u0010F\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bF\u0010 J\u0017\u0010H\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u001aH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010*2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bT\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR0\u0010y\u001a\u001e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020u0sj\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020u`v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010oR\u0018\u0010\u007f\u001a\u00060|R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R*\u0010\u0083\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000204000\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0085\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000201000\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001R&\u0010\u008b\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0087\u0001\u0012\u0005\u0012\u00030\u0088\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0082\u0001R,\u0010\u0094\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u008e\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u008e\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001R:\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00012\u000f\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R:\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0097\u00012\u000f\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0097\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010\u009a\u0001\"\u0006\b \u0001\u0010\u009c\u0001R)\u0010\u001d\u001a\u00020\u001c2\u0007\u0010\u008f\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010¨\u0001\u001a\u00020\u001c2\u0007\u0010\u008f\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010£\u0001\"\u0006\b§\u0001\u0010¥\u0001R*\u0010«\u0001\u001a\u00020\u001c2\u0007\u0010\u008f\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010£\u0001\"\u0006\bª\u0001\u0010¥\u0001R*\u0010®\u0001\u001a\u00020\u001c2\u0007\u0010\u008f\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010£\u0001\"\u0006\b\u00ad\u0001\u0010¥\u0001¨\u0006°\u0001"}, m19802d2 = {"LF/y;", "LF/x;", "Lt1/v;", "storage", "LI2/h;", "connectivityStateProvider", "LJ2/a;", "deviceScreenManager", "LB0/c;", "notificationManager", "Lh/d;", "appsProvider", "LK0/a;", "processManager", "Lt4/n;", "", "LA4/b;", "iconCache", "Lp2/e;", "bus", "LQ1/h;", "notificationIntentFactory", "Lp2/M;", "threading", "<init>", "(Lt1/v;LI2/h;LJ2/a;LB0/c;Lh/d;LK0/a;Lt4/n;Lp2/e;LQ1/h;Lp2/M;)V", "", "uid", "", "enabled", "Lm6/E;", "m2", "(IZ)V", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "B2", "(Lh/d$e;)V", "LN0/i;", "stateInfo", "C2", "(LN0/i;)V", "Lm6/n;", "LF/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "p2", "(I)Lm6/n;", "A2", "()V", "", "LF/z;", "o2", "()Ljava/util/Map;", "LF/u;", "n2", "currentNetworkType", "D2", "(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "applicationUid", "LF/w;", "strategy", "H2", "(ILF/w;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "appName", "I2", "(LF/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "z2", "(LF/w;)Z", "E2", "d1", "notificationId", "I1", "(I)V", "packageName", "J0", "(Ljava/lang/String;I)V", "c1", "(I)Z", "a1", "(I)LF/A;", "LT/a;", "q2", "()LT/a;", "l1", "c", "Lt1/v;", DateTokenConverter.CONVERTER_KEY, "LI2/h;", "e", "LJ2/a;", "f", "LB0/c;", "g", "Lh/d;", "h", "LK0/a;", IntegerTokenConverter.CONVERTER_KEY, "Lt4/n;", "j", "Lp2/e;", "k", "LQ1/h;", "l", "Lp2/M;", "", "m", "Ljava/lang/Object;", "globalRuleSync", "Lp2/K;", "n", "Lp2/K;", "singleThreadForAppRules", "o", "singleThreadForNotificationRules", "Ljava/util/HashMap;", "LF/y$e;", "LP3/e;", "Lkotlin/collections/HashMap;", "p", "Ljava/util/HashMap;", "notificationParamsWithIds", "q", "notificationsExecutor", "LF/y$g;", "r", "LF/y$g;", "temporaryAllowedApps", "Lm2/a;", "s", "Lm2/a;", "appRules", "t", "notificationRules", "Ljava/util/concurrent/ConcurrentHashMap;", "LF/C;", "", "u", "Ljava/util/concurrent/ConcurrentHashMap;", "networkActivityEvents", "v", "usagePermissionCacheBox", "LF/B;", "value", "w2", "()LF/B;", "setGlobalRule", "(LF/B;)V", "globalRule", "t2", "defaultGlobalRule", "", "Lo1/l;", "r2", "()Ljava/util/List;", "F2", "(Ljava/util/List;)V", "customFirewallRules", "Lo1/k;", "v2", "G2", "firewallNotificationRules", "u2", "()Z", "setEnabled", "(Z)V", "x2", "setGlobalRuleEnabled", "globalRuleEnabled", "s2", "setCustomRulesEnabled", "customRulesEnabled", "y2", "setNotificationsEnabled", "notificationsEnabled", "w", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FirewallManagerImpl implements FirewallManager {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x */
    public static final Logger2 f1169x = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FirewallManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FirewallSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConnectivityStateProvider connectivityStateProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DeviceScreenStateAssistant deviceScreenManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MemCache<String, Icon> iconCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final NotificationIntentFactory notificationIntentFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Object globalRuleSync;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForAppRules;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForNotificationRules;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final HashMap<NotificationParameters, NotificationId> notificationParamsWithIds;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SerialWorkExecutor notificationsExecutor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final g temporaryAllowedApps;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, CustomFirewallRuleBundle>> appRules;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, FirewallNotificationRule>> notificationRules;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final ConcurrentHashMap<NetworkActivityEvent, Long> networkActivityEvents;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final CacheBox<Boolean> usagePermissionCacheBox;

    /* JADX INFO: renamed from: F.y$a */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, FirewallManagerImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m1439t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m1439t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((FirewallManagerImpl) this.receiver).m1394C2(p9);
        }
    }

    /* JADX INFO: renamed from: F.y$b */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public b(Object obj) {
            super(1, obj, FirewallManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m1440t(eVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m1440t(AppsProvider.e p9) {
            Intrinsics.m19859f(p9, "p0");
            ((FirewallManagerImpl) this.receiver).m1393B2(p9);
        }
    }

    /* JADX INFO: renamed from: F.y$c */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m1418A2();
        }
    }

    /* JADX INFO: renamed from: F.y$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m19802d2 = {"LF/y$d;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "", "ALLOWED_APP_FOREGROUND_CHECK_DELAY", "J", "ALLOWED_APP_TTL", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m1441a() {
            return FirewallManagerImpl.f1169x;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: F.y$e, reason: from toString */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m19802d2 = {"LF/y$e;", "", "", "uid", "strategyType", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "getStrategyType", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class NotificationParameters {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int strategyType;

        public NotificationParameters(int i9, int i10) {
            this.uid = i9;
            this.strategyType = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationParameters)) {
                return false;
            }
            NotificationParameters notificationParameters = (NotificationParameters) other;
            return this.uid == notificationParameters.uid && this.strategyType == notificationParameters.strategyType;
        }

        public int hashCode() {
            return (Integer.hashCode(this.uid) * 31) + Integer.hashCode(this.strategyType);
        }

        public String toString() {
            return "NotificationParameters(uid=" + this.uid + ", strategyType=" + this.strategyType + ")";
        }
    }

    /* JADX INFO: renamed from: F.y$f */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LF/y$f;", "LP3/e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final f f1193b = new f();

        public f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: F.y$g */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R?\u0010\u001a\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e0\u0014j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e`\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"LF/y$g;", "", "<init>", "(LF/y;)V", "", "packageName", "", "uid", "Lm6/E;", "b", "(Ljava/lang/String;I)V", "", DateTokenConverter.CONVERTER_KEY, "(I)Z", "Lm6/n;", "app", "", "delay", "e", "(Lm6/n;J)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "a", "Ljava/util/HashSet;", "c", "()Ljava/util/HashSet;", "apps", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HashSet<Tuples<String, Integer>> apps = new HashSet<>();

        /* JADX INFO: renamed from: F.y$g$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Tuples<String, Integer> f1197i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FirewallManagerImpl f1198j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Tuples<String, Integer> tuples, FirewallManagerImpl firewallManagerImpl) {
                super(0);
                this.f1197i = tuples;
                this.f1198j = firewallManagerImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                HashSet<Tuples<String, Integer>> hashSetM1445c = g.this.m1445c();
                g gVar = g.this;
                Tuples<String, Integer> tuples = this.f1197i;
                FirewallManagerImpl firewallManagerImpl = this.f1198j;
                synchronized (hashSetM1445c) {
                    try {
                        if (gVar.m1445c().contains(tuples)) {
                            if (firewallManagerImpl.processManager.mo3217a(tuples.m21610c())) {
                                Logger2 logger2M1441a = FirewallManagerImpl.INSTANCE.m1441a();
                                String strM21610c = tuples.m21610c();
                                logger2M1441a.debug("Application " + ((Object) strM21610c) + " with uid " + tuples.m21611d() + " is still foreground, reschedule 'foreground state' check");
                                gVar.m1447e(tuples, 10000L);
                            } else {
                                Logger2 logger2M1441a2 = FirewallManagerImpl.INSTANCE.m1441a();
                                String strM21610c2 = tuples.m21610c();
                                logger2M1441a2.debug("Application " + ((Object) strM21610c2) + " with uid " + tuples.m21611d() + " is not foreground anymore");
                                gVar.m1445c().remove(tuples);
                            }
                        }
                        Unit unit = Unit.f18551a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public g() {
        }

        /* JADX INFO: renamed from: b */
        public final void m1444b(String packageName, int uid) {
            Object next;
            Intrinsics.m19859f(packageName, "packageName");
            synchronized (this.apps) {
                try {
                    Iterator<T> it = this.apps.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.m19854a(((Tuples) next).m21610c(), packageName));
                    if (next == null) {
                        FirewallManagerImpl.INSTANCE.m1441a().debug("Adding app " + packageName + " with uid " + uid + " to the temporary allowed apps");
                        this.apps.add(Tuples3.m21624a(packageName, Integer.valueOf(uid)));
                        m1447e(Tuples3.m21624a(packageName, Integer.valueOf(uid)), 60000L);
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final HashSet<Tuples<String, Integer>> m1445c() {
            return this.apps;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m1446d(int uid) {
            Object next;
            boolean z9;
            synchronized (this.apps) {
                Iterator<T> it = this.apps.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Number) ((Tuples) next).m21611d()).intValue() != uid);
                z9 = next != null;
            }
            return z9;
        }

        /* JADX INFO: renamed from: e */
        public final void m1447e(Tuples<String, Integer> app, long delay) {
            FirewallManagerImpl.this.threading.getBackground().mo22950d(delay, new a(app, FirewallManagerImpl.this));
        }
    }

    /* JADX INFO: renamed from: F.y$h */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1199a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.Cellular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.WiFi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.Any.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1199a = iArr;
        }
    }

    /* JADX INFO: renamed from: F.y$i */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements InterfaceC0107a<Map<Integer, ? extends CustomFirewallRuleBundle>> {
        public i(Object obj) {
            super(0, obj, FirewallManagerImpl.class, "assembleAppRules", "assembleAppRules()Ljava/util/Map;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, CustomFirewallRuleBundle> invoke() {
            return ((FirewallManagerImpl) this.receiver).m1426n2();
        }
    }

    /* JADX INFO: renamed from: F.y$j */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LF/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Tuples<? extends AbstractC0313A, ? extends NetworkType>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1201i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ NetworkType f1202j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f1203k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f1204l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i9, NetworkType networkType, boolean z9, boolean z10) {
            super(0);
            this.f1201i = i9;
            this.f1202j = networkType;
            this.f1203k = z9;
            this.f1204l = z10;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:19:0x006d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:24:0x0088  */
        /* JADX WARN: Code duplicated, block: B:25:0x008f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009b  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00db  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:50:0x00fc A[PHI: r0
  0x00fc: PHI (r0v32 java.lang.Object) = 
  (r0v14 java.lang.Object)
  (r0v15 java.lang.Object)
  (r0v16 java.lang.Object)
  (r0v17 java.lang.Object)
  (r0v20 java.lang.Object)
  (r0v21 java.lang.Object)
  (r0v22 java.lang.Object)
  (r0v23 java.lang.Object)
  (r0v26 java.lang.Object)
  (r0v27 java.lang.Object)
  (r0v49 java.lang.Object)
 binds: [B:85:0x01a4, B:84:0x019d, B:82:0x0194, B:78:0x0185, B:73:0x016d, B:72:0x0167, B:70:0x015f, B:66:0x0151, B:59:0x0131, B:57:0x0129, B:49:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:51:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:53:0x0111  */
        /* JADX WARN: Code duplicated, block: B:54:0x0120 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:55:0x0122  */
        /* JADX WARN: Code duplicated, block: B:57:0x0129  */
        /* JADX WARN: Code duplicated, block: B:58:0x012f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:59:0x0131  */
        /* JADX WARN: Code duplicated, block: B:60:0x0137  */
        /* JADX WARN: Code duplicated, block: B:62:0x013d  */
        /* JADX WARN: Code duplicated, block: B:64:0x014b  */
        /* JADX WARN: Code duplicated, block: B:66:0x0151  */
        /* JADX WARN: Code duplicated, block: B:67:0x0157  */
        /* JADX WARN: Code duplicated, block: B:69:0x015d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:71:0x0165 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:72:0x0167  */
        /* JADX WARN: Code duplicated, block: B:73:0x016d  */
        /* JADX WARN: Code duplicated, block: B:74:0x0173  */
        /* JADX WARN: Code duplicated, block: B:76:0x017f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0185  */
        /* JADX WARN: Code duplicated, block: B:79:0x018c  */
        /* JADX WARN: Code duplicated, block: B:81:0x0192 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:83:0x019b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:84:0x019d  */
        /* JADX WARN: Code duplicated, block: B:85:0x01a4  */
        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends AbstractC0313A, ? extends NetworkType> invoke() {
            FirewallManagerImpl firewallManagerImpl;
            NetworkType networkType;
            boolean z9;
            boolean z10;
            GlobalFirewallRule globalFirewallRuleM1435w2;
            NetworkType networkType2;
            NetworkType networkType3;
            Object c0324i;
            boolean internetRoamingState;
            CustomFirewallRuleBundle customFirewallRuleBundle;
            NetworkType networkType4;
            NetworkType networkType5;
            Boolean internetOnWiFiIsAllowed;
            Boolean bool;
            Boolean bool2;
            Boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;
            Boolean internetOnCellularIsAllowed;
            Boolean bool3;
            Boolean bool4;
            Boolean internetOnCellularIsAllowedWhenScreenTurnedOff;
            Map map = (Map) FirewallManagerImpl.this.appRules.m21424b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(this.f1201i))) == null) {
                firewallManagerImpl = FirewallManagerImpl.this;
                networkType = this.f1202j;
                z9 = this.f1203k;
                z10 = this.f1204l;
                globalFirewallRuleM1435w2 = firewallManagerImpl.m1435w2();
                if (firewallManagerImpl.m1436x2()) {
                    if (z9) {
                        internetRoamingState = globalFirewallRuleM1435w2.getInternetRoamingState();
                        if (internetRoamingState) {
                            c0324i = new C0323h(networkType);
                        } else {
                            if (internetRoamingState) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c0324i = new C0333r(networkType);
                        }
                    } else {
                        networkType2 = NetworkType.Cellular;
                        networkType3 = NetworkType.Any;
                        if (EnumExtensions.m91a(networkType, networkType2, networkType3)) {
                            if (!globalFirewallRuleM1435w2.getInternetOnCellularIsAllowed()) {
                                c0324i = new C0331p(networkType);
                            } else if (globalFirewallRuleM1435w2.getInternetOnCellularIsAllowedWhenScreenTurnedOff() && z10) {
                                c0324i = new C0332q(networkType);
                            } else if (z10) {
                                c0324i = new C0322g(networkType);
                            } else {
                                c0324i = new C0321f(networkType);
                            }
                        } else if (EnumExtensions.m91a(networkType, NetworkType.WiFi, networkType3)) {
                            if (!globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowed()) {
                                c0324i = new C0334s(networkType);
                            } else if (globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() && z10) {
                                c0324i = new C0335t(networkType);
                            } else if (z10) {
                                c0324i = new C0325j(networkType);
                            } else {
                                c0324i = new C0324i(networkType);
                            }
                        }
                    }
                    obj = c0324i;
                } else {
                    FirewallManagerImpl.INSTANCE.m1441a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                }
            } else {
                FirewallManagerImpl firewallManagerImpl2 = FirewallManagerImpl.this;
                NetworkType networkType6 = this.f1202j;
                boolean z11 = this.f1203k;
                boolean z12 = this.f1204l;
                if (firewallManagerImpl2.m1431s2()) {
                    if (z11) {
                        Boolean internetRoamingState2 = customFirewallRuleBundle.getInternetRoamingState();
                        if (Intrinsics.m19854a(internetRoamingState2, Boolean.TRUE)) {
                            c0324i = new C0318c(networkType6);
                        } else if (Intrinsics.m19854a(internetRoamingState2, Boolean.FALSE)) {
                            c0324i = new C0328m(networkType6);
                        } else {
                            networkType4 = NetworkType.Cellular;
                            networkType5 = NetworkType.Any;
                            if (EnumExtensions.m91a(networkType6, networkType4, networkType5)) {
                                internetOnCellularIsAllowed = customFirewallRuleBundle.getInternetOnCellularIsAllowed();
                                bool3 = Boolean.TRUE;
                                if (Intrinsics.m19854a(internetOnCellularIsAllowed, bool3)) {
                                    c0324i = new C0316a(networkType6);
                                } else {
                                    bool4 = Boolean.FALSE;
                                    if (Intrinsics.m19854a(internetOnCellularIsAllowed, bool4)) {
                                        c0324i = new C0326k(networkType6);
                                    } else {
                                        internetOnCellularIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                                        if (Intrinsics.m19854a(internetOnCellularIsAllowedWhenScreenTurnedOff, bool3)) {
                                            if (z12) {
                                                c0324i = new C0317b(networkType6);
                                            }
                                        } else if (!Intrinsics.m19854a(internetOnCellularIsAllowedWhenScreenTurnedOff, bool4) && z12) {
                                            c0324i = new C0327l(networkType6);
                                        }
                                    }
                                }
                            } else if (EnumExtensions.m91a(networkType6, NetworkType.WiFi, networkType5)) {
                                internetOnWiFiIsAllowed = customFirewallRuleBundle.getInternetOnWiFiIsAllowed();
                                bool = Boolean.TRUE;
                                if (Intrinsics.m19854a(internetOnWiFiIsAllowed, bool)) {
                                    c0324i = new C0319d(networkType6);
                                } else {
                                    bool2 = Boolean.FALSE;
                                    if (Intrinsics.m19854a(internetOnWiFiIsAllowed, bool2)) {
                                        c0324i = new C0329n(networkType6);
                                    } else {
                                        internetOnWiFiIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                                        if (Intrinsics.m19854a(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool)) {
                                            if (z12) {
                                                c0324i = new C0320e(networkType6);
                                            }
                                        } else if (!Intrinsics.m19854a(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool2) && z12) {
                                            c0324i = new C0330o(networkType6);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        networkType4 = NetworkType.Cellular;
                        networkType5 = NetworkType.Any;
                        if (EnumExtensions.m91a(networkType6, networkType4, networkType5)) {
                            internetOnCellularIsAllowed = customFirewallRuleBundle.getInternetOnCellularIsAllowed();
                            bool3 = Boolean.TRUE;
                            if (Intrinsics.m19854a(internetOnCellularIsAllowed, bool3)) {
                                c0324i = new C0316a(networkType6);
                            } else {
                                bool4 = Boolean.FALSE;
                                if (Intrinsics.m19854a(internetOnCellularIsAllowed, bool4)) {
                                    c0324i = new C0326k(networkType6);
                                } else {
                                    internetOnCellularIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                                    if (Intrinsics.m19854a(internetOnCellularIsAllowedWhenScreenTurnedOff, bool3)) {
                                        if (z12) {
                                            c0324i = new C0317b(networkType6);
                                        }
                                    } else if (!Intrinsics.m19854a(internetOnCellularIsAllowedWhenScreenTurnedOff, bool4)) {
                                    }
                                }
                            }
                        } else if (EnumExtensions.m91a(networkType6, NetworkType.WiFi, networkType5)) {
                            internetOnWiFiIsAllowed = customFirewallRuleBundle.getInternetOnWiFiIsAllowed();
                            bool = Boolean.TRUE;
                            if (Intrinsics.m19854a(internetOnWiFiIsAllowed, bool)) {
                                c0324i = new C0319d(networkType6);
                            } else {
                                bool2 = Boolean.FALSE;
                                if (Intrinsics.m19854a(internetOnWiFiIsAllowed, bool2)) {
                                    c0324i = new C0329n(networkType6);
                                } else {
                                    internetOnWiFiIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                                    if (Intrinsics.m19854a(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool)) {
                                        if (z12) {
                                            c0324i = new C0320e(networkType6);
                                        }
                                    } else if (!Intrinsics.m19854a(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool2)) {
                                    }
                                }
                            }
                        }
                    }
                    if (c0324i != null) {
                        obj = c0324i;
                    } else {
                        firewallManagerImpl = FirewallManagerImpl.this;
                        networkType = this.f1202j;
                        z9 = this.f1203k;
                        z10 = this.f1204l;
                        globalFirewallRuleM1435w2 = firewallManagerImpl.m1435w2();
                        if (firewallManagerImpl.m1436x2()) {
                            FirewallManagerImpl.INSTANCE.m1441a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                        } else {
                            if (z9) {
                                internetRoamingState = globalFirewallRuleM1435w2.getInternetRoamingState();
                                if (internetRoamingState) {
                                    c0324i = new C0323h(networkType);
                                } else {
                                    if (internetRoamingState) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    c0324i = new C0333r(networkType);
                                }
                            } else {
                                networkType2 = NetworkType.Cellular;
                                networkType3 = NetworkType.Any;
                                if (EnumExtensions.m91a(networkType, networkType2, networkType3)) {
                                    if (!globalFirewallRuleM1435w2.getInternetOnCellularIsAllowed()) {
                                        c0324i = new C0331p(networkType);
                                    } else if (globalFirewallRuleM1435w2.getInternetOnCellularIsAllowedWhenScreenTurnedOff()) {
                                        if (z10) {
                                            c0324i = new C0322g(networkType);
                                        } else {
                                            c0324i = new C0321f(networkType);
                                        }
                                    } else if (z10) {
                                        c0324i = new C0322g(networkType);
                                    } else {
                                        c0324i = new C0321f(networkType);
                                    }
                                } else if (EnumExtensions.m91a(networkType, NetworkType.WiFi, networkType3)) {
                                    if (!globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowed()) {
                                        c0324i = new C0334s(networkType);
                                    } else if (globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff()) {
                                        if (z10) {
                                            c0324i = new C0325j(networkType);
                                        } else {
                                            c0324i = new C0324i(networkType);
                                        }
                                    } else if (z10) {
                                        c0324i = new C0325j(networkType);
                                    } else {
                                        c0324i = new C0324i(networkType);
                                    }
                                }
                            }
                            obj = c0324i;
                        }
                    }
                } else {
                    FirewallManagerImpl.INSTANCE.m1441a().debug("Cannot choose 'custom app rule firewall strategy' since custom rules are disabled");
                }
                c0324i = null;
                if (c0324i != null) {
                    obj = c0324i;
                } else {
                    firewallManagerImpl = FirewallManagerImpl.this;
                    networkType = this.f1202j;
                    z9 = this.f1203k;
                    z10 = this.f1204l;
                    globalFirewallRuleM1435w2 = firewallManagerImpl.m1435w2();
                    if (firewallManagerImpl.m1436x2()) {
                        FirewallManagerImpl.INSTANCE.m1441a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                    } else {
                        if (z9) {
                            internetRoamingState = globalFirewallRuleM1435w2.getInternetRoamingState();
                            if (internetRoamingState) {
                                c0324i = new C0323h(networkType);
                            } else {
                                if (internetRoamingState) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                c0324i = new C0333r(networkType);
                            }
                        } else {
                            networkType2 = NetworkType.Cellular;
                            networkType3 = NetworkType.Any;
                            if (EnumExtensions.m91a(networkType, networkType2, networkType3)) {
                                if (!globalFirewallRuleM1435w2.getInternetOnCellularIsAllowed()) {
                                    c0324i = new C0331p(networkType);
                                } else if (globalFirewallRuleM1435w2.getInternetOnCellularIsAllowedWhenScreenTurnedOff()) {
                                    if (z10) {
                                        c0324i = new C0322g(networkType);
                                    } else {
                                        c0324i = new C0321f(networkType);
                                    }
                                } else if (z10) {
                                    c0324i = new C0322g(networkType);
                                } else {
                                    c0324i = new C0321f(networkType);
                                }
                            } else if (EnumExtensions.m91a(networkType, NetworkType.WiFi, networkType3)) {
                                if (!globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowed()) {
                                    c0324i = new C0334s(networkType);
                                } else if (globalFirewallRuleM1435w2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff()) {
                                    if (z10) {
                                        c0324i = new C0325j(networkType);
                                    } else {
                                        c0324i = new C0324i(networkType);
                                    }
                                } else if (z10) {
                                    c0324i = new C0325j(networkType);
                                } else {
                                    c0324i = new C0324i(networkType);
                                }
                            }
                        }
                        obj = c0324i;
                    }
                }
            }
            return Tuples3.m21624a(obj, this.f1202j);
        }
    }

    /* JADX INFO: renamed from: F.y$k */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1206i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i9) {
            super(0);
            this.f1206i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i9 = this.f1206i;
            synchronized (map) {
                try {
                    HashMap map2 = firewallManagerImpl.notificationParamsWithIds;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (((NotificationParameters) entry.getKey()).getUid() == i9) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        NotificationId notificationId = (NotificationId) ((Map.Entry) it.next()).getValue();
                        firewallManagerImpl.mo1384I1(notificationId.getValue());
                        firewallManagerImpl.notificationManager.m5095k(notificationId);
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: F.y$l */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"", "<anonymous parameter 0>", "", "", "packageNames", "", "a", "(ILjava/util/List;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<Integer, List<? extends String>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PersistentCustomFirewallRuleBundle f1207e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle) {
            super(2);
            this.f1207e = persistentCustomFirewallRuleBundle;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m1449a(int i9, List<String> packageNames) {
            boolean z9;
            Intrinsics.m19859f(packageNames, "packageNames");
            Set setM21910d1 = _Collections.m21910d1(this.f1207e.m22487h());
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                if (setM21910d1.contains(it.next())) {
                    z9 = true;
                    return Boolean.valueOf(z9);
                }
            }
            z9 = false;
            return Boolean.valueOf(z9);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(Integer num, List<? extends String> list) {
            return m1449a(num.intValue(), list);
        }
    }

    /* JADX INFO: renamed from: F.y$m */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"", "<anonymous parameter 0>", "", "", "packageNames", "", "a", "(ILjava/util/List;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function2<Integer, List<? extends String>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PersistedFirewallNotificationRule f1208e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(PersistedFirewallNotificationRule persistedFirewallNotificationRule) {
            super(2);
            this.f1208e = persistedFirewallNotificationRule;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m1450a(int i9, List<String> packageNames) {
            boolean z9;
            Intrinsics.m19859f(packageNames, "packageNames");
            Set setM21910d1 = _Collections.m21910d1(this.f1208e.m22476d());
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                if (setM21910d1.contains(it.next())) {
                    z9 = true;
                    return Boolean.valueOf(z9);
                }
            }
            z9 = false;
            return Boolean.valueOf(z9);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(Integer num, List<? extends String> list) {
            return m1450a(num.intValue(), list);
        }
    }

    /* JADX INFO: renamed from: F.y$n */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class n extends FunctionReferenceImpl implements InterfaceC0107a<Map<Integer, ? extends FirewallNotificationRule>> {
        public n(Object obj) {
            super(0, obj, FirewallManagerImpl.class, "assembleNotificationRules", "assembleNotificationRules()Ljava/util/Map;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, FirewallNotificationRule> invoke() {
            return ((FirewallManagerImpl) this.receiver).m1427o2();
        }
    }

    /* JADX INFO: renamed from: F.y$o */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<Unit> {
        public o() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m1418A2();
            FirewallManagerImpl.this.appRules.m21429g();
            FirewallManagerImpl.this.bus.mo23020b(Reflection.m19809b(FirewallManager.a.class), FirewallManager.a.f1163a);
        }
    }

    /* JADX INFO: renamed from: F.y$p */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo f1211i;

        /* JADX INFO: renamed from: F.y$p$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f1212a;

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
                    iArr[StateInfo.d.Started.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f1212a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(StateInfo stateInfo) {
            super(0);
            this.f1211i = stateInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            StateInfo stateInfo = this.f1211i;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            synchronized (map) {
                try {
                    int i9 = a.f1212a[stateInfo.getState().ordinal()];
                    if (i9 == 1 || i9 == 2) {
                        Iterator it = firewallManagerImpl.notificationParamsWithIds.entrySet().iterator();
                        while (it.hasNext()) {
                            firewallManagerImpl.notificationManager.m5095k((NotificationId) ((Map.Entry) it.next()).getValue());
                        }
                        firewallManagerImpl.notificationParamsWithIds.clear();
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: F.y$q */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1214i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i9) {
            super(0);
            this.f1214i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i9 = this.f1214i;
            synchronized (map) {
                try {
                    HashMap map2 = firewallManagerImpl.notificationParamsWithIds;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (((NotificationId) entry.getValue()).getValue() == i9) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        firewallManagerImpl.notificationParamsWithIds.remove((NotificationParameters) ((Map.Entry) it.next()).getKey());
                        if (firewallManagerImpl.notificationParamsWithIds.size() == 1) {
                            Collection collectionValues = firewallManagerImpl.notificationParamsWithIds.values();
                            Intrinsics.m19858e(collectionValues, "<get-values>(...)");
                            NotificationId notificationId = (NotificationId) _Collections.m21924n0(collectionValues);
                            if (notificationId == null) {
                                return;
                            }
                            Intrinsics.m19856c(notificationId);
                            firewallManagerImpl.notificationManager.m5090A(notificationId);
                        }
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: F.y$r */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LF/z;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC0107a<Map<Integer, ? extends FirewallNotificationRule>> {
        public r() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends FirewallNotificationRule> invoke() {
            Map<Integer, ? extends FirewallNotificationRule> map = (Map) FirewallManagerImpl.this.notificationRules.m21424b();
            return map == null ? Maps2.m21986h() : map;
        }
    }

    /* JADX INFO: renamed from: F.y$s */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1217i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f1218j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i9, boolean z9) {
            super(0);
            this.f1217i = i9;
            this.f1218j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m1425m2(this.f1217i, this.f1218j);
        }
    }

    /* JADX INFO: renamed from: F.y$t */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1220i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC0338w f1221j;

        /* JADX INFO: renamed from: F.y$t$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallManagerImpl f1222e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f1223i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC0338w f1224j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f1225k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f1226l;

            /* JADX INFO: renamed from: F.y$t$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7668a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Intent f1227e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7668a(Intent intent) {
                    super(2);
                    this.f1227e = intent;
                }

                /* JADX INFO: renamed from: a */
                public final void m1453a(PendingIntentPackager onClick, Context it) {
                    Intrinsics.m19859f(onClick, "$this$onClick");
                    Intrinsics.m19859f(it, "it");
                    onClick.m3319h(this.f1227e);
                    onClick.m3318g(268435456);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                    m1453a(pendingIntentPackager, context);
                    return Unit.f18551a;
                }
            }

            /* JADX INFO: renamed from: F.y$t$a$b */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f1228e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f1229i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Context f1230j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i9, String str, Context context) {
                    super(2);
                    this.f1228e = i9;
                    this.f1229i = str;
                    this.f1230j = context;
                }

                /* JADX INFO: renamed from: a */
                public final void m1454a(ActionButtonPackager button, Context it) {
                    Intrinsics.m19859f(button, "$this$button");
                    Intrinsics.m19859f(it, "it");
                    button.getText().m14501f(C5315j.f12680d0);
                    button.m3319h(new Intent("Allow app temporary").putExtra("uid", this.f1228e).putExtra("package name", this.f1229i).setPackage(this.f1230j.getPackageName()));
                    button.m3318g(BasicMeasure.EXACTLY);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
                    m1454a(actionButtonPackager, context);
                    return Unit.f18551a;
                }
            }

            /* JADX INFO: renamed from: F.y$t$a$c */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class c extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f1231e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f1232i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Context f1233j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(int i9, String str, Context context) {
                    super(2);
                    this.f1231e = i9;
                    this.f1232i = str;
                    this.f1233j = context;
                }

                /* JADX INFO: renamed from: a */
                public final void m1455a(ActionButtonPackager button, Context it) {
                    Intrinsics.m19859f(button, "$this$button");
                    Intrinsics.m19859f(it, "it");
                    button.getText().m14501f(C5315j.f12686e0);
                    button.m3319h(new Intent("Mute app").putExtra("uid", this.f1231e).putExtra("package name", this.f1232i).setPackage(this.f1233j.getPackageName()));
                    button.m3318g(BasicMeasure.EXACTLY);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
                    m1455a(actionButtonPackager, context);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallManagerImpl firewallManagerImpl, String str, AbstractC0338w abstractC0338w, String str2, int i9) {
                super(2);
                this.f1222e = firewallManagerImpl;
                this.f1223i = str;
                this.f1224j = abstractC0338w;
                this.f1225k = str2;
                this.f1226l = i9;
            }

            /* JADX INFO: renamed from: a */
            public final void m1452a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                Drawable drawable;
                Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
                Intrinsics.m19859f(context, "context");
                HashMap map = this.f1222e.notificationParamsWithIds;
                String str = this.f1223i;
                FirewallManagerImpl firewallManagerImpl = this.f1222e;
                AbstractC0338w abstractC0338w = this.f1224j;
                String str2 = this.f1225k;
                int i9 = this.f1226l;
                synchronized (map) {
                    try {
                        TextHolder title = notificationBuilderPackager.getTitle();
                        String string = context.getString(C5315j.f12621S, str);
                        Intrinsics.m19858e(string, "getString(...)");
                        title.m14502g(string);
                        notificationBuilderPackager.m2942x(new NotificationCompat.BigTextStyle().bigText(firewallManagerImpl.m1424I2(abstractC0338w, context, str)));
                        if (firewallManagerImpl.notificationParamsWithIds.size() <= 1 || !AndroidVersion.f18740a.m21835h()) {
                            notificationBuilderPackager.m2941w(C5309d.f12210d);
                        } else {
                            Icon icon = (Icon) firewallManagerImpl.iconCache.m24723b(str2);
                            notificationBuilderPackager.m2939u((icon == null || (drawable = icon.getDrawable()) == null) ? null : androidx.core.graphics.drawable.Drawable.toBitmap$default(drawable, 0, 0, null, 7, null));
                        }
                        if (AndroidVersion.f18740a.m21835h()) {
                            notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m26198c();
                        } else {
                            ColorHolder colorHolder = notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String();
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
                            colorHolder.m26199d(Integer.valueOf(ColorExtensions.m275a(applicationContext, C5307b.f12198g)));
                        }
                        notificationBuilderPackager.m2938t(true);
                        Intent intentMo5369b = firewallManagerImpl.notificationIntentFactory.mo5369b(context, NotificationRoute.FirewallQuickActions);
                        if (intentMo5369b != null) {
                            intentMo5369b.setAction("Manage firewall settings").putExtra("global rule", firewallManagerImpl.m1438z2(abstractC0338w)).putExtra("package name", str2).putExtra("firewall quick actions search query", str);
                            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new C7668a(intentMo5369b));
                        }
                        PendingIntentReceiver pendingIntentReceiver = PendingIntentReceiver.BroadcastReceiver;
                        notificationBuilderPackager.m2923e(pendingIntentReceiver, new b(i9, str2, context));
                        notificationBuilderPackager.m2923e(pendingIntentReceiver, new c(i9, str2, context));
                        Unit unit = Unit.f18551a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m1452a(notificationBuilderPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: F.y$t$b */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"LF/y$e;", "<anonymous parameter 0>", "LP3/e;", "id", "", "a", "(LF/y$e;LP3/e;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationParameters, NotificationId, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationId f1234e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(NotificationId notificationId) {
                super(2);
                this.f1234e = notificationId;
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean mo26418invoke(NotificationParameters notificationParameters, NotificationId id) {
                Intrinsics.m19859f(notificationParameters, "<anonymous parameter 0>");
                Intrinsics.m19859f(id, "id");
                return Boolean.valueOf(id.getValue() != this.f1234e.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i9, AbstractC0338w abstractC0338w) {
            super(0);
            this.f1220i = i9;
            this.f1221j = abstractC0338w;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            Tuples tuplesM21624a;
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i9 = this.f1220i;
            AbstractC0338w abstractC0338w = this.f1221j;
            synchronized (map) {
                if (!firewallManagerImpl.m1437y2()) {
                    FirewallManagerImpl.INSTANCE.m1441a().debug("Don't show the notification since 'firewall' notifications are disabled");
                    return;
                }
                Map<Integer, FirewallNotificationRule> mapM1420E2 = firewallManagerImpl.m1420E2();
                FirewallNotificationRule firewallNotificationRule = mapM1420E2.get(Integer.valueOf(i9));
                if (firewallNotificationRule != null && !firewallNotificationRule.getNotificationEnabled()) {
                    FirewallManagerImpl.INSTANCE.m1441a().debug("Don't show the notification since 'firewall' notifications for " + mapM1420E2.get(Integer.valueOf(i9)) + " are disabled");
                    return;
                }
                NotificationParameters notificationParameters = new NotificationParameters(i9, abstractC0338w.getCode());
                if (firewallManagerImpl.notificationParamsWithIds.containsKey(notificationParameters)) {
                    return;
                }
                Iterator<T> it = firewallManagerImpl.appsProvider.mo15267a(false).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((AppsProvider.d) next).getUid() != i9);
                AppsProvider.d dVar = (AppsProvider.d) next;
                if (dVar == null || (tuplesM21624a = Tuples3.m21624a(dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName())) == null) {
                    return;
                }
                String str = (String) tuplesM21624a.m21608a();
                String str2 = (String) tuplesM21624a.m21609b();
                firewallManagerImpl.notificationParamsWithIds.put(notificationParameters, f.f1193b);
                NotificationId notificationIdM5122b = NotificationManager2.a.m5122b(firewallManagerImpl.notificationManager, ChannelInfo.Firewall, new a(firewallManagerImpl, str, abstractC0338w, str2, i9), null, 4, null);
                firewallManagerImpl.notificationParamsWithIds.put(notificationParameters, notificationIdM5122b);
                if (firewallManagerImpl.notificationParamsWithIds.size() == 2) {
                    Map.Entry entryM97a = MapExtensions.m97a(firewallManagerImpl.notificationParamsWithIds, new b(notificationIdM5122b));
                    if (entryM97a == null) {
                        return;
                    } else {
                        firewallManagerImpl.notificationManager.m5090A((NotificationId) entryM97a.getValue());
                    }
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: F.y$u */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class u extends Lambda implements InterfaceC0107a<Boolean> {
        public u() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(FirewallManagerImpl.this.processManager.mo3218b());
        }
    }

    public FirewallManagerImpl(FirewallSettingsStorage storage, ConnectivityStateProvider connectivityStateProvider, DeviceScreenStateAssistant deviceScreenManager, NotificationManager notificationManager, AppsProvider appsProvider, ProcessManager processManager, MemCache<String, Icon> iconCache, Bus bus, NotificationIntentFactory notificationIntentFactory, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(connectivityStateProvider, "connectivityStateProvider");
        Intrinsics.m19859f(deviceScreenManager, "deviceScreenManager");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(processManager, "processManager");
        Intrinsics.m19859f(iconCache, "iconCache");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(notificationIntentFactory, "notificationIntentFactory");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.connectivityStateProvider = connectivityStateProvider;
        this.deviceScreenManager = deviceScreenManager;
        this.notificationManager = notificationManager;
        this.appsProvider = appsProvider;
        this.processManager = processManager;
        this.iconCache = iconCache;
        this.bus = bus;
        this.notificationIntentFactory = notificationIntentFactory;
        this.threading = threading;
        this.globalRuleSync = new Object();
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("firewall-manager-app-rules");
        this.singleThreadForAppRules = serialWorkExecutorMo22973b;
        this.singleThreadForNotificationRules = threading.mo22973b("firewall-manager-notification-rules");
        this.notificationParamsWithIds = new HashMap<>();
        this.notificationsExecutor = threading.mo22973b("firewall-notifications");
        this.temporaryAllowedApps = new g();
        CacheExpire.b bVar = CacheExpire.b.f18368b;
        this.appRules = new CacheBox<>(bVar, false, false, new i(this), 6, null);
        this.notificationRules = new CacheBox<>(bVar, false, false, new n(this), 6, null);
        this.networkActivityEvents = new ConcurrentHashMap<>();
        this.usagePermissionCacheBox = new CacheBox<>(new CacheExpire.a(5000L), false, false, new u(), 4, null);
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(AppsProvider.e.class), false, false, true, new b(this));
        serialWorkExecutorMo22973b.mo22949a(new c());
        f1169x.info("Firewall manager is initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public final void m1393B2(AppsProvider.e event) {
        f1169x.debug("'Apps list changed' event received");
        this.singleThreadForAppRules.mo22949a(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C2 */
    public final void m1394C2(StateInfo stateInfo) {
        this.notificationsExecutor.mo22949a(new p(stateInfo));
    }

    /* JADX INFO: renamed from: A2 */
    public final void m1418A2() {
        boolean z9 = false;
        Map<Integer, List<String>> mapM15280w = this.appsProvider.m15280w(false);
        List<PersistentCustomFirewallRuleBundle> listM1430r2 = m1430r2();
        boolean z10 = false;
        for (PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle : listM1430r2) {
            Map.Entry entryM97a = MapExtensions.m97a(mapM15280w, new l(persistentCustomFirewallRuleBundle));
            if (entryM97a != null) {
                List<String> listM21907c0 = _Collections.m21907c0(_Collections.m21882H0(persistentCustomFirewallRuleBundle.m22487h(), (Iterable) entryM97a.getValue()));
                List<String> listM22487h = persistentCustomFirewallRuleBundle.m22487h();
                if (listM22487h != null || listM21907c0 != null) {
                    if (listM22487h != null && listM21907c0 != null && listM22487h.size() == listM21907c0.size()) {
                        List listM21906b1 = _Collections.m21906b1(listM22487h);
                        for (String str : listM21907c0) {
                            if (listM21906b1.contains(str)) {
                                listM21906b1.remove(str);
                            }
                        }
                    }
                    persistentCustomFirewallRuleBundle.m22493n(listM21907c0);
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            m1421F2(listM1430r2);
        }
        List<PersistedFirewallNotificationRule> listM1434v2 = m1434v2();
        for (PersistedFirewallNotificationRule persistedFirewallNotificationRule : listM1434v2) {
            Map.Entry entryM97a2 = MapExtensions.m97a(mapM15280w, new m(persistedFirewallNotificationRule));
            if (entryM97a2 != null) {
                List<String> listM21907c1 = _Collections.m21907c0(_Collections.m21882H0(persistedFirewallNotificationRule.m22476d(), (Iterable) entryM97a2.getValue()));
                List<String> listM22476d = persistedFirewallNotificationRule.m22476d();
                if (listM22476d != null || listM21907c1 != null) {
                    if (listM22476d != null && listM21907c1 != null && listM22476d.size() == listM21907c1.size()) {
                        List listM21906b2 = _Collections.m21906b1(listM22476d);
                        for (String str2 : listM21907c1) {
                            if (listM21906b2.contains(str2)) {
                                listM21906b2.remove(str2);
                            }
                        }
                    }
                    persistedFirewallNotificationRule.m22478f(listM21907c1);
                    z9 = true;
                    break;
                }
            }
        }
        if (z9) {
            m1422G2(listM1434v2);
        }
    }

    /* JADX INFO: renamed from: D2 */
    public final void m1419D2(int uid, NetworkType currentNetworkType) {
        int i9 = h.f1199a[currentNetworkType.ordinal()];
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3) {
                if (i9 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            currentNetworkType = NetworkType.Cellular;
        }
        this.networkActivityEvents.put(new NetworkActivityEvent(uid, currentNetworkType), Long.valueOf(System.currentTimeMillis()));
        this.bus.mo23020b(Reflection.m19809b(FirewallManager.c.class), FirewallManager.c.f1167a);
    }

    /* JADX INFO: renamed from: E2 */
    public Map<Integer, FirewallNotificationRule> m1420E2() {
        return (Map) WorkExecutor2.m23010a(this.singleThreadForNotificationRules, new r()).m23065c();
    }

    /* JADX INFO: renamed from: F2 */
    public final void m1421F2(List<? extends PersistentCustomFirewallRuleBundle> list) {
        this.storage.mo24635c(list);
    }

    /* JADX INFO: renamed from: G2 */
    public final void m1422G2(List<? extends PersistedFirewallNotificationRule> list) {
        this.storage.mo24634b(list);
    }

    /* JADX INFO: renamed from: H2 */
    public final void m1423H2(int applicationUid, AbstractC0338w strategy) {
        this.notificationsExecutor.mo22949a(new t(applicationUid, strategy));
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: I1 */
    public void mo1384I1(int notificationId) {
        this.notificationsExecutor.mo22949a(new q(notificationId));
    }

    /* JADX INFO: renamed from: I2 */
    public final String m1424I2(AbstractC0338w abstractC0338w, Context context, String str) {
        int i9;
        if (abstractC0338w instanceof C0326k) {
            i9 = C5315j.f12626T;
        } else if (abstractC0338w instanceof C0327l) {
            i9 = C5315j.f12631U;
        } else if (abstractC0338w instanceof C0329n) {
            i9 = C5315j.f12641W;
        } else if (abstractC0338w instanceof C0330o) {
            i9 = C5315j.f12646X;
        } else if (abstractC0338w instanceof C0331p) {
            i9 = C5315j.f12651Y;
        } else if (abstractC0338w instanceof C0332q) {
            i9 = C5315j.f12656Z;
        } else if (abstractC0338w instanceof C0334s) {
            i9 = C5315j.f12668b0;
        } else if (abstractC0338w instanceof C0335t) {
            i9 = C5315j.f12674c0;
        } else if (abstractC0338w instanceof C0328m) {
            i9 = C5315j.f12636V;
        } else {
            if (!(abstractC0338w instanceof C0333r)) {
                throw new NoWhenBranchMatchedException();
            }
            i9 = C5315j.f12662a0;
        }
        String string = context.getString(i9, str);
        Intrinsics.m19858e(string, "getString(...)");
        return string;
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: J0 */
    public void mo1385J0(String packageName, int uid) {
        Intrinsics.m19859f(packageName, "packageName");
        this.temporaryAllowedApps.m1444b(packageName, uid);
        mo1389l1(uid);
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: a1 */
    public AbstractC0313A mo1386a1(int uid) {
        Tuples<AbstractC0313A, NetworkType> tuplesM1428p2 = m1428p2(uid);
        if (tuplesM1428p2 != null) {
            m1419D2(uid, tuplesM1428p2.m21611d());
            AbstractC0313A abstractC0313AM21610c = tuplesM1428p2.m21610c();
            if (abstractC0313AM21610c != null) {
                f1169x.debug("Chosen firewall strategy for uid " + uid + ": '" + abstractC0313AM21610c.getReason() + "'");
                if (!(abstractC0313AM21610c instanceof AbstractC0338w)) {
                    return abstractC0313AM21610c;
                }
                m1423H2(uid, (AbstractC0338w) abstractC0313AM21610c);
                return abstractC0313AM21610c;
            }
        }
        return null;
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: c1 */
    public boolean mo1387c1(int uid) {
        return this.temporaryAllowedApps.m1446d(uid);
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: d1 */
    public void mo1388d1(int uid, boolean enabled) {
        this.singleThreadForNotificationRules.mo22949a(new s(uid, enabled));
    }

    @Override // p045F.FirewallManager
    /* JADX INFO: renamed from: l1 */
    public void mo1389l1(int uid) {
        this.notificationsExecutor.mo22949a(new k(uid));
    }

    /* JADX INFO: renamed from: m2 */
    public final void m1425m2(int uid, boolean enabled) {
        Object next;
        List<String> list = this.appsProvider.m15280w(false).get(Integer.valueOf(uid));
        if (list == null) {
            f1169x.debug("Failed to find installed app for uid " + uid);
            return;
        }
        List listM21906b1 = _Collections.m21906b1(m1434v2());
        Iterator it = listM21906b1.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Set setM21910d1 = _Collections.m21910d1(((PersistedFirewallNotificationRule) next).m22476d());
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (setM21910d1.contains(it2.next())) {
                    break loop0;
                }
            }
        }
        PersistedFirewallNotificationRule persistedFirewallNotificationRule = (PersistedFirewallNotificationRule) next;
        if (persistedFirewallNotificationRule != null) {
            persistedFirewallNotificationRule.m22477e(enabled);
        } else {
            listM21906b1.add(new PersistedFirewallNotificationRule(list, enabled));
        }
        m1422G2(listM21906b1);
        this.notificationRules.m21429g();
    }

    /* JADX INFO: renamed from: n2 */
    public final Map<Integer, CustomFirewallRuleBundle> m1426n2() {
        List<PersistentCustomFirewallRuleBundle> listM1430r2 = m1430r2();
        Map<Integer, List<String>> mapM15280w = this.appsProvider.m15280w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM15280w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m21624a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m22341C(arrayList, arrayList2);
        }
        Map mapM21997s = Maps2.m21997s(arrayList);
        HashMap map = new HashMap();
        ArrayList<Tuples> arrayList3 = new ArrayList();
        for (PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle : listM1430r2) {
            List<String> listM22487h = persistentCustomFirewallRuleBundle.m22487h();
            ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM22487h, 10));
            Iterator<T> it2 = listM22487h.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Tuples3.m21624a((String) it2.next(), persistentCustomFirewallRuleBundle));
            }
            MutableCollections.m22341C(arrayList3, arrayList4);
        }
        for (Tuples tuples : arrayList3) {
            String str = (String) tuples.m21608a();
            PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = (PersistentCustomFirewallRuleBundle) tuples.m21609b();
            Integer num = (Integer) mapM21997s.get(str);
            if (num != null) {
                int iIntValue2 = num.intValue();
                if (map.get(num) == null) {
                    List<String> list = mapM15280w.get(num);
                    if (list == null) {
                        f1169x.debug("No group associated with UID " + iIntValue2 + ", cannot assemble custom firewall rule bundle");
                    } else {
                        map.put(num, new CustomFirewallRuleBundle(iIntValue2, list, persistentCustomFirewallRuleBundle2.getInternetOnCellularIsAllowed(), persistentCustomFirewallRuleBundle2.getInternetOnCellularIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundle2.getInternetOnWiFiIsAllowed(), persistentCustomFirewallRuleBundle2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundle2.getInternetRoamingState()));
                    }
                }
            } else {
                f1169x.debug("No UID associated with packageName " + str + ", cannot assemble custom firewall rule bundle");
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: o2 */
    public final Map<Integer, FirewallNotificationRule> m1427o2() {
        List<PersistedFirewallNotificationRule> listM1434v2 = m1434v2();
        Map<Integer, List<String>> mapM15280w = this.appsProvider.m15280w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM15280w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m21624a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m22341C(arrayList, arrayList2);
        }
        Map mapM21997s = Maps2.m21997s(arrayList);
        HashMap map = new HashMap();
        ArrayList<Tuples> arrayList3 = new ArrayList();
        for (PersistedFirewallNotificationRule persistedFirewallNotificationRule : listM1434v2) {
            List<String> listM22476d = persistedFirewallNotificationRule.m22476d();
            ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM22476d, 10));
            Iterator<T> it2 = listM22476d.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Tuples3.m21624a((String) it2.next(), persistedFirewallNotificationRule));
            }
            MutableCollections.m22341C(arrayList3, arrayList4);
        }
        for (Tuples tuples : arrayList3) {
            String str = (String) tuples.m21608a();
            PersistedFirewallNotificationRule persistedFirewallNotificationRule2 = (PersistedFirewallNotificationRule) tuples.m21609b();
            Integer num = (Integer) mapM21997s.get(str);
            if (num != null) {
                int iIntValue2 = num.intValue();
                if (map.get(num) == null) {
                    List<String> list = mapM15280w.get(num);
                    if (list == null) {
                        f1169x.debug("No group associated with UID " + iIntValue2 + ", cannot assemble firewall notification rules");
                    } else {
                        map.put(num, new FirewallNotificationRule(iIntValue2, list, persistedFirewallNotificationRule2.getNotificationEnabled()));
                    }
                }
            } else {
                f1169x.debug("No UID associated with packageName " + str + ", cannot assemble firewall notification rules");
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p2 */
    public final Tuples<AbstractC0313A, NetworkType> m1428p2(int uid) {
        if (!m1433u2() || !Intrinsics.m19854a(this.usagePermissionCacheBox.m21424b(), Boolean.TRUE)) {
            return null;
        }
        if (!this.temporaryAllowedApps.m1446d(uid)) {
            ConnectivityState3 connectivityState = this.connectivityStateProvider.getConnectivityState();
            return (Tuples) WorkExecutor2.m23010a(this.singleThreadForAppRules, new j(uid, connectivityState.getNetworkType(), connectivityState.getRoaming(), !this.deviceScreenManager.getScreenTurnedOn())).m23065c();
        }
        f1169x.info("App with uid " + uid + " is temporary allowed");
        return null;
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: q2, reason: merged with bridge method [inline-methods] */
    public FirewallSettingsImpExData mo44P1() {
        return new FirewallSettingsImpExData(Boolean.valueOf(m1433u2()), Boolean.valueOf(m1436x2()), Boolean.valueOf(m1431s2()), this.storage.mo24638f(), this.storage.mo24636d(), Boolean.valueOf(m1437y2()), this.storage.mo24633a());
    }

    /* JADX INFO: renamed from: r2 */
    public final List<PersistentCustomFirewallRuleBundle> m1430r2() {
        List<PersistentCustomFirewallRuleBundle> listMo24636d = this.storage.mo24636d();
        return listMo24636d == null ? FirewallManager.b.f1164a.m1390a() : listMo24636d;
    }

    /* JADX INFO: renamed from: s2 */
    public boolean m1431s2() {
        Boolean boolMo24641i = this.storage.mo24641i();
        if (boolMo24641i != null) {
            return boolMo24641i.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: t2 */
    public final GlobalFirewallRule m1432t2() {
        return FirewallManager.b.f1164a.m1392c();
    }

    /* JADX INFO: renamed from: u2 */
    public boolean m1433u2() {
        Boolean boolMo24640h = this.storage.mo24640h();
        if (boolMo24640h != null) {
            return boolMo24640h.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: v2 */
    public final List<PersistedFirewallNotificationRule> m1434v2() {
        List<PersistedFirewallNotificationRule> listMo24633a = this.storage.mo24633a();
        return listMo24633a == null ? FirewallManager.b.f1164a.m1391b() : listMo24633a;
    }

    /* JADX INFO: renamed from: w2 */
    public final GlobalFirewallRule m1435w2() {
        GlobalFirewallRule globalFirewallRuleMo24638f = this.storage.mo24638f();
        return globalFirewallRuleMo24638f == null ? m1432t2() : globalFirewallRuleMo24638f;
    }

    /* JADX INFO: renamed from: x2 */
    public boolean m1436x2() {
        Boolean boolMo24637e = this.storage.mo24637e();
        if (boolMo24637e != null) {
            return boolMo24637e.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: y2 */
    public boolean m1437y2() {
        Boolean boolMo24639g = this.storage.mo24639g();
        if (boolMo24639g != null) {
            return boolMo24639g.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: z2 */
    public final boolean m1438z2(AbstractC0338w abstractC0338w) {
        if ((abstractC0338w instanceof C0328m) || (abstractC0338w instanceof C0329n) || (abstractC0338w instanceof C0326k) || (abstractC0338w instanceof C0330o) || (abstractC0338w instanceof C0327l)) {
            return false;
        }
        if ((abstractC0338w instanceof C0333r) || (abstractC0338w instanceof C0334s) || (abstractC0338w instanceof C0331p) || (abstractC0338w instanceof C0335t) || (abstractC0338w instanceof C0332q)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
