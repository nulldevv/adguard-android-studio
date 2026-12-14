package lowered.E;

/** E.h$i$w */
public final class h$i$w {
    /** LE/h$i$w; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.E.h$i$w.$allocate();
        ((api.E.h$i$w) o0).$init();
        api.E.h$i$w.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lf3/a;)Ljava/net/InetSocketAddress; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "addressView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "host";
                    o0 = ((api.f3.a) arg1).o(o0);
                    o1 = "address";
                    o1 = ((api.f3.a) arg1).o(o1);
                    o2 = "port";
                    arg1 = ((api.f3.a) arg1).b(o2);
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i3 = api.V7.o.y(o0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = api.java.net.InetSocketAddress.$allocate();
                    ((api.java.net.InetSocketAddress) o2).$init(o0, iA1);
                    block = 10; continue;
                case 5:
                    if (o1 == null) { block = 10; continue; }
                case 6:
                    i0 = api.V7.o.y(o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    try {
                        o0 = api.java.net.InetSocketAddress.$allocate();
                        o1 = api.java.net.InetAddress.getByName(o1);
                        ((api.java.net.InetSocketAddress) o0).$init$2(o1, iA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    o2 = o0;
                case 10:
                    return o2;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.a.class);
        arg1 = ((api.E.h$i$w) self).a(arg1);
        return arg1;
    }
}
