package lowered.com.adguard.android.service.vpn;

/** LocalVpnService.kt (com.adguard.android.service.vpn.LocalVpnService) */
public final class LocalVpnService {
    /** Lcom/adguard/android/service/vpn/LocalVpnService$a; */
    public static Object G;
    /** Lcom/adguard/android/service/vpn/b; */
    public Object stateInfo;
    /** Landroid/os/ParcelFileDescriptor; */
    public Object fileDescriptor;
    public volatile boolean C;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Lkotlin/jvm/functions/Function1; */
    public Object tcpFinder;
    /** Lkotlin/jvm/functions/Function1; */
    public Object udpFinder;
    /** Le7/g; */
    public Object filteringLogManager;
    /** Le7/g; */
    public Object firewallManager;
    /** Le7/g; */
    public Object statisticsManager;
    /** Le7/g; */
    public Object pcapManager;
    /** Le7/g; */
    public Object configurations;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threader;
    /** Le7/g; */
    public Object protectionManager;
    /** Le7/g; */
    public Object protectionSettingsManager;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object socketProtectorHolder;
    /** Le7/g; */
    public Object connectionIdFinderHolder;
    /** Le7/g; */
    public Object threading;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Lcom/adguard/corelibs/tcpip/NativeTcpIpStack; */
    public Object nativeStack;
    /** Lcom/adguard/android/service/vpn/a; */
    public Object nativeStackRun;
    /** Ljava/util/concurrent/ExecutorService; */
    public Object nativeStackEventsSingleThread;
    /** Ly1/b; */
    public Object connectionFilter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.vpn.LocalVpnService$a) o0).$init(o1);
        api.com.adguard.android.service.vpn.LocalVpnService.G = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        ((api.S3.AbstractVpnService) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.vpn.LocalVpnService$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).filteringLogManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$j.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).firewallManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$k.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).statisticsManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$l.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).pcapManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$m.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).configurations = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$n.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).bus = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$o.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).threader = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$p.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).protectionManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$q.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$q) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).protectionSettingsManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$e.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).settingsManager = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$f.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).socketProtectorHolder = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$g.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).connectionIdFinderHolder = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$h.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).threading = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).sync = o0;
        o0 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
        o2 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
        i3 = 2;
        ((api.com.adguard.android.service.vpn.SupportClasses) o0).$init(o2, o1, i3, o1);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).subscriptions = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$s.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$s) o0).$init(self);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).tcpFinder = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$t.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$t) o0).$init(self);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).udpFinder = o0;
        return;
    }

    /** d(Lcom/adguard/android/service/vpn/LocalVpnService;Lcom/adguard/android/service/vpn/b$a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).m(arg2);
        return;
    }

    /** e(Lcom/adguard/android/service/vpn/LocalVpnService;)Lm3/e; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).getBus();
        return arg1;
    }

    /** f(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStack; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).nativeStack;
        return arg1;
    }

    /** g(Lcom/adguard/android/service/vpn/LocalVpnService;)LT0/g; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).getProtectionManager();
        return arg1;
    }

    /** h(Lcom/adguard/android/service/vpn/LocalVpnService;)LY0/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).getProtectionSettingsManager();
        return arg1;
    }

    /** i(Lcom/adguard/android/service/vpn/LocalVpnService;)La1/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).getSettingsManager();
        return arg1;
    }

    /** j(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/android/service/vpn/b; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).stateInfo;
        return arg1;
    }

    /** k(Lcom/adguard/android/service/vpn/LocalVpnService;Ly1/a;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).D(arg2);
        return;
    }

    /** l(Lcom/adguard/android/service/vpn/LocalVpnService;)V */
    public static void l(Object arg1) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).E();
        return;
    }

    /** A()Lx5/u; */
    public static Object getThreader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).threader;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.Threader.class);
        return o0;
    }

    /** B()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** C(Ljava/lang/Exception;)Z */
    public static int C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.SecurityException ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.android.os.UserManager.supportsMultipleUsers();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = "android.permission.INTERACT_ACROSS_USERS";
                    i1 = 1;
                    iA1 = api.N8.o.N(arg1, o0, i1);
                    if (iA1 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** D(Ly1/a;)V */
    public static void D(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        event = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo;
        o1 = api.com.adguard.android.service.vpn.SupportClasses.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) event).a(o1, o0);
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o24 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i19 = 0, i20 = 0, i21 = 0, i23 = 0, i24 = 0;
        long l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o10 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).sync;
                    bridge.Runtime.lock(o10);
                case 1:
                    try {
                        i2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).destroyed;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o10);
                    return;
                case 4:
                    try {
                        o11 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                        o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o3 = "Request \'process starting\' received";
                        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).stateInfo;
                        o2 = ((api.com.adguard.android.service.vpn.SupportClasses) o2).getState();
                        o12 = api.com.adguard.android.service.vpn.SupportClasses$b.Started;
                        if (o2 != o12) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o1 = "VPN service is already started, let\'s only post the actual state";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).stateInfo;
                        o2 = api.com.adguard.android.service.vpn.SupportClasses.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) o0).a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o10);
                    return;
                case 7:
                    o0 = caughtError;
                    block = 45; continue;
                case 8:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).nativeStack;
                        if (o2 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).connectionFilter;
                        if (o2 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).fileDescriptor;
                        if (o2 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).stateInfo;
                        o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).nativeStack;
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        i4 = i0;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i4 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o5 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).connectionFilter;
                        if (o5 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        i5 = i0;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i5 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        o6 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).fileDescriptor;
                        if (o6 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        i6 = i0;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        i6 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Releasing leftover VPN resources before starting, state=";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o3);
                        o3 = ", stack=";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append$2(i4);
                        o3 = ", filter=";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append$2(i5);
                        o3 = ", tun=";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append$2(i6);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.AsyncLoggerDecorator) o2).warn(o3);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).F();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        o13 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getThreading();
                        o14 = ((api.m3.Threading) o2).getBackground();
                        o2 = api.y1.SupportClasses$g.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        o0 = new api.kotlin.reflect.KClass[i0];
                        ((Object[]) o0)[i1] = o2;
                        o18 = "Start sending the \'VPN is prepared\' event";
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService$d.$allocate();
                        ((api.com.adguard.android.service.vpn.LocalVpnService$d) o1).$init(o9);
                        i23 = 224;
                        i24 = 0;
                        o24 = null;
                        l15 = 10000L;
                        i19 = 0;
                        o19 = null;
                        i20 = 0;
                        o20 = null;
                        i21 = 0;
                        o21 = null;
                        o17 = o0;
                        o22 = o1;
                        o0 = api.m3.ChannelExtensions.b(o13, o14, l15, o17, o18, i19, i20, o21, o22, i23, o24);
                        o0 = bridge.Runtime.cast(o0, api.y1.SupportClasses$g.class);
                        if (o0 != null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.ConfigurationNotReceived;
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).m(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    bridge.Runtime.unlock(o10);
                    return;
                case 24:
                    try {
                        i1 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).destroyed;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 25:
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    bridge.Runtime.unlock(o10);
                    return;
                case 27:
                    try {
                        o1 = ((api.y1.SupportClasses$g) o0).d();
                        o1 = ((api.t7.Functions$a) o1).invoke();
                        o15 = o1;
                        o15 = bridge.Runtime.cast(o15, api.y1.ConnectionFilter.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 28:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).connectionFilter = o15;
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).n(o0);
                        if (o1 != null) { block = 32; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 29:
                    try {
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.CannotCreateTunInterface;
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).m(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 30:
                    bridge.Runtime.unlock(o10);
                    return;
                case 31:
                    o0 = caughtError;
                    block = 34; continue;
                case 32:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).fileDescriptor = o1;
                        o6 = api.y1.NativeStackEventsListener.$allocate();
                        o14 = ((api.y1.SupportClasses$g) o0).c();
                        o16 = ((api.y1.SupportClasses$g) o0).p();
                        o17 = ((api.y1.SupportClasses$g) o0).r();
                        o18 = ((api.y1.SupportClasses$g) o0).b();
                        o19 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getFilteringLogManager();
                        o20 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getFirewallManager();
                        o21 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getStatisticsManager();
                        o13 = o6;
                        ((api.y1.NativeStackEventsListener) o13).$init(o14, o15, o16, o17, o18, o19, o20, o21);
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getThreading();
                        o2 = "tcpip-stack-events";
                        o1 = ((api.m3.Threading) o1).b(o2);
                        o1 = api.m3.JavaExecutorServiceView$u.a(o1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).nativeStackEventsSingleThread = o1;
                        o13 = api.com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.$allocate();
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).fileDescriptor;
                        i3 = ((api.y1.SupportClasses$g) o0).o();
                        i1 = ((api.y1.SupportClasses$g) o0).s();
                        o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).t(i1);
                        o5 = ((api.y1.SupportClasses$g) o0).q();
                        o7 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).nativeStackEventsSingleThread;
                        o1 = o13;
                        o8 = self;
                        ((api.com.adguard.corelibs.tcpip.NativeTcpIpStackImpl) o1).$init(o2, i3, o4, o5, o6, o7, o8);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).nativeStack = o13;
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).H(o13);
                        o0 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        ((api.com.adguard.android.service.vpn.SupportClasses) o0).$init(o12, o2, i1, o2);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).setStateInfo(o0);
                        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o1 = "VPN service has started successfully";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 33:
                    block = 40; continue;
                case 34:
                    try {
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o2 = "Failed to start VPN with the cloned network filter";
                        ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                        i0 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).C(o0);
                        if (i0 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 35:
                    try {
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.RestrictedUser;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 36:
                    try {
                        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).fileDescriptor;
                        if (o0 != null) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 37:
                    try {
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.CannotCreateTunInterface;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 38:
                    try {
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.NativeStackFinishedUnexpectedly;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 39:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).m(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 40:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 41:
                    bridge.Runtime.unlock(o10);
                    return;
                case 42:
                    o0 = caughtError;
                case 43:
                    try {
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o2 = "Failed to create the VPN connection filter";
                        ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                        o0 = api.com.adguard.android.service.vpn.SupportClasses$a.CannotCreateConnectionFilter;
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).m(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 44:
                    bridge.Runtime.unlock(o10);
                    return;
                case 45:
                    bridge.Runtime.unlock(o10);
                    throw (Throwable) o0;
            }
        }
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                case 1:
                    try {
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStack;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.com.adguard.corelibs.tcpip.NativeTcpIpStack) o1).stop();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "Failed to stop the native stack";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 5:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                case 6:
                    try {
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackRun;
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o2 = api.java.util.concurrent.TimeUnit.SECONDS;
                        l3 = 6L;
                        ((api.com.adguard.android.service.vpn.NativeStackRun) o1).c(l3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = caughtError;
                    o2 = "Failed to await the native stack thread";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 10:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackRun = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 11:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStack;
                        if (o2 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        ((api.com.adguard.corelibs.tcpip.NativeTcpIpStack) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    o2 = caughtError;
                    o3 = "Failed to close the native stack";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 15:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStack = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 16:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackEventsSingleThread;
                        if (o2 == null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        ((api.java.util.concurrent.ExecutorService) o2).shutdown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    o2 = caughtError;
                    o3 = "Failed to shut down native stack events";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 20:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackEventsSingleThread = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 21:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).connectionFilter;
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    try {
                        ((api.y1.ConnectionFilter) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 25; continue;
                case 24:
                    o2 = caughtError;
                    o3 = "Failed to close the network filter";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 25:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).connectionFilter = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 26:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).fileDescriptor;
                        if (o2 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 27:
                    try {
                        ((api.android.os.ParcelFileDescriptor) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    block = 30; continue;
                case 29:
                    o2 = caughtError;
                    o3 = "Failed to close the TUN descriptor";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 30:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).fileDescriptor = o0;
                    return;
            }
        }
    }

    /** G(Lcom/adguard/android/service/vpn/b;)V */
    public static void setStateInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "VPN State changed, old: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o1 = ", new: ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo = arg1;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
        o1 = api.com.adguard.android.service.vpn.SupportClasses.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) o0).a(o1, arg1);
        return;
    }

    /** H(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackRun;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = 6L;
                    o3 = api.java.util.concurrent.TimeUnit.SECONDS;
                    ((api.com.adguard.android.service.vpn.NativeStackRun) o0).c(l1, o3);
                case 2:
                    o0 = api.com.adguard.android.service.vpn.NativeStackRun.c;
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getThreading();
                    o2 = "tcpip-stack-run";
                    o1 = ((api.m3.Threading) o1).b(o2);
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$r.$allocate();
                    ((api.com.adguard.android.service.vpn.LocalVpnService$r) o2).$init(arg1, self);
                    arg1 = ((api.com.adguard.android.service.vpn.NativeStackRun$a) o0).a(o1, o2);
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStackRun = arg1;
                    return;
            }
        }
    }

    /** a(I)Z */
    public static int a(Object self, int fd) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0;
                case 1:
                    i2 = 21;
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 10; continue; }
                case 2:
                    i2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).destroyed;
                    o4 = " is not protected";
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The VPN service is destroyed, the socket ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(fd);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(oA1);
                    return i3;
                case 4:
                    i2 = ((api.android.net.VpnService) self).protect(fd);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The socket with descriptor ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(fd);
                    oA1 = " has been protected successfully";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(oA1);
                    return i0;
                case 6:
                    i2 = 20;
                    if (i1 == i2) { block = 10; continue; }
                case 7:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getThreader();
                        l5 = 250L;
                        ((api.x5.Threader) o2).b(l5);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    o0 = caughtError;
                    o1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o1).interrupt();
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o5 = "Interrupted between the protection tries, the socket ";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    ((api.java.lang.StringBuilder) o2).append(fd);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).warn(oA1, o0);
                    return i3;
                case 10:
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(oA1);
                    o0 = "VPN service cannot protect socket after 20 tries";
                    ((api.C3.AsyncLoggerDecorator) oA1).warn(o0);
                    return i3;
            }
        }
    }

    /** c(Z)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                        o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Request \'stop service internal\' received, revokeBySystem=";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(arg1);
                        o5 = ", current state info=";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo;
                        o2 = ((api.com.adguard.android.service.vpn.SupportClasses) o2).getState();
                        o3 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                        if (o2 != o3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).connectionFilter;
                        if (o2 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).nativeStack;
                        if (o2 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o1 = "VPN service has already been stopped, let\'s only post the actual state";
                        ((api.C3.AsyncLoggerDecorator) oA1).info(o1);
                        oA1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).stateInfo;
                        o2 = api.com.adguard.android.service.vpn.SupportClasses.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) oA1).a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    oA1 = caughtError;
                    block = 12; continue;
                case 7:
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    try {
                        oA1 = api.com.adguard.android.service.vpn.SupportClasses$a.VpnRevokedBySystem;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        oA1 = api.com.adguard.android.service.vpn.SupportClasses$a.Unknown;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).m(oA1);
                        oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o1 = "The VPN service is stopped";
                        ((api.C3.AsyncLoggerDecorator) oA1).info(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** m(Lcom/adguard/android/service/vpn/b$a;)V */
    public static void m(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).F();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        ((api.android.app.Service) self).stopSelf();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
                        o2 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                        ((api.com.adguard.android.service.vpn.SupportClasses) o1).$init(o2, cause);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).setStateInfo(o1);
                        cause = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(o0);
                    return;
                case 5:
                    cause = caughtError;
                    block = 12; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        o2 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
                        o3 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                        ((api.com.adguard.android.service.vpn.SupportClasses) o2).$init(o3, cause);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).setStateInfo(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        ((api.android.app.Service) self).stopSelf();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o2 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
                        o3 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                        ((api.com.adguard.android.service.vpn.SupportClasses) o2).$init(o3, cause);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).setStateInfo(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = caughtError;
                        o2 = api.com.adguard.android.service.vpn.SupportClasses.$allocate();
                        o3 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                        ((api.com.adguard.android.service.vpn.SupportClasses) o2).$init(o3, cause);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).setStateInfo(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) cause;
            }
        }
    }

    /** n(Ly1/g;)Landroid/os/ParcelFileDescriptor; */
    public static Object n(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.net.VpnService$Builder.$allocate();
                    ((api.android.net.VpnService$Builder) o0).$init(self);
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getConfigurations();
                    o1 = ((api.D1.Configurations) o1).i();
                    o0 = ((api.android.net.VpnService$Builder) o0).setSession(o1);
                    i1 = ((api.y1.SupportClasses$g) configuration).o();
                    o0 = ((api.android.net.VpnService$Builder) o0).setMtu(i1);
                    o1 = "setMtu(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.y1.Extensions.j(o0);
                    o0 = api.y1.Extensions.k(o0);
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = api.y1.Extensions.c(o0, o1, configuration);
                    o0 = api.y1.Extensions.d(o0, configuration);
                    o1 = ((api.y1.SupportClasses$g) configuration).f();
                    o0 = api.y1.Extensions.a(o0, o1);
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.y1.Extensions.f(o1);
                    o0 = ((api.android.net.VpnService$Builder) o0).setConfigureIntent(o1);
                    o1 = "setConfigureIntent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    iA1 = ((api.y1.SupportClasses$g) configuration).e();
                    configuration = api.y1.Extensions.b(o0, iA1);
                    configuration = ((api.android.net.VpnService$Builder) configuration).establish();
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                    if (configuration == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "TUN interface establishment result: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return configuration;
            }
        }
    }

    /** o()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        ((api.S3.AbstractVpnService) self).onCreate();
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getSocketProtectorHolder();
        ((api.y1.VpnSocketProtectorHolder) o0).c(self);
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getConnectionIdFinderHolder();
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).tcpFinder;
        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).udpFinder;
        ((api.y1.ConnectionIdFinderHolder) o0).c(o1, o2);
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).subscriptions;
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
        o6 = api.com.adguard.android.service.vpn.LocalVpnService$b.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$b) o6).$init(self);
        o2 = api.y1.SupportClasses$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).destroyed = i0;
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getSocketProtectorHolder();
                    ((api.y1.VpnSocketProtectorHolder) o0).d(self);
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getConnectionIdFinderHolder();
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).tcpFinder;
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).udpFinder;
                    ((api.y1.ConnectionIdFinderHolder) o0).d(o1, o2);
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        ((api.S3.AbstractVpnService) self).onDestroy();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
                    o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).subscriptions;
                    api.m3.Bus$a.c(o3, o4, i2, i1, o0);
                    return;
                case 3:
                    o3 = caughtError;
                    o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getBus();
                    o5 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).subscriptions;
                    api.m3.Bus$a.c(o4, o5, i2, i1, o0);
                    throw (Throwable) o3;
            }
        }
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object intent, int flags, int startId) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S3.AbstractVpnService) self).b(intent);
                    i1 = 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getThreading();
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$c.$allocate();
                    ((api.com.adguard.android.service.vpn.LocalVpnService$c) o2).$init(self, intent, flags, startId);
                    ((api.m3.WorkExecutor$P) o0).d(o2);
                    return i1;
            }
        }
    }

    /** p()LD1/a; */
    public static Object getConfigurations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).configurations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Configurations.class);
        return o0;
    }

    /** q()Ly1/c; */
    public static Object getConnectionIdFinderHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).connectionIdFinderHolder;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.y1.ConnectionIdFinderHolder.class);
        return o0;
    }

    /** r()LG/n; */
    public static Object getFilteringLogManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).filteringLogManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G.FilteringLogManager.class);
        return o0;
    }

    /** s()LH/x; */
    public static Object getFirewallManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).firewallManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.H.FirewallManager.class);
        return o0;
    }

    /** t(Z)Ljava/io/File; */
    public static Object t(Object self, int writePcap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (writePcap != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(oA1);
                    o1 = "PCAP file should not be written, do nothing";
                    ((api.C3.AsyncLoggerDecorator) oA1).info(o1);
                    return o0;
                case 2:
                    try {
                        oA1 = api.java.io.File.$allocate();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).getPcapManager();
                        o1 = ((api.h.PcapManager) o1).a();
                        ((api.java.io.File) oA1).$init(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o0 = oA1;
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = "The error occurred while getting a PCAP file";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, oA1);
                case 5:
                    return o0;
            }
        }
    }

    /** u()Lh/m; */
    public static Object getPcapManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).pcapManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.h.PcapManager.class);
        return o0;
    }

    /** v()LT0/g; */
    public static Object getProtectionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).protectionManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T0.ProtectionManager.class);
        return o0;
    }

    /** w()LY0/c; */
    public static Object getProtectionSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).protectionSettingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.ProtectionSettingsManager.class);
        return o0;
    }

    /** x()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** y()Ly1/l; */
    public static Object getSocketProtectorHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).socketProtectorHolder;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.y1.VpnSocketProtectorHolder.class);
        return o0;
    }

    /** z()Lc1/n; */
    public static Object getStatisticsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).statisticsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.c1.n.class);
        return o0;
    }
}
