package lowered.G7;

/** UnsignedType.kt (G7.o) */
public final class UnsignedType$o {
    /** LG7/o; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;
    /** Ljava/util/Set; */
    public static Object c;
    /** Ljava/util/HashMap; */
    public static Object d;
    /** Ljava/util/HashMap; */
    public static Object e;
    /** Ljava/util/HashMap; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.UnsignedType$o.$allocate();
                    ((api.G7.UnsignedType$o) o0).$init();
                    api.G7.UnsignedType$o.a = o0;
                    o0 = api.G7.UnsignedType$n.values();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 3; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.G7.UnsignedType$n) o5).getTypeName();
                    ((api.java.util.Collection) o1).add(o5);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.d1(o1);
                    api.G7.UnsignedType$o.b = o0;
                    o0 = api.G7.UnsignedType$m.values();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i4 = i3;
                case 4:
                    if (i4 >= i2) { block = 6; continue; }
                case 5:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.G7.UnsignedType$m) o5).getTypeName();
                    ((api.java.util.Collection) o1).add(o5);
                    i4 = i4 + 1;
                    block = 4; continue;
                case 6:
                    o0 = api.f7.q.d1(o1);
                    api.G7.UnsignedType$o.c = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.G7.UnsignedType$o.d = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.G7.UnsignedType$o.e = o0;
                    o0 = api.G7.UnsignedType$m.UBYTEARRAY;
                    o1 = "ubyteArrayOf";
                    o1 = api.i8.Name.j(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o1 = api.G7.UnsignedType$m.USHORTARRAY;
                    o2 = "ushortArrayOf";
                    o2 = api.i8.Name.j(o2);
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    o2 = api.G7.UnsignedType$m.UINTARRAY;
                    o4 = "uintArrayOf";
                    o4 = api.i8.Name.j(o4);
                    o2 = api.e7.Tuples$t.a(o2, o4);
                    o4 = api.G7.UnsignedType$m.ULONGARRAY;
                    o5 = "ulongArrayOf";
                    o5 = api.i8.Name.j(o5);
                    o4 = api.e7.Tuples$t.a(o4, o5);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0, (api.e7.Tuples$n) o1, (api.e7.Tuples$n) o2, (api.e7.Tuples$n) o4};
                    o0 = api.f7.L.j(o0);
                    api.G7.UnsignedType$o.f = o0;
                    o0 = api.G7.UnsignedType$n.values();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i4 = i3;
                case 7:
                    if (i4 >= i2) { block = 9; continue; }
                case 8:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.G7.UnsignedType$n) o5).getArrayClassId();
                    o5 = ((api.i8.ClassId) o5).j();
                    ((api.java.util.Collection) o1).add(o5);
                    i4 = i4 + 1;
                    block = 7; continue;
                case 9:
                    api.G7.UnsignedType$o.g = o1;
                    o0 = api.G7.UnsignedType$n.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 10:
                    if (i3 >= i1) { block = 12; continue; }
                case 11:
                    o2 = ((Object[]) o0)[i3];
                    o4 = api.G7.UnsignedType$o.d;
                    o5 = ((api.G7.UnsignedType$n) o2).getArrayClassId();
                    o6 = ((api.G7.UnsignedType$n) o2).getClassId();
                    ((api.java.util.Map) o4).put(o5, o6);
                    o4 = api.G7.UnsignedType$o.e;
                    o5 = ((api.G7.UnsignedType$n) o2).getClassId();
                    o2 = ((api.G7.UnsignedType$n) o2).getArrayClassId();
                    ((api.java.util.Map) o4).put(o5, o2);
                    i3 = i3 + 1;
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(LA8/G;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.A8.TypeUtils.w(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = api.G7.UnsignedType$o.a;
                    iA0 = ((api.G7.UnsignedType$o) o0).c(arg1);
                    return iA0;
            }
        }
    }

    /** a(Li8/b;)Li8/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "arrayClassId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.G7.UnsignedType$o.d;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.i8.ClassId.class);
        return arg1;
    }

    /** b(Li8/f;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.G7.UnsignedType$o.g;
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }

    /** c(LJ7/m;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.DeclarationDescriptor) arg1).b();
                    i1 = (o0 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.PackageFragmentDescriptor.class);
                    o0 = ((api.J7.PackageFragmentDescriptor) o0).d();
                    o1 = api.G7.StandardNames.y;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.G7.UnsignedType$o.b;
                    arg1 = ((api.J7.Named) arg1).getName();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }
}
