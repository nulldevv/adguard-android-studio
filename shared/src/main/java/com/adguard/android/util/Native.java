package com.adguard.android.util;

public class Native {
    static {
        System.loadLibrary("io_utils");
    }

    public static native boolean isSocketTransparent0(int i);

    public static native void sendFdToSocket(int i, String str);
}
