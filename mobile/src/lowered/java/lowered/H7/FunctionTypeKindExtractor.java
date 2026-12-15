package lowered.H7;

/** FunctionTypeKindExtractor.kt (H7.g) */
public final class FunctionTypeKindExtractor {
    /** LH7/g$a; */
    public static Object c;
    /** LH7/g; */
    public static Object d;
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        o0 = api.H7.FunctionTypeKindExtractor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H7.FunctionTypeKindExtractor$a) o0).$init(o1);
        api.H7.FunctionTypeKindExtractor.c = o0;
        o0 = api.H7.FunctionTypeKindExtractor.$allocate();
        i1 = 4;
        o1 = new api.H7.FunctionTypeKind[i1];
        o2 = api.H7.FunctionTypeKind$a.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.H7.FunctionTypeKind$d.e;
        i3 = 1;
        ((Object[]) o1)[i3] = o2;
        o2 = api.H7.FunctionTypeKind$b.e;
        i3 = 2;
        ((Object[]) o1)[i3] = o2;
        o2 = api.H7.FunctionTypeKind$c.e;
        i3 = 3;
        ((Object[]) o1)[i3] = o2;
        o1 = api.f7.q.p(o1);
        ((api.H7.FunctionTypeKindExtractor) o0).$init(o1);
        api.H7.FunctionTypeKindExtractor.d = o0;
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kinds";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.H7.FunctionTypeKindExtractor) self).a = arg1;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.H7.FunctionTypeKind.class);
                    o2 = ((api.H7.FunctionTypeKind) o2).b();
                    o3 = ((api.java.util.Map) o0).get(o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o0).put(o2, o3);
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o3).add(o1);
                    block = 1; continue;
                case 5:
                    ((api.H7.FunctionTypeKindExtractor) self).b = o0;
                    return;
            }
        }
    }

    /** a()LH7/g; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.H7.FunctionTypeKindExtractor.d;
        return o0;
    }

    /** b(Li8/c;Ljava/lang/String;)LH7/f; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageFqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "className";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.H7.FunctionTypeKindExtractor) self).c(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.H7.FunctionTypeKindExtractor$b) arg1).c();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Li8/c;Ljava/lang/String;)LH7/g$b; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageFqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "className";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.H7.FunctionTypeKindExtractor) self).b;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.H7.FunctionTypeKind.class);
                    o2 = ((api.H7.FunctionTypeKind) o1).a();
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    i2 = api.N8.o.K(arg2, o2, i3, i4, o0);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = ((api.H7.FunctionTypeKind) o1).a();
                    i2 = ((api.java.lang.String) o2).length();
                    o2 = ((api.java.lang.String) arg2).substring(i2);
                    o3 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = ((api.H7.FunctionTypeKindExtractor) self).d(o2);
                    if (o2 == null) { block = 3; continue; }
                case 6:
                    iA1 = ((api.java.lang.Integer) o2).intValue();
                    arg2 = api.H7.FunctionTypeKindExtractor$b.$allocate();
                    ((api.H7.FunctionTypeKindExtractor$b) arg2).$init(o1, iA1);
                    return arg2;
                case 7:
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i2 >= i0) { block = 8; continue; }
                case 4:
                    i4 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = i4 + -48;
                    if (i4 < 0) { block = 7; continue; }
                case 5:
                    i5 = 10;
                    if (i4 >= i5) { block = 7; continue; }
                case 6:
                    i3 = i3 * 10;
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return o1;
                case 8:
                    arg1 = api.java.lang.Integer.valueOf(i3);
                    return arg1;
            }
        }
    }
}
