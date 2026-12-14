package lowered.W0;

/** W0.a$e */
public final class a$e {
    /** LW0/f; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionClosedEvent; */
    public Object i;

    /** <init>(LW0/f;Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.W0.a$e) self).e = arg1;
        ((api.W0.a$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W0.a$e) self).invoke();
        return o0;
    }

    /** invoke()Ljava/lang/String; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o12 = null, o13 = null, o14 = null;
        int i7 = 0, i12 = 0;
        long l1 = 0L, l3 = 0L, l8 = 0L, l10 = 0L;
        o0 = ((api.W0.a$e) self).e;
        o0 = ((api.W0.f) o0).f();
        o1 = ((api.W0.a$e) self).i;
        l1 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) o1).id;
        o3 = ((api.W0.a$e) self).e;
        l3 = ((api.W0.f) o3).c();
        o5 = ((api.W0.a$e) self).e;
        o5 = ((api.W0.f) o5).e();
        o6 = ((api.W0.a$e) self).e;
        o6 = ((api.W0.f) o6).d();
        o6 = api.g.d.a(o6);
        o7 = ((api.W0.a$e) self).i;
        l8 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) o7).bytesSent;
        l10 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) o7).bytesReceived;
        o7 = ((api.W0.a$e) self).e;
        i7 = ((api.W0.f) o7).h();
        o12 = ((api.W0.a$e) self).e;
        i12 = ((api.W0.f) o12).g();
        o13 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o13).$init();
        o14 = "\'Connection closed\': protocol=";
        ((api.java.lang.StringBuilder) o13).append(o14);
        ((api.java.lang.StringBuilder) o13).append$2(o0);
        o0 = " sessionId=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l1);
        o0 = " connectionId=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l3);
        o0 = " action=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o5);
        o0 = " packageName=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o6);
        o0 = " sent=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l8);
        o0 = " received=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l10);
        o0 = " requestsStarted=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i7);
        o0 = " requestsProcessed=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i12);
        o0 = ((api.java.lang.StringBuilder) o13).$toString();
        return o0;
    }
}
