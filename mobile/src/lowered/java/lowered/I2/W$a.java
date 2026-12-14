package lowered.I2;

/** I2.W$a */
public final class W$a {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "onNetworkActivityUpdatedEvent(Lcom/adguard/android/management/firewall/FirewallManager$NetworkActivityEventsUpdatedEvent;)V";
        i6 = 0;
        o6 = null;
        i1 = 1;
        o3 = api.I2.W.class;
        o4 = "onNetworkActivityUpdatedEvent";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.n) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** b(LH/x$c;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.I2.W.class);
        api.I2.W.l(o0, arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.H.x$c.class);
        ((api.I2.W$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
