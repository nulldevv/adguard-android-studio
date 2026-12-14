package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl extends com.adguard.mobile.multikit.common.storage.ipc.a {
    public static final com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a d;
    public static final C3.n e;

    static {
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a item = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a((kotlin.jvm.internal.h) null);
        d = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        e = item3;
    }

    public IpcLockerAndroidImpl(l4.c fsAdapter) {
        super(fsAdapter);
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
    }

    private final native int nativeLock(String text);

    private final native int nativeUnlock(int value);

    public void b(int value) {
        int value2 = this.nativeUnlock(value);
        if (value2 != 0) {
            C3.n item = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
            com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e item2 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e(value);
            item.e((t7.a) item2);
            return;
        }
        C3.n item3 = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d item4 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d(value);
        item3.d((t7.a) item4);
    }

    public Integer c(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        String text = url.a();
        int value = this.nativeLock(text);
        if (value != -1) {
            C3.n item = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
            com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c item2 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c(url, value);
            item.d((t7.a) item2);
            return Integer.valueOf(value);
        }
        C3.n item3 = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b item4 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b(url);
        item3.e((t7.a) item4);
        return null;
    }
}
