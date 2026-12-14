package com.adguard.android.service;

/** WatchdogService.kt */
public final class WatchdogService$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public WatchdogService$a$b(Object object) {
        super(1, object, com.adguard.android.service.WatchdogService$a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public Object invoke(Object object) {
        h3.b item = (h3.b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(h3.b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.WatchdogService$a item = (com.adguard.android.service.WatchdogService$a) object;
        com.adguard.android.service.WatchdogService$a.b(item, p0);
    }
}
