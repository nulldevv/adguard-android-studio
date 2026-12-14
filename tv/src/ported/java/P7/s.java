package P7;

/** ArrayMapOwner.kt */
public abstract class s {
    public final java.util.concurrent.ConcurrentHashMap a;
    public final java.util.concurrent.atomic.AtomicInteger b;

    public s() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.a = concurrentHashMap;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.b = atomicInteger;
    }

    public static final java.util.concurrent.atomic.AtomicInteger a(P7.s item) {
        return item.b;
    }

    public abstract int b(java.util.concurrent.ConcurrentHashMap concurrentHashMap, String text, kotlin.jvm.functions.Function1 function1);

    public final P7.n c(kotlin.reflect.KClass kClass) {
        kotlin.jvm.internal.p.f((Object) kClass, "kClass");
        int value = this.e(kClass);
        return new P7.n(value);
    }

    public final int d(String keyQualifiedName) {
        kotlin.jvm.internal.p.f((Object) keyQualifiedName, "keyQualifiedName");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        P7.s$a item = new P7.s$a(this);
        return this.b(concurrentHashMap, keyQualifiedName, (kotlin.jvm.functions.Function1) item);
    }

    public final int e(kotlin.reflect.KClass kClass) {
        kotlin.jvm.internal.p.f((Object) kClass, "kClass");
        String text = kClass.b();
        kotlin.jvm.internal.p.c((Object) text);
        return this.d(text);
    }

    public final java.util.Collection f() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        java.util.Collection collection = concurrentHashMap.values();
        kotlin.jvm.internal.p.e((Object) collection, "<get-values>(...)");
        return collection;
    }
}
