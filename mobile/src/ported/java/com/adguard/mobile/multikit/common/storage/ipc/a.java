package com.adguard.mobile.multikit.common.storage.ipc;

/** IpcLockerCommonImpl.kt */
public abstract class a implements m4.a {
    public static final com.adguard.mobile.multikit.common.storage.ipc.a$a b;
    public static final C3.n c;
    public final l4.c a;

    static {
        com.adguard.mobile.multikit.common.storage.ipc.a$a item = new com.adguard.mobile.multikit.common.storage.ipc.a$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.mobile.multikit.common.storage.ipc.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        c = item3;
    }

    public a(l4.c fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        this.a = fsAdapter;
    }

    public Integer a(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        String text = url.c();
        boolean flag = N8.o.P((CharSequence) text, (CharSequence) ".", false, 2, (Object) null);
        if (!flag) {
            l4.c item = this.a;
            item.f(url);
            return this.c(url);
        }
        l4.c item2 = this.a;
        item2.g(url);
        return this.c(url);
    }

    public abstract Integer c(l4.e item);
}
