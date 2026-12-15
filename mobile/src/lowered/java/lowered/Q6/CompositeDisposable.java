package lowered.Q6;

/** CompositeDisposable.java (Q6.a) */
public final class CompositeDisposable {
    /** LZ6/c; */
    public Object e;
    public volatile boolean i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LQ6/b;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "disposable is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    i0 = ((api.Q6.CompositeDisposable) self).i;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.Q6.CompositeDisposable) self).i;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.Q6.CompositeDisposable) self).e;
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        iA1 = ((api.Z6.OpenHashSet) o0).e(arg1);
                        if (iA1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LQ6/b;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "disposable is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    i0 = ((api.Q6.CompositeDisposable) self).i;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        i0 = ((api.Q6.CompositeDisposable) self).i;
                        if (i0 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.Q6.CompositeDisposable) self).e;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.Z6.OpenHashSet.$allocate();
                        ((api.Z6.OpenHashSet) o0).$init();
                        ((api.Q6.CompositeDisposable) self).e = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.Z6.OpenHashSet) o0).a(arg1);
                        bridge.Runtime.unlock(self);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                        block = 10; continue;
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
                    throw (Throwable) arg1;
                case 10:
                    ((api.Q6.Disposable) arg1).dispose();
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** c(LQ6/b;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Q6.CompositeDisposable) self).a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.Q6.Disposable) arg1).dispose();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Q6.CompositeDisposable) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.Q6.CompositeDisposable) self).i;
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
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i0 = 1;
                        ((api.Q6.CompositeDisposable) self).i = i0;
                        o0 = ((api.Q6.CompositeDisposable) self).e;
                        i1 = 0;
                        o1 = null;
                        ((api.Q6.CompositeDisposable) self).e = o1;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    ((api.Q6.CompositeDisposable) self).f(o0);
                    return;
                case 8:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) o0;
            }
        }
    }

    /** f(LZ6/c;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.Z6.OpenHashSet) arg1).b();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = i1;
                case 3:
                    if (i3 >= i0) { block = 11; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = (o4 instanceof api.Q6.Disposable ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.Q6.Disposable.class);
                        ((api.Q6.Disposable) o4).dispose();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 10; continue;
                case 7:
                    o4 = caughtError;
                    api.R6.Exceptions.b(o4);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                case 9:
                    ((api.java.util.List) o2).add(o4);
                case 10:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 11:
                    if (o2 == null) { block = 15; continue; }
                case 12:
                    iA1 = ((api.java.util.List) o2).size();
                    i0 = 1;
                    if (iA1 != i0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.java.util.List) o2).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    arg1 = api.Z6.ExceptionHelper.d(arg1);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = api.R6.CompositeException.$allocate();
                    ((api.R6.CompositeException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 15:
                    return;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q6.CompositeDisposable) self).i;
        return i0;
    }
}
