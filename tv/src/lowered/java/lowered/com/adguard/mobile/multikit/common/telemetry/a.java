package lowered.com.adguard.mobile.multikit.common.telemetry;

/** com.adguard.mobile.multikit.common.telemetry.a */
public final class a {
    /** Lm6/g; */
    public Object a;
    /** LM2/j; */
    public Object b;
    /** Ljava/util/ArrayList; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.a$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.telemetry.a$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.telemetry.a) self).a = o0;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.a$a.e;
        ((api.com.adguard.mobile.multikit.common.telemetry.a) self).b = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.mobile.multikit.common.telemetry.a) self).c = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.mobile.multikit.common.telemetry.a) self).d = o0;
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/telemetry/a;Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.telemetry.a) arg1).e(arg2);
        return;
    }

    /** b()Lp2/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).a;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).b;
                        o1 = ((api.M2.j) o1).getTitle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).c;
        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).b();
        o6 = api.com.adguard.mobile.multikit.common.telemetry.a$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.telemetry.a$c) o6).$init(self);
        o2 = api.com.adguard.mobile.multikit.common.telemetry.a$b.class;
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

    /** e(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.telemetry.a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.com.adguard.mobile.multikit.common.telemetry.a$b) arg1).a();
                        ((api.com.adguard.mobile.multikit.common.telemetry.a) self).b = arg1;
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
