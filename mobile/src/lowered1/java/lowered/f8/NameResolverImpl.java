package lowered.f8;

/** NameResolverImpl.kt (f8.d) */
public final class NameResolverImpl {
    /** Ld8/p; */
    public Object a;
    /** Ld8/o; */
    public Object b;

    /** <init>(Ld8/p;Ld8/o;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "qualifiedNames";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.f8.NameResolverImpl) self).a = arg1;
        ((api.f8.NameResolverImpl) self).b = arg2;
        return;
    }

    /** a(I)Ljava/lang/String; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.f8.NameResolverImpl) self).c(arg1);
                    o0 = ((api.e7.Tuples$s) oA1).a();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    oA1 = ((api.e7.Tuples$s) oA1).b();
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i9 = 62;
                    i10 = 0;
                    o10 = null;
                    o3 = ".";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    oA1 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    i0 = ((api.java.util.List) o1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = "/";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 47;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return oA1;
            }
        }
    }

    /** b(I)Z */
    public static int b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.f8.NameResolverImpl) self).c(arg1);
        oA1 = ((api.e7.Tuples$s) oA1).f();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
        return arg1;
    }

    /** c(I)Le7/s; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = -1;
                    if (arg1 == i3) { block = 10; continue; }
                case 2:
                    o3 = ((api.f8.NameResolverImpl) self).b;
                    oA1 = ((api.d8.ProtoBuf$o) o3).v(arg1);
                    o3 = ((api.f8.NameResolverImpl) self).a;
                    i4 = ((api.d8.ProtoBuf$c$o$c) oA1).z();
                    o3 = ((api.d8.ProtoBuf$p) o3).v(i4);
                    o4 = ((api.d8.ProtoBuf$c$o$c) oA1).x();
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o5 = api.f8.NameResolverImpl$a.a;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o5)[i4];
                    i5 = 1;
                    if (i4 == i5) { block = 8; continue; }
                case 3:
                    i6 = 2;
                    if (i4 == i6) { block = 7; continue; }
                case 4:
                    i6 = 3;
                    if (i4 == i6) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    ((api.java.util.LinkedList) o1).addFirst(o3);
                    i2 = i5;
                    block = 9; continue;
                case 7:
                    ((api.java.util.LinkedList) o0).addFirst(o3);
                    block = 9; continue;
                case 8:
                    ((api.java.util.LinkedList) o1).addFirst(o3);
                case 9:
                    arg1 = ((api.d8.ProtoBuf$c$o$c) oA1).y();
                    block = 1; continue;
                case 10:
                    oA1 = api.e7.Tuples$s.$allocate();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.e7.Tuples$s) oA1).$init(o0, o1, o2);
                    return oA1;
            }
        }
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.f8.NameResolverImpl) self).a;
        oA1 = ((api.d8.ProtoBuf$p) o0).v(arg1);
        o0 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oA1, o0);
        return oA1;
    }
}
