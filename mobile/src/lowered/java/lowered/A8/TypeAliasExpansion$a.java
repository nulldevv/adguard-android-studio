package lowered.A8;

/** TypeAliasExpansion.kt (A8.Z$a) */
public final class TypeAliasExpansion$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.A8.TypeAliasExpansion$a) self).$init();
        return;
    }

    /** a(LA8/Z;LJ7/f0;Ljava/util/List;)LA8/Z; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeAliasDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.J7.ClassifierDescriptor) arg2).h();
                    o0 = ((api.A8.TypeConstructor) o0).getParameters();
                    o1 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.TypeParameterDescriptor.class);
                    o2 = ((api.J7.TypeParameterDescriptor) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.h1(o1, arg3);
                    o5 = api.f7.L.s(o0);
                    o0 = api.A8.TypeAliasExpansion.$allocate();
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.A8.TypeAliasExpansion) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
