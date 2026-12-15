package lowered.o8;

/** constantValues.kt (o8.q$a) */
public final class q$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.o8.q$a) self).$init();
        return;
    }

    /** a(LA8/G;)Lo8/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "argumentType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.A8.KotlinType$I.a(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o2 = arg1;
                    i3 = i0;
                case 3:
                    i4 = api.G7.KotlinBuiltIns.c0(o2);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.A8.KotlinType$G) o2).H0();
                    o2 = api.f7.q.M0(o2);
                    o2 = bridge.Runtime.cast(o2, api.A8.TypeProjection.class);
                    o2 = ((api.A8.TypeProjection) o2).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    o2 = ((api.A8.KotlinType$G) o2).J0();
                    o2 = ((api.A8.TypeConstructor) o2).r();
                    i4 = (o2 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.q8.DescriptorUtils.k(o2);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.o8.q.$allocate();
                    o1 = api.o8.q$b$a.$allocate();
                    ((api.o8.q$b$a) o1).$init(arg1);
                    ((api.o8.q) o0).$init$2(o1);
                    return o0;
                case 8:
                    o1 = api.o8.q.$allocate();
                    ((api.o8.q) o1).$init(o0, i3);
                    block = 11; continue;
                case 9:
                    iA1 = (o2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.o8.q.$allocate();
                    arg1 = api.G7.StandardNames$a.b;
                    arg1 = ((api.i8.FqNameUnsafe) arg1).l();
                    arg1 = api.i8.ClassId.m(arg1);
                    o2 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.o8.q) o1).$init(arg1, i0);
                case 11:
                    return o1;
            }
        }
    }
}
