package lowered.D7;

/** caches.kt (D7.c) */
public final class c {
    /** LD7/a; */
    public static Object K_CLASS_CACHE;
    /** LD7/a; */
    public static Object K_PACKAGE_CACHE;
    /** LD7/a; */
    public static Object CACHE_FOR_BASE_CLASSIFIERS;
    /** LD7/a; */
    public static Object CACHE_FOR_NULLABLE_BASE_CLASSIFIERS;
    /** LD7/a; */
    public static Object CACHE_FOR_GENERIC_CLASSIFIERS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.D7.c$d.e;
        o0 = api.D7.CacheByClass$b.a(o0);
        api.D7.c.K_CLASS_CACHE = o0;
        o0 = api.D7.c$e.e;
        o0 = api.D7.CacheByClass$b.a(o0);
        api.D7.c.K_PACKAGE_CACHE = o0;
        o0 = api.D7.c$a.e;
        o0 = api.D7.CacheByClass$b.a(o0);
        api.D7.c.CACHE_FOR_BASE_CLASSIFIERS = o0;
        o0 = api.D7.c$c.e;
        o0 = api.D7.CacheByClass$b.a(o0);
        api.D7.c.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS = o0;
        o0 = api.D7.c$b.e;
        o0 = api.D7.CacheByClass$b.a(o0);
        api.D7.c.CACHE_FOR_GENERIC_CLASSIFIERS = o0;
        return;
    }

    /** a(Ljava/lang/Class;)LD7/k; */
    public static Object a(Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.g(jClass, o0);
        o0 = api.D7.c.K_CLASS_CACHE;
        jClass = ((api.D7.CacheByClass$a) o0).a(jClass);
        o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>";
        api.kotlin.jvm.internal.Intrinsics.e(jClass, o0);
        jClass = bridge.Runtime.cast(jClass, api.D7.KClassImpl.class);
        return jClass;
    }

    /** b(Ljava/lang/Class;)LA7/e; */
    public static Object b(Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.g(jClass, o0);
        o0 = api.D7.c.K_PACKAGE_CACHE;
        jClass = ((api.D7.CacheByClass$a) o0).a(jClass);
        jClass = bridge.Runtime.cast(jClass, api.A7.KDeclarationContainer.class);
        return jClass;
    }
}
