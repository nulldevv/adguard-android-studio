package lowered.androidx.lifecycle;

/** ViewModel.java (androidx.lifecycle.ViewModel) */
public final class ViewModel {
    /** Ljava/util/Map; */
    public Object mBagOfTags;
    public volatile boolean mCleared;
    /** Ljava/util/Set; */
    public Object mCloseables;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.lifecycle.ViewModel) self).mBagOfTags = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.androidx.lifecycle.ViewModel) self).mCloseables = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.ViewModel) self).mCleared = i0;
        return;
    }

    /** <init>([Ljava/io/Closeable;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.lifecycle.ViewModel) self).mBagOfTags = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.androidx.lifecycle.ViewModel) self).mCloseables = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ViewModel) self).mCleared = i1;
        arg1 = api.java.util.Arrays.asList(arg1);
        ((api.java.util.Set) o0).addAll(arg1);
        return;
    }

    /** closeWithRuntimeException(Ljava/lang/Object;)V */
    public static void closeWithRuntimeException(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.io.Closeable.class);
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** addCloseable(Ljava/io/Closeable;)V */
    public static void addCloseable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModel) self).mCloseables;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModel) self).mCloseables;
                        ((api.java.util.Set) o1).add(arg1);
                        bridge.Runtime.unlock(o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.lifecycle.ViewModel) self).mCleared = i0;
                    o0 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                        o1 = ((api.java.util.Map) o1).values();
                        o1 = ((api.java.util.Collection) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        api.androidx.lifecycle.ViewModel.closeWithRuntimeException(o2);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o1;
                case 9:
                    o0 = ((api.androidx.lifecycle.ViewModel) self).mCloseables;
                    if (o0 == null) { block = 18; continue; }
                case 10:
                    bridge.Runtime.lock(o0);
                case 11:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModel) self).mCloseables;
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.io.Closeable.class);
                        api.androidx.lifecycle.ViewModel.closeWithRuntimeException(o2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    throw (Throwable) o1;
                case 18:
                    ((api.androidx.lifecycle.ViewModel) self).onCleared();
                    return;
            }
        }
    }

    /** getTag(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                        arg1 = ((api.java.util.Map) o1).get(arg1);
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        return;
    }

    /** setTagIfAbsent(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setTagIfAbsent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                        o1 = ((api.java.util.Map) o1).get(arg1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.androidx.lifecycle.ViewModel) self).mBagOfTags;
                        ((api.java.util.Map) o2).put(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg2 = o1;
                case 8:
                    iA1 = ((api.androidx.lifecycle.ViewModel) self).mCleared;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    api.androidx.lifecycle.ViewModel.closeWithRuntimeException(arg2);
                case 10:
                    return arg2;
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }
}
