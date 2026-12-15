package lowered.io.sentry;

/** SynchronizedCollection.java (io.sentry.S2) */
public final class SynchronizedCollection {
    /** Ljava/util/Collection; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SynchronizedCollection) self).e = arg1;
                    ((api.io.sentry.SynchronizedCollection) self).i = self;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Collection must not be null.";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a()Ljava/util/Collection; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SynchronizedCollection) self).e;
        return o0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).add(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).addAll(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        ((api.java.util.Collection) o1).clear();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).contains(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).containsAll(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        i1 = ((api.java.util.Collection) o1).isEmpty();
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SynchronizedCollection) self).a();
        o0 = ((api.java.util.Collection) o0).iterator();
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).remove(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).removeAll(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        iA1 = ((api.java.util.Collection) o1).retainAll(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        i1 = ((api.java.util.Collection) o1).size();
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SynchronizedCollection) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SynchronizedCollection) self).a();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }
}
