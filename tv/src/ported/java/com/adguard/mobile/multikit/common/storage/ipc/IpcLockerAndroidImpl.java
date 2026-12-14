package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerAndroidImpl.kt */
public final class IpcLockerAndroidImpl extends com.adguard.mobile.multikit.common.storage.ipc.a {
    public static final com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a d;
    public static final F2.n e;

    static {
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a item = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$a((kotlin.jvm.internal.h) null);
        d = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        e = item3;
    }

    public IpcLockerAndroidImpl(o3.a fsAdapter) {
        super(fsAdapter);
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
    }

    private final native int nativeLock(String text);

    private final native int nativeUnlock(int value);

    public void a(int value) {
        int value2 = this.nativeUnlock(value);
        if (value2 != 0) {
            F2.n item = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
            com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e item2 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e(value);
            item.b((B6.a) item2);
            return;
        }
        F2.n item3 = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d item4 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d(value);
        item3.e((B6.a) item4);
    }

    public Integer c(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        String text = url.a();
        int value = this.nativeLock(text);
        if (value != -1) {
            F2.n item = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
            com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c item2 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c(url, value);
            item.e((B6.a) item2);
            return Integer.valueOf(value);
        }
        F2.n item3 = com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.e;
        com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b item4 = new com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b(url);
        item3.b((B6.a) item4);
        return null;
    }
}
