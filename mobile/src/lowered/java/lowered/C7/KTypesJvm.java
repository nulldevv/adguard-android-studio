package lowered.C7;

/** KTypesJvm.kt (C7.b) */
public final class KTypesJvm {

    /** a(LA7/d;)Lkotlin/reflect/KClass; */
    public static Object getJvmErasure(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.kotlin.reflect.KClass ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.reflect.KClass.class);
                    block = 16; continue;
                case 2:
                    i0 = (arg1 instanceof api.A7.KTypeParameter ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.A7.KTypeParameter.class);
                    arg1 = ((api.A7.KTypeParameter) arg1).getUpperBounds();
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 11; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.A7.KType.class);
                    o4 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.D7.KTypeImpl.class);
                    o3 = ((api.D7.KTypeImpl) o3).n();
                    o3 = ((api.A8.KotlinType$G) o3).J0();
                    o3 = ((api.A8.TypeConstructor) o3).r();
                    i4 = (o3 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o2 = o3;
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                case 7:
                    if (o2 == null) { block = 4; continue; }
                case 8:
                    o3 = ((api.J7.ClassDescriptor) o2).j();
                    o4 = api.J7.ClassKind.INTERFACE;
                    if (o3 == o4) { block = 4; continue; }
                case 9:
                    o2 = ((api.J7.ClassDescriptor) o2).j();
                    o3 = api.J7.ClassKind.ANNOTATION_CLASS;
                    if (o2 == o3) { block = 4; continue; }
                case 10:
                    o2 = o1;
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.A7.KType.class);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    arg1 = api.f7.q.n0(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.A7.KType.class);
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    arg1 = api.C7.KTypesJvm.getJvmErasure(o2);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Object.class;
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                case 16:
                    return arg1;
                case 17:
                    o0 = api.D7.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot calculate JVM erasure for type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(LA7/n;)Lkotlin/reflect/KClass; */
    public static Object getJvmErasure2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A7.KType) arg1).e();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.C7.KTypesJvm.getJvmErasure2(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.D7.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot calculate JVM erasure for type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
