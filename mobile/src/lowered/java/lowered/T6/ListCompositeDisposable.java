package lowered.T6;

/** ListCompositeDisposable.java (T6.c) */
public final class ListCompositeDisposable {
    /** Ljava/util/List; */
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
                    o0 = "Disposable item is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    i0 = ((api.T6.ListCompositeDisposable) self).i;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.T6.ListCompositeDisposable) self).i;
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
                        o0 = ((api.T6.ListCompositeDisposable) self).e;
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        iA1 = ((api.java.util.List) o0).remove(arg1);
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
                    o0 = "d is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    i0 = ((api.T6.ListCompositeDisposable) self).i;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        i0 = ((api.T6.ListCompositeDisposable) self).i;
                        if (i0 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.T6.ListCompositeDisposable) self).e;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.java.util.LinkedList.$allocate();
                        ((api.java.util.LinkedList) o0).$init();
                        ((api.T6.ListCompositeDisposable) self).e = o0;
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
                        ((api.java.util.List) o0).add(arg1);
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
                    i0 = ((api.T6.ListCompositeDisposable) self).a(arg1);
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
                    i0 = ((api.T6.ListCompositeDisposable) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.T6.ListCompositeDisposable) self).i;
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
                        ((api.T6.ListCompositeDisposable) self).i = i0;
                        o0 = ((api.T6.ListCompositeDisposable) self).e;
                        i1 = 0;
                        o1 = null;
                        ((api.T6.ListCompositeDisposable) self).e = o1;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    ((api.T6.ListCompositeDisposable) self).f(o0);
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

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.Q6.Disposable.class);
                case 5:
                    try {
                        ((api.Q6.Disposable) o1).dispose();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o1 = caughtError;
                    api.R6.Exceptions.b(o1);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 9:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 10:
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    iA1 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (iA1 != i1) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.java.util.List) o0).get(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    arg1 = api.Z6.ExceptionHelper.d(arg1);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.R6.CompositeException.$allocate();
                    ((api.R6.CompositeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 14:
                    return;
            }
        }
    }
}
