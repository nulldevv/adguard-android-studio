package lowered.com.fasterxml.jackson.core.util;

/** com.fasterxml.jackson.core.util.BufferRecyclers */
public final class BufferRecyclers {
    public static final String SYSTEM_PROPERTY_TRACK_REUSABLE_BUFFERS = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers";
    /** Lcom/fasterxml/jackson/core/util/ThreadLocalBufferManager; */
    public static Object _bufferRecyclerTracker;
    /** Ljava/lang/ThreadLocal; */
    public static Object _recyclerRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "true";
                        o1 = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers";
                        o1 = api.java.lang.System.getProperty(o1);
                        i0 = ((api.java.lang.String) o0).$equals(o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager.instance();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    api.com.fasterxml.jackson.core.util.BufferRecyclers._bufferRecyclerTracker = o0;
                    o0 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o0).$init();
                    api.com.fasterxml.jackson.core.util.BufferRecyclers._recyclerRef = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getBufferRecycler()Lcom/fasterxml/jackson/core/util/BufferRecycler; */
    public static Object getBufferRecycler() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.util.BufferRecyclers._recyclerRef;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.SoftReference.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.java.lang.ref.SoftReference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.util.BufferRecycler.class);
                case 3:
                    if (o1 != null) { block = 8; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.core.util.BufferRecycler.$allocate();
                    ((api.com.fasterxml.jackson.core.util.BufferRecycler) o1).$init();
                    o2 = api.com.fasterxml.jackson.core.util.BufferRecyclers._bufferRecyclerTracker;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) o2).wrapAndTrack(o1);
                    block = 7; continue;
                case 6:
                    o2 = api.java.lang.ref.SoftReference.$allocate();
                    ((api.java.lang.ref.SoftReference) o2).$init(o1);
                case 7:
                    ((api.java.lang.ThreadLocal) o0).set(o2);
                case 8:
                    return o1;
            }
        }
    }

    /** releaseBuffers()I */
    public static int releaseBuffers() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.util.BufferRecyclers._bufferRecyclerTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.ThreadLocalBufferManager) o0).releaseBuffers();
                    return i0;
                case 2:
                    i0 = -1;
                    return i0;
            }
        }
    }
}
