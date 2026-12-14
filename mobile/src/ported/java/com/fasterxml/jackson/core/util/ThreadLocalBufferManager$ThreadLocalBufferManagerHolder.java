package com.fasterxml.jackson.core.util;

/** ThreadLocalBufferManager.java */
final class ThreadLocalBufferManager$ThreadLocalBufferManagerHolder {
    static final com.fasterxml.jackson.core.util.ThreadLocalBufferManager manager;

    static {
        com.fasterxml.jackson.core.util.ThreadLocalBufferManager threadLocalBufferManager = new com.fasterxml.jackson.core.util.ThreadLocalBufferManager();
        manager = threadLocalBufferManager;
    }

    private ThreadLocalBufferManager$ThreadLocalBufferManagerHolder() {}
}
