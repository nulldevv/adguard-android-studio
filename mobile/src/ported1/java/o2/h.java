package o2;

/** CatalogChoices.kt */
public final class h {
    public final java.util.concurrent.ConcurrentHashMap a;

    public h() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.a = concurrentHashMap;
    }

    public final void a(o2.A0 key, o2.h$a entry) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) entry, "entry");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        concurrentHashMap.remove((Object) key, (Object) entry);
    }

    public final o2.h$a b(o2.A0 key, boolean flag) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        o2.h$a item = new o2.h$a(flag);
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        ((java.util.Map) concurrentHashMap).put((Object) key, (Object) item);
        return item;
    }

    public final Boolean c(o2.A0 key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        Object object = concurrentHashMap.get((Object) key);
        o2.h$a item = (o2.h$a) object;
        if (item == null) {
            return null;
        }
        boolean flag = item.a();
        Boolean item2 = Boolean.valueOf(flag);
        return item2;
    }
}
