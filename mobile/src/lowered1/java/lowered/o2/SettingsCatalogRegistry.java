package lowered.o2;

/** SettingsCatalogRegistry.kt (o2.I0) */
public final class SettingsCatalogRegistry {
    /** Lo2/I0$a; */
    public static Object b;
    /** LC3/a; */
    public static Object c;
    /** Ljava/util/List; */
    public Object catalogs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.SettingsCatalogRegistry$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.SettingsCatalogRegistry$a) o0).$init(o1);
        api.o2.SettingsCatalogRegistry.b = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.o2.SettingsCatalogRegistry.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.o2.SettingsCatalogRegistry.c = o0;
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object catalogs) throws Throwable {
        Object o0 = null;
        o0 = "catalogs";
        api.kotlin.jvm.internal.Intrinsics.g(catalogs, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.SettingsCatalogRegistry) self).catalogs = catalogs;
        return;
    }

    /** a(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object a(Object self, Object elements, Object keyOf) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    elements = ((api.java.lang.Iterable) elements).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) elements).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) elements).next();
                    o3 = ((api.kotlin.jvm.functions.Function1) keyOf).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.o2.SettingKey.class);
                    i4 = ((api.java.util.HashSet) o0).add(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o2 = api.o2.SettingsCatalogRegistry.c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Duplicate setting key ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o3 = "; keeping the first descriptor";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    i4 = 0;
                    o4 = null;
                    ((api.C3.AsyncLoggerDecorator) o2).warn(o3, o4);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object store) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "store";
                    api.kotlin.jvm.internal.Intrinsics.g(store, o0);
                    o0 = ((api.o2.SettingsCatalogRegistry) self).catalogs;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.SettingsCatalog$G0.class);
                    o2 = ((api.o2.SettingsCatalog$G0) o2).b(store);
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    store = api.o2.SettingsCatalogRegistry$b.e;
                    store = ((api.o2.SettingsCatalogRegistry) self).a(o1, store);
                    return store;
            }
        }
    }
}
