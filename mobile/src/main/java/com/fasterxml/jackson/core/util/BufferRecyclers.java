package com.fasterxml.jackson.core.util;

import java.lang.ref.SoftReference;

public class BufferRecyclers {
    public static final String SYSTEM_PROPERTY_TRACK_REUSABLE_BUFFERS = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers";
    private static final ThreadLocalBufferManager _bufferRecyclerTracker;
    protected static final ThreadLocal _recyclerRef;

    static {
        ThreadLocalBufferManager threadLocalBufferManager;
        label17: {
            label16: {
                boolean flag;
                try {
                    flag = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
                } catch (SecurityException securityException) {
                    break label16;
                }

                if (flag) {
                    threadLocalBufferManager = ThreadLocalBufferManager.instance();
                    break label17;
                }
            }

            threadLocalBufferManager = null;
        }

        _bufferRecyclerTracker = threadLocalBufferManager;
        _recyclerRef = new ThreadLocal();
    }

    public static BufferRecycler getBufferRecycler() {
        ThreadLocal threadLocal = _recyclerRef;
        SoftReference softReference = (SoftReference)threadLocal.get();
        BufferRecycler bufferRecycler;
        if (softReference == null) {
            bufferRecycler = null;
        } else {
            bufferRecycler = (BufferRecycler)softReference.get();
        }

        BufferRecycler bufferRecycler2 = bufferRecycler;
        if (bufferRecycler == null) {
            bufferRecycler2 = new BufferRecycler();
            ThreadLocalBufferManager threadLocalBufferManager = _bufferRecyclerTracker;
            if (threadLocalBufferManager != null) {
                softReference = threadLocalBufferManager.wrapAndTrack(bufferRecycler2);
            } else {
                softReference = new SoftReference(bufferRecycler2);
            }

            threadLocal.set(softReference);
        }

        return bufferRecycler2;
    }

    public static int releaseBuffers() {
        ThreadLocalBufferManager threadLocalBufferManager = _bufferRecyclerTracker;
        return threadLocalBufferManager != null ? threadLocalBufferManager.releaseBuffers() : -1;
    }
}
