package com.adguard.android.util;

/* JADX INFO: loaded from: classes2.dex */
public class Native {
    static {
        System.loadLibrary("io_utils");
    }

    public static native boolean isSocketTransparent0(int i10);

    public static native void sendFdToSocket(int i10, String str);
}
