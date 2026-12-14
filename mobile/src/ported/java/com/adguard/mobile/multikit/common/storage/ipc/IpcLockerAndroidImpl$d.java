package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl$d extends kotlin.jvm.internal.r implements t7.a {
    public final int e;

    public IpcLockerAndroidImpl$d(int value) {
        super(0);
        this.e = value;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        int value = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Successfully released lock for fd: ");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
