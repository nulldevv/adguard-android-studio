package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerCommonImpl.kt */
public abstract class a implements p3.a {
    public static final com.adguard.mobile.multikit.common.storage.ipc.a$a b;
    public static final F2.n c;
    public final o3.a a;

    static {
        com.adguard.mobile.multikit.common.storage.ipc.a$a item = new com.adguard.mobile.multikit.common.storage.ipc.a$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.mobile.multikit.common.storage.ipc.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        c = item3;
    }

    public a(o3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        this.a = fsAdapter;
    }

    public Integer b(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        String text = url.c();
        boolean flag = V7.o.P((CharSequence) text, (CharSequence) ".", false, 2, (Object) null);
        if (!flag) {
            o3.a item = this.a;
            item.n(url);
            return this.c(url);
        }
        o3.a item2 = this.a;
        item2.i(url);
        return this.c(url);
    }

    public abstract Integer c(o3.c item);
}
