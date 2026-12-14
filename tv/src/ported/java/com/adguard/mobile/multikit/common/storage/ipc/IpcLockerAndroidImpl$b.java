package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl$b extends kotlin.jvm.internal.r implements B6.a {
    public final o3.c e;

    public IpcLockerAndroidImpl$b(o3.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        o3.c item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to acquire lock for url ");
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
