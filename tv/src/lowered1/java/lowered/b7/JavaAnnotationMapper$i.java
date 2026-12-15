package lowered.b7;

/** JavaAnnotationMapper.kt (b7.i) */
public final class JavaAnnotationMapper$i {
    /** [LI6/k; */
    public static Object[] h;
    /** LH7/i; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.b7.JavaAnnotationMapper$i.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "allValueArguments";
        o3 = "getAllValueArguments()Ljava/util/Map;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.I6.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.b7.JavaAnnotationMapper$i.h = o1;
        return;
    }

    /** <init>(Lh7/a;Ld7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "annotation";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.O6.StandardNames$a.H;
        ((api.b7.JavaAnnotationMapper$b) self).$init(arg2, arg1, o0);
        arg1 = ((api.d7.g) arg2).e();
        arg2 = api.b7.JavaAnnotationMapper$a$i$a.$allocate();
        ((api.b7.JavaAnnotationMapper$a$i$a) arg2).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).a(arg2);
        ((api.b7.JavaAnnotationMapper$i) self).g = arg1;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.b7.JavaAnnotationMapper$i) self).g;
        o1 = api.b7.JavaAnnotationMapper$i.h;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }
}
