package lowered.i7;

/** predefinedEnhancementInfo.kt (i7.m$a$a) */
public final class m$a$a {
    public String a;
    /** Ljava/util/List; */
    public Object b;
    /** Lm6/n; */
    public Object c;
    /** Li7/m$a; */
    public Object d;

    /** <init>(Li7/m$a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "functionName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.i7.m$a$a) self).d = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.i7.m$a$a) self).a = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.i7.m$a$a) self).b = arg1;
        arg1 = "V";
        iA2 = 0;
        arg2 = null;
        arg1 = api.m6.Tuples$t.a(arg1, arg2);
        ((api.i7.m$a$a) self).c = arg1;
        return;
    }

    /** a()Lm6/n; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j7.SignatureBuildingComponents.a;
                    o1 = ((api.i7.m$a$a) self).d;
                    o1 = ((api.i7.m$a) o1).b();
                    o2 = ((api.i7.m$a$a) self).a;
                    o3 = ((api.i7.m$a$a) self).b;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.n6.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.m6.Tuples$n.class);
                    o6 = ((api.m6.Tuples$n) o6).c();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.java.util.Collection) o4).add(o6);
                    block = 1; continue;
                case 3:
                    o3 = ((api.i7.m$a$a) self).c;
                    o3 = ((api.m6.Tuples$n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.j7.SignatureBuildingComponents) o0).j(o2, o4, o3);
                    o0 = ((api.j7.SignatureBuildingComponents) o0).k(o1, o2);
                    o1 = ((api.i7.m$a$a) self).c;
                    o1 = ((api.m6.Tuples$n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.i7.q.class);
                    o2 = ((api.i7.m$a$a) self).b;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = api.n6.q.x(o2, i5);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.Tuples$n.class);
                    o4 = ((api.m6.Tuples$n) o4).d();
                    o4 = bridge.Runtime.cast(o4, api.i7.q.class);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 4; continue;
                case 6:
                    o2 = api.i7.k.$allocate();
                    ((api.i7.k) o2).$init(o1, o3);
                    o0 = api.m6.Tuples$t.a(o0, o2);
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;[Li7/e;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "qualifiers";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.i7.m$a$a) self).b;
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    block = 6; continue;
                case 2:
                    arg2 = api.n6.i.H0(arg2);
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    i1 = api.n6.L.d(i1);
                    i2 = 16;
                    i1 = api.H6.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.n6.IndexedValue.class);
                    i3 = ((api.n6.IndexedValue) o1).c();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = ((api.n6.IndexedValue) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.i7.e.class);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 3; continue;
                case 5:
                    arg2 = api.i7.q.$allocate();
                    ((api.i7.q) arg2).$init(o2);
                case 6:
                    arg1 = api.m6.Tuples$t.a(arg1, arg2);
                    ((api.java.util.Collection) o0).add(arg1);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;[Li7/e;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "qualifiers";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = api.n6.i.H0(arg2);
                    i0 = 10;
                    i0 = api.n6.q.x(arg2, i0);
                    i0 = api.n6.L.d(i0);
                    i1 = 16;
                    i0 = api.H6.l.c(i0, i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init(i0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.n6.IndexedValue.class);
                    i2 = ((api.n6.IndexedValue) o0).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.n6.IndexedValue) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.i7.e.class);
                    ((api.java.util.Map) o1).put(o2, o0);
                    block = 1; continue;
                case 3:
                    arg2 = api.i7.q.$allocate();
                    ((api.i7.q) arg2).$init(o1);
                    arg1 = api.m6.Tuples$t.a(arg1, arg2);
                    ((api.i7.m$a$a) self).c = arg1;
                    return;
            }
        }
    }

    /** d(Lz7/e;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.z7.JvmPrimitiveType) arg1).getDesc();
        o0 = "getDesc(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        i0 = 0;
        o0 = null;
        arg1 = api.m6.Tuples$t.a(arg1, o0);
        ((api.i7.m$a$a) self).c = arg1;
        return;
    }
}
