package lowered.X4;

/** KeysetManager.java (X4.o) */
public final class KeysetManager {
    /** Lk5/I$b; */
    public Object a;

    /** <init>(Lk5/I$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.X4.KeysetManager) self).a = arg1;
        return;
    }

    /** i()LX4/o; */
    public static Object i() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X4.KeysetManager.$allocate();
        o1 = api.k5.Keyset.e0();
        ((api.X4.KeysetManager) o0).$init(o1);
        return o0;
    }

    /** j(LX4/n;)LX4/o; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X4.KeysetManager.$allocate();
        arg1 = ((api.X4.KeysetHandle) arg1).h();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).U();
        arg1 = bridge.Runtime.cast(arg1, api.k5.Keyset$b.class);
        ((api.X4.KeysetManager) o0).$init(arg1);
        return o0;
    }

    /** a(LX4/l;)LX4/o; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.X4.KeyTemplate) arg1).b();
                        i0 = 0;
                        o0 = null;
                        ((api.X4.KeysetManager) self).b(arg1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return self;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lk5/G;Z)I */
    public static int b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.X4.KeysetManager) self).f(arg1);
                        o0 = ((api.X4.KeysetManager) self).a;
                        ((api.k5.Keyset$b) o0).y(arg1);
                        if (arg2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA2 = ((api.X4.KeysetManager) self).a;
                        i0 = ((api.k5.Keyset$c) arg1).b0();
                        ((api.k5.Keyset$b) oA2).C(i0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.k5.Keyset$c) arg1).b0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lk5/E;Lk5/O;)Lk5/I$c; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.X4.KeysetManager) self).g();
                        o1 = api.k5.OutputPrefixType.UNKNOWN_PREFIX;
                        if (arg2 == o1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.k5.Keyset$c.f0();
                        arg1 = ((api.k5.Keyset$c$a) o1).y(arg1);
                        arg1 = ((api.k5.Keyset$c$a) arg1).z(i0);
                        o0 = api.k5.KeyStatusType.ENABLED;
                        arg1 = ((api.k5.Keyset$c$a) arg1).B(o0);
                        arg1 = ((api.k5.Keyset$c$a) arg1).A(arg2);
                        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
                        arg1 = bridge.Runtime.cast(arg1, api.k5.Keyset$c.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        arg2 = "unknown output prefix type";
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()LX4/n; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X4.KeysetManager) self).a;
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o0).n();
                        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
                        o0 = api.X4.KeysetHandle.e(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(I)Z */
    public static int e(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X4.KeysetManager) self).a;
                        o0 = ((api.k5.Keyset$b) o0).B();
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.k5.Keyset$c.class);
                        i1 = ((api.k5.Keyset$c) o1).b0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i1 != arg1) { block = 2; continue; }
                case 5:
                    bridge.Runtime.unlock(self);
                    arg1 = 1;
                    return arg1;
                case 6:
                    oA1 = caughtError;
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(self);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** f(Lk5/G;)Lk5/I$c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.X4.Registry.k(arg1);
                        arg1 = ((api.k5.KeyTemplate) arg1).a0();
                        arg1 = ((api.X4.KeysetManager) self).c(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = api.f5.Util.c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.X4.KeysetManager) self).e(i0);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = api.f5.Util.c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(I)LX4/o; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.X4.KeysetManager) self).a;
                        i1 = ((api.k5.Keyset$b) o1).A();
                        if (i0 >= i1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.X4.KeysetManager) self).a;
                        o1 = ((api.k5.Keyset$b) o1).z(i0);
                        i2 = ((api.k5.Keyset$c) o1).b0();
                        if (i2 != arg1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.k5.Keyset$c) o1).d0();
                        o1 = api.k5.KeyStatusType.ENABLED;
                        i0 = ((api.java.lang.Object) o0).$equals(o1);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.X4.KeysetManager) self).a;
                        ((api.k5.Keyset$b) o0).C(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return self;
                case 6:
                    oA1 = caughtError;
                    block = 10; continue;
                case 7:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "cannot set key as primary because it\'s not enabled: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.security.GeneralSecurityException) o0).$init(oA1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i0 = i0 + 1;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "key not found: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.security.GeneralSecurityException) o0).$init(oA1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
