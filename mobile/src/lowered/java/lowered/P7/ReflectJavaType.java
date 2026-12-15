package lowered.P7;

/** ReflectJavaType.kt (P7.z) */
public abstract class ReflectJavaType {
    /** LP7/z$a; */
    public static Object a;

    /** Q()Ljava/lang/reflect/Type; */
    public abstract Object Q();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P7.ReflectJavaType$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P7.ReflectJavaType$a) o0).$init(o1);
        api.P7.ReflectJavaType.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P7.ReflectJavaType ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.P7.ReflectJavaType) self).Q();
                    arg1 = bridge.Runtime.cast(arg1, api.P7.ReflectJavaType.class);
                    arg1 = ((api.P7.ReflectJavaType) arg1).Q();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** f(Li8/c;)LZ7/a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.Z7.d) self).getAnnotations();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.Z7.a.class);
                    o3 = ((api.Z7.a) o3).j();
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.i8.ClassId) o3).b();
                case 4:
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o2 = o1;
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.Z7.a.class);
                    return o2;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P7.ReflectJavaType) self).Q();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P7.ReflectJavaType) self).Q();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
