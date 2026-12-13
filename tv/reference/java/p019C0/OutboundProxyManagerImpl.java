package p019C0;

import android.content.Context;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p197V7.StringNumberConversions;
import p197V7.Strings2;
import p207X.OutboundProxySettingsImpExData;
import p289e.C5315j;
import p319h.AppsProvider;
import p349k.AutomatableModule;
import p349k.AutomationManager;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p381n1.VpnSocketProtectorHolder;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p391o1.PersistentOutboundProxyPermissionBundle;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p441t1.OutboundProxySettingsStorage;
import p494y4.OptionalHolder;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C0.e, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b \u0018\u0000 \u0090\u00012\u00020\u0001:\u0003QSUBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u00010\u001d2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J)\u00107\u001a\u00020\u001a2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001505\u0012\u0004\u0012\u00020\u001a04H\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001002\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u0004\u0018\u00010;*\u00020(H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020B2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u00010\u001d2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020!H\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u00060eR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR&\u0010t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020q0p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR \u0010w\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020q0p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0016\u0010z\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR%\u0010\u0080\u0001\u001a\u00020!2\u0006\u0010{\u001a\u00020!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR'\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010{\u001a\u00020!8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010}\"\u0005\b\u0082\u0001\u0010\u007fR4\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00148V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0084\u0001\u0010\u0017\"\u0006\b\u0085\u0001\u0010\u0086\u0001R-\u0010\u008c\u0001\u001a\u0004\u0018\u00010B2\b\u0010{\u001a\u0004\u0018\u00010B8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R4\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008d\u0001\u0010\u0017\"\u0006\b\u008e\u0001\u0010\u0086\u0001¨\u0006\u0091\u0001"}, m19802d2 = {"LC0/e;", "LC0/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/J;", "storage", "Lk/b;", "automationManager", "Lh/d;", "appsProvider", "LB4/f;", "localization", "Lp2/e;", "bus", "Ln1/l;", "socketProtectorHolder", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt1/J;Lk/b;Lh/d;LB4/f;Lp2/e;Ln1/l;Lp2/M;)V", "", "Lo1/n;", "q2", "()Ljava/util/List;", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "p2", "(Lh/d$e;)V", "LC0/c;", "outboundProxy", "t2", "(LC0/c;)Ljava/util/List;", "", "select", "b2", "(LC0/c;Z)Ljava/util/List;", "enable", "c2", "(Z)Z", "", "extra", "d2", "(Ljava/lang/String;)Z", "r2", Action.NAME_ATTRIBUTE, "f2", "(Ljava/lang/String;)LC0/c;", "LC0/c$a;", "proxySettings", "g2", "(LC0/c$a;)LC0/c;", "Lkotlin/Function1;", "", "block", "z2", "(Lkotlin/jvm/functions/Function1;)V", "n2", "(Ljava/lang/String;)LC0/c$a;", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "y2", "(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode;", "J1", "()V", "u2", "(LC0/c;Z)V", "", "id", "s2", "(I)I", "m2", "(I)LC0/c;", "integrationEnabled", "LC0/d$b;", "b", "(Z)LC0/d$b;", "LX/a;", "e2", "()LX/a;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lt1/J;", "e", "Lk/b;", "f", "Lh/d;", "g", "LB4/f;", "h", "Lp2/e;", IntegerTokenConverter.CONVERTER_KEY, "Ln1/l;", "LC0/b;", "j", "LC0/b;", "orbotSupporter", "Lp2/K;", "k", "Lp2/K;", "singleThreadForPermissions", "LC0/e$f;", "l", "LC0/e$f;", "outboundProxyAutomatableModuleAssistant", "LC0/e$d;", "m", "Lm6/g;", "i2", "()LC0/e$d;", "assistant", "Lm2/a;", "", "LC0/f;", "n", "Lm2/a;", "rulesBox", "j2", "()Ljava/util/Map;", "outboundProxyPermissions", "E0", "()LC0/c;", "selectedProxy", "value", "s", "()Z", "s1", "(Z)V", "outboundProxyEnabled", "h2", "setAllowToFilterDnsRequests", "allowToFilterDnsRequests", "l2", "w2", "(Ljava/util/List;)V", "proxies", "o2", "()Ljava/lang/Integer;", "x2", "(Ljava/lang/Integer;)V", "selectedProxyId", "k2", "v2", "outboundProxyPermissionsList", "o", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class OutboundProxyManagerImpl implements OutboundProxyManager {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f404p = LoggerFactory.f1319a.m1582b(Reflection.m19809b(OutboundProxyManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OutboundProxySettingsStorage storage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final VpnSocketProtectorHolder socketProtectorHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OrbotSupporter orbotSupporter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForPermissions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final f outboundProxyAutomatableModuleAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, OutboundProxyPermissionBundle>> rulesBox;

    /* JADX INFO: renamed from: C0.e$a */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f417e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl.f404p.info("Outbound proxy manager is initializing");
        }
    }

    /* JADX INFO: renamed from: C0.e$b */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public b(Object obj) {
            super(1, obj, OutboundProxyManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m563t(eVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m563t(AppsProvider.e p9) {
            Intrinsics.m19859f(p9, "p0");
            ((OutboundProxyManagerImpl) this.receiver).m538p2(p9);
        }
    }

    /* JADX INFO: renamed from: C0.e$c */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f418e = new c();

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
            OutboundProxyManagerImpl.f404p.info("Outbound proxy manager is initialized");
        }
    }

    /* JADX INFO: renamed from: C0.e$d */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LC0/e$d;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultAllowToFilterDnsRequests", "b", "defaultOutboundProxyEnabled", "", "LC0/c;", "c", "Ljava/util/List;", "()Ljava/util/List;", "defaultProxies", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultAllowToFilterDnsRequests;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultOutboundProxyEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<OutboundProxy> defaultProxies = Collections5.m22325m();

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultAllowToFilterDnsRequests() {
            return this.defaultAllowToFilterDnsRequests;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDefaultOutboundProxyEnabled() {
            return this.defaultOutboundProxyEnabled;
        }

        /* JADX INFO: renamed from: c */
        public final List<OutboundProxy> m566c() {
            return this.defaultProxies;
        }
    }

    /* JADX INFO: renamed from: C0.e$f */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"LC0/e$f;", "", "<init>", "(LC0/e;)V", "Lm6/E;", "b", "()V", "e", "c", DateTokenConverter.CONVERTER_KEY, "", "a", "Ljava/lang/String;", "EXTRA_KEY_SERVER", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String EXTRA_KEY_SERVER = "server";

        /* JADX INFO: renamed from: C0.e$f$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"C0/e$f$a", "Lk/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f425b;

            public a(f fVar, OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f425b = outboundProxyManagerImpl;
                this.extraKey = fVar.EXTRA_KEY_SERVER;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo572a(String extra) {
                Intrinsics.m19859f(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f425b.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                String string2 = this.f425b.context.getString(this.f425b.m541d2(extra) ? C5315j.f12751p : C5315j.f12697g);
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: C0.e$f$b */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"C0/e$f$b", "Lk/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f427b;

            public b(f fVar, OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f427b = outboundProxyManagerImpl;
                this.extraKey = fVar.EXTRA_KEY_SERVER;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo572a(String extra) {
                Intrinsics.m19859f(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f427b.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                String string2 = this.f427b.context.getString(this.f427b.m554r2(extra) ? C5315j.f12775t : C5315j.f12691f);
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: C0.e$f$c */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"C0/e$f$c", "Lk/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "enable";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f429b;

            public c(OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f429b = outboundProxyManagerImpl;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo572a(String extra) {
                int i9;
                Intrinsics.m19859f(extra, "extra");
                Boolean boolM7189b1 = Strings2.m7189b1(extra);
                if (boolM7189b1 == null) {
                    String string = this.f429b.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                boolean zBooleanValue = boolM7189b1.booleanValue();
                if (this.f429b.m537c2(zBooleanValue)) {
                    i9 = zBooleanValue ? C5315j.f12763r : C5315j.f12757q;
                } else {
                    i9 = C5315j.f12769s;
                }
                String string2 = this.f429b.context.getString(i9);
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        public f() {
        }

        /* JADX INFO: renamed from: b */
        public final void m568b() {
            m571e();
            m569c();
            m570d();
        }

        /* JADX INFO: renamed from: c */
        public final void m569c() {
            OutboundProxyManagerImpl.this.automationManager.mo19170T0("proxy_default", new a(this, OutboundProxyManagerImpl.this));
        }

        /* JADX INFO: renamed from: d */
        public final void m570d() {
            OutboundProxyManagerImpl.this.automationManager.mo19170T0("proxy_remove", new b(this, OutboundProxyManagerImpl.this));
        }

        /* JADX INFO: renamed from: e */
        public final void m571e() {
            OutboundProxyManagerImpl.this.automationManager.mo19170T0("proxy_state", new c(OutboundProxyManagerImpl.this));
        }
    }

    /* JADX INFO: renamed from: C0.e$g */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC0/e$d;", "a", "()LC0/e$d;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<d> {

        /* JADX INFO: renamed from: e */
        public static final g f430e = new g();

        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            return new d();
        }
    }

    /* JADX INFO: renamed from: C0.e$h */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f432i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AppsProvider.e eVar) {
            super(0);
            this.f432i = eVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl.f404p.debug("'Apps list changed' event received");
            List<PersistentOutboundProxyPermissionBundle> listM548k2 = OutboundProxyManagerImpl.this.m548k2();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM548k2.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(arrayList, ((PersistentOutboundProxyPermissionBundle) it.next()).m22508c());
            }
            boolean zContains = _Collections.m21898X0(arrayList).contains(this.f432i.getPackageName());
            Map map = (Map) OutboundProxyManagerImpl.this.rulesBox.m21424b();
            if ((map == null || !map.containsKey(Integer.valueOf(this.f432i.getUid()))) && !zContains) {
                OutboundProxyManagerImpl.this.bus.mo23020b(Reflection.m19809b(OutboundProxyManager.a.class), OutboundProxyManager.a.f399a);
            } else {
                OutboundProxyManagerImpl.this.rulesBox.m21429g();
                OutboundProxyManagerImpl.this.rulesBox.m21424b();
                OutboundProxyManagerImpl.this.bus.mo23020b(Reflection.m19809b(OutboundProxyManager.a.class), OutboundProxyManager.a.f399a);
            }
        }
    }

    /* JADX INFO: renamed from: C0.e$i */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LC0/f;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Map<Integer, ? extends OutboundProxyPermissionBundle>> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends OutboundProxyPermissionBundle> invoke() {
            Map<Integer, ? extends OutboundProxyPermissionBundle> map = (Map) OutboundProxyManagerImpl.this.rulesBox.m21424b();
            return map == null ? Maps2.m21986h() : map;
        }
    }

    /* JADX INFO: renamed from: C0.e$j */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ly4/b;", "", "Lo1/n;", "a", "()Ly4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<OptionalHolder<List<? extends PersistentOutboundProxyPermissionBundle>>> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<List<PersistentOutboundProxyPermissionBundle>> invoke() {
            return new OptionalHolder<>(OutboundProxyManagerImpl.this.storage.mo24352b());
        }
    }

    /* JADX INFO: renamed from: C0.e$k */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LC0/f;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Map<Integer, ? extends OutboundProxyPermissionBundle>> {

        /* JADX INFO: renamed from: C0.e$k$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/n;", "it", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HashMap<Integer, OutboundProxyPermissionBundle> f436e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ArrayList<PersistentOutboundProxyPermissionBundle> f437i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HashMap<Integer, OutboundProxyPermissionBundle> map, ArrayList<PersistentOutboundProxyPermissionBundle> arrayList) {
                super(1);
                this.f436e = map;
                this.f437i = arrayList;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> it) {
                Intrinsics.m19859f(it, "it");
                it.clear();
                Collection<OutboundProxyPermissionBundle> collectionValues = this.f436e.values();
                Intrinsics.m19858e(collectionValues, "<get-values>(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionValues, 10));
                for (OutboundProxyPermissionBundle outboundProxyPermissionBundle : collectionValues) {
                    arrayList.add(new PersistentOutboundProxyPermissionBundle(outboundProxyPermissionBundle.m22508c(), outboundProxyPermissionBundle.getProcessThroughOutboundProxy()));
                }
                it.addAll(_Collections.m21882H0(arrayList, this.f437i));
            }
        }

        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends OutboundProxyPermissionBundle> invoke() {
            List<PersistentOutboundProxyPermissionBundle> listM548k2 = OutboundProxyManagerImpl.this.m548k2();
            Map<Integer, List<String>> mapM15280w = OutboundProxyManagerImpl.this.appsProvider.m15280w(false);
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
            for (PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle : listM548k2) {
                List<String> listM22508c = persistentOutboundProxyPermissionBundle.m22508c();
                ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM22508c, 10));
                Iterator<T> it2 = listM22508c.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Tuples3.m21624a((String) it2.next(), persistentOutboundProxyPermissionBundle.getProcessThroughOutboundProxy()));
                }
                MutableCollections.m22341C(arrayList3, arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Tuples tuples : arrayList3) {
                String str = (String) tuples.m21608a();
                Boolean bool = (Boolean) tuples.m21609b();
                Integer num = (Integer) mapM21997s.get(str);
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    List<String> list = mapM15280w.get(num);
                    if (list == null) {
                        OutboundProxyManagerImpl.f404p.debug("No group associated with uid " + iIntValue2 + ", cannot assemble outbound proxy permission bundle");
                        arrayList5.add(new PersistentOutboundProxyPermissionBundle(CollectionsJVM.m22317e(str), bool));
                    } else if (map.get(num) == null) {
                        map.put(num, new OutboundProxyPermissionBundle(iIntValue2, list, bool));
                    }
                } else {
                    OutboundProxyManagerImpl.f404p.debug("No UID associated with packageName " + str + ", cannot assemble outbound proxy permission bundle");
                    arrayList5.add(new PersistentOutboundProxyPermissionBundle(CollectionsJVM.m22317e(str), bool));
                }
            }
            OutboundProxyManagerImpl.this.m562z2(new a(map, arrayList5));
            return map;
        }
    }

    public OutboundProxyManagerImpl(Context context, OutboundProxySettingsStorage storage, AutomationManager automationManager, AppsProvider appsProvider, Localization localization, Bus bus, VpnSocketProtectorHolder socketProtectorHolder, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(automationManager, "automationManager");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(socketProtectorHolder, "socketProtectorHolder");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.storage = storage;
        this.automationManager = automationManager;
        this.appsProvider = appsProvider;
        this.localization = localization;
        this.bus = bus;
        this.socketProtectorHolder = socketProtectorHolder;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("outbound-proxy-manager-permissions");
        this.singleThreadForPermissions = serialWorkExecutorMo22973b;
        f fVar = new f();
        this.outboundProxyAutomatableModuleAssistant = fVar;
        this.assistant = LazyJVM.m21605a(g.f430e);
        this.rulesBox = new CacheBox<>(CacheExpire.b.f18368b, false, false, new k(), 6, null);
        serialWorkExecutorMo22973b.mo22949a(a.f417e);
        this.orbotSupporter = new OrbotSupporter(context, bus);
        fVar.m568b();
        bus.mo23021c(Reflection.m19809b(AppsProvider.e.class), false, false, true, new b(this));
        serialWorkExecutorMo22973b.mo22949a(c.f418e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public final boolean m537c2(boolean enable) {
        if (enable == mo521s()) {
            return false;
        }
        mo522s1(enable);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p2 */
    public final void m538p2(AppsProvider.e event) {
        this.singleThreadForPermissions.mo22949a(new h(event));
    }

    @Override // p019C0.OutboundProxyManager
    /* JADX INFO: renamed from: E0 */
    public OutboundProxy mo518E0() {
        Integer numM552o2 = m552o2();
        if (numM552o2 != null) {
            return m550m2(numM552o2.intValue());
        }
        return null;
    }

    @Override // p019C0.OutboundProxyManager
    /* JADX INFO: renamed from: J1 */
    public void mo519J1() {
        this.orbotSupporter.m485d();
    }

    @Override // p019C0.OutboundProxyManager
    /* JADX INFO: renamed from: b */
    public OutboundProxyManager.ParamsForProtection mo520b(boolean integrationEnabled) {
        OutboundProxy outboundProxyMo518E0 = mo518E0();
        OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = null;
        if (outboundProxyMo518E0 != null) {
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams2 = new OutboundProxyManager.ParamsForProtection.OutboundProxyParams(outboundProxyMo518E0);
            if (mo521s() && !integrationEnabled) {
                outboundProxyParams = outboundProxyParams2;
            }
        }
        return new OutboundProxyManager.ParamsForProtection(outboundProxyParams, m547j2());
    }

    /* JADX INFO: renamed from: b2 */
    public final List<OutboundProxy> m540b2(OutboundProxy outboundProxy, boolean select) {
        Object obj;
        Integer id;
        Iterator<T> it = m549l2().iterator();
        int iIntValue = 0;
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Integer id2 = ((OutboundProxy) next).getId();
                int iIntValue2 = id2 != null ? id2.intValue() : 0;
                do {
                    Object next2 = it.next();
                    Integer id3 = ((OutboundProxy) next2).getId();
                    int iIntValue3 = id3 != null ? id3.intValue() : 0;
                    if (iIntValue2 < iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        OutboundProxy outboundProxy2 = (OutboundProxy) obj;
        if (outboundProxy2 != null && (id = outboundProxy2.getId()) != null) {
            iIntValue = id.intValue();
        }
        outboundProxy.m504i(Integer.valueOf(iIntValue + 1));
        if (select || m552o2() == null) {
            m560x2(outboundProxy.getId());
        }
        return _Collections.m21883I0(m549l2(), outboundProxy);
    }

    /* JADX INFO: renamed from: d2 */
    public final boolean m541d2(String extra) {
        Integer id;
        OutboundProxy.Settings settingsM551n2 = m551n2(extra);
        OutboundProxy outboundProxyM544g2 = m544g2(settingsM551n2);
        if (outboundProxyM544g2 == null || (id = outboundProxyM544g2.getId()) == null) {
            OutboundProxy outboundProxyM543f2 = m543f2(extra);
            id = outboundProxyM543f2 != null ? outboundProxyM543f2.getId() : null;
        }
        if (id != null) {
            m560x2(id);
            return true;
        }
        if (settingsM551n2 == null) {
            return false;
        }
        m557u2(new OutboundProxy(null, settingsM551n2.getProxyHost(), settingsM551n2, false, 8, null), true);
        return true;
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: e2, reason: merged with bridge method [inline-methods] */
    public OutboundProxySettingsImpExData mo44P1() {
        return new OutboundProxySettingsImpExData(Boolean.valueOf(mo521s()), m549l2(), m552o2(), Boolean.valueOf(m545h2()), m553q2());
    }

    /* JADX INFO: renamed from: f2 */
    public final OutboundProxy m543f2(String name) {
        Object next;
        Iterator<T> it = m549l2().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m19854a(((OutboundProxy) next).getName(), name)) {
                return (OutboundProxy) next;
            }
        }
        next = null;
        return (OutboundProxy) next;
    }

    /* JADX INFO: renamed from: g2 */
    public final OutboundProxy m544g2(OutboundProxy.Settings proxySettings) {
        Object next;
        Iterator<T> it = m549l2().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m19854a(((OutboundProxy) next).getSettings(), proxySettings)) {
                return (OutboundProxy) next;
            }
        }
        next = null;
        return (OutboundProxy) next;
    }

    /* JADX INFO: renamed from: h2 */
    public boolean m545h2() {
        Boolean boolMo24351a = this.storage.mo24351a();
        return boolMo24351a != null ? boolMo24351a.booleanValue() : m546i2().getDefaultAllowToFilterDnsRequests();
    }

    /* JADX INFO: renamed from: i2 */
    public final d m546i2() {
        return (d) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: j2 */
    public final Map<Integer, OutboundProxyPermissionBundle> m547j2() {
        return (Map) WorkExecutor2.m23010a(this.singleThreadForPermissions, new i()).m23065c();
    }

    /* JADX INFO: renamed from: k2 */
    public List<PersistentOutboundProxyPermissionBundle> m548k2() {
        List<PersistentOutboundProxyPermissionBundle> listMo24352b = this.storage.mo24352b();
        return listMo24352b == null ? Collections5.m22325m() : listMo24352b;
    }

    /* JADX INFO: renamed from: l2 */
    public List<OutboundProxy> m549l2() {
        List<OutboundProxy> listMo24357g = this.storage.mo24357g();
        return listMo24357g == null ? m546i2().m566c() : listMo24357g;
    }

    /* JADX INFO: renamed from: m2 */
    public OutboundProxy m550m2(int id) {
        Object next;
        Iterator<T> it = m549l2().iterator();
        while (it.hasNext()) {
            next = it.next();
            Integer id2 = ((OutboundProxy) next).getId();
            if (id2 != null && id2.intValue() == id) {
                return (OutboundProxy) next;
            }
        }
        next = null;
        return (OutboundProxy) next;
    }

    /* JADX INFO: renamed from: n2 */
    public final OutboundProxy.Settings m551n2(String extra) {
        OutboundProxyMode outboundProxyModeM561y2;
        String queryParameter;
        String queryParameter2;
        Integer numM7120m;
        Boolean boolM7189b1;
        Boolean boolM7189b2;
        Boolean boolM7189b3;
        Uri uri = Uri.parse(CallerData.f8635NA + extra);
        String queryParameter3 = uri.getQueryParameter("type");
        if (queryParameter3 == null || (outboundProxyModeM561y2 = m561y2(queryParameter3)) == null || (queryParameter = uri.getQueryParameter("host")) == null || (queryParameter2 = uri.getQueryParameter("port")) == null || (numM7120m = StringNumberConversions.m7120m(queryParameter2)) == null) {
            return null;
        }
        int iIntValue = numM7120m.intValue();
        String queryParameter4 = uri.getQueryParameter("username");
        String str = queryParameter4 == null ? "" : queryParameter4;
        String queryParameter5 = uri.getQueryParameter("password");
        String str2 = queryParameter5 == null ? "" : queryParameter5;
        String queryParameter6 = uri.getQueryParameter("udp");
        boolean zBooleanValue = (queryParameter6 == null || (boolM7189b3 = Strings2.m7189b1(queryParameter6)) == null) ? false : boolM7189b3.booleanValue();
        String queryParameter7 = uri.getQueryParameter("trust");
        boolean zBooleanValue2 = (queryParameter7 == null || (boolM7189b2 = Strings2.m7189b1(queryParameter7)) == null) ? false : boolM7189b2.booleanValue();
        String queryParameter8 = uri.getQueryParameter("fakeDnsEnabled");
        return new OutboundProxy.Settings(queryParameter, iIntValue, outboundProxyModeM561y2, str, str2, false, zBooleanValue2, zBooleanValue, (queryParameter8 == null || (boolM7189b1 = Strings2.m7189b1(queryParameter8)) == null) ? false : boolM7189b1.booleanValue(), 32, null);
    }

    /* JADX INFO: renamed from: o2 */
    public Integer m552o2() {
        return this.storage.mo24358h();
    }

    /* JADX INFO: renamed from: q2 */
    public final List<PersistentOutboundProxyPermissionBundle> m553q2() {
        return (List) ((OptionalHolder) WorkExecutor2.m23010a(this.singleThreadForPermissions, new j()).m23065c()).m26196a();
    }

    /* JADX INFO: renamed from: r2 */
    public final boolean m554r2(String extra) {
        int iIntValue;
        Integer id;
        OutboundProxy outboundProxyM544g2 = m544g2(m551n2(extra));
        if (outboundProxyM544g2 == null || (id = outboundProxyM544g2.getId()) == null) {
            OutboundProxy outboundProxyM543f2 = m543f2(extra);
            Integer id2 = outboundProxyM543f2 != null ? outboundProxyM543f2.getId() : null;
            if (id2 == null) {
                return false;
            }
            iIntValue = id2.intValue();
        } else {
            iIntValue = id.intValue();
        }
        m555s2(iIntValue);
        return true;
    }

    @Override // p019C0.OutboundProxyManager
    /* JADX INFO: renamed from: s */
    public boolean mo521s() {
        Boolean boolMo24359s = this.storage.mo24359s();
        return boolMo24359s != null ? boolMo24359s.booleanValue() : m546i2().getDefaultOutboundProxyEnabled();
    }

    @Override // p019C0.OutboundProxyManager
    /* JADX INFO: renamed from: s1 */
    public void mo522s1(boolean z9) {
        this.storage.mo24355e(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: s2 */
    public int m555s2(int id) {
        OutboundProxy outboundProxyM550m2 = m550m2(id);
        int i9 = -1;
        if (outboundProxyM550m2 != null) {
            Integer numM552o2 = m552o2();
            if (numM552o2 != null && numM552o2.intValue() == id) {
                m560x2(null);
            }
            Iterator<OutboundProxy> it = m549l2().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Integer id2 = it.next().getId();
                if (id2 != null && id2.intValue() == id) {
                    i9 = i10;
                    break;
                }
                i10++;
            }
            m559w2(_Collections.m21879E0(m549l2(), outboundProxyM550m2));
        }
        return i9;
    }

    /* JADX INFO: renamed from: t2 */
    public final List<OutboundProxy> m556t2(OutboundProxy outboundProxy) {
        List<OutboundProxy> listM21906b1 = _Collections.m21906b1(m549l2());
        Iterator<OutboundProxy> it = listM21906b1.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            }
            if (Intrinsics.m19854a(it.next().getId(), outboundProxy.getId())) {
                break;
            }
            i9++;
        }
        Integer numValueOf = Integer.valueOf(i9);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        listM21906b1.set(numValueOf.intValue(), outboundProxy);
        return listM21906b1;
    }

    /* JADX INFO: renamed from: u2 */
    public void m557u2(OutboundProxy outboundProxy, boolean select) {
        Intrinsics.m19859f(outboundProxy, "outboundProxy");
        List<OutboundProxy> listM556t2 = m556t2(outboundProxy);
        if (listM556t2 == null) {
            listM556t2 = m540b2(outboundProxy, select);
        }
        m559w2(listM556t2);
    }

    /* JADX INFO: renamed from: v2 */
    public void m558v2(List<? extends PersistentOutboundProxyPermissionBundle> value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24354d(value);
    }

    /* JADX INFO: renamed from: w2 */
    public void m559w2(List<OutboundProxy> value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24353c(value);
    }

    /* JADX INFO: renamed from: x2 */
    public void m560x2(Integer num) {
        this.storage.mo24356f(num);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: y2 */
    public final OutboundProxyMode m561y2(String str) {
        String lowerCase = str.toLowerCase(this.localization.m369a().getLocale().getPlatformLocale());
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -897048347:
                if (lowerCase.equals("socks4")) {
                    return OutboundProxyMode.SOCKS4;
                }
                return null;
            case -897048346:
                if (lowerCase.equals("socks5")) {
                    return OutboundProxyMode.SOCKS5;
                }
                return null;
            case 3213448:
                if (lowerCase.equals("http")) {
                    return OutboundProxyMode.HTTP_CONNECT;
                }
                return null;
            case 99617003:
                if (lowerCase.equals("https")) {
                    return OutboundProxyMode.HTTPS_CONNECT;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: z2 */
    public final void m562z2(Function1<? super List<PersistentOutboundProxyPermissionBundle>, Unit> block) {
        List<? extends PersistentOutboundProxyPermissionBundle> listM21906b1 = _Collections.m21906b1(m548k2());
        block.invoke(listM21906b1);
        m558v2(listM21906b1);
    }
}
