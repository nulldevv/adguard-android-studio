package lowered.y1;

/** y1.h$c */
public final class h$c {
    public long e;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object i;
    /** Ly1/i; */
    public Object j;
    public String k;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object l;

    /** <init>(JLcom/adguard/corelibs/network/Protocol;Ly1/i;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        ((api.y1.h$c) self).e = arg1;
        ((api.y1.h$c) self).i = arg2;
        ((api.y1.h$c) self).j = arg3;
        ((api.y1.h$c) self).k = arg4;
        ((api.y1.h$c) self).l = arg5;
        iA1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y1.h$c) self).invoke();
        return o0;
    }

    /** invoke()Ljava/lang/String; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        long l0 = 0L;
        l0 = ((api.y1.h$c) self).e;
        o2 = ((api.y1.h$c) self).i;
        o3 = ((api.y1.h$c) self).j;
        o3 = ((api.y1.i) o3).b();
        o3 = ((api.com.adguard.corelibs.tcpip.ConnectionRequestResult) o3).getResultType();
        o4 = ((api.y1.h$c) self).j;
        o4 = ((api.y1.i) o4).a();
        o5 = ((api.y1.h$c) self).k;
        o6 = ((api.y1.h$c) self).l;
        o6 = api.g.d.b(o6);
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "\'Connect request\': id=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append(l0);
        o0 = " proto=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = " strategy=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = " reason=[";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o4);
        o0 = "] destAddress=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o5);
        o0 = " connectionInfo=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o6);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
