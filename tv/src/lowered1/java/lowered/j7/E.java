package lowered.j7;

/** typeSignatureMapping.kt (j7.E) */
public final class E {

    /** a(Lj7/p;Ljava/lang/Object;Z)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "possiblyPrimitiveType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.j7.p) arg1).e(arg2);
                case 2:
                    return arg2;
            }
        }
    }

    /** b(LI7/r0;LM7/i;Lj7/p;Lj7/D;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "typeFactory";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = ((api.M7.TypeSystemContext$o) arg1).n(arg2);
                    i1 = ((api.M7.TypeSystemContext$o) arg1).Y(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o1 = ((api.I7.TypeSystemCommonBackendContext) arg1).i0(o0);
                    if (o1 == null) { block = 9; continue; }
                case 3:
                    arg4 = ((api.j7.p) arg3).b(o1);
                    i0 = ((api.M7.TypeSystemContext$o) arg1).c0(arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    iA0 = api.i7.s.c(arg1, arg2);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA0 = 1;
                case 8:
                    arg1 = api.j7.E.a(arg3, arg4, iA0);
                    return arg1;
                case 9:
                    arg2 = ((api.I7.TypeSystemCommonBackendContext) arg1).o0(o0);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    iA3 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA3);
                    arg2 = api.z7.JvmPrimitiveType.get$2(arg2);
                    arg2 = ((api.z7.JvmPrimitiveType) arg2).getDesc();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = ((api.j7.p) arg3).c(arg1);
                    return arg1;
                case 11:
                    iA1 = ((api.I7.TypeSystemCommonBackendContext) arg1).p0(o0);
                    if (iA1 == 0) { block = 25; continue; }
                case 12:
                    arg1 = ((api.I7.TypeSystemCommonBackendContext) arg1).C0(o0);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    arg2 = api.Q6.JavaToKotlinClassMap.a;
                    arg1 = ((api.Q6.JavaToKotlinClassMap) arg2).n(arg1);
                    block = 15; continue;
                case 14:
                    arg1 = o2;
                case 15:
                    if (arg1 == null) { block = 25; continue; }
                case 16:
                    iA1 = ((api.j7.TypeMappingMode) arg4).a();
                    if (iA1 != 0) { block = 24; continue; }
                case 17:
                    arg2 = api.Q6.JavaToKotlinClassMap.a;
                    arg2 = ((api.Q6.JavaToKotlinClassMap) arg2).i();
                    iA3 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (iA3 == 0) { block = 20; continue; }
                case 18:
                    iA3 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA3 == 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 21:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 24; continue; }
                case 22:
                    arg4 = ((api.java.util.Iterator) arg2).next();
                    arg4 = bridge.Runtime.cast(arg4, api.Q6.JavaToKotlinClassMap$a.class);
                    arg4 = ((api.Q6.JavaToKotlinClassMap$a) arg4).d();
                    iA3 = api.kotlin.jvm.internal.Intrinsics.a(arg4, arg1);
                    if (iA3 == 0) { block = 21; continue; }
                case 23:
                    return o2;
                case 24:
                    arg1 = api.z7.JvmClassName.b(arg1);
                    arg1 = ((api.z7.JvmClassName) arg1).f();
                    arg2 = "getInternalName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = ((api.j7.p) arg3).d(arg1);
                    return arg1;
                case 25:
                    return o2;
            }
        }
    }
}
