package lowered.S7;

/** FakePureImplementationsProvider.kt (S7.m) */
public final class FakePureImplementationsProvider {
    /** LS7/m; */
    public static Object a;
    /** Ljava/util/Map; */
    public static Object b;
    /** Ljava/util/Map; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S7.FakePureImplementationsProvider.$allocate();
                    ((api.S7.FakePureImplementationsProvider) o0).$init();
                    api.S7.FakePureImplementationsProvider.a = o0;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    api.S7.FakePureImplementationsProvider.b = o1;
                    o2 = api.i8.StandardClassIds$i.a;
                    o3 = ((api.i8.StandardClassIds$i) o2).l();
                    o4 = "java.util.ArrayList";
                    o5 = "java.util.LinkedList";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5};
                    o4 = ((api.S7.FakePureImplementationsProvider) o0).a(o4);
                    ((api.S7.FakePureImplementationsProvider) o0).c(o3, o4);
                    o3 = ((api.i8.StandardClassIds$i) o2).n();
                    o4 = "java.util.TreeSet";
                    o5 = "java.util.LinkedHashSet";
                    o6 = "java.util.HashSet";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o6, (api.java.lang.String) o4, (api.java.lang.String) o5};
                    o4 = ((api.S7.FakePureImplementationsProvider) o0).a(o4);
                    ((api.S7.FakePureImplementationsProvider) o0).c(o3, o4);
                    o2 = ((api.i8.StandardClassIds$i) o2).m();
                    o3 = "java.util.concurrent.ConcurrentHashMap";
                    o4 = "java.util.concurrent.ConcurrentSkipListMap";
                    o5 = "java.util.HashMap";
                    o6 = "java.util.TreeMap";
                    o7 = "java.util.LinkedHashMap";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o3, (api.java.lang.String) o4};
                    o3 = ((api.S7.FakePureImplementationsProvider) o0).a(o3);
                    ((api.S7.FakePureImplementationsProvider) o0).c(o2, o3);
                    o2 = api.i8.FqName.$allocate();
                    o3 = "java.util.function.Function";
                    ((api.i8.FqName) o2).$init(o3);
                    o2 = api.i8.ClassId.m(o2);
                    o3 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o4 = "java.util.function.UnaryOperator";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
                    o4 = ((api.S7.FakePureImplementationsProvider) o0).a(o4);
                    ((api.S7.FakePureImplementationsProvider) o0).c(o2, o4);
                    o2 = api.i8.FqName.$allocate();
                    o4 = "java.util.function.BiFunction";
                    ((api.i8.FqName) o2).$init(o4);
                    o2 = api.i8.ClassId.m(o2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = "java.util.function.BinaryOperator";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o3 = ((api.S7.FakePureImplementationsProvider) o0).a(o3);
                    ((api.S7.FakePureImplementationsProvider) o0).c(o2, o3);
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.i8.ClassId.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.i8.ClassId.class);
                    o3 = ((api.i8.ClassId) o3).b();
                    o2 = ((api.i8.ClassId) o2).b();
                    o2 = api.e7.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.L.s(o0);
                    api.S7.FakePureImplementationsProvider.c = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a([Ljava/lang/String;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = api.i8.FqName.$allocate();
                    ((api.i8.FqName) o4).$init(o3);
                    o3 = api.i8.ClassId.m(o4);
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b(Li8/c;)Li8/c; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "classFqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.S7.FakePureImplementationsProvider.c;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.i8.FqName.class);
        return arg1;
    }

    /** c(Li8/b;Ljava/util/List;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S7.FakePureImplementationsProvider.b;
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.i8.ClassId.class);
                    ((api.java.util.Map) o0).put(o1, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
