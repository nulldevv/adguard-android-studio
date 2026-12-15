package lowered.L6;

/** caches.kt (L6.c) */
public final class c {
    /** LL6/a; */
    public static Object K_CLASS_CACHE;
    /** LL6/a; */
    public static Object K_PACKAGE_CACHE;
    /** LL6/a; */
    public static Object CACHE_FOR_BASE_CLASSIFIERS;
    /** LL6/a; */
    public static Object CACHE_FOR_NULLABLE_BASE_CLASSIFIERS;
    /** LL6/a; */
    public static Object CACHE_FOR_GENERIC_CLASSIFIERS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.L6.c$d.e;
        o0 = api.L6.CacheByClass$b.a(o0);
        api.L6.c.K_CLASS_CACHE = o0;
        o0 = api.L6.c$e.e;
        o0 = api.L6.CacheByClass$b.a(o0);
        api.L6.c.K_PACKAGE_CACHE = o0;
        o0 = api.L6.c$a.e;
        o0 = api.L6.CacheByClass$b.a(o0);
        api.L6.c.CACHE_FOR_BASE_CLASSIFIERS = o0;
        o0 = api.L6.c$c.e;
        o0 = api.L6.CacheByClass$b.a(o0);
        api.L6.c.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS = o0;
        o0 = api.L6.c$b.e;
        o0 = api.L6.CacheByClass$b.a(o0);
        api.L6.c.CACHE_FOR_GENERIC_CLASSIFIERS = o0;
        return;
    }

    /** a(Ljava/lang/Class;)LL6/k; */
    public static Object a(Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
        o0 = api.L6.c.K_CLASS_CACHE;
        jClass = ((api.L6.CacheByClass$a) o0).a(jClass);
        o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>";
        api.kotlin.jvm.internal.Intrinsics.d(jClass, o0);
        jClass = bridge.Runtime.cast(jClass, api.L6.KClassImpl.class);
        return jClass;
    }

    /** b(Ljava/lang/Class;)LI6/e; */
    public static Object b(Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
        o0 = api.L6.c.K_PACKAGE_CACHE;
        jClass = ((api.L6.CacheByClass$a) o0).a(jClass);
        jClass = bridge.Runtime.cast(jClass, api.I6.KDeclarationContainer.class);
        return jClass;
    }
}
