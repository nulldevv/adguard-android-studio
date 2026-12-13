package com.adguard.android.service.vpn;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import android.os.UserManager;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.tcpip.NativeTcpIpStack;
import com.adguard.corelibs.tcpip.NativeTcpIpStackImpl;
import java.io.File;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.AsyncLoggerDecorator;
import p032D1.Configurations;
import p060G.FilteringLogManager;
import p063G2.ContextExtensions;
import p070H.FirewallManager;
import p139N8.Strings2;
import p184S3.AbstractVpnService;
import p184S3.VpnCompanion;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p224W3.Respawner;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p309d4.AbstractServiceCompanion;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p348h.PcapManager;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Future;
import p407m3.JavaExecutorServiceView2;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p530x5.Threader;
import p536y1.C10656e;
import p536y1.ConnectionFilter;
import p536y1.ConnectionIdFinderHolder;
import p536y1.NativeStackEventsListener;
import p536y1.SupportClasses2;
import p536y1.SupportClasses3;
import p536y1.SupportClasses4;
import p536y1.VpnSocketProtector;
import p536y1.VpnSocketProtectorHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: LocalVpnService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u00152\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0007*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J)\u0010,\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020$H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0015H\u0014¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00103\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00103\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00103\u001a\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b\\\u0010]R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b`\u0010aR\u001b\u0010e\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\bW\u0010dR\u001b\u0010i\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010kR\u0018\u0010n\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010vR$\u0010}\u001a\u00020x2\u0006\u0010y\u001a\u00020x8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bO\u0010z\"\u0004\b{\u0010|R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0080\u0001R*\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u0001j\n\u0012\u0005\u0012\u00030\u0083\u0001`\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0085\u0001R,\u0010\u008c\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u008b\u0001R,\u0010\u008d\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008b\u0001¨\u0006\u008e\u0001"}, m34209d2 = {"Lcom/adguard/android/service/vpn/LocalVpnService;", "LS3/a;", "Ly1/k;", "<init>", "()V", "Ly1/a;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "D", "(Ly1/a;)V", "E", "Ly1/g;", "configuration", "Landroid/os/ParcelFileDescriptor;", "n", "(Ly1/g;)Landroid/os/ParcelFileDescriptor;", "Lcom/adguard/android/service/vpn/b$a;", "cause", "m", "(Lcom/adguard/android/service/vpn/b$a;)V", "F", "", "writePcap", "Ljava/io/File;", "t", "(Z)Ljava/io/File;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "C", "(Ljava/lang/Exception;)Z", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;", "H", "(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V", "onCreate", "onDestroy", "", "fd", "a", "(I)Z", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "revokeBySystem", "c", "(Z)V", "LG/n;", IntegerTokenConverter.CONVERTER_KEY, "Le7/g;", "r", "()LG/n;", "filteringLogManager", "LH/x;", "j", "s", "()LH/x;", "firewallManager", "Lc1/n;", "k", "z", "()Lc1/n;", "statisticsManager", "Lh/m;", "l", "u", "()Lh/m;", "pcapManager", "LD1/a;", "p", "()LD1/a;", "configurations", "Lm3/e;", "o", "()Lm3/e;", "bus", "Lx5/u;", "A", "()Lx5/u;", "threader", "LT0/g;", "v", "()LT0/g;", "protectionManager", "LY0/c;", "q", "w", "()LY0/c;", "protectionSettingsManager", "La1/a;", "x", "()La1/a;", "settingsManager", "Ly1/l;", "y", "()Ly1/l;", "socketProtectorHolder", "Ly1/c;", "()Ly1/c;", "connectionIdFinderHolder", "Lm3/N;", "B", "()Lm3/N;", "threading", "", "Ljava/lang/Object;", "sync", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;", "nativeStack", "Lcom/adguard/android/service/vpn/a;", "Lcom/adguard/android/service/vpn/a;", "nativeStackRun", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "nativeStackEventsSingleThread", "Ly1/b;", "Ly1/b;", "connectionFilter", "Lcom/adguard/android/service/vpn/b;", "value", "Lcom/adguard/android/service/vpn/b;", "G", "(Lcom/adguard/android/service/vpn/b;)V", "stateInfo", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "Z", "destroyed", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "Lkotlin/Function1;", "Ljava/net/InetSocketAddress;", "", "Lcom/adguard/android/service/vpn/ConnectionIdFinder;", "Lkotlin/jvm/functions/Function1;", "tcpFinder", "udpFinder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalVpnService extends AbstractVpnService implements VpnSocketProtector {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public SupportClasses stateInfo;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ParcelFileDescriptor fileDescriptor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public volatile boolean destroyed;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Function1<InetSocketAddress, Long> tcpFinder;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Function1<InetSocketAddress, Long> udpFinder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 filteringLogManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 firewallManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 statisticsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 pcapManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 configurations;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 threader;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 protectionSettingsManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 socketProtectorHolder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 connectionIdFinderHolder;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public NativeTcpIpStack nativeStack;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public NativeStackRun nativeStackRun;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ExecutorService nativeStackEventsSingleThread;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ConnectionFilter connectionFilter;

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0081T¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/service/vpn/LocalVpnService$a;", "LS3/b;", "Ld4/a;", "Lcom/adguard/android/service/vpn/LocalVpnService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "k", "(Landroid/content/Context;)V", "", "BETWEEN_PROTECT_SOCKET_TRIES_WAIT_TIME", "J", "", "PROTECT_SOCKET_TRIES_COUNT", "I", "getPROTECT_SOCKET_TRIES_COUNT$base_mobileRelease$annotations", "STACK_STOP_WAIT_TIMEOUT", "UNKNOWN_CONNECTION_ID", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<LocalVpnService> implements VpnCompanion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p309d4.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo16904k(Context context) {
            Intrinsics3.m34267g(context, "context");
            m26385g(context, getACTION_STOP());
        }

        /* JADX INFO: renamed from: o */
        public boolean m17072o(Context context) {
            return VpnCompanion.a.m10777a(this, context);
        }

        public Companion() {
            super(Reflection.m34216b(LocalVpnService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$b */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4473b extends FunctionReferenceImpl implements Function1<SupportClasses2, Unit> {
        public C4473b(Object obj) {
            super(1, obj, LocalVpnService.class, "onActualLocalVpnStateRequestEvent", "onActualLocalVpnStateRequestEvent(Lcom/adguard/android/service/vpn/ActualLocalVpnStateRequestEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17073b(SupportClasses2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LocalVpnService) this.receiver).m17049D(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportClasses2 supportClasses2) {
            m17073b(supportClasses2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$c */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4474c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f15952i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f15953j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f15954k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4474c(Intent intent, int i10, int i11) {
            super(0);
            this.f15952i = intent;
            this.f15953j = i10;
            this.f15954k = i11;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00e0  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean z9;
            Future<Unit> futureM12970g = Respawner.f11701a.m12970g(ContextExtensions.m3748a(LocalVpnService.this));
            if (futureM12970g != null) {
                futureM12970g.m35048c();
            }
            Intent intent = this.f15952i;
            Intrinsics3.m34264d(intent);
            String action = intent.getAction();
            Companion companion = LocalVpnService.INSTANCE;
            companion.getLOG().info("Start executing action=" + action + " flags=" + this.f15953j + " startId=" + this.f15954k);
            if (Intrinsics3.m34262b(action, companion.getACTION_START())) {
                LocalVpnService.this.m17050E();
            } else if (Intrinsics3.m34262b(action, companion.getACTION_STOP())) {
                LocalVpnService.this.mo10776c(false);
            } else {
                if (LocalVpnService.this.stateInfo.getState() == SupportClasses.b.Started) {
                    companion.getLOG().info("VPN already started, ignoring system intent (action=" + action + ")");
                    return;
                }
                companion.getLOG().info("VPN service started with unknown action=" + action + ", checking restore conditions");
                if (LocalVpnService.this.m17065w().mo13707d0() && LocalVpnService.this.m17066x().mo14272e3()) {
                    Context applicationContext = LocalVpnService.this.getApplicationContext();
                    Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
                    if (companion.m17072o(applicationContext)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                boolean zIsAlwaysOn = AndroidVersion.f36465a.m33748e() ? LocalVpnService.this.isAlwaysOn() : Intrinsics3.m34262b(action, "android.net.VpnService");
                if (z9) {
                    companion.getLOG().info("Restoring protection after system VPN start");
                    ProtectionStarter.a.m11396a(LocalVpnService.this.m17064v(), null, 1, null);
                } else if (zIsAlwaysOn) {
                    companion.getLOG().info("Always-on VPN is enabled but restore conditions not met, keeping service alive to avoid restart loop");
                } else {
                    companion.getLOG().info("Protection restore conditions not met, stopping service");
                    LocalVpnService.this.mo10776c(false);
                    LocalVpnService.this.stopSelf();
                }
            }
            companion.getLOG().info("Command " + action + " for the VPN has been executed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$d */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4475d extends Lambda implements InterfaceC10177a<Unit> {
        public C4475d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.this.m17057o().mo35001a(Reflection.m34216b(SupportClasses4.class), new SupportClasses4());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4476e extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15956e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4476e(String str) {
            super(0);
            this.f15956e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f15956e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4477f extends Lambda implements InterfaceC10177a<VpnSocketProtectorHolder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4477f(String str) {
            super(0);
            this.f15957e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y1.l] */
        @Override // p488t7.InterfaceC10177a
        public final VpnSocketProtectorHolder invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(VpnSocketProtectorHolder.class), this.f15957e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4478g extends Lambda implements InterfaceC10177a<ConnectionIdFinderHolder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15958e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4478g(String str) {
            super(0);
            this.f15958e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y1.c] */
        @Override // p488t7.InterfaceC10177a
        public final ConnectionIdFinderHolder invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ConnectionIdFinderHolder.class), this.f15958e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4479h extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15959e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4479h(String str) {
            super(0);
            this.f15959e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15959e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4480i extends Lambda implements InterfaceC10177a<FilteringLogManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15960e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4480i(String str) {
            super(0);
            this.f15960e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G.n, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final FilteringLogManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(FilteringLogManager.class), this.f15960e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4481j extends Lambda implements InterfaceC10177a<FirewallManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15961e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4481j(String str) {
            super(0);
            this.f15961e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [H.x, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final FirewallManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(FirewallManager.class), this.f15961e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4482k extends Lambda implements InterfaceC10177a<StatisticsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15962e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4482k(String str) {
            super(0);
            this.f15962e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [c1.n, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final StatisticsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(StatisticsManager.class), this.f15962e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4483l extends Lambda implements InterfaceC10177a<PcapManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15963e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4483l(String str) {
            super(0);
            this.f15963e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [h.m, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PcapManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PcapManager.class), this.f15963e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4484m extends Lambda implements InterfaceC10177a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15964e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4484m(String str) {
            super(0);
            this.f15964e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Configurations invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Configurations.class), this.f15964e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4485n extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15965e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4485n(String str) {
            super(0);
            this.f15965e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f15965e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4486o extends Lambda implements InterfaceC10177a<Threader> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15966e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4486o(String str) {
            super(0);
            this.f15966e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.u] */
        @Override // p488t7.InterfaceC10177a
        public final Threader invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threader.class), this.f15966e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4487p extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15967e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4487p(String str) {
            super(0);
            this.f15967e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f15967e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4488q extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15968e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4488q(String str) {
            super(0);
            this.f15968e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), this.f15968e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$r */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4489r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NativeTcpIpStack f15969e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LocalVpnService f15970i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4489r(NativeTcpIpStack nativeTcpIpStack, LocalVpnService localVpnService) {
            super(0);
            this.f15969e = nativeTcpIpStack;
            this.f15970i = localVpnService;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Companion companion = LocalVpnService.INSTANCE;
            companion.getLOG().info("The native stack is starting...");
            try {
                this.f15969e.run();
                companion.getLOG().info("The native stack has finished its work");
            } catch (IllegalStateException e10) {
                LocalVpnService.INSTANCE.getLOG().warn("The TCP/IP stack failed to start", e10);
            } catch (Exception e11) {
                LocalVpnService.INSTANCE.getLOG().info("The native stack has finished its work unexpectedly", e11);
                this.f15970i.m17055m(SupportClasses.a.NativeStackFinishedUnexpectedly);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$s */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/net/InetSocketAddress;", "address", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4490s extends Lambda implements Function1<InetSocketAddress, Long> {
        public C4490s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(InetSocketAddress inetSocketAddress) {
            NativeTcpIpStack nativeTcpIpStack = LocalVpnService.this.nativeStack;
            Long tcpConnectionIdBySocketAddress = nativeTcpIpStack != null ? nativeTcpIpStack.getTcpConnectionIdBySocketAddress(inetSocketAddress) : null;
            return Long.valueOf(tcpConnectionIdBySocketAddress == null ? 0L : tcpConnectionIdBySocketAddress.longValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$t */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/net/InetSocketAddress;", "address", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4491t extends Lambda implements Function1<InetSocketAddress, Long> {
        public C4491t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(InetSocketAddress inetSocketAddress) {
            NativeTcpIpStack nativeTcpIpStack = LocalVpnService.this.nativeStack;
            Long udpConnectionIdBySocketAddress = nativeTcpIpStack != null ? nativeTcpIpStack.getUdpConnectionIdBySocketAddress(inetSocketAddress) : null;
            return Long.valueOf(udpConnectionIdBySocketAddress == null ? 0L : udpConnectionIdBySocketAddress.longValue());
        }
    }

    public LocalVpnService() {
        DI di = DI.f41138a;
        this.filteringLogManager = LazyJVM.m27662b(new C4480i(null));
        this.firewallManager = LazyJVM.m27662b(new C4481j(null));
        this.statisticsManager = LazyJVM.m27662b(new C4482k(null));
        this.pcapManager = LazyJVM.m27662b(new C4483l(null));
        this.configurations = LazyJVM.m27662b(new C4484m(null));
        this.bus = LazyJVM.m27662b(new C4485n(null));
        this.threader = LazyJVM.m27662b(new C4486o(null));
        this.protectionManager = LazyJVM.m27662b(new C4487p(null));
        this.protectionSettingsManager = LazyJVM.m27662b(new C4488q(null));
        this.settingsManager = LazyJVM.m27662b(new C4476e(null));
        this.socketProtectorHolder = LazyJVM.m27662b(new C4477f(null));
        this.connectionIdFinderHolder = LazyJVM.m27662b(new C4478g(null));
        this.threading = LazyJVM.m27662b(new C4479h(null));
        this.sync = new Object();
        this.stateInfo = new SupportClasses(SupportClasses.b.Stopped, null, 2, null);
        this.subscriptions = new ArrayList<>();
        this.tcpFinder = new C4490s();
        this.udpFinder = new C4491t();
    }

    /* JADX INFO: renamed from: A */
    public final Threader m17046A() {
        return (Threader) this.threader.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final Threading m17047B() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m17048C(Exception e10) {
        String message;
        return (e10 instanceof SecurityException) && UserManager.supportsMultipleUsers() && (message = e10.getMessage()) != null && Strings2.m9014N(message, "android.permission.INTERACT_ACROSS_USERS", true);
    }

    /* JADX INFO: renamed from: D */
    public final void m17049D(SupportClasses2 event) {
        m17057o().mo35001a(Reflection.m34216b(SupportClasses.class), this.stateInfo);
    }

    /* JADX INFO: renamed from: E */
    public final void m17050E() {
        SupportClasses.a aVar;
        synchronized (this.sync) {
            if (this.destroyed) {
                return;
            }
            Companion companion = INSTANCE;
            companion.getLOG().info("Request 'process starting' received");
            SupportClasses.b state = this.stateInfo.getState();
            SupportClasses.b bVar = SupportClasses.b.Started;
            if (state == bVar) {
                companion.getLOG().info("VPN service is already started, let's only post the actual state");
                m17057o().mo35001a(Reflection.m34216b(SupportClasses.class), this.stateInfo);
                return;
            }
            if (this.nativeStack != null || this.connectionFilter != null || this.fileDescriptor != null) {
                companion.getLOG().warn("Releasing leftover VPN resources before starting, state=" + this.stateInfo + ", stack=" + (this.nativeStack != null) + ", filter=" + (this.connectionFilter != null) + ", tun=" + (this.fileDescriptor != null));
                m17051F();
            }
            SupportClasses3 supportClasses3 = (SupportClasses3) ChannelExtensions.m35016a(m17057o(), m17047B().getBackground(), 10000L, new KClass[]{Reflection.m34216b(SupportClasses3.class)}, (496 & 16) != 0 ? null : "Start sending the 'VPN is prepared' event", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C4475d());
            if (supportClasses3 == null) {
                m17055m(SupportClasses.a.ConfigurationNotReceived);
                return;
            }
            if (this.destroyed) {
                return;
            }
            try {
                ConnectionFilter connectionFilterInvoke = supportClasses3.m40301d().invoke();
                try {
                    this.connectionFilter = connectionFilterInvoke;
                    ParcelFileDescriptor parcelFileDescriptorM17056n = m17056n(supportClasses3);
                    if (parcelFileDescriptorM17056n == null) {
                        m17055m(SupportClasses.a.CannotCreateTunInterface);
                        return;
                    }
                    this.fileDescriptor = parcelFileDescriptorM17056n;
                    NativeStackEventsListener nativeStackEventsListener = new NativeStackEventsListener(supportClasses3.getConnectionsManager(), connectionFilterInvoke, supportClasses3.m40313p(), supportClasses3.getPermissionsChecker(), supportClasses3.getBypassQuicPackageExclusions(), m17060r(), m17061s(), m17068z());
                    this.nativeStackEventsSingleThread = JavaExecutorServiceView2.m35063a(m17047B().mo34954b("tcpip-stack-events"));
                    NativeTcpIpStackImpl nativeTcpIpStackImpl = new NativeTcpIpStackImpl(this.fileDescriptor, supportClasses3.getMtu(), m17062t(supportClasses3.getWritePcap()), supportClasses3.getOutboundProxyNativeConfiguration(), nativeStackEventsListener, this.nativeStackEventsSingleThread, this);
                    this.nativeStack = nativeTcpIpStackImpl;
                    m17053H(nativeTcpIpStackImpl);
                    m17052G(new SupportClasses(bVar, null, 2, null));
                    companion.getLOG().info("VPN service has started successfully");
                    Unit unit = Unit.f31232a;
                } catch (Exception e10) {
                    INSTANCE.getLOG().error("Failed to start VPN with the cloned network filter", e10);
                    if (m17048C(e10)) {
                        aVar = SupportClasses.a.RestrictedUser;
                    } else {
                        aVar = this.fileDescriptor == null ? SupportClasses.a.CannotCreateTunInterface : SupportClasses.a.NativeStackFinishedUnexpectedly;
                    }
                    m17055m(aVar);
                }
            } catch (Exception e11) {
                INSTANCE.getLOG().error("Failed to create the VPN connection filter", e11);
                m17055m(SupportClasses.a.CannotCreateConnectionFilter);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m17051F() {
        AsyncLoggerDecorator log = INSTANCE.getLOG();
        try {
            NativeTcpIpStack nativeTcpIpStack = this.nativeStack;
            if (nativeTcpIpStack != null) {
                nativeTcpIpStack.stop();
            }
        } catch (Throwable th) {
            log.error("Failed to stop the native stack", th);
        }
        AsyncLoggerDecorator log2 = INSTANCE.getLOG();
        try {
            NativeStackRun nativeStackRun = this.nativeStackRun;
            if (nativeStackRun != null) {
                nativeStackRun.m17078c(6L, TimeUnit.SECONDS);
            }
        } catch (Throwable th2) {
            log2.error("Failed to await the native stack thread", th2);
        }
        this.nativeStackRun = null;
        AsyncLoggerDecorator log3 = INSTANCE.getLOG();
        try {
            NativeTcpIpStack nativeTcpIpStack2 = this.nativeStack;
            if (nativeTcpIpStack2 != null) {
                nativeTcpIpStack2.close();
            }
        } catch (Throwable th3) {
            log3.error("Failed to close the native stack", th3);
        }
        this.nativeStack = null;
        AsyncLoggerDecorator log4 = INSTANCE.getLOG();
        try {
            ExecutorService executorService = this.nativeStackEventsSingleThread;
            if (executorService != null) {
                executorService.shutdown();
            }
        } catch (Throwable th4) {
            log4.error("Failed to shut down native stack events", th4);
        }
        this.nativeStackEventsSingleThread = null;
        AsyncLoggerDecorator log5 = INSTANCE.getLOG();
        try {
            ConnectionFilter connectionFilter = this.connectionFilter;
            if (connectionFilter != null) {
                connectionFilter.close();
            }
        } catch (Throwable th5) {
            log5.error("Failed to close the network filter", th5);
        }
        this.connectionFilter = null;
        AsyncLoggerDecorator log6 = INSTANCE.getLOG();
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.fileDescriptor;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Throwable th6) {
            log6.error("Failed to close the TUN descriptor", th6);
        }
        this.fileDescriptor = null;
    }

    /* JADX INFO: renamed from: G */
    public final void m17052G(SupportClasses supportClasses) {
        INSTANCE.getLOG().info("VPN State changed, old: " + this.stateInfo + ", new: " + supportClasses);
        this.stateInfo = supportClasses;
        m17057o().mo35001a(Reflection.m34216b(SupportClasses.class), supportClasses);
    }

    /* JADX INFO: renamed from: H */
    public final void m17053H(NativeTcpIpStack nativeTcpIpStack) {
        NativeStackRun nativeStackRun = this.nativeStackRun;
        if (nativeStackRun != null) {
            nativeStackRun.m17078c(6L, TimeUnit.SECONDS);
        }
        this.nativeStackRun = NativeStackRun.INSTANCE.m17080a(m17047B().mo34954b("tcpip-stack-run"), new C4489r(nativeTcpIpStack, this));
    }

    @Override // p536y1.VpnSocketProtector
    /* JADX INFO: renamed from: a */
    public boolean mo17054a(int fd) {
        for (int i10 = 1; i10 < 21; i10++) {
            if (this.destroyed) {
                INSTANCE.getLOG().warn("The VPN service is destroyed, the socket " + fd + " is not protected");
                return false;
            }
            if (protect(fd)) {
                INSTANCE.getLOG().debug("The socket with descriptor " + fd + " has been protected successfully");
                return true;
            }
            if (i10 == 20) {
                break;
            }
            try {
                m17046A().mo39895b(250L);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                INSTANCE.getLOG().warn("Interrupted between the protection tries, the socket " + fd + " is not protected", e10);
                return false;
            }
        }
        INSTANCE.getLOG().warn("VPN service cannot protect socket after 20 tries");
        return false;
    }

    @Override // p184S3.AbstractVpnService
    /* JADX INFO: renamed from: c */
    public void mo10776c(boolean revokeBySystem) {
        synchronized (this.sync) {
            Companion companion = INSTANCE;
            companion.getLOG().info("Request 'stop service internal' received, revokeBySystem=" + revokeBySystem + ", current state info=" + this.stateInfo);
            if (this.stateInfo.getState() == SupportClasses.b.Stopped && this.connectionFilter == null && this.nativeStack == null) {
                companion.getLOG().info("VPN service has already been stopped, let's only post the actual state");
                m17057o().mo35001a(Reflection.m34216b(SupportClasses.class), this.stateInfo);
            } else {
                m17055m(revokeBySystem ? SupportClasses.a.VpnRevokedBySystem : SupportClasses.a.Unknown);
                companion.getLOG().info("The VPN service is stopped");
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m17055m(SupportClasses.a cause) {
        synchronized (this.sync) {
            try {
                m17051F();
                try {
                    stopSelf();
                    m17052G(new SupportClasses(SupportClasses.b.Stopped, cause));
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    m17052G(new SupportClasses(SupportClasses.b.Stopped, cause));
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    stopSelf();
                    throw th2;
                } finally {
                    m17052G(new SupportClasses(SupportClasses.b.Stopped, cause));
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final ParcelFileDescriptor m17056n(SupportClasses3 configuration) {
        VpnService.Builder mtu = new VpnService.Builder(this).setSession(m17058p().getVpnSessionName()).setMtu(configuration.getMtu());
        Intrinsics3.m34266f(mtu, "setMtu(...)");
        VpnService.Builder builderM40295k = C10656e.m40295k(C10656e.m40294j(mtu));
        Context applicationContext = getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        VpnService.Builder builderM40285a = C10656e.m40285a(C10656e.m40288d(C10656e.m40287c(builderM40295k, applicationContext, configuration), configuration), configuration.getExcludedApps());
        Context applicationContext2 = getApplicationContext();
        Intrinsics3.m34266f(applicationContext2, "getApplicationContext(...)");
        VpnService.Builder configureIntent = builderM40285a.setConfigureIntent(C10656e.m40290f(applicationContext2));
        Intrinsics3.m34266f(configureIntent, "setConfigureIntent(...)");
        ParcelFileDescriptor parcelFileDescriptorEstablish = C10656e.m40286b(configureIntent, configuration.getDnsModuleEnabled()).establish();
        INSTANCE.getLOG().info("TUN interface establishment result: " + (parcelFileDescriptorEstablish != null));
        return parcelFileDescriptorEstablish;
    }

    /* JADX INFO: renamed from: o */
    public final Bus m17057o() {
        return (Bus) this.bus.getValue();
    }

    @Override // p184S3.AbstractVpnService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m17067y().m40342c(this);
        m17059q().m40282c(this.tcpFinder, this.udpFinder);
        this.subscriptions.add(m17057o().mo35002b(Reflection.m34216b(SupportClasses2.class), false, false, true, new C4473b(this)));
    }

    @Override // p184S3.AbstractVpnService, android.app.Service
    public void onDestroy() {
        this.destroyed = true;
        m17067y().m40343d(this);
        m17059q().m40283d(this.tcpFinder, this.udpFinder);
        try {
            super.onDestroy();
        } finally {
            Bus.a.m35008c(m17057o(), this.subscriptions, false, 2, null);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (m10775b(intent)) {
            return 2;
        }
        m17047B().getBackground().mo34931d(new C4474c(intent, flags, startId));
        return 2;
    }

    /* JADX INFO: renamed from: p */
    public final Configurations m17058p() {
        return (Configurations) this.configurations.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final ConnectionIdFinderHolder m17059q() {
        return (ConnectionIdFinderHolder) this.connectionIdFinderHolder.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final FilteringLogManager m17060r() {
        return (FilteringLogManager) this.filteringLogManager.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final FirewallManager m17061s() {
        return (FirewallManager) this.firewallManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final File m17062t(boolean writePcap) {
        if (!writePcap) {
            INSTANCE.getLOG().info("PCAP file should not be written, do nothing");
            return null;
        }
        try {
            return new File(m17063u().m29433a());
        } catch (Exception e10) {
            INSTANCE.getLOG().error("The error occurred while getting a PCAP file", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final PcapManager m17063u() {
        return (PcapManager) this.pcapManager.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final ProtectionManager m17064v() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final ProtectionSettingsManager m17065w() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final SettingsManager m17066x() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final VpnSocketProtectorHolder m17067y() {
        return (VpnSocketProtectorHolder) this.socketProtectorHolder.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final StatisticsManager m17068z() {
        return (StatisticsManager) this.statisticsManager.getValue();
    }
}
