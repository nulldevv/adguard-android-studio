package lowered.y;

/** SessionStartResponseDto.kt (y.i) */
public final class SessionStartResponseDto$i {
    /** Ly/i$a; */
    public static Object b;
    /** Ljava/util/Map; */
    public Object versions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.SessionStartResponseDto$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.SessionStartResponseDto$a) o0).$init(o1);
        api.y.SessionStartResponseDto$i.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.y.SessionStartResponseDto$i) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object versions) throws Throwable {
        Object o0 = null;
        o0 = "versions";
        api.kotlin.jvm.internal.Intrinsics.f(versions, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y.SessionStartResponseDto$i) self).versions = versions;
        return;
    }

    /** <init>(Ljava/util/Map;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.L.h();
                case 2:
                    ((api.y.SessionStartResponseDto$i) self).$init(arg1);
                    return;
            }
        }
    }

    /** a()LN2/i; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.SessionStartResponseDto$i) self).versions;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.y.SessionStartResponseDto$j.class);
                    o4 = api.N2.SessionStartResponse$j.$allocate();
                    o5 = ((api.y.SessionStartResponseDto$j) o2).a();
                    o2 = ((api.y.SessionStartResponseDto$j) o2).b();
                    ((api.N2.SessionStartResponse$j) o4).$init(o5, o2);
                    ((api.java.util.Map) o1).put(o3, o4);
                    block = 1; continue;
                case 3:
                    o0 = api.N2.SessionStartResponse$i.$allocate();
                    ((api.N2.SessionStartResponse$i) o0).$init(o1);
                    return o0;
            }
        }
    }
}
