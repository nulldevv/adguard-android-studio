package lowered.J7;

/** utils.kt (J7.y) */
public final class y {

    /** a(LI7/G;)LI7/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.O7.b.a(arg1);
        arg1 = ((api.O7.a) arg1).d();
        arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$G.class);
        return arg1;
    }

    /** b(LI7/h0;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.J7.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "hashCode: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.Object) arg1).$hashCode();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.J7.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "javaClass: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Class) o3).getCanonicalName();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.J7.y.c(o1, o0);
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "fqName: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = api.t7.c.g;
                    o3 = ((api.t7.c) o3).q(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.J7.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Class) o3).getCanonicalName();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.J7.y.c(o1, o0);
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        arg1 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, arg1);
        i0 = 10;
        ((api.java.lang.StringBuilder) arg2).append$2(i0);
        api.kotlin.jvm.internal.Intrinsics.e(arg2, arg1);
        return arg2;
    }

    /** d(LI7/G;LI7/G;LJ7/v;)LI7/G; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "subtype";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "supertype";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "typeCheckingProcedureCallbacks";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    o1 = api.J7.s.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.J7.s) o1).$init(arg1, o2);
                    ((api.java.util.ArrayDeque) o0).add(o1);
                    arg1 = ((api.I7.KotlinType$G) arg2).J0();
                case 1:
                    iA1 = ((api.java.util.ArrayDeque) o0).isEmpty();
                    if (iA1 != 0) { block = 25; continue; }
                case 2:
                    arg2 = ((api.java.util.ArrayDeque) o0).poll();
                    arg2 = bridge.Runtime.cast(arg2, api.J7.s.class);
                    o1 = ((api.J7.s) arg2).b();
                    o3 = ((api.I7.KotlinType$G) o1).J0();
                    i4 = ((api.J7.TypeCheckingProcedureCallbacks) arg3).a(o3, arg1);
                    if (i4 == 0) { block = 22; continue; }
                case 3:
                    i0 = ((api.I7.KotlinType$G) o1).K0();
                    arg2 = ((api.J7.s) arg2).a();
                case 4:
                    if (arg2 == null) { block = 19; continue; }
                case 5:
                    o3 = ((api.J7.s) arg2).b();
                    o4 = ((api.I7.KotlinType$G) o3).H0();
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 12; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.I7.TypeProjection.class);
                    o5 = ((api.I7.TypeProjection) o5).a();
                    o8 = api.I7.Variance.INVARIANT;
                    if (o5 == o8) { block = 9; continue; }
                case 11:
                    o4 = api.I7.TypeSubstitution$i0.c;
                    o4 = ((api.I7.TypeSubstitution$a$i0$a) o4).a(o3);
                    o4 = api.v7.CapturedTypeConstructor$d.f(o4, i7, i6, o2);
                    o4 = ((api.I7.TypeSubstitution$o0) o4).c();
                    o1 = ((api.I7.TypeSubstitutor) o4).n(o1, o8);
                    o4 = "safeSubstitute(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    o1 = api.J7.y.a(o1);
                    block = 13; continue;
                case 12:
                    o4 = api.I7.TypeSubstitution$i0.c;
                    o4 = ((api.I7.TypeSubstitution$a$i0$a) o4).a(o3);
                    o4 = ((api.I7.TypeSubstitution$o0) o4).c();
                    o5 = api.I7.Variance.INVARIANT;
                    o1 = ((api.I7.TypeSubstitutor) o4).n(o1, o5);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                case 13:
                    if (i0 != 0) { block = 17; continue; }
                case 14:
                    i0 = ((api.I7.KotlinType$G) o3).K0();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i7;
                    block = 18; continue;
                case 17:
                    i0 = i6;
                case 18:
                    arg2 = ((api.J7.s) arg2).a();
                    block = 4; continue;
                case 19:
                    arg2 = ((api.I7.KotlinType$G) o1).J0();
                    i2 = ((api.J7.TypeCheckingProcedureCallbacks) arg3).a(arg2, arg1);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.I7.TypeUtils.p(o1, i0);
                    return arg1;
                case 21:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type constructors should be equals!\nsubstitutedSuperType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.J7.y.b(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", \n\nsupertype: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.J7.y.b(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " \n";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.J7.TypeCheckingProcedureCallbacks) arg3).a(arg2, arg1);
                    ((api.java.lang.StringBuilder) o1).append$3(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
                case 22:
                    o1 = ((api.I7.TypeConstructor) o3).o();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 23:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 24:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
                    o4 = api.J7.s.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.J7.s) o4).$init(o3, arg2);
                    ((api.java.util.ArrayDeque) o0).add(o4);
                    block = 23; continue;
                case 25:
                    return o2;
            }
        }
    }
}
