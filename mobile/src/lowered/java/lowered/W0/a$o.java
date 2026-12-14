package lowered.W0;

/** W0.a$o */
public final class a$o {
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object e;
    public long i;
    public long j;
    /** LW0/g; */
    public Object k;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object l;

    /** <init>(Lcom/adguard/corelibs/network/Protocol;JJLW0/g;Lcom/adguard/corelibs/proxy/ConnectionInfo;)V */
    public static void initialize(Object self, Object arg1, long arg2, long arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.W0.a$o) self).e = arg1;
        ((api.W0.a$o) self).i = arg2;
        ((api.W0.a$o) self).j = arg3;
        ((api.W0.a$o) self).k = arg4;
        ((api.W0.a$o) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W0.a$o) self).invoke();
        return o0;
    }

    /** invoke()Ljava/lang/String; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i6 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = ((api.W0.a$o) self).e;
        l1 = ((api.W0.a$o) self).i;
        l3 = ((api.W0.a$o) self).j;
        o5 = ((api.W0.a$o) self).k;
        o5 = ((api.W0.g) o5).a();
        o6 = ((api.W0.a$o) self).k;
        i6 = ((api.W0.g) o6).c();
        o7 = ((api.W0.a$o) self).k;
        o7 = ((api.W0.g) o7).b();
        o8 = ((api.W0.a$o) self).l;
        o8 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o8).getDstAddress();
        o9 = ((api.W0.a$o) self).l;
        o9 = api.g.d.b(o9);
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "\'New connection\': protocol=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append$2(o0);
        o0 = " sessionId=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l1);
        o0 = " connectionId=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l3);
        o0 = " strategy=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = " throughOutboundProxy=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i6);
        o0 = " reason=[";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o7);
        o0 = "] destination=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o8);
        o0 = " connectionInfo=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o9);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
