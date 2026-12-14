package lowered.I0;

/** I0.b */
public final class b {
    /** LI0/b$a; */
    public static Object d;
    /** LC3/a; */
    public static Object e;
    public static String f;
    /** Landroid/content/Context; */
    public Object a;
    /** Lm3/e; */
    public Object b;
    /** LI0/b$c; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.I0.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I0.b$a) o0).$init(o1);
        api.I0.b.d = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.I0.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.I0.b.e = o0;
        o0 = "STARTS_DISABLED";
        api.I0.b.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.I0.b) self).a = arg1;
        ((api.I0.b) self).b = arg2;
        arg2 = api.I0.b$c.Started;
        ((api.I0.b) self).c = arg2;
        arg2 = api.android.content.IntentFilter.$allocate();
        o0 = "org.torproject.android.intent.action.STATUS";
        ((api.android.content.IntentFilter) arg2).$init(o0);
        i0 = 1;
        api.y3.i.a(arg1, self, arg2, i0);
        arg1 = api.I0.b.e;
        arg2 = "OrbotSupporter is initialized";
        ((api.C3.a) arg1).info(arg2);
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.I0.b.f;
        return o0;
    }

    /** b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        arg2 = api.I0.b.e;
        arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
        ((api.C3.a) arg2).debug(arg3);
        return arg1;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.T3.c.a;
        o1 = ((api.I0.b) self).a;
        o2 = "org.torproject.android";
        i0 = ((api.T3.c) o0).j(o1, o2);
        return i0;
    }

    /** d(LI0/b$c;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.I0.b) self).c = arg1;
        o0 = ((api.I0.b) self).b;
        o1 = api.I0.b$c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.m3.e) o0).a(o1, arg1);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.I0.b) self).a;
        o1 = api.android.content.Intent.$allocate();
        o2 = "org.torproject.android.intent.action.START";
        ((api.android.content.Intent) o1).$init(o2);
        o2 = "org.torproject.android";
        o1 = ((api.android.content.Intent) o1).setPackage(o2);
        o2 = ((api.I0.b) self).a;
        o2 = ((api.android.content.Context) o2).getPackageName();
        o3 = "org.torproject.android.intent.extra.PACKAGE_NAME";
        o1 = ((api.android.content.Intent) o1).putExtra$2(o3, o2);
        ((api.android.content.Context) o0).sendBroadcast(o1);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "org.fdroid.fdroid";
                case 1:
                    try {
                        o1 = api.T3.c.a;
                        o2 = ((api.I0.b) self).a;
                        i1 = ((api.T3.c) o1).j(o2, o0);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.g5.k.a;
                        o3 = ((api.I0.b) self).a;
                        o4 = "org.torproject.android";
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i5 = 0;
                        o5 = null;
                        api.g5.k.D(o2, o3, o4, o5, i6, o7);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.g5.k.a;
                        o2 = api.android.content.Intent.$allocate();
                        o3 = "android.intent.action.VIEW";
                        ((api.android.content.Intent) o2).$init(o3);
                        o3 = "https://f-droid.org/repository/browse/?fdid=org.torproject.android";
                        o3 = api.android.net.Uri.parse(o3);
                        o2 = ((api.android.content.Intent) o2).setData(o3);
                        o0 = ((api.android.content.Intent) o2).setPackage(o0);
                        o2 = "setPackage(...)";
                        api.kotlin.jvm.internal.p.f(o0, o2);
                        o2 = ((api.I0.b) self).a;
                        o0 = ((api.g5.k) o1).a(o0, o2);
                        o1 = ((api.I0.b) self).a;
                        ((api.android.content.Context) o1).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    o1 = api.I0.b.e;
                    o2 = "Failed to open market app to install Orbot with";
                    ((api.C3.a) o1).warn(o2, o0);
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 16; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    arg1 = api.I0.b.e;
                    o0 = "Start handling intent...";
                    ((api.C3.a) arg1).info(o0);
                    o0 = api.I0.b$h.e;
                    o1 = api.I0.b$i.e;
                    o0 = ((api.I0.b) self).b(arg2, o0, o1);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o0 = api.I0.b$j.e;
                    o1 = api.I0.b$k.e;
                    o0 = ((api.I0.b) self).b(arg2, o0, o1);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    o0 = api.I0.b$d.e;
                    o1 = api.I0.b$e.e;
                    o0 = ((api.I0.b) self).b(arg2, o0, o1);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o0 = api.I0.b$f.e;
                    o1 = api.I0.b$g.e;
                    o0 = ((api.I0.b) self).b(arg2, o0, o1);
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Integer.class);
                    o0 = api.I0.b$l.e;
                    o1 = api.I0.b$m.e;
                    arg2 = ((api.I0.b) self).b(arg2, o0, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    o0 = api.I0.b$b.class;
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i1 = ((api.java.lang.Integer) o4).intValue();
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    o8 = ((api.I0.b) self).b;
                    o9 = api.I0.b$b.$allocate();
                    o2 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o9;
                    ((api.I0.b$b) o1).$init(o2, o3, o4, i5, i6, o7);
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) o8).a(o0, o9);
                    block = 13; continue;
                case 7:
                    if (o7 == null) { block = 11; continue; }
                case 8:
                    if (o8 == null) { block = 11; continue; }
                case 9:
                    i1 = ((api.java.lang.Integer) o8).intValue();
                    if (i1 <= 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.I0.b) self).b;
                    o2 = api.I0.b$b.$allocate();
                    o6 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
                    i10 = 8;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o2;
                    ((api.I0.b$b) o5).$init(o6, o7, o8, i9, i10, o11);
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) o1).a(o0, o2);
                    block = 13; continue;
                case 11:
                    o1 = api.I0.b$c.Unavailable;
                    o1 = ((api.I0.b$c) o1).getStatus();
                    i1 = api.kotlin.jvm.internal.p.b(arg2, o1);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.I0.b) self).b;
                    o2 = api.I0.b$b.$allocate();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    ((api.I0.b$b) o2).$init(o4, o4, o4, i3);
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) o1).a(o0, o2);
                case 13:
                    o0 = api.I0.b$c.Companion;
                    o0 = ((api.I0.b$c$a) o0).a(arg2);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.I0.b) self).d(o0);
                    block = 16; continue;
                case 15:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Status is not valid: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.a) arg1).debug(arg2);
                case 16:
                    return;
            }
        }
    }
}
