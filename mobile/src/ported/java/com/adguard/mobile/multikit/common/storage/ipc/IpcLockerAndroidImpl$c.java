package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl$c extends kotlin.jvm.internal.r implements t7.a {
    public final l4.e e;
    public final int i;

    public IpcLockerAndroidImpl$c(l4.e item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        l4.e item = this.e;
        int value = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Successfully acquired lock for url ");
        stringBuilder.append((Object) item);
        stringBuilder.append(", fd: ");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
