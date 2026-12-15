package lowered.com.fasterxml.jackson.core.util;

/** ThreadLocalBufferManager.java (com.fasterxml.jackson.core.util.ThreadLocalBufferManager) */
public final class ThreadLocalBufferManager {
    /** Ljava/lang/Object; */
    public Object RELEASE_LOCK;
    /** Ljava/lang/ref/ReferenceQueue; */
    public Object _refQueue;
    /** Ljava/util/Map; */
    public Object _trackedRecyclers;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self).RELEASE_LOCK = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._trackedRecyclers = o0;
        o0 = api.java.lang.ref.ReferenceQueue.$allocate();
        ((api.java.lang.ref.ReferenceQueue) o0).$init();
        ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._refQueue = o0;
        return;
    }

    /** instance()Lcom/fasterxml/jackson/core/util/ThreadLocalBufferManager; */
    public static Object instance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager$ThreadLocalBufferManagerHolder.manager;
        return o0;
    }

    /** removeSoftRefsClearedByGc()V */
    public static void removeSoftRefsClearedByGc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._refQueue;
                    o0 = ((api.java.lang.ref.ReferenceQueue) o0).poll();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ref.SoftReference.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._trackedRecyclers;
                    ((api.java.util.Map) o1).remove(o0);
                    block = 0; continue;
                case 2:
                    return;
            }
        }
    }

    /** releaseBuffers()I */
    public static int releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self).RELEASE_LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self).removeSoftRefsClearedByGc();
                        o1 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._trackedRecyclers;
                        o1 = ((api.java.util.Map) o1).keySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.ref.SoftReference.class);
                        ((api.java.lang.ref.Reference) o3).clear();
                        i2 = i2 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._trackedRecyclers;
                        ((api.java.util.Map) o1).clear();
                        bridge.Runtime.unlock(o0);
                        return i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o1;
            }
        }
    }

    /** wrapAndTrack(Lcom/fasterxml/jackson/core/util/BufferRecycler;)Ljava/lang/ref/SoftReference; */
    public static Object wrapAndTrack(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.ref.SoftReference.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._refQueue;
        ((api.java.lang.ref.SoftReference) o0).$init(arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self)._trackedRecyclers;
        o1 = api.java.lang.Boolean.TRUE;
        ((api.java.util.Map) arg1).put(o0, o1);
        ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) self).removeSoftRefsClearedByGc();
        return o0;
    }
}
