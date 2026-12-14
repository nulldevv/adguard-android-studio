package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl$b extends kotlin.jvm.internal.r implements t7.a {
    public final l4.e e;

    public IpcLockerAndroidImpl$b(l4.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        l4.e item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to acquire lock for url ");
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
