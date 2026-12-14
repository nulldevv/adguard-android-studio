package lowered.b8;

/** b8.a */
public abstract class a {
    /** [Lb8/c; */
    public Object[] e;
    public int i;
    public int j;
    /** Lb8/u; */
    public Object k;

    /** f()Lb8/c; */
    public abstract Object f();

    /** g(I)[Lb8/c; */
    public abstract Object[] g(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(Lb8/a;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.b8.a) arg1).i;
        return iA0;
    }

    /** d(Lb8/a;)[Lb8/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b8.a) arg1).e;
        return arg1;
    }

    /** e()Lb8/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.b8.a) self).e;
                        i1 = 2;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.b8.a) self).g(i1);
                        ((api.b8.a) self).e = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.b8.a) self).i;
                        i3 = java.lang.reflect.Array.getLength(o0);
                        if (i2 < i3) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = java.lang.reflect.Array.getLength(o0);
                        i2 = i2 * i1;
                        o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                        o1 = "copyOf(this, newSize)";
                        api.kotlin.jvm.internal.p.e(o0, o1);
                        o1 = o0;
                        o1 = bridge.Runtime.cast(o1, api.b8.c[].class);
                        ((api.b8.a) self).e = o1;
                        o0 = bridge.Runtime.cast(o0, api.b8.c[].class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.b8.a) self).j;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = ((Object[]) o0)[i1];
                        if (o2 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.b8.a) self).f();
                        ((Object[]) o0)[i1] = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i1 = i1 + 1;
                        i3 = java.lang.reflect.Array.getLength(o0);
                        if (i1 < i3) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o3 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>";
                        api.kotlin.jvm.internal.p.d(o2, o3);
                        i3 = ((api.b8.c) o2).a(self);
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        ((api.b8.a) self).j = i1;
                        i0 = ((api.b8.a) self).i;
                        i1 = 1;
                        i0 = i0 + i1;
                        ((api.b8.a) self).i = i0;
                        o0 = ((api.b8.a) self).k;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.b8.u) o0).W(i1);
                case 15:
                    return o2;
                case 16:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Lb8/c;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.b8.a) self).i;
                        i1 = -1;
                        i0 = i0 + i1;
                        ((api.b8.a) self).i = i0;
                        o2 = ((api.b8.a) self).k;
                        i3 = 0;
                        o3 = null;
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.b8.a) self).j = i3;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>";
                        api.kotlin.jvm.internal.p.d(arg1, o0);
                        arg1 = ((api.b8.c) arg1).b(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                case 6:
                    if (i3 >= i0) { block = 10; continue; }
                case 7:
                    o4 = ((Object[]) arg1)[i3];
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    o5 = api.m6.o.e;
                    o5 = api.m6.E.a;
                    o5 = api.m6.o.a(o5);
                    ((api.r6.d) o4).resumeWith(o5);
                case 9:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 10:
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.b8.u) o2).W(i1);
                case 12:
                    return;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.b8.a) self).i;
        return i0;
    }

    /** j()[Lb8/c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b8.a) self).e;
        return o0;
    }
}
