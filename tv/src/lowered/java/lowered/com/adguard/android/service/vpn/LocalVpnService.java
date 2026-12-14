package lowered.com.adguard.android.service.vpn;

/** com.adguard.android.service.vpn.LocalVpnService */
public final class LocalVpnService {
    /** Lcom/adguard/android/service/vpn/LocalVpnService$a; */
    public static Object G;
    /** Lcom/adguard/android/service/vpn/b; */
    public Object A;
    /** Landroid/os/ParcelFileDescriptor; */
    public Object B;
    public volatile boolean C;
    /** Ljava/util/ArrayList; */
    public Object D;
    /** Lkotlin/jvm/functions/Function1; */
    public Object E;
    /** Lkotlin/jvm/functions/Function1; */
    public Object F;
    /** Lm6/g; */
    public Object i;
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Lm6/g; */
    public Object l;
    /** Lm6/g; */
    public Object m;
    /** Lm6/g; */
    public Object n;
    /** Lm6/g; */
    public Object o;
    /** Lm6/g; */
    public Object p;
    /** Lm6/g; */
    public Object q;
    /** Lm6/g; */
    public Object r;
    /** Lm6/g; */
    public Object s;
    /** Lm6/g; */
    public Object t;
    /** Lm6/g; */
    public Object u;
    /** Ljava/lang/Object; */
    public Object v;
    /** Lcom/adguard/corelibs/tcpip/NativeTcpIpStack; */
    public Object w;
    /** Lcom/adguard/android/service/vpn/a; */
    public Object x;
    /** Ljava/util/concurrent/ExecutorService; */
    public Object y;
    /** Ln1/b; */
    public Object z;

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
        ((api.V2.a) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.vpn.LocalVpnService$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).i = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$j.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$j) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).j = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$k.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$k) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).k = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$l.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$l) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).l = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$m.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$m) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).m = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$n.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$n) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).n = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$o.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$o) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).o = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$p.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$p) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).p = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$q.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$q) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).q = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$e.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).r = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$f.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$f) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).s = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$g.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$g) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).t = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$h.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$h) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).u = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).v = o0;
        o0 = api.com.adguard.android.service.vpn.b.$allocate();
        o2 = api.com.adguard.android.service.vpn.b$b.Stopped;
        i3 = 2;
        ((api.com.adguard.android.service.vpn.b) o0).$init(o2, o1, i3, o1);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).A = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).D = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$s.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$s) o0).$init(self);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).E = o0;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$t.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$t) o0).$init(self);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).F = o0;
        return;
    }

    /** d(Lcom/adguard/android/service/vpn/LocalVpnService;Lcom/adguard/android/service/vpn/b$a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).m(arg2);
        return;
    }

    /** e(Lcom/adguard/android/service/vpn/LocalVpnService;)Lp2/e; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).o();
        return arg1;
    }

    /** f(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStack; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).w;
        return arg1;
    }

    /** g(Lcom/adguard/android/service/vpn/LocalVpnService;)LN0/g; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).v();
        return arg1;
    }

    /** h(Lcom/adguard/android/service/vpn/LocalVpnService;)LS0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).w();
        return arg1;
    }

    /** i(Lcom/adguard/android/service/vpn/LocalVpnService;)LU0/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).x();
        return arg1;
    }

    /** j(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/android/service/vpn/b; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).A;
        return arg1;
    }

    /** k(Lcom/adguard/android/service/vpn/LocalVpnService;Ln1/a;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).D(arg2);
        return;
    }

    /** l(Lcom/adguard/android/service/vpn/LocalVpnService;)V */
    public static void l(Object arg1) throws Throwable {
        ((api.com.adguard.android.service.vpn.LocalVpnService) arg1).E();
        return;
    }

    /** A()Lt4/t; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t4.t.class);
        return o0;
    }

    /** B()Lp2/M; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).u;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.M.class);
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
                    iA1 = api.V7.o.N(arg1, o0, i1);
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

    /** D(Ln1/a;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A;
        o1 = api.com.adguard.android.service.vpn.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        ((api.p2.e) arg1).b(o1, o0);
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
                    o10 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).v;
                    bridge.Runtime.lock(o10);
                case 1:
                    try {
                        i2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).C;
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
                        ((api.F2.a) o2).info(o3);
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).A;
                        o2 = ((api.com.adguard.android.service.vpn.b) o2).b();
                        o12 = api.com.adguard.android.service.vpn.b$b.Started;
                        if (o2 != o12) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o1 = "VPN service is already started, let\'s only post the actual state";
                        ((api.F2.a) o0).info(o1);
                        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).A;
                        o2 = api.com.adguard.android.service.vpn.b.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        ((api.p2.e) o0).b(o2, o1);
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
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).w;
                        if (o2 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).z;
                        if (o2 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).B;
                        if (o2 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).A;
                        o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).w;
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
                        o5 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).z;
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
                        o6 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).B;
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
                        ((api.java.lang.StringBuilder) o7).append$3(i4);
                        o3 = ", filter=";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append$3(i5);
                        o3 = ", tun=";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append$3(i6);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.F2.a) o2).warn(o3);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).F();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        o13 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).B();
                        o14 = ((api.p2.M) o2).getBackground();
                        o2 = api.n1.g.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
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
                        o0 = api.p2.g.b(o13, o14, l15, o17, o18, i19, i20, o21, o22, i23, o24);
                        o0 = bridge.Runtime.cast(o0, api.n1.g.class);
                        if (o0 != null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        o0 = api.com.adguard.android.service.vpn.b$a.ConfigurationNotReceived;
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
                        i1 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).C;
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
                        o1 = ((api.n1.g) o0).d();
                        o1 = ((api.B6.a) o1).invoke();
                        o15 = o1;
                        o15 = bridge.Runtime.cast(o15, api.n1.b.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 28:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).z = o15;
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
                        o0 = api.com.adguard.android.service.vpn.b$a.CannotCreateTunInterface;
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
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).B = o1;
                        o6 = api.n1.h.$allocate();
                        o14 = ((api.n1.g) o0).c();
                        o16 = ((api.n1.g) o0).p();
                        o17 = ((api.n1.g) o0).r();
                        o18 = ((api.n1.g) o0).b();
                        o19 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).r();
                        o20 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).s();
                        o21 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).z();
                        o13 = o6;
                        ((api.n1.h) o13).$init(o14, o15, o16, o17, o18, o19, o20, o21);
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).B();
                        o2 = "tcpip-stack-events";
                        o1 = ((api.p2.M) o1).b(o2);
                        o1 = api.p2.t.a(o1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).y = o1;
                        o13 = api.com.adguard.corelibs.tcpip.NativeTcpIpStackImpl.$allocate();
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).B;
                        i3 = ((api.n1.g) o0).o();
                        i1 = ((api.n1.g) o0).s();
                        o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).t(i1);
                        o5 = ((api.n1.g) o0).q();
                        o7 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).y;
                        o1 = o13;
                        o8 = self;
                        ((api.com.adguard.corelibs.tcpip.NativeTcpIpStackImpl) o1).$init(o2, i3, o4, o5, o6, o7, o8);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).w = o13;
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).H(o13);
                        o0 = api.com.adguard.android.service.vpn.b.$allocate();
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        ((api.com.adguard.android.service.vpn.b) o0).$init(o12, o2, i1, o2);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) o9).G(o0);
                        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o11);
                        o1 = "VPN service has started successfully";
                        ((api.F2.a) o0).info(o1);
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
                        ((api.F2.a) o1).error(o2, o0);
                        i0 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).C(o0);
                        if (i0 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 35:
                    try {
                        o0 = api.com.adguard.android.service.vpn.b$a.RestrictedUser;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 36:
                    try {
                        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) o9).B;
                        if (o0 != null) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 37:
                    try {
                        o0 = api.com.adguard.android.service.vpn.b$a.CannotCreateTunInterface;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 38:
                    try {
                        o0 = api.com.adguard.android.service.vpn.b$a.NativeStackFinishedUnexpectedly;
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
                        o0 = api.m6.E.a;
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
                        ((api.F2.a) o1).error(o2, o0);
                        o0 = api.com.adguard.android.service.vpn.b$a.CannotCreateConnectionFilter;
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
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).w;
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
                    ((api.F2.n) o0).error(o2, o1);
                case 5:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                case 6:
                    try {
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).x;
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o2 = api.java.util.concurrent.TimeUnit.SECONDS;
                        l3 = 6L;
                        ((api.com.adguard.android.service.vpn.a) o1).c(l3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = caughtError;
                    o2 = "Failed to await the native stack thread";
                    ((api.F2.n) o0).error(o2, o1);
                case 10:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).x = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 11:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).w;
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
                    ((api.F2.n) o1).error(o3, o2);
                case 15:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).w = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 16:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).y;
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
                    ((api.F2.n) o1).error(o3, o2);
                case 20:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).y = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 21:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).z;
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    try {
                        ((api.n1.b) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 25; continue;
                case 24:
                    o2 = caughtError;
                    o3 = "Failed to close the network filter";
                    ((api.F2.n) o1).error(o3, o2);
                case 25:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).z = o0;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                case 26:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).B;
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
                    ((api.F2.n) o1).error(o3, o2);
                case 30:
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).B = o0;
                    return;
            }
        }
    }

    /** G(Lcom/adguard/android/service/vpn/b;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "VPN State changed, old: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o1 = ", new: ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.a) o0).info(o1);
        ((api.com.adguard.android.service.vpn.LocalVpnService) self).A = arg1;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
        o1 = api.com.adguard.android.service.vpn.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        ((api.p2.e) o0).b(o1, arg1);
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
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).x;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = 6L;
                    o3 = api.java.util.concurrent.TimeUnit.SECONDS;
                    ((api.com.adguard.android.service.vpn.a) o0).c(l1, o3);
                case 2:
                    o0 = api.com.adguard.android.service.vpn.a.c;
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).B();
                    o2 = "tcpip-stack-run";
                    o1 = ((api.p2.M) o1).b(o2);
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$r.$allocate();
                    ((api.com.adguard.android.service.vpn.LocalVpnService$r) o2).$init(arg1, self);
                    arg1 = ((api.com.adguard.android.service.vpn.a$a) o0).a(o1, o2);
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).x = arg1;
                    return;
            }
        }
    }

    /** a(I)Z */
    public static int a(Object self, int arg1) throws Throwable {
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
                    i2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).C;
                    o4 = " is not protected";
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The VPN service is destroyed, the socket ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).warn(oA1);
                    return i3;
                case 4:
                    i2 = ((api.android.net.VpnService) self).protect(arg1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The socket with descriptor ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " has been protected successfully";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.a) o1).debug(oA1);
                    return i0;
                case 6:
                    i2 = 20;
                    if (i1 == i2) { block = 10; continue; }
                case 7:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A();
                        l5 = 250L;
                        ((api.t4.t) o2).b(l5);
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
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.a) o1).warn(oA1, o0);
                    return i3;
                case 10:
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(oA1);
                    o0 = "VPN service cannot protect socket after 20 tries";
                    ((api.F2.a) oA1).warn(o0);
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
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).v;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                        o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Request \'stop service internal\' received, revokeBySystem=";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$3(arg1);
                        o5 = ", current state info=";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.a) o2).info(o3);
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A;
                        o2 = ((api.com.adguard.android.service.vpn.b) o2).b();
                        o3 = api.com.adguard.android.service.vpn.b$b.Stopped;
                        if (o2 != o3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).z;
                        if (o2 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).w;
                        if (o2 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o1 = "VPN service has already been stopped, let\'s only post the actual state";
                        ((api.F2.a) oA1).info(o1);
                        oA1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).A;
                        o2 = api.com.adguard.android.service.vpn.b.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        ((api.p2.e) oA1).b(o2, o1);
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
                        oA1 = api.com.adguard.android.service.vpn.b$a.VpnRevokedBySystem;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        oA1 = api.com.adguard.android.service.vpn.b$a.Unknown;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).m(oA1);
                        oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                        o1 = "The VPN service is stopped";
                        ((api.F2.a) oA1).info(o1);
                        oA1 = api.m6.E.a;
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
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).v;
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
                        o1 = api.com.adguard.android.service.vpn.b.$allocate();
                        o2 = api.com.adguard.android.service.vpn.b$b.Stopped;
                        ((api.com.adguard.android.service.vpn.b) o1).$init(o2, arg1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).G(o1);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(o0);
                    return;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        o2 = api.com.adguard.android.service.vpn.b.$allocate();
                        o3 = api.com.adguard.android.service.vpn.b$b.Stopped;
                        ((api.com.adguard.android.service.vpn.b) o2).$init(o3, arg1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).G(o2);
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
                        o2 = api.com.adguard.android.service.vpn.b.$allocate();
                        o3 = api.com.adguard.android.service.vpn.b$b.Stopped;
                        ((api.com.adguard.android.service.vpn.b) o2).$init(o3, arg1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).G(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = caughtError;
                        o2 = api.com.adguard.android.service.vpn.b.$allocate();
                        o3 = api.com.adguard.android.service.vpn.b$b.Stopped;
                        ((api.com.adguard.android.service.vpn.b) o2).$init(o3, arg1);
                        ((api.com.adguard.android.service.vpn.LocalVpnService) self).G(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Ln1/g;)Landroid/os/ParcelFileDescriptor; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.net.VpnService$Builder.$allocate();
                    ((api.android.net.VpnService$Builder) o0).$init(self);
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).p();
                    o1 = ((api.s1.a) o1).i();
                    o0 = ((api.android.net.VpnService$Builder) o0).setSession(o1);
                    i1 = ((api.n1.g) arg1).o();
                    o0 = ((api.android.net.VpnService$Builder) o0).setMtu(i1);
                    o1 = "setMtu(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = api.n1.e.j(o0);
                    o0 = api.n1.e.k(o0);
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o0 = api.n1.e.c(o0, o1, arg1);
                    o0 = api.n1.e.d(o0, arg1);
                    o1 = ((api.n1.g) arg1).f();
                    o0 = api.n1.e.a(o0, o1);
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = api.n1.e.f(o1);
                    o0 = ((api.android.net.VpnService$Builder) o0).setConfigureIntent(o1);
                    o1 = "setConfigureIntent(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    iA1 = ((api.n1.g) arg1).e();
                    arg1 = api.n1.e.b(o0, iA1);
                    arg1 = ((api.android.net.VpnService$Builder) arg1).establish();
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                    if (arg1 == null) { block = 2; continue; }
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
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.a) o0).info(o1);
                    return arg1;
            }
        }
    }

    /** o()Lp2/e; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).n;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        ((api.V2.a) self).$parent$onCreate();
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).y();
        ((api.n1.l) o0).b(self);
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).q();
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).E;
        o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).F;
        ((api.n1.c) o0).c(o1, o2);
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).D;
        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
        o6 = api.com.adguard.android.service.vpn.LocalVpnService$b.$allocate();
        ((api.com.adguard.android.service.vpn.LocalVpnService$b) o6).$init(self);
        o2 = api.n1.a.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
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
                    ((api.com.adguard.android.service.vpn.LocalVpnService) self).C = i0;
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).y();
                    ((api.n1.l) o0).c(self);
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).q();
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).E;
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).F;
                    ((api.n1.c) o0).d(o1, o2);
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        ((api.V2.a) self).$parent$onDestroy();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o3 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
                    o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).D;
                    api.p2.e$a.b(o3, o4, i2, i1, o0);
                    return;
                case 3:
                    o3 = caughtError;
                    o4 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).o();
                    o5 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).D;
                    api.p2.e$a.b(o4, o5, i2, i1, o0);
                    throw (Throwable) o3;
            }
        }
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.V2.a) self).b(arg1);
                    i1 = 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).B();
                    o0 = ((api.p2.M) o0).getBackground();
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$c.$allocate();
                    ((api.com.adguard.android.service.vpn.LocalVpnService$c) o2).$init(self, arg1, arg2, arg3);
                    ((api.p2.O) o0).a(o2);
                    return i1;
            }
        }
    }

    /** p()Ls1/a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).m;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.a.class);
        return o0;
    }

    /** q()Ln1/c; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).t;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.n1.c.class);
        return o0;
    }

    /** r()LE/l; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).i;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E.l.class);
        return o0;
    }

    /** s()LF/x; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F.x.class);
        return o0;
    }

    /** t(Z)Ljava/io/File; */
    public static Object t(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    oA1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(oA1);
                    o1 = "PCAP file should not be written, do nothing";
                    ((api.F2.a) oA1).info(o1);
                    return o0;
                case 2:
                    try {
                        oA1 = api.java.io.File.$allocate();
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).u();
                        o1 = ((api.h.m) o1).a();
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
                    ((api.F2.a) o1).error(o2, oA1);
                case 5:
                    return o0;
            }
        }
    }

    /** u()Lh/m; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.h.m.class);
        return o0;
    }

    /** v()LN0/g; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).p;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.N0.g.class);
        return o0;
    }

    /** w()LS0/a; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S0.a.class);
        return o0;
    }

    /** x()LU0/a; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.a.class);
        return o0;
    }

    /** y()Ln1/l; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).s;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.n1.l.class);
        return o0;
    }

    /** z()LW0/d; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.LocalVpnService) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.W0.d.class);
        return o0;
    }
}
