package lowered.u9;

/** ExtendedResolver.java (u9.y$a) */
public final class ExtendedResolver$a {
    /** [Lu9/y0; */
    public Object[] a;
    /** [I */
    public int[] b;
    /** [Ljava/lang/Object; */
    public Object[] c;
    public int d;
    public int e;
    public boolean f;
    /** Lu9/X; */
    public Object g;
    /** Lu9/X; */
    public Object h;
    /** Ljava/lang/Throwable; */
    public Object i;
    /** Lu9/A0; */
    public Object j;

    /** <init>(Lu9/y;Lu9/X;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.u9.ExtendedResolver.e(arg1);
                    i1 = ((api.java.util.List) o0).size();
                    o1 = new api.u9.Resolver[i1];
                    o0 = ((api.java.util.List) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.u9.Resolver[].class);
                    o0 = bridge.Runtime.cast(o0, api.u9.Resolver[].class);
                    ((api.u9.ExtendedResolver$a) self).a = o0;
                    i0 = api.u9.ExtendedResolver.f(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.u9.ExtendedResolver$a) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = api.u9.ExtendedResolver.h(arg1);
                    i1 = i1 % i0;
                    i2 = api.u9.ExtendedResolver.g(arg1);
                    if (i2 <= i0) { block = 3; continue; }
                case 2:
                    api.u9.ExtendedResolver.i(arg1, i0);
                case 3:
                    if (i1 <= 0) { block = 8; continue; }
                case 4:
                    o2 = new api.u9.Resolver[i0];
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i0) { block = 7; continue; }
                case 6:
                    i4 = i3 + i1;
                    i4 = i4 % i0;
                    o5 = ((api.u9.ExtendedResolver$a) self).a;
                    o4 = ((Object[]) o5)[i4];
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    ((api.u9.ExtendedResolver$a) self).a = o2;
                case 8:
                    o0 = ((api.u9.ExtendedResolver$a) self).a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new int[i1];
                    ((api.u9.ExtendedResolver$a) self).b = o1;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new api.java.lang.Object[i0];
                    ((api.u9.ExtendedResolver$a) self).c = o0;
                    iA1 = api.u9.ExtendedResolver.j(arg1);
                    ((api.u9.ExtendedResolver$a) self).d = iA1;
                    ((api.u9.ExtendedResolver$a) self).g = arg2;
                    return;
            }
        }
    }

    /** a(Ljava/lang/Object;Lu9/X;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "verbose";
                    iA1 = api.u9.Options.a(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.System.err;
                    o0 = "ExtendedResolver: received message";
                    ((api.java.io.PrintStream) arg1).println(o0);
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        iA1 = ((api.u9.ExtendedResolver$a) self).f;
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.u9.ExtendedResolver$a) self).h = arg2;
                        iA1 = 1;
                        ((api.u9.ExtendedResolver$a) self).f = iA1;
                        arg1 = ((api.u9.ExtendedResolver$a) self).j;
                        if (arg1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.lang.Object) self).$notifyAll();
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    ((api.u9.ResolverListener) arg1).a(self, arg2);
                    return;
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/Exception;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "verbose";
                    i0 = api.u9.Options.a(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.err;
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "ExtendedResolver: got ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.u9.ExtendedResolver$a) self).e;
                        i1 = 1;
                        i0 = i0 - i1;
                        ((api.u9.ExtendedResolver$a) self).e = i0;
                        i0 = ((api.u9.ExtendedResolver$a) self).f;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i0 = 0;
                        o0 = null;
                        i2 = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.u9.ExtendedResolver$a) self).c;
                        i4 = java.lang.reflect.Array.getLength(o3);
                        if (i2 >= i4) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o4 = ((Object[]) o3)[i2];
                        if (o4 != arg1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i2 = i2 + 1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        iA1 = java.lang.reflect.Array.getLength(o3);
                        if (i2 != iA1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.u9.ExtendedResolver$a) self).b;
                        iA1 = ((int[]) arg1)[i2];
                        if (iA1 != i1) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o3 = ((api.u9.ExtendedResolver$a) self).a;
                        i3 = java.lang.reflect.Array.getLength(o3);
                        i3 = i3 - i1;
                        if (i2 >= i3) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        i0 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        i3 = (arg2 instanceof api.java.io.InterruptedIOException ? 1 : 0);
                        if (i3 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        i3 = ((api.u9.ExtendedResolver$a) self).d;
                        if (iA1 >= i3) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        ((api.u9.ExtendedResolver$a) self).c(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        arg1 = ((api.u9.ExtendedResolver$a) self).i;
                        if (arg1 != null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        ((api.u9.ExtendedResolver$a) self).i = arg2;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        iA1 = (arg2 instanceof api.java.net.SocketException ? 1 : 0);
                        if (iA1 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        arg1 = ((api.u9.ExtendedResolver$a) self).i;
                        if (arg1 == null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        iA1 = (arg1 instanceof api.java.io.InterruptedIOException ? 1 : 0);
                        if (iA1 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        ((api.u9.ExtendedResolver$a) self).i = arg2;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        ((api.u9.ExtendedResolver$a) self).i = arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        iA1 = ((api.u9.ExtendedResolver$a) self).f;
                        if (iA1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    try {
                        if (i0 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 29:
                    try {
                        i2 = i2 + i1;
                        ((api.u9.ExtendedResolver$a) self).c(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 30:
                    try {
                        iA1 = ((api.u9.ExtendedResolver$a) self).f;
                        if (iA1 == 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 31:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 32:
                    try {
                        iA1 = ((api.u9.ExtendedResolver$a) self).e;
                        if (iA1 != 0) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 33:
                    try {
                        ((api.u9.ExtendedResolver$a) self).f = i1;
                        arg1 = ((api.u9.ExtendedResolver$a) self).j;
                        if (arg1 != null) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 34:
                    try {
                        ((api.java.lang.Object) self).$notifyAll();
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 35:
                    try {
                        iA1 = ((api.u9.ExtendedResolver$a) self).f;
                        if (iA1 != 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 36:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 37:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 38:
                    arg1 = ((api.u9.ExtendedResolver$a) self).i;
                    iA1 = (arg1 instanceof api.java.lang.Exception ? 1 : 0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = ((api.u9.ExtendedResolver$a) self).i;
                    arg2 = ((api.java.lang.Throwable) arg2).getMessage();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    ((api.u9.ExtendedResolver$a) self).i = arg1;
                case 40:
                    arg1 = ((api.u9.ExtendedResolver$a) self).j;
                    arg2 = ((api.u9.ExtendedResolver$a) self).i;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Exception.class);
                    ((api.u9.ResolverListener) arg1).b(self, arg2);
                    return;
                case 41:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 42:
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.ExtendedResolver$a) self).b;
                    i1 = ((int[]) o0)[arg1];
                    i2 = 1;
                    i1 = i1 + i2;
                    ((int[]) o0)[arg1] = i1;
                    i0 = ((api.u9.ExtendedResolver$a) self).e;
                    i0 = i0 + i2;
                    ((api.u9.ExtendedResolver$a) self).e = i0;
                case 1:
                    try {
                        o0 = ((api.u9.ExtendedResolver$a) self).c;
                        o1 = ((api.u9.ExtendedResolver$a) self).a;
                        o1 = ((Object[]) o1)[arg1];
                        o3 = ((api.u9.ExtendedResolver$a) self).g;
                        o1 = ((api.u9.Resolver) o1).b(o3, self);
                        ((Object[]) o0)[arg1] = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 8; continue;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.lock(self);
                case 4:
                    try {
                        ((api.u9.ExtendedResolver$a) self).i = oA1;
                        ((api.u9.ExtendedResolver$a) self).f = i2;
                        oA1 = ((api.u9.ExtendedResolver$a) self).j;
                        if (oA1 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.lang.Object) self).$notifyAll();
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    throw (Throwable) oA1;
            }
        }
    }

    /** d()Lu9/X; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.u9.ExtendedResolver$a) self).b;
                        i2 = ((int[]) o1)[i0];
                        i2 = i2 + 1;
                        ((int[]) o1)[i0] = i2;
                        i1 = ((api.u9.ExtendedResolver$a) self).e;
                        i1 = i1 + 1;
                        ((api.u9.ExtendedResolver$a) self).e = i1;
                        o1 = ((api.u9.ExtendedResolver$a) self).c;
                        o2 = api.java.lang.Object.$allocate();
                        ((api.java.lang.Object) o2).$init();
                        ((Object[]) o1)[i0] = o2;
                        o1 = ((api.u9.ExtendedResolver$a) self).a;
                        o1 = ((Object[]) o1)[i0];
                        o2 = ((api.u9.ExtendedResolver$a) self).g;
                        o0 = ((api.u9.Resolver) o1).d(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.u9.ExtendedResolver$a) self).c;
                    o0 = ((Object[]) o2)[i0];
                    ((api.u9.ExtendedResolver$a) self).b(o0, o1);
                    bridge.Runtime.lock(self);
                case 4:
                    try {
                        i0 = ((api.u9.ExtendedResolver$a) self).f;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    try {
                        ((api.java.lang.Object) self).$wait();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 4; continue;
                case 8:
                    o0 = caughtError;
                    block = 19; continue;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    o0 = ((api.u9.ExtendedResolver$a) self).h;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = ((api.u9.ExtendedResolver$a) self).i;
                    i1 = (o0 instanceof api.java.io.IOException ? 1 : 0);
                    if (i1 != 0) { block = 18; continue; }
                case 13:
                    i1 = (o0 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (i1 != 0) { block = 17; continue; }
                case 14:
                    i1 = (o0 instanceof api.java.lang.Error ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Error.class);
                    throw (Throwable) o0;
                case 16:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "ExtendedResolver failure";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.RuntimeException.class);
                    throw (Throwable) o0;
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.java.io.IOException.class);
                    throw (Throwable) o0;
                case 19:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lu9/A0;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.u9.ExtendedResolver$a) self).j = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.u9.ExtendedResolver$a) self).c(iA1);
        return;
    }
}
