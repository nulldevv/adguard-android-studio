package lowered.y4;

/** y4.m */
public final class m {
    /** Ly4/n; */
    public Object a;
    /** Lt7/a; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** Ljava/util/Stack; */
    public Object d;

    /** <init>(Ly4/n;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "policy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "processEmptyStack";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y4.m) self).a = arg1;
        ((api.y4.m) self).b = arg2;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.y4.m) self).c = arg1;
        arg1 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) arg1).$init();
        ((api.y4.m) self).d = arg1;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y4.m) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.y4.m) self).d;
                        i1 = ((api.java.util.AbstractCollection) o1).size();
                        i2 = 2;
                        if (i1 >= i2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.y4.m) self).b;
                        ((api.t7.a) o1).invoke();
                        i1 = 0;
                        o1 = null;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y4.m) self).d;
                        ((api.java.util.Stack) o1).pop();
                        o1 = ((api.y4.m) self).d;
                        o1 = ((api.java.util.Stack) o1).pop();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y4.m) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.y4.m) self).d;
                        ((api.java.util.AbstractCollection) o1).clear();
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y4.m) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.y4.m) self).a;
                        o2 = api.y4.m$a.a;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i1 = ((int[]) o2)[i1];
                        i2 = 1;
                        if (i1 == i2) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = 2;
                        if (i1 == i2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y4.m) self).d;
                        o2 = api.java.lang.Integer.valueOf(arg1);
                        i1 = ((api.java.util.AbstractCollection) o1).contains(o2);
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.y4.m) self).d;
                        oA1 = api.java.lang.Integer.valueOf(arg1);
                        ((api.java.util.Stack) o1).push(oA1);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.y4.m) self).d;
                        i1 = ((api.java.util.AbstractCollection) o1).isEmpty();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        oA1 = ((api.y4.m) self).b;
                        ((api.t7.a) oA1).invoke();
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.y4.m) self).d;
                        o1 = ((api.java.util.Stack) o1).peek();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                        if (o1 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i1 = ((api.java.lang.Integer) o1).intValue();
                        if (i1 == arg1) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.y4.m) self).d;
                        ((api.java.util.Stack) o1).pop();
                        o1 = ((api.y4.m) self).d;
                        i1 = ((api.java.util.Stack) o1).empty();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        oA1 = ((api.y4.m) self).b;
                        ((api.t7.a) oA1).invoke();
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.y4.m) self).d;
                        oA1 = api.java.lang.Integer.valueOf(arg1);
                        ((api.java.util.Stack) o1).push(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o0);
                    return;
                case 17:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
