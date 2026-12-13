package p081I0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p042E1.OutboundProxySettingsStorage;
import p056F5.Localization;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p276b0.OutboundProxySettingsImpExData;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p348h.AppsProvider;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p403m.AutomatableModule;
import p403m.AutomationManager;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p536y1.VpnSocketProtector;
import p536y1.VpnSocketProtectorHolder;
import p546z1.PersistentOutboundProxyPermissionBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: I0.f, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 ®\u00012\u00020\u0001:\u0003qsuBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u00010\u001d2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J)\u00107\u001a\u00020\u001a2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001505\u0012\u0004\u0012\u00020\u001a04H\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001002\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u0004\u0018\u00010;*\u00020(H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020!H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020!H\u0016¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020E2\u0006\u0010L\u001a\u00020EH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010\u001d2\u0006\u0010L\u001a\u00020EH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020!2\u0006\u0010Q\u001a\u00020EH\u0016¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001a0U2\u0006\u0010Q\u001a\u00020E2\u0006\u0010T\u001a\u00020!H\u0016¢\u0006\u0004\bV\u0010WJ+\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001a0U2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020E0\u00142\u0006\u0010T\u001a\u00020!H\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001a0UH\u0016¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001a0U2\u0006\u0010Q\u001a\u00020EH\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020`2\u0006\u0010_\u001a\u00020!H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u001aH\u0016¢\u0006\u0004\bc\u0010?J\u000f\u0010d\u001a\u00020\u001aH\u0016¢\u0006\u0004\bd\u0010?J\u000f\u0010e\u001a\u00020\u001aH\u0016¢\u0006\u0004\be\u0010?J\u000f\u0010f\u001a\u00020\u001aH\u0016¢\u0006\u0004\bf\u0010?J\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u001a2\u0006\u0010j\u001a\u00020gH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020!2\u0006\u0010m\u001a\u00020EH\u0001¢\u0006\u0004\bn\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u00070\u0085\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u008e\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u0094\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020E\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R%\u0010\u0097\u0001\u001a\u0010\u0012\u0004\u0012\u00020E\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R)\u0010\u009f\u0001\u001a\u00020!2\u0007\u0010\u009b\u0001\u001a\u00020!8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009c\u0001\u0010A\"\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010¡\u0001\u001a\u00020!2\u0007\u0010\u009b\u0001\u001a\u00020!8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0082\u0001\u0010A\"\u0006\b \u0001\u0010\u009e\u0001R5\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00148V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¢\u0001\u0010\u0017\"\u0006\b£\u0001\u0010¤\u0001R.\u0010ª\u0001\u001a\u0004\u0018\u00010E2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010E8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R5\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b«\u0001\u0010\u0017\"\u0006\b¬\u0001\u0010¤\u0001¨\u0006¯\u0001"}, m34209d2 = {"LI0/f;", "LI0/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/J;", "storage", "Lm/b;", "automationManager", "Lh/d;", "appsProvider", "LF5/f;", "localization", "Lm3/e;", "bus", "Ly1/l;", "socketProtectorHolder", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LE1/J;Lm/b;Lh/d;LF5/f;Lm3/e;Ly1/l;Lm3/N;)V", "", "Lz1/n;", "Hb", "()Ljava/util/List;", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "Fb", "(Lh/d$e;)V", "LI0/c;", "outboundProxy", "Jb", "(LI0/c;)Ljava/util/List;", "", "select", "C7", "(LI0/c;Z)Ljava/util/List;", "enable", "fa", "(Z)Z", "", "extra", "wb", "(Ljava/lang/String;)Z", "Ib", Action.NAME_ATTRIBUTE, "yb", "(Ljava/lang/String;)LI0/c;", "LI0/c$a;", "proxySettings", "zb", "(LI0/c$a;)LI0/c;", "Lkotlin/Function1;", "", "block", "Ob", "(Lkotlin/jvm/functions/Function1;)V", "Db", "(Ljava/lang/String;)LI0/c$a;", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "Nb", "(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode;", "Va", "()V", "f4", "()Z", "F4", "E7", "(LI0/c;Z)V", "", "position", "O6", "(LI0/c;I)V", "Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;", "P4", "(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;", "id", "n9", "(I)I", "N7", "(I)LI0/c;", "uid", "S4", "(I)Z", "processThroughOutboundProxy", "Lm3/s;", "j9", "(IZ)Lm3/s;", "uids", "S6", "(Ljava/util/List;Z)Lm3/s;", "f6", "()Lm3/s;", "V8", "(I)Lm3/s;", "integrationEnabled", "LI0/d$b;", "b", "(Z)LI0/d$b;", "n6", "Ea", "C4", "Ma", "Lb0/a;", "xb", "()Lb0/a;", "params", "T9", "(Lb0/a;)V", "fd", "Gb", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LE1/J;", "e", "Lm/b;", "f", "Lh/d;", "g", "LF5/f;", "h", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "Ly1/l;", "LI0/b;", "j", "LI0/b;", "orbotSupporter", "Lm3/L;", "k", "Lm3/L;", "singleThreadForPermissions", "LI0/f$f;", "l", "LI0/f$f;", "outboundProxyAutomatableModuleAssistant", "LI0/f$d;", "m", "Le7/g;", "Ab", "()LI0/f$d;", "assistant", "Lj3/a;", "", "LI0/g;", "n", "Lj3/a;", "rulesBox", "Bb", "()Ljava/util/Map;", "outboundProxyPermissions", "h5", "()LI0/c;", "selectedProxy", "value", "f0", "s8", "(Z)V", "outboundProxyEnabled", "Ga", "allowToFilterDnsRequests", "p2", "Lb", "(Ljava/util/List;)V", "proxies", "Eb", "()Ljava/lang/Integer;", "w1", "(Ljava/lang/Integer;)V", "selectedProxyId", "Cb", "Kb", "outboundProxyPermissionsList", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutboundProxyManagerImpl implements OutboundProxyManager {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f3426p = LoggerFactory.f756a.m1215b(Reflection.m34216b(OutboundProxyManager.class));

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

    /* JADX INFO: renamed from: I0.f$a */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f3439e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl.f3426p.info("Outbound proxy manager is initializing");
        }
    }

    /* JADX INFO: renamed from: I0.f$b */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public b(Object obj) {
            super(1, obj, OutboundProxyManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4624b(AppsProvider.e p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((OutboundProxyManagerImpl) this.receiver).m4591Fb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m4624b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I0.f$c */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f3440e = new c();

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
            OutboundProxyManagerImpl.f3426p.info("Outbound proxy manager is initialized");
        }
    }

    /* JADX INFO: renamed from: I0.f$d */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LI0/f$d;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultAllowToFilterDnsRequests", "b", "defaultOutboundProxyEnabled", "", "LI0/c;", "c", "Ljava/util/List;", "()Ljava/util/List;", "defaultProxies", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultAllowToFilterDnsRequests;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultOutboundProxyEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<OutboundProxy> defaultProxies = Collections4.m28624m();

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultAllowToFilterDnsRequests() {
            return this.defaultAllowToFilterDnsRequests;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDefaultOutboundProxyEnabled() {
            return this.defaultOutboundProxyEnabled;
        }

        /* JADX INFO: renamed from: c */
        public final List<OutboundProxy> m4627c() {
            return this.defaultProxies;
        }
    }

    /* JADX INFO: renamed from: I0.f$f */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LI0/f$f;", "", "<init>", "(LI0/f;)V", "Le7/E;", "b", "()V", "e", "c", DateTokenConverter.CONVERTER_KEY, "", "a", "Ljava/lang/String;", "EXTRA_KEY_SERVER", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String EXTRA_KEY_SERVER = "server";

        /* JADX INFO: renamed from: I0.f$f$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"I0/f$f$a", "Lm/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f3447b;

            public a(f fVar, OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f3447b = outboundProxyManagerImpl;
                this.extraKey = fVar.EXTRA_KEY_SERVER;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo4633a(String extra) {
                Intrinsics3.m34267g(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f3447b.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                String string2 = this.f3447b.context.getString(this.f3447b.m4620wb(extra) ? C7996l.f29134O3 : C7996l.f28754F3);
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: I0.f$f$b */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"I0/f$f$b", "Lm/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f3449b;

            public b(f fVar, OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f3449b = outboundProxyManagerImpl;
                this.extraKey = fVar.EXTRA_KEY_SERVER;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo4633a(String extra) {
                Intrinsics3.m34267g(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f3449b.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                String string2 = this.f3449b.context.getString(this.f3449b.m4613Ib(extra) ? C7996l.f29302S3 : C7996l.f28711E3);
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: I0.f$f$c */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"I0/f$f$c", "Lm/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "enable";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OutboundProxyManagerImpl f3451b;

            public c(OutboundProxyManagerImpl outboundProxyManagerImpl) {
                this.f3451b = outboundProxyManagerImpl;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo4633a(String extra) {
                int i10;
                Intrinsics3.m34267g(extra, "extra");
                Boolean boolM9043b1 = Strings2.m9043b1(extra);
                if (boolM9043b1 == null) {
                    String string = this.f3451b.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                boolean zBooleanValue = boolM9043b1.booleanValue();
                if (this.f3451b.m4601fa(zBooleanValue)) {
                    i10 = zBooleanValue ? C7996l.f29218Q3 : C7996l.f29176P3;
                } else {
                    i10 = C7996l.f29260R3;
                }
                String string2 = this.f3451b.context.getString(i10);
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        public f() {
        }

        /* JADX INFO: renamed from: b */
        public final void m4629b() {
            m4632e();
            m4630c();
            m4631d();
        }

        /* JADX INFO: renamed from: c */
        public final void m4630c() {
            OutboundProxyManagerImpl.this.automationManager.mo34837K9("proxy_default", new a(this, OutboundProxyManagerImpl.this));
        }

        /* JADX INFO: renamed from: d */
        public final void m4631d() {
            OutboundProxyManagerImpl.this.automationManager.mo34837K9("proxy_remove", new b(this, OutboundProxyManagerImpl.this));
        }

        /* JADX INFO: renamed from: e */
        public final void m4632e() {
            OutboundProxyManagerImpl.this.automationManager.mo34837K9("proxy_state", new c(OutboundProxyManagerImpl.this));
        }
    }

    /* JADX INFO: renamed from: I0.f$g */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<PersistentOutboundProxyPermissionBundle> f3453i;

        /* JADX INFO: renamed from: I0.f$g$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<PersistentOutboundProxyPermissionBundle> f3454e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends PersistentOutboundProxyPermissionBundle> list) {
                super(1);
                this.f3454e = list;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> it) {
                Intrinsics3.m34267g(it, "it");
                it.clear();
                it.addAll(this.f3454e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends PersistentOutboundProxyPermissionBundle> list) {
            super(0);
            this.f3453i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl.this.m4618Ob(new a(this.f3453i));
            OutboundProxyManagerImpl.this.rulesBox.m33058g();
        }
    }

    /* JADX INFO: renamed from: I0.f$h */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI0/f$d;", "a", "()LI0/f$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<d> {

        /* JADX INFO: renamed from: e */
        public static final h f3455e = new h();

        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            return new d();
        }
    }

    /* JADX INFO: renamed from: I0.f$i */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3457i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i10) {
            super(0);
            this.f3457i = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            OutboundProxyPermissionBundle outboundProxyPermissionBundle;
            Map map = (Map) OutboundProxyManagerImpl.this.rulesBox.m33053b();
            return Boolean.valueOf((map == null || (outboundProxyPermissionBundle = (OutboundProxyPermissionBundle) map.get(Integer.valueOf(this.f3457i))) == null) ? true : outboundProxyPermissionBundle.m4637g());
        }
    }

    /* JADX INFO: renamed from: I0.f$j */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f3459i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AppsProvider.e eVar) {
            super(0);
            this.f3459i = eVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl.f3426p.debug("'Apps list changed' event received");
            List<PersistentOutboundProxyPermissionBundle> listM4608Cb = OutboundProxyManagerImpl.this.m4608Cb();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM4608Cb.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(arrayList, ((PersistentOutboundProxyPermissionBundle) it.next()).m40682c());
            }
            boolean zContains = _Collections.m28190X0(arrayList).contains(this.f3459i.getPackageName());
            Map map = (Map) OutboundProxyManagerImpl.this.rulesBox.m33053b();
            if ((map == null || !map.containsKey(Integer.valueOf(this.f3459i.getUid()))) && !zContains) {
                OutboundProxyManagerImpl.this.bus.mo35001a(Reflection.m34216b(OutboundProxyManager.a.class), OutboundProxyManager.a.f3420a);
            } else {
                OutboundProxyManagerImpl.this.rulesBox.m33058g();
                OutboundProxyManagerImpl.this.rulesBox.m33053b();
                OutboundProxyManagerImpl.this.bus.mo35001a(Reflection.m34216b(OutboundProxyManager.a.class), OutboundProxyManager.a.f3420a);
            }
        }
    }

    /* JADX INFO: renamed from: I0.f$k */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LI0/g;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Map<Integer, ? extends OutboundProxyPermissionBundle>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends OutboundProxyPermissionBundle> invoke() {
            Map<Integer, ? extends OutboundProxyPermissionBundle> map = (Map) OutboundProxyManagerImpl.this.rulesBox.m33053b();
            return map == null ? Maps2.m28278h() : map;
        }
    }

    /* JADX INFO: renamed from: I0.f$l */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC5/b;", "", "Lz1/n;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<OptionalHolder<List<? extends PersistentOutboundProxyPermissionBundle>>> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<List<PersistentOutboundProxyPermissionBundle>> invoke() {
            return new OptionalHolder<>(OutboundProxyManagerImpl.this.storage.mo2326q2());
        }
    }

    /* JADX INFO: renamed from: I0.f$m */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3463i;

        /* JADX INFO: renamed from: I0.f$m$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OutboundProxyManagerImpl f3464e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f3465i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OutboundProxyManagerImpl outboundProxyManagerImpl, int i10) {
                super(1);
                this.f3464e = outboundProxyManagerImpl;
                this.f3465i = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                List<String> list2 = this.f3464e.appsProvider.m29385w(false).get(Integer.valueOf(this.f3465i));
                if (list2 == null) {
                    OutboundProxyManagerImpl.f3426p.debug("No group associated with uid " + this.f3465i + ", cannot update permissions list");
                    return;
                }
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentOutboundProxyPermissionBundle) next).m40682c());
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle = (PersistentOutboundProxyPermissionBundle) next;
                if (persistentOutboundProxyPermissionBundle == null) {
                    OutboundProxyManagerImpl.f3426p.debug("No permissions associated with app group " + list2);
                    return;
                }
                boolean zRemove = list.remove(persistentOutboundProxyPermissionBundle);
                int i10 = this.f3465i;
                if (zRemove) {
                    return;
                }
                OutboundProxyManagerImpl.f3426p.debug("Failed to remove outbound proxy permission for: uid=" + i10 + ", group=" + list2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i10) {
            super(0);
            this.f3463i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl outboundProxyManagerImpl = OutboundProxyManagerImpl.this;
            outboundProxyManagerImpl.m4618Ob(new a(outboundProxyManagerImpl, this.f3463i));
            OutboundProxyManagerImpl.this.rulesBox.m33058g();
        }
    }

    /* JADX INFO: renamed from: I0.f$n */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I0.f$n$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f3467e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> list) {
                Intrinsics3.m34267g(list, "list");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((PersistentOutboundProxyPermissionBundle) it.next()).m40685f(null);
                }
            }
        }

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
            OutboundProxyManagerImpl.this.m4618Ob(a.f3467e);
            OutboundProxyManagerImpl.this.rulesBox.m33058g();
        }
    }

    /* JADX INFO: renamed from: I0.f$o */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LI0/g;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Map<Integer, ? extends OutboundProxyPermissionBundle>> {

        /* JADX INFO: renamed from: I0.f$o$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HashMap<Integer, OutboundProxyPermissionBundle> f3469e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ArrayList<PersistentOutboundProxyPermissionBundle> f3470i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HashMap<Integer, OutboundProxyPermissionBundle> map, ArrayList<PersistentOutboundProxyPermissionBundle> arrayList) {
                super(1);
                this.f3469e = map;
                this.f3470i = arrayList;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> it) {
                Intrinsics3.m34267g(it, "it");
                it.clear();
                Collection<OutboundProxyPermissionBundle> collectionValues = this.f3469e.values();
                Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionValues, 10));
                for (OutboundProxyPermissionBundle outboundProxyPermissionBundle : collectionValues) {
                    arrayList.add(new PersistentOutboundProxyPermissionBundle(outboundProxyPermissionBundle.m40682c(), outboundProxyPermissionBundle.getProcessThroughOutboundProxy()));
                }
                it.addAll(_Collections.m28174H0(arrayList, this.f3470i));
            }
        }

        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends OutboundProxyPermissionBundle> invoke() {
            List<PersistentOutboundProxyPermissionBundle> listM4608Cb = OutboundProxyManagerImpl.this.m4608Cb();
            Map<Integer, List<String>> mapM29385w = OutboundProxyManagerImpl.this.appsProvider.m29385w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
            }
            Map mapM28289s = Maps2.m28289s(arrayList);
            HashMap map = new HashMap();
            ArrayList<Tuples> arrayList3 = new ArrayList();
            for (PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle : listM4608Cb) {
                List<String> listM40682c = persistentOutboundProxyPermissionBundle.m40682c();
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM40682c, 10));
                Iterator<T> it2 = listM40682c.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Tuples3.m27680a((String) it2.next(), persistentOutboundProxyPermissionBundle.getProcessThroughOutboundProxy()));
                }
                MutableCollections.m28640C(arrayList3, arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Tuples tuples : arrayList3) {
                String str = (String) tuples.m27664a();
                Boolean bool = (Boolean) tuples.m27665b();
                Integer num = (Integer) mapM28289s.get(str);
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    List<String> list = mapM29385w.get(num);
                    if (list == null) {
                        OutboundProxyManagerImpl.f3426p.debug("No group associated with uid " + iIntValue2 + ", cannot assemble outbound proxy permission bundle");
                        arrayList5.add(new PersistentOutboundProxyPermissionBundle(CollectionsJVM.m28616e(str), bool));
                    } else if (map.get(num) == null) {
                        map.put(num, new OutboundProxyPermissionBundle(iIntValue2, list, bool));
                    }
                } else {
                    OutboundProxyManagerImpl.f3426p.debug("No UID associated with packageName " + str + ", cannot assemble outbound proxy permission bundle");
                    arrayList5.add(new PersistentOutboundProxyPermissionBundle(CollectionsJVM.m28616e(str), bool));
                }
            }
            OutboundProxyManagerImpl.this.m4618Ob(new a(map, arrayList5));
            return map;
        }
    }

    /* JADX INFO: renamed from: I0.f$p */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3472i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f3473j;

        /* JADX INFO: renamed from: I0.f$p$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OutboundProxyManagerImpl f3474e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f3475i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f3476j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OutboundProxyManagerImpl outboundProxyManagerImpl, int i10, boolean z9) {
                super(1);
                this.f3474e = outboundProxyManagerImpl;
                this.f3475i = i10;
                this.f3476j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> it) {
                Object next;
                List<String> listM40682c;
                Intrinsics3.m34267g(it, "it");
                List<String> list = this.f3474e.appsProvider.m29385w(false).get(Integer.valueOf(this.f3475i));
                if (list == null) {
                    OutboundProxyManagerImpl.f3426p.debug("No group associated with uid " + this.f3475i + ", cannot update permissions list");
                    return;
                }
                Iterator<T> it2 = this.f3474e.m4608Cb().iterator();
                loop0: while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentOutboundProxyPermissionBundle) next).m40682c());
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (setM28202d1.contains(it3.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle = (PersistentOutboundProxyPermissionBundle) next;
                if (persistentOutboundProxyPermissionBundle != null && (listM40682c = persistentOutboundProxyPermissionBundle.m40682c()) != null) {
                    if (listM40682c.size() != list.size()) {
                        OutboundProxyManagerImpl.f3426p.debug("App group with id has been changed. Old packages list: " + persistentOutboundProxyPermissionBundle + ", new packages list: " + list);
                        break;
                    }
                    List listM28198b1 = _Collections.m28198b1(listM40682c);
                    for (String str : list) {
                        if (!listM28198b1.contains(str)) {
                            OutboundProxyManagerImpl.f3426p.debug("App group with id has been changed. Old packages list: " + persistentOutboundProxyPermissionBundle + ", new packages list: " + list);
                            break;
                        }
                        listM28198b1.remove(str);
                    }
                }
                List listM28175I0 = _Collections.m28175I0(persistentOutboundProxyPermissionBundle == null ? _Collections.m28194Z0(it) : _Collections.m28171E0(it, persistentOutboundProxyPermissionBundle), new PersistentOutboundProxyPermissionBundle(list, Boolean.valueOf(this.f3476j)));
                it.clear();
                it.addAll(listM28175I0);
                this.f3474e.rulesBox.m33058g();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i10, boolean z9) {
            super(0);
            this.f3472i = i10;
            this.f3473j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl outboundProxyManagerImpl = OutboundProxyManagerImpl.this;
            outboundProxyManagerImpl.m4618Ob(new a(outboundProxyManagerImpl, this.f3472i, this.f3473j));
        }
    }

    /* JADX INFO: renamed from: I0.f$q */
    /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f3478i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f3479j;

        /* JADX INFO: renamed from: I0.f$q$a */
        /* JADX INFO: compiled from: OutboundProxyManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentOutboundProxyPermissionBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f3480e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OutboundProxyManagerImpl f3481i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f3482j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list, OutboundProxyManagerImpl outboundProxyManagerImpl, boolean z9) {
                super(1);
                this.f3480e = list;
                this.f3481i = outboundProxyManagerImpl;
                this.f3482j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentOutboundProxyPermissionBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentOutboundProxyPermissionBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                List<Integer> list2 = this.f3480e;
                OutboundProxyManagerImpl outboundProxyManagerImpl = this.f3481i;
                boolean z9 = this.f3482j;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    List<String> list3 = outboundProxyManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(iIntValue));
                    if (list3 == null) {
                        OutboundProxyManagerImpl.f3426p.debug("No group associated with uid " + iIntValue + ", cannot update permissions list");
                    } else {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            Set setM28202d1 = _Collections.m28202d1(((PersistentOutboundProxyPermissionBundle) next).m40682c());
                            Iterator<T> it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (setM28202d1.contains(it3.next())) {
                                    break;
                                }
                            }
                        }
                        TypeIntrinsics.m34229a(list).remove((PersistentOutboundProxyPermissionBundle) next);
                        list.add(new PersistentOutboundProxyPermissionBundle(list3, Boolean.valueOf(z9)));
                    }
                }
                this.f3481i.rulesBox.m33058g();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(List<Integer> list, boolean z9) {
            super(0);
            this.f3478i = list;
            this.f3479j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManagerImpl outboundProxyManagerImpl = OutboundProxyManagerImpl.this;
            outboundProxyManagerImpl.m4618Ob(new a(this.f3478i, outboundProxyManagerImpl, this.f3479j));
        }
    }

    public OutboundProxyManagerImpl(Context context, OutboundProxySettingsStorage storage, AutomationManager automationManager, AppsProvider appsProvider, Localization localization, Bus bus, VpnSocketProtectorHolder socketProtectorHolder, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(socketProtectorHolder, "socketProtectorHolder");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.storage = storage;
        this.automationManager = automationManager;
        this.appsProvider = appsProvider;
        this.localization = localization;
        this.bus = bus;
        this.socketProtectorHolder = socketProtectorHolder;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("outbound-proxy-manager-permissions");
        this.singleThreadForPermissions = serialWorkExecutorMo34954b;
        f fVar = new f();
        this.outboundProxyAutomatableModuleAssistant = fVar;
        this.assistant = LazyJVM.m27662b(h.f3455e);
        this.rulesBox = new CacheBox<>(CacheExpire.b.f36033b, false, false, new o(), 6, null);
        serialWorkExecutorMo34954b.mo34931d(a.f3439e);
        this.orbotSupporter = new OrbotSupporter(context, bus);
        fVar.m4629b();
        bus.mo35002b(Reflection.m34216b(AppsProvider.e.class), false, false, true, new b(this));
        serialWorkExecutorMo34954b.mo34931d(c.f3440e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Fb */
    public final void m4591Fb(AppsProvider.e event) {
        this.singleThreadForPermissions.mo34931d(new j(event));
    }

    /* JADX INFO: renamed from: Mb */
    public static final boolean m4593Mb(OutboundProxyManagerImpl this$0, int i10) {
        Intrinsics3.m34267g(this$0, "this$0");
        return this$0.m4611Gb(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fa */
    public final boolean m4601fa(boolean enable) {
        if (enable == mo4575f0()) {
            return false;
        }
        mo4584s8(enable);
        return true;
    }

    /* JADX INFO: renamed from: Ab */
    public final d m4605Ab() {
        return (d) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: Bb */
    public final Map<Integer, OutboundProxyPermissionBundle> m4606Bb() {
        return (Map) WorkExecutor2.m34992a(this.singleThreadForPermissions, new k()).m35048c();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: C4 */
    public void mo4561C4() {
        this.storage.mo2327r2(null);
    }

    /* JADX INFO: renamed from: C7 */
    public final List<OutboundProxy> m4607C7(OutboundProxy outboundProxy, boolean select) {
        Object obj;
        Integer id;
        Iterator<T> it = mo4583p2().iterator();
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
        outboundProxy.m4536i(Integer.valueOf(iIntValue + 1));
        if (select || m4610Eb() == null) {
            mo4585w1(outboundProxy.getId());
        }
        return _Collections.m28175I0(mo4583p2(), outboundProxy);
    }

    /* JADX INFO: renamed from: Cb */
    public List<PersistentOutboundProxyPermissionBundle> m4608Cb() {
        List<PersistentOutboundProxyPermissionBundle> listMo2326q2 = this.storage.mo2326q2();
        return listMo2326q2 == null ? Collections4.m28624m() : listMo2326q2;
    }

    /* JADX INFO: renamed from: Db */
    public final OutboundProxy.Settings m4609Db(String extra) {
        OutboundProxyMode outboundProxyModeM4617Nb;
        String queryParameter;
        String queryParameter2;
        Integer numM8974m;
        Boolean boolM9043b1;
        Boolean boolM9043b2;
        Boolean boolM9043b3;
        Uri uri = Uri.parse(CallerData.f14938NA + extra);
        String queryParameter3 = uri.getQueryParameter("type");
        if (queryParameter3 == null || (outboundProxyModeM4617Nb = m4617Nb(queryParameter3)) == null || (queryParameter = uri.getQueryParameter("host")) == null || (queryParameter2 = uri.getQueryParameter("port")) == null || (numM8974m = StringNumberConversions.m8974m(queryParameter2)) == null) {
            return null;
        }
        int iIntValue = numM8974m.intValue();
        String queryParameter4 = uri.getQueryParameter("username");
        String str = queryParameter4 == null ? "" : queryParameter4;
        String queryParameter5 = uri.getQueryParameter("password");
        String str2 = queryParameter5 == null ? "" : queryParameter5;
        String queryParameter6 = uri.getQueryParameter("udp");
        boolean zBooleanValue = (queryParameter6 == null || (boolM9043b3 = Strings2.m9043b1(queryParameter6)) == null) ? false : boolM9043b3.booleanValue();
        String queryParameter7 = uri.getQueryParameter("trust");
        boolean zBooleanValue2 = (queryParameter7 == null || (boolM9043b2 = Strings2.m9043b1(queryParameter7)) == null) ? false : boolM9043b2.booleanValue();
        String queryParameter8 = uri.getQueryParameter("fakeDnsEnabled");
        return new OutboundProxy.Settings(queryParameter, iIntValue, outboundProxyModeM4617Nb, str, str2, false, zBooleanValue2, zBooleanValue, (queryParameter8 == null || (boolM9043b1 = Strings2.m9043b1(queryParameter8)) == null) ? false : boolM9043b1.booleanValue(), 32, null);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: E7 */
    public void mo4562E7(OutboundProxy outboundProxy, boolean select) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        List<OutboundProxy> listM4614Jb = m4614Jb(outboundProxy);
        if (listM4614Jb == null) {
            listM4614Jb = m4607C7(outboundProxy, select);
        }
        m4616Lb(listM4614Jb);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: Ea */
    public void mo4563Ea() {
        this.storage.mo2330u2(null);
    }

    /* JADX INFO: renamed from: Eb */
    public Integer m4610Eb() {
        return this.storage.mo2331v2();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: F4 */
    public boolean mo4564F4() {
        return this.orbotSupporter.m4510c();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: Ga */
    public void mo4565Ga(boolean z9) {
        this.storage.mo2329t2(Boolean.valueOf(z9));
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: Gb */
    public final boolean m4611Gb(int fd) {
        VpnSocketProtector vpnSocketProtectorM40341b = this.socketProtectorHolder.m40341b();
        if (vpnSocketProtectorM40341b != null) {
            return vpnSocketProtectorM40341b.mo17054a(fd);
        }
        f3426p.info("The VPN service is not running, no need to protect the test socket " + fd);
        return true;
    }

    /* JADX INFO: renamed from: Hb */
    public final List<PersistentOutboundProxyPermissionBundle> m4612Hb() {
        return (List) ((OptionalHolder) WorkExecutor2.m34992a(this.singleThreadForPermissions, new l()).m35048c()).m1363a();
    }

    /* JADX INFO: renamed from: Ib */
    public final boolean m4613Ib(String extra) {
        int iIntValue;
        Integer id;
        OutboundProxy outboundProxyM4623zb = m4623zb(m4609Db(extra));
        if (outboundProxyM4623zb == null || (id = outboundProxyM4623zb.getId()) == null) {
            OutboundProxy outboundProxyM4622yb = m4622yb(extra);
            Integer id2 = outboundProxyM4622yb != null ? outboundProxyM4622yb.getId() : null;
            if (id2 == null) {
                return false;
            }
            iIntValue = id2.intValue();
        } else {
            iIntValue = id.intValue();
        }
        mo4582n9(iIntValue);
        return true;
    }

    /* JADX INFO: renamed from: Jb */
    public final List<OutboundProxy> m4614Jb(OutboundProxy outboundProxy) {
        List<OutboundProxy> listM28198b1 = _Collections.m28198b1(mo4583p2());
        Iterator<OutboundProxy> it = listM28198b1.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics3.m34262b(it.next().getId(), outboundProxy.getId())) {
                break;
            }
            i10++;
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        listM28198b1.set(numValueOf.intValue(), outboundProxy);
        return listM28198b1;
    }

    /* JADX INFO: renamed from: Kb */
    public void m4615Kb(List<? extends PersistentOutboundProxyPermissionBundle> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2328s2(value);
    }

    /* JADX INFO: renamed from: Lb */
    public void m4616Lb(List<OutboundProxy> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2327r2(value);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: Ma */
    public void mo4566Ma() {
        mo4585w1(null);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: N7 */
    public OutboundProxy mo4567N7(int id) {
        Object next;
        Iterator<T> it = mo4583p2().iterator();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Nb */
    public final OutboundProxyMode m4617Nb(String str) {
        String lowerCase = str.toLowerCase(this.localization.m3187a().getLocale().getPlatformLocale());
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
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

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: O6 */
    public void mo4568O6(OutboundProxy outboundProxy, int position) {
        List<OutboundProxy> listM28175I0;
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        if (position < 0 || position >= mo4583p2().size()) {
            listM28175I0 = _Collections.m28175I0(mo4583p2(), outboundProxy);
        } else {
            listM28175I0 = _Collections.m28198b1(mo4583p2());
            listM28175I0.add(position, outboundProxy);
        }
        m4616Lb(listM28175I0);
    }

    /* JADX INFO: renamed from: Ob */
    public final void m4618Ob(Function1<? super List<PersistentOutboundProxyPermissionBundle>, Unit> block) {
        List<? extends PersistentOutboundProxyPermissionBundle> listM28198b1 = _Collections.m28198b1(m4608Cb());
        block.invoke(listM28198b1);
        m4615Kb(listM28198b1);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: P4 */
    public ProxyUtils.TestProxyStatus mo4569P4(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        ProxyUtils.TestProxyStatus testProxyStatusTestProxy = ProxyUtils.testProxy(C0810a.m4507a(outboundProxy), 10, new ProxyUtils.ProxySocketProtector() { // from class: I0.e
            @Override // com.adguard.corelibs.proxy.ProxyUtils.ProxySocketProtector
            public final boolean protect(int i10) {
                return OutboundProxyManagerImpl.m4593Mb(this.f3424a, i10);
            }
        });
        f3426p.debug("Test Outbound Proxy connection result " + testProxyStatusTestProxy.name());
        return testProxyStatusTestProxy;
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: S4 */
    public boolean mo4570S4(int uid) {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThreadForPermissions, new i(uid)).m35048c()).booleanValue();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: S6 */
    public Future<Unit> mo4571S6(List<Integer> uids, boolean processThroughOutboundProxy) {
        Intrinsics3.m34267g(uids, "uids");
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new q(uids, processThroughOutboundProxy));
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: T9, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(OutboundProxySettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Intrinsics3.m34267g(params, "params");
        Boolean outboundProxyEnabled = params.getOutboundProxyEnabled();
        if (outboundProxyEnabled != null && mo4575f0() != (zBooleanValue2 = outboundProxyEnabled.booleanValue())) {
            mo4584s8(zBooleanValue2);
        }
        List<OutboundProxy> listM15234f = params.m15234f();
        if (listM15234f != null && !Intrinsics3.m34262b(mo4583p2(), listM15234f)) {
            m4616Lb(listM15234f);
        }
        Integer selectedProxyId = params.getSelectedProxyId();
        if (selectedProxyId != null) {
            int iIntValue = selectedProxyId.intValue();
            Integer numM4610Eb = m4610Eb();
            if (numM4610Eb == null || numM4610Eb.intValue() != iIntValue) {
                mo4585w1(Integer.valueOf(iIntValue));
            }
        }
        Boolean allowToFilterDnsRequests = params.getAllowToFilterDnsRequests();
        if (allowToFilterDnsRequests != null && mo4580k() != (zBooleanValue = allowToFilterDnsRequests.booleanValue())) {
            mo4565Ga(zBooleanValue);
        }
        List<PersistentOutboundProxyPermissionBundle> listM15233e = params.m15233e();
        if (listM15233e != null) {
            WorkExecutor2.m34992a(this.singleThreadForPermissions, new g(listM15233e)).m35048c();
        }
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: V8 */
    public Future<Unit> mo4572V8(int uid) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new m(uid));
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: Va */
    public void mo4573Va() {
        this.orbotSupporter.m4512e();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: b */
    public OutboundProxyManager.ParamsForProtection mo4574b(boolean integrationEnabled) {
        OutboundProxy outboundProxyMo4578h5 = mo4578h5();
        OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = null;
        if (outboundProxyMo4578h5 != null) {
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams2 = new OutboundProxyManager.ParamsForProtection.OutboundProxyParams(outboundProxyMo4578h5);
            if (mo4575f0() && !integrationEnabled) {
                outboundProxyParams = outboundProxyParams2;
            }
        }
        return new OutboundProxyManager.ParamsForProtection(outboundProxyParams, m4606Bb());
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: f0 */
    public boolean mo4575f0() {
        Boolean boolMo2323f0 = this.storage.mo2323f0();
        return boolMo2323f0 != null ? boolMo2323f0.booleanValue() : m4605Ab().getDefaultOutboundProxyEnabled();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: f4 */
    public boolean mo4576f4() {
        return this.orbotSupporter.m4513f();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: f6 */
    public Future<Unit> mo4577f6() {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new n());
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: h5 */
    public OutboundProxy mo4578h5() {
        Integer numM4610Eb = m4610Eb();
        if (numM4610Eb != null) {
            return mo4567N7(numM4610Eb.intValue());
        }
        return null;
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: j9 */
    public Future<Unit> mo4579j9(int uid, boolean processThroughOutboundProxy) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new p(uid, processThroughOutboundProxy));
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: k */
    public boolean mo4580k() {
        Boolean boolMo2324k = this.storage.mo2324k();
        return boolMo2324k != null ? boolMo2324k.booleanValue() : m4605Ab().getDefaultAllowToFilterDnsRequests();
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: n6 */
    public void mo4581n6() {
        this.storage.mo2329t2(null);
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: n9 */
    public int mo4582n9(int id) {
        OutboundProxy outboundProxyMo4567N7 = mo4567N7(id);
        int i10 = -1;
        if (outboundProxyMo4567N7 != null) {
            Integer numM4610Eb = m4610Eb();
            if (numM4610Eb != null && numM4610Eb.intValue() == id) {
                mo4585w1(null);
            }
            Iterator<OutboundProxy> it = mo4583p2().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Integer id2 = it.next().getId();
                if (id2 != null && id2.intValue() == id) {
                    i10 = i11;
                    break;
                }
                i11++;
            }
            m4616Lb(_Collections.m28171E0(mo4583p2(), outboundProxyMo4567N7));
        }
        return i10;
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: p2 */
    public List<OutboundProxy> mo4583p2() {
        List<OutboundProxy> listMo2325p2 = this.storage.mo2325p2();
        return listMo2325p2 == null ? m4605Ab().m4627c() : listMo2325p2;
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: s8 */
    public void mo4584s8(boolean z9) {
        this.storage.mo2330u2(Boolean.valueOf(z9));
    }

    @Override // p081I0.OutboundProxyManager
    /* JADX INFO: renamed from: w1 */
    public void mo4585w1(Integer num) {
        this.storage.mo2332w1(num);
    }

    /* JADX INFO: renamed from: wb */
    public final boolean m4620wb(String extra) {
        Integer id;
        OutboundProxy.Settings settingsM4609Db = m4609Db(extra);
        OutboundProxy outboundProxyM4623zb = m4623zb(settingsM4609Db);
        if (outboundProxyM4623zb == null || (id = outboundProxyM4623zb.getId()) == null) {
            OutboundProxy outboundProxyM4622yb = m4622yb(extra);
            id = outboundProxyM4622yb != null ? outboundProxyM4622yb.getId() : null;
        }
        if (id != null) {
            mo4585w1(id);
            return true;
        }
        if (settingsM4609Db == null) {
            return false;
        }
        mo4562E7(new OutboundProxy(null, settingsM4609Db.getProxyHost(), settingsM4609Db, false, 8, null), true);
        return true;
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: xb, reason: merged with bridge method [inline-methods] */
    public OutboundProxySettingsImpExData mo1066sb() {
        return new OutboundProxySettingsImpExData(Boolean.valueOf(mo4575f0()), mo4583p2(), m4610Eb(), Boolean.valueOf(mo4580k()), m4612Hb());
    }

    /* JADX INFO: renamed from: yb */
    public final OutboundProxy m4622yb(String name) {
        Object next;
        Iterator<T> it = mo4583p2().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(((OutboundProxy) next).getName(), name)) {
                return (OutboundProxy) next;
            }
        }
        next = null;
        return (OutboundProxy) next;
    }

    /* JADX INFO: renamed from: zb */
    public final OutboundProxy m4623zb(OutboundProxy.Settings proxySettings) {
        Object next;
        Iterator<T> it = mo4583p2().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(((OutboundProxy) next).getSettings(), proxySettings)) {
                return (OutboundProxy) next;
            }
        }
        next = null;
        return (OutboundProxy) next;
    }
}
