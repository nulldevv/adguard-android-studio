package lowered.C0;

/** OrbotSupporter.kt (C0.b) */
public final class OrbotSupporter {
    /** LC0/b$a; */
    public static Object d;
    /** LF2/a; */
    public static Object e;
    public static String f;
    /** Landroid/content/Context; */
    public Object context;
    /** Lp2/e; */
    public Object bus;
    /** LC0/b$c; */
    public Object orbotState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.C0.OrbotSupporter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C0.OrbotSupporter$a) o0).$init(o1);
        api.C0.OrbotSupporter.d = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.C0.OrbotSupporter.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.C0.OrbotSupporter.e = o0;
        o0 = "STARTS_DISABLED";
        api.C0.OrbotSupporter.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;)V */
    public static void initialize(Object self, Object context, Object bus) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.C0.OrbotSupporter) self).context = context;
        ((api.C0.OrbotSupporter) self).bus = bus;
        bus = api.C0.OrbotSupporter$c.Started;
        ((api.C0.OrbotSupporter) self).orbotState = bus;
        bus = api.android.content.IntentFilter.$allocate();
        o0 = "org.torproject.android.intent.action.STATUS";
        ((api.android.content.IntentFilter) bus).$init(o0);
        i0 = 1;
        api.B2.ReceiverExtensions.a(context, self, bus, i0);
        context = api.C0.OrbotSupporter.e;
        bus = "OrbotSupporter is initialized";
        ((api.F2.AsyncLoggerDecorator) context).info(bus);
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.C0.OrbotSupporter.f;
        return o0;
    }

    /** b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        arg2 = api.C0.OrbotSupporter.e;
        arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
        ((api.F2.AsyncLoggerDecorator) arg2).debug(arg3);
        return arg1;
    }

    /** c(LC0/b$c;)V */
    public static void setOrbotState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.C0.OrbotSupporter) self).orbotState = arg1;
        o0 = ((api.C0.OrbotSupporter) self).bus;
        o1 = api.C0.OrbotSupporter$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.p2.Bus) o0).b(o1, arg1);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.C0.OrbotSupporter) self).context;
        o1 = api.android.content.Intent.$allocate();
        o2 = "org.torproject.android.intent.action.START";
        ((api.android.content.Intent) o1).$init(o2);
        o2 = "org.torproject.android";
        o1 = ((api.android.content.Intent) o1).setPackage(o2);
        o2 = ((api.C0.OrbotSupporter) self).context;
        o2 = ((api.android.content.Context) o2).getPackageName();
        o3 = "org.torproject.android.intent.extra.PACKAGE_NAME";
        o1 = ((api.android.content.Intent) o1).putExtra(o3, o2);
        ((api.android.content.Context) o0).sendBroadcast(o1);
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context == null) { block = 16; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    context = api.C0.OrbotSupporter.e;
                    o0 = "Start handling intent...";
                    ((api.F2.AsyncLoggerDecorator) context).info(o0);
                    o0 = api.C0.OrbotSupporter$h.e;
                    o1 = api.C0.OrbotSupporter$i.e;
                    o0 = ((api.C0.OrbotSupporter) self).b(arg2, o0, o1);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o0 = api.C0.OrbotSupporter$j.e;
                    o1 = api.C0.OrbotSupporter$k.e;
                    o0 = ((api.C0.OrbotSupporter) self).b(arg2, o0, o1);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    o0 = api.C0.OrbotSupporter$d.e;
                    o1 = api.C0.OrbotSupporter$e.e;
                    o0 = ((api.C0.OrbotSupporter) self).b(arg2, o0, o1);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o0 = api.C0.OrbotSupporter$f.e;
                    o1 = api.C0.OrbotSupporter$g.e;
                    o0 = ((api.C0.OrbotSupporter) self).b(arg2, o0, o1);
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Integer.class);
                    o0 = api.C0.OrbotSupporter$l.e;
                    o1 = api.C0.OrbotSupporter$m.e;
                    arg2 = ((api.C0.OrbotSupporter) self).b(arg2, o0, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    o0 = api.C0.OrbotSupporter$b.class;
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i1 = ((api.java.lang.Integer) o4).intValue();
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    o8 = ((api.C0.OrbotSupporter) self).bus;
                    o9 = api.C0.OrbotSupporter$b.$allocate();
                    o2 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o9;
                    ((api.C0.OrbotSupporter$b) o1).$init(o2, o3, o4, i5, i6, o7);
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) o8).b(o0, o9);
                    block = 13; continue;
                case 7:
                    if (o7 == null) { block = 11; continue; }
                case 8:
                    if (o8 == null) { block = 11; continue; }
                case 9:
                    i1 = ((api.java.lang.Integer) o8).intValue();
                    if (i1 <= 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.C0.OrbotSupporter) self).bus;
                    o2 = api.C0.OrbotSupporter$b.$allocate();
                    o6 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
                    i10 = 8;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o2;
                    ((api.C0.OrbotSupporter$b) o5).$init(o6, o7, o8, i9, i10, o11);
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) o1).b(o0, o2);
                    block = 13; continue;
                case 11:
                    o1 = api.C0.OrbotSupporter$c.Unavailable;
                    o1 = ((api.C0.OrbotSupporter$c) o1).getStatus();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o1);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.C0.OrbotSupporter) self).bus;
                    o2 = api.C0.OrbotSupporter$b.$allocate();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    ((api.C0.OrbotSupporter$b) o2).$init(o4, o4, o4, i3);
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) o1).b(o0, o2);
                case 13:
                    o0 = api.C0.OrbotSupporter$c.Companion;
                    o0 = ((api.C0.OrbotSupporter$c$a) o0).a(arg2);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.C0.OrbotSupporter) self).setOrbotState(o0);
                    block = 16; continue;
                case 15:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Status is not valid: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.AsyncLoggerDecorator) context).debug(arg2);
                case 16:
                    return;
            }
        }
    }
}
