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
import p016B6.InterfaceC0107a;
import p036E.FilteringLogManager;
import p045F.FirewallManager;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p163S0.ProtectionSettingsManager;
import p181U0.SettingsManager;
import p191V1.ContextExtensions;
import p192V2.AbstractVpnService;
import p192V2.VpnCompanion;
import p197V7.Strings2;
import p199W0.StatisticsManager;
import p228Z2.Respawner;
import p313g3.AbstractServiceCompanion;
import p319h.PcapManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p381n1.C6678e;
import p381n1.ConnectionFilter;
import p381n1.ConnectionIdFinderHolder;
import p381n1.NativeStackEventsListener;
import p381n1.SupportClasses2;
import p381n1.SupportClasses3;
import p381n1.SupportClasses4;
import p381n1.VpnSocketProtector;
import p381n1.VpnSocketProtectorHolder;
import p382n2.AndroidVersion;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Future;
import p402p2.JavaExecutorServiceView2;
import p402p2.Threading;
import p431s1.Configurations;
import p432s2.Subscription2;
import p444t4.Threader;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: LocalVpnService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u00152\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0007*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J)\u0010,\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020$H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0015H\u0014¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00103\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00103\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00103\u001a\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b\\\u0010]R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b`\u0010aR\u001b\u0010e\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\bW\u0010dR\u001b\u0010i\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010kR\u0018\u0010n\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010vR$\u0010}\u001a\u00020x2\u0006\u0010y\u001a\u00020x8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bO\u0010z\"\u0004\b{\u0010|R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0080\u0001R*\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u0001j\n\u0012\u0005\u0012\u00030\u0083\u0001`\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0085\u0001R,\u0010\u008c\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u008b\u0001R,\u0010\u008d\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008b\u0001¨\u0006\u008e\u0001"}, m19802d2 = {"Lcom/adguard/android/service/vpn/LocalVpnService;", "LV2/a;", "Ln1/k;", "<init>", "()V", "Ln1/a;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "D", "(Ln1/a;)V", "E", "Ln1/g;", "configuration", "Landroid/os/ParcelFileDescriptor;", "n", "(Ln1/g;)Landroid/os/ParcelFileDescriptor;", "Lcom/adguard/android/service/vpn/b$a;", "cause", "m", "(Lcom/adguard/android/service/vpn/b$a;)V", "F", "", "writePcap", "Ljava/io/File;", "t", "(Z)Ljava/io/File;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "C", "(Ljava/lang/Exception;)Z", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;", "H", "(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V", "onCreate", "onDestroy", "", "fd", "a", "(I)Z", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "revokeBySystem", "c", "(Z)V", "LE/l;", IntegerTokenConverter.CONVERTER_KEY, "Lm6/g;", "r", "()LE/l;", "filteringLogManager", "LF/x;", "j", "s", "()LF/x;", "firewallManager", "LW0/d;", "k", "z", "()LW0/d;", "statisticsManager", "Lh/m;", "l", "u", "()Lh/m;", "pcapManager", "Ls1/a;", "p", "()Ls1/a;", "configurations", "Lp2/e;", "o", "()Lp2/e;", "bus", "Lt4/t;", "A", "()Lt4/t;", "threader", "LN0/g;", "v", "()LN0/g;", "protectionManager", "LS0/a;", "q", "w", "()LS0/a;", "protectionSettingsManager", "LU0/a;", "x", "()LU0/a;", "settingsManager", "Ln1/l;", "y", "()Ln1/l;", "socketProtectorHolder", "Ln1/c;", "()Ln1/c;", "connectionIdFinderHolder", "Lp2/M;", "B", "()Lp2/M;", "threading", "", "Ljava/lang/Object;", "sync", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;", "nativeStack", "Lcom/adguard/android/service/vpn/a;", "Lcom/adguard/android/service/vpn/a;", "nativeStackRun", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "nativeStackEventsSingleThread", "Ln1/b;", "Ln1/b;", "connectionFilter", "Lcom/adguard/android/service/vpn/b;", "value", "Lcom/adguard/android/service/vpn/b;", "G", "(Lcom/adguard/android/service/vpn/b;)V", "stateInfo", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "Z", "destroyed", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "Lkotlin/Function1;", "Ljava/net/InetSocketAddress;", "", "Lcom/adguard/android/service/vpn/ConnectionIdFinder;", "Lkotlin/jvm/functions/Function1;", "tcpFinder", "udpFinder", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0081T¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/android/service/vpn/LocalVpnService$a;", "LV2/b;", "Lg3/a;", "Lcom/adguard/android/service/vpn/LocalVpnService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "k", "(Landroid/content/Context;)V", "", "BETWEEN_PROTECT_SOCKET_TRIES_WAIT_TIME", "J", "", "PROTECT_SOCKET_TRIES_COUNT", "I", "getPROTECT_SOCKET_TRIES_COUNT$base_tvRelease$annotations", "STACK_STOP_WAIT_TIMEOUT", "UNKNOWN_CONNECTION_ID", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<LocalVpnService> implements VpnCompanion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313g3.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo10783k(Context context) {
            Intrinsics.m19859f(context, "context");
            m15095g(context, getACTION_STOP());
        }

        /* JADX INFO: renamed from: o */
        public boolean m10951o(Context context) {
            return VpnCompanion.a.m6947a(this, context);
        }

        public Companion() {
            super(Reflection.m19809b(LocalVpnService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$b */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3647b extends FunctionReferenceImpl implements Function1<SupportClasses2, Unit> {
        public C3647b(Object obj) {
            super(1, obj, LocalVpnService.class, "onActualLocalVpnStateRequestEvent", "onActualLocalVpnStateRequestEvent(Lcom/adguard/android/service/vpn/ActualLocalVpnStateRequestEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportClasses2 supportClasses2) {
            m10952t(supportClasses2);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10952t(SupportClasses2 p9) {
            Intrinsics.m19859f(p9, "p0");
            ((LocalVpnService) this.receiver).m10928D(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$c */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3648c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f9569i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f9570j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f9571k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3648c(Intent intent, int i9, int i10) {
            super(0);
            this.f9569i = intent;
            this.f9570j = i9;
            this.f9571k = i10;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00e0  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean z9;
            Future<Unit> futureM8434g = Respawner.f6781a.m8434g(ContextExtensions.m6944a(LocalVpnService.this));
            if (futureM8434g != null) {
                futureM8434g.m23065c();
            }
            Intent intent = this.f9569i;
            Intrinsics.m19856c(intent);
            String action = intent.getAction();
            Companion companion = LocalVpnService.INSTANCE;
            companion.getLOG().info("Start executing action=" + action + " flags=" + this.f9570j + " startId=" + this.f9571k);
            if (Intrinsics.m19854a(action, companion.getACTION_START())) {
                LocalVpnService.this.m10929E();
            } else if (Intrinsics.m19854a(action, companion.getACTION_STOP())) {
                LocalVpnService.this.mo6946c(false);
            } else {
                if (LocalVpnService.this.stateInfo.getState() == SupportClasses.b.Started) {
                    companion.getLOG().info("VPN already started, ignoring system intent (action=" + action + ")");
                    return;
                }
                companion.getLOG().info("VPN service started with unknown action=" + action + ", checking restore conditions");
                if (LocalVpnService.this.m10944w().mo5915r() && LocalVpnService.this.m10945x().mo6453i0()) {
                    Context applicationContext = LocalVpnService.this.getApplicationContext();
                    Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
                    if (companion.m10951o(applicationContext)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                boolean zIsAlwaysOn = AndroidVersion.f18740a.m21832e() ? LocalVpnService.this.isAlwaysOn() : Intrinsics.m19854a(action, "android.net.VpnService");
                if (z9) {
                    companion.getLOG().info("Restoring protection after system VPN start");
                    ProtectionStarter.a.m4492a(LocalVpnService.this.m10943v(), null, 1, null);
                } else if (zIsAlwaysOn) {
                    companion.getLOG().info("Always-on VPN is enabled but restore conditions not met, keeping service alive to avoid restart loop");
                } else {
                    companion.getLOG().info("Protection restore conditions not met, stopping service");
                    LocalVpnService.this.mo6946c(false);
                    LocalVpnService.this.stopSelf();
                }
            }
            companion.getLOG().info("Command " + action + " for the VPN has been executed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$d */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3649d extends Lambda implements InterfaceC0107a<Unit> {
        public C3649d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.this.m10936o().mo23020b(Reflection.m19809b(SupportClasses4.class), new SupportClasses4());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3650e extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9573e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3650e(String str) {
            super(0);
            this.f9573e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9573e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3651f extends Lambda implements InterfaceC0107a<VpnSocketProtectorHolder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9574e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3651f(String str) {
            super(0);
            this.f9574e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, n1.l] */
        @Override // p016B6.InterfaceC0107a
        public final VpnSocketProtectorHolder invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(VpnSocketProtectorHolder.class), this.f9574e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3652g extends Lambda implements InterfaceC0107a<ConnectionIdFinderHolder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9575e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3652g(String str) {
            super(0);
            this.f9575e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, n1.c] */
        @Override // p016B6.InterfaceC0107a
        public final ConnectionIdFinderHolder invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ConnectionIdFinderHolder.class), this.f9575e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3653h extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9576e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3653h(String str) {
            super(0);
            this.f9576e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9576e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3654i extends Lambda implements InterfaceC0107a<FilteringLogManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9577e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3654i(String str) {
            super(0);
            this.f9577e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [E.l, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final FilteringLogManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(FilteringLogManager.class), this.f9577e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3655j extends Lambda implements InterfaceC0107a<FirewallManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9578e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3655j(String str) {
            super(0);
            this.f9578e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F.x, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final FirewallManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(FirewallManager.class), this.f9578e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3656k extends Lambda implements InterfaceC0107a<StatisticsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9579e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3656k(String str) {
            super(0);
            this.f9579e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [W0.d, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final StatisticsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(StatisticsManager.class), this.f9579e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3657l extends Lambda implements InterfaceC0107a<PcapManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9580e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3657l(String str) {
            super(0);
            this.f9580e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [h.m, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final PcapManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(PcapManager.class), this.f9580e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3658m extends Lambda implements InterfaceC0107a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9581e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3658m(String str) {
            super(0);
            this.f9581e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.a] */
        @Override // p016B6.InterfaceC0107a
        public final Configurations invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Configurations.class), this.f9581e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3659n extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9582e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3659n(String str) {
            super(0);
            this.f9582e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f9582e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3660o extends Lambda implements InterfaceC0107a<Threader> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9583e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3660o(String str) {
            super(0);
            this.f9583e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, t4.t] */
        @Override // p016B6.InterfaceC0107a
        public final Threader invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threader.class), this.f9583e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3661p extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9584e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3661p(String str) {
            super(0);
            this.f9584e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9584e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3662q extends Lambda implements InterfaceC0107a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9585e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3662q(String str) {
            super(0);
            this.f9585e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [S0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionSettingsManager.class), this.f9585e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$r */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3663r extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NativeTcpIpStack f9586e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LocalVpnService f9587i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3663r(NativeTcpIpStack nativeTcpIpStack, LocalVpnService localVpnService) {
            super(0);
            this.f9586e = nativeTcpIpStack;
            this.f9587i = localVpnService;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Companion companion = LocalVpnService.INSTANCE;
            companion.getLOG().info("The native stack is starting...");
            try {
                this.f9586e.run();
                companion.getLOG().info("The native stack has finished its work");
            } catch (IllegalStateException e9) {
                LocalVpnService.INSTANCE.getLOG().warn("The TCP/IP stack failed to start", e9);
            } catch (Exception e10) {
                LocalVpnService.INSTANCE.getLOG().info("The native stack has finished its work unexpectedly", e10);
                this.f9587i.m10934m(SupportClasses.a.NativeStackFinishedUnexpectedly);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$s */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/net/InetSocketAddress;", "address", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3664s extends Lambda implements Function1<InetSocketAddress, Long> {
        public C3664s() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(InetSocketAddress inetSocketAddress) {
            NativeTcpIpStack nativeTcpIpStack = LocalVpnService.this.nativeStack;
            Long tcpConnectionIdBySocketAddress = nativeTcpIpStack != null ? nativeTcpIpStack.getTcpConnectionIdBySocketAddress(inetSocketAddress) : null;
            return Long.valueOf(tcpConnectionIdBySocketAddress == null ? 0L : tcpConnectionIdBySocketAddress.longValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.LocalVpnService$t */
    /* JADX INFO: compiled from: LocalVpnService.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/net/InetSocketAddress;", "address", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3665t extends Lambda implements Function1<InetSocketAddress, Long> {
        public C3665t() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(InetSocketAddress inetSocketAddress) {
            NativeTcpIpStack nativeTcpIpStack = LocalVpnService.this.nativeStack;
            Long udpConnectionIdBySocketAddress = nativeTcpIpStack != null ? nativeTcpIpStack.getUdpConnectionIdBySocketAddress(inetSocketAddress) : null;
            return Long.valueOf(udpConnectionIdBySocketAddress == null ? 0L : udpConnectionIdBySocketAddress.longValue());
        }
    }

    public LocalVpnService() {
        DI di = DI.f21784a;
        this.filteringLogManager = LazyJVM.m21605a(new C3654i(null));
        this.firewallManager = LazyJVM.m21605a(new C3655j(null));
        this.statisticsManager = LazyJVM.m21605a(new C3656k(null));
        this.pcapManager = LazyJVM.m21605a(new C3657l(null));
        this.configurations = LazyJVM.m21605a(new C3658m(null));
        this.bus = LazyJVM.m21605a(new C3659n(null));
        this.threader = LazyJVM.m21605a(new C3660o(null));
        this.protectionManager = LazyJVM.m21605a(new C3661p(null));
        this.protectionSettingsManager = LazyJVM.m21605a(new C3662q(null));
        this.settingsManager = LazyJVM.m21605a(new C3650e(null));
        this.socketProtectorHolder = LazyJVM.m21605a(new C3651f(null));
        this.connectionIdFinderHolder = LazyJVM.m21605a(new C3652g(null));
        this.threading = LazyJVM.m21605a(new C3653h(null));
        this.sync = new Object();
        this.stateInfo = new SupportClasses(SupportClasses.b.Stopped, null, 2, null);
        this.subscriptions = new ArrayList<>();
        this.tcpFinder = new C3664s();
        this.udpFinder = new C3665t();
    }

    /* JADX INFO: renamed from: A */
    public final Threader m10925A() {
        return (Threader) this.threader.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final Threading m10926B() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m10927C(Exception e9) {
        String message;
        return (e9 instanceof SecurityException) && UserManager.supportsMultipleUsers() && (message = e9.getMessage()) != null && Strings2.m7160N(message, "android.permission.INTERACT_ACROSS_USERS", true);
    }

    /* JADX INFO: renamed from: D */
    public final void m10928D(SupportClasses2 event) {
        m10936o().mo23020b(Reflection.m19809b(SupportClasses.class), this.stateInfo);
    }

    /* JADX INFO: renamed from: E */
    public final void m10929E() {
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
                m10936o().mo23020b(Reflection.m19809b(SupportClasses.class), this.stateInfo);
                return;
            }
            if (this.nativeStack != null || this.connectionFilter != null || this.fileDescriptor != null) {
                companion.getLOG().warn("Releasing leftover VPN resources before starting, state=" + this.stateInfo + ", stack=" + (this.nativeStack != null) + ", filter=" + (this.connectionFilter != null) + ", tun=" + (this.fileDescriptor != null));
                m10930F();
            }
            SupportClasses3 supportClasses3 = (SupportClasses3) ChannelExtensions.m23033a(m10936o(), m10926B().getBackground(), 10000L, new KClass[]{Reflection.m19809b(SupportClasses3.class)}, (496 & 16) != 0 ? null : "Start sending the 'VPN is prepared' event", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C3649d());
            if (supportClasses3 == null) {
                m10934m(SupportClasses.a.ConfigurationNotReceived);
                return;
            }
            if (this.destroyed) {
                return;
            }
            try {
                ConnectionFilter connectionFilterInvoke = supportClasses3.m21786d().invoke();
                try {
                    this.connectionFilter = connectionFilterInvoke;
                    ParcelFileDescriptor parcelFileDescriptorM10935n = m10935n(supportClasses3);
                    if (parcelFileDescriptorM10935n == null) {
                        m10934m(SupportClasses.a.CannotCreateTunInterface);
                        return;
                    }
                    this.fileDescriptor = parcelFileDescriptorM10935n;
                    NativeStackEventsListener nativeStackEventsListener = new NativeStackEventsListener(supportClasses3.getConnectionsManager(), connectionFilterInvoke, supportClasses3.m21798p(), supportClasses3.getPermissionsChecker(), supportClasses3.getBypassQuicPackageExclusions(), m10939r(), m10940s(), m10947z());
                    this.nativeStackEventsSingleThread = JavaExecutorServiceView2.m23080a(m10926B().mo22973b("tcpip-stack-events"));
                    NativeTcpIpStackImpl nativeTcpIpStackImpl = new NativeTcpIpStackImpl(this.fileDescriptor, supportClasses3.getMtu(), m10941t(supportClasses3.getWritePcap()), supportClasses3.getOutboundProxyNativeConfiguration(), nativeStackEventsListener, this.nativeStackEventsSingleThread, this);
                    this.nativeStack = nativeTcpIpStackImpl;
                    m10932H(nativeTcpIpStackImpl);
                    m10931G(new SupportClasses(bVar, null, 2, null));
                    companion.getLOG().info("VPN service has started successfully");
                    Unit unit = Unit.f18551a;
                } catch (Exception e9) {
                    INSTANCE.getLOG().error("Failed to start VPN with the cloned network filter", e9);
                    if (m10927C(e9)) {
                        aVar = SupportClasses.a.RestrictedUser;
                    } else {
                        aVar = this.fileDescriptor == null ? SupportClasses.a.CannotCreateTunInterface : SupportClasses.a.NativeStackFinishedUnexpectedly;
                    }
                    m10934m(aVar);
                }
            } catch (Exception e10) {
                INSTANCE.getLOG().error("Failed to create the VPN connection filter", e10);
                m10934m(SupportClasses.a.CannotCreateConnectionFilter);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m10930F() {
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
                nativeStackRun.m10957c(6L, TimeUnit.SECONDS);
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
    public final void m10931G(SupportClasses supportClasses) {
        INSTANCE.getLOG().info("VPN State changed, old: " + this.stateInfo + ", new: " + supportClasses);
        this.stateInfo = supportClasses;
        m10936o().mo23020b(Reflection.m19809b(SupportClasses.class), supportClasses);
    }

    /* JADX INFO: renamed from: H */
    public final void m10932H(NativeTcpIpStack nativeTcpIpStack) {
        NativeStackRun nativeStackRun = this.nativeStackRun;
        if (nativeStackRun != null) {
            nativeStackRun.m10957c(6L, TimeUnit.SECONDS);
        }
        this.nativeStackRun = NativeStackRun.INSTANCE.m10959a(m10926B().mo22973b("tcpip-stack-run"), new C3663r(nativeTcpIpStack, this));
    }

    @Override // p381n1.VpnSocketProtector
    /* JADX INFO: renamed from: a */
    public boolean mo10933a(int fd) {
        for (int i9 = 1; i9 < 21; i9++) {
            if (this.destroyed) {
                INSTANCE.getLOG().warn("The VPN service is destroyed, the socket " + fd + " is not protected");
                return false;
            }
            if (protect(fd)) {
                INSTANCE.getLOG().debug("The socket with descriptor " + fd + " has been protected successfully");
                return true;
            }
            if (i9 == 20) {
                break;
            }
            try {
                m10925A().mo24719b(250L);
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                INSTANCE.getLOG().warn("Interrupted between the protection tries, the socket " + fd + " is not protected", e9);
                return false;
            }
        }
        INSTANCE.getLOG().warn("VPN service cannot protect socket after 20 tries");
        return false;
    }

    @Override // p192V2.AbstractVpnService
    /* JADX INFO: renamed from: c */
    public void mo6946c(boolean revokeBySystem) {
        synchronized (this.sync) {
            Companion companion = INSTANCE;
            companion.getLOG().info("Request 'stop service internal' received, revokeBySystem=" + revokeBySystem + ", current state info=" + this.stateInfo);
            if (this.stateInfo.getState() == SupportClasses.b.Stopped && this.connectionFilter == null && this.nativeStack == null) {
                companion.getLOG().info("VPN service has already been stopped, let's only post the actual state");
                m10936o().mo23020b(Reflection.m19809b(SupportClasses.class), this.stateInfo);
            } else {
                m10934m(revokeBySystem ? SupportClasses.a.VpnRevokedBySystem : SupportClasses.a.Unknown);
                companion.getLOG().info("The VPN service is stopped");
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10934m(SupportClasses.a cause) {
        synchronized (this.sync) {
            try {
                m10930F();
                try {
                    stopSelf();
                    m10931G(new SupportClasses(SupportClasses.b.Stopped, cause));
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    m10931G(new SupportClasses(SupportClasses.b.Stopped, cause));
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    stopSelf();
                    throw th2;
                } finally {
                    m10931G(new SupportClasses(SupportClasses.b.Stopped, cause));
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final ParcelFileDescriptor m10935n(SupportClasses3 configuration) {
        VpnService.Builder mtu = new VpnService.Builder(this).setSession(m10937p().getVpnSessionName()).setMtu(configuration.getMtu());
        Intrinsics.m19858e(mtu, "setMtu(...)");
        VpnService.Builder builderM21780k = C6678e.m21780k(C6678e.m21779j(mtu));
        Context applicationContext = getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        VpnService.Builder builderM21770a = C6678e.m21770a(C6678e.m21773d(C6678e.m21772c(builderM21780k, applicationContext, configuration), configuration), configuration.getExcludedApps());
        Context applicationContext2 = getApplicationContext();
        Intrinsics.m19858e(applicationContext2, "getApplicationContext(...)");
        VpnService.Builder configureIntent = builderM21770a.setConfigureIntent(C6678e.m21775f(applicationContext2));
        Intrinsics.m19858e(configureIntent, "setConfigureIntent(...)");
        ParcelFileDescriptor parcelFileDescriptorEstablish = C6678e.m21771b(configureIntent, configuration.getDnsModuleEnabled()).establish();
        INSTANCE.getLOG().info("TUN interface establishment result: " + (parcelFileDescriptorEstablish != null));
        return parcelFileDescriptorEstablish;
    }

    /* JADX INFO: renamed from: o */
    public final Bus m10936o() {
        return (Bus) this.bus.getValue();
    }

    @Override // p192V2.AbstractVpnService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m10946y().m21826b(this);
        m10938q().m21767c(this.tcpFinder, this.udpFinder);
        this.subscriptions.add(m10936o().mo23021c(Reflection.m19809b(SupportClasses2.class), false, false, true, new C3647b(this)));
    }

    @Override // p192V2.AbstractVpnService, android.app.Service
    public void onDestroy() {
        this.destroyed = true;
        m10946y().m21827c(this);
        m10938q().m21768d(this.tcpFinder, this.udpFinder);
        try {
            super.onDestroy();
        } finally {
            Bus.a.m23025b(m10936o(), this.subscriptions, false, 2, null);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (m6945b(intent)) {
            return 2;
        }
        m10926B().getBackground().mo22949a(new C3648c(intent, flags, startId));
        return 2;
    }

    /* JADX INFO: renamed from: p */
    public final Configurations m10937p() {
        return (Configurations) this.configurations.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final ConnectionIdFinderHolder m10938q() {
        return (ConnectionIdFinderHolder) this.connectionIdFinderHolder.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final FilteringLogManager m10939r() {
        return (FilteringLogManager) this.filteringLogManager.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final FirewallManager m10940s() {
        return (FirewallManager) this.firewallManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final File m10941t(boolean writePcap) {
        if (!writePcap) {
            INSTANCE.getLOG().info("PCAP file should not be written, do nothing");
            return null;
        }
        try {
            return new File(m10942u().m15328a());
        } catch (Exception e9) {
            INSTANCE.getLOG().error("The error occurred while getting a PCAP file", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final PcapManager m10942u() {
        return (PcapManager) this.pcapManager.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final ProtectionManager m10943v() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final ProtectionSettingsManager m10944w() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final SettingsManager m10945x() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final VpnSocketProtectorHolder m10946y() {
        return (VpnSocketProtectorHolder) this.socketProtectorHolder.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final StatisticsManager m10947z() {
        return (StatisticsManager) this.statisticsManager.getValue();
    }
}
