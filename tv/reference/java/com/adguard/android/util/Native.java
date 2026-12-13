package com.adguard.android.util;

/* JADX INFO: loaded from: classes.dex */
public class Native {
    static {
        System.loadLibrary("io_utils");
    }

    public static native boolean isSocketTransparent0(int i9);

    public static native void sendFdToSocket(int i9, String str);
}
