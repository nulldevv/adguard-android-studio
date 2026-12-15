package lowered.B8;

/** utils.kt (B8.y) */
public final class y {

    /** a(LA8/G;)LA8/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.G8.b.a(arg1);
        arg1 = ((api.G8.a) arg1).d();
        arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
        return arg1;
    }

    /** b(LA8/h0;)Ljava/lang/String; */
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
                    api.B8.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "hashCode: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.Object) arg1).$hashCode();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.B8.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "javaClass: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Class) o3).getCanonicalName();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.B8.y.c(o1, o0);
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "fqName: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = api.l8.c.g;
                    o3 = ((api.l8.c) o3).q(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.B8.y.c(o1, o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Class) o3).getCanonicalName();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.B8.y.c(o1, o0);
                    arg1 = ((api.J7.DeclarationDescriptor) arg1).b();
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        arg1 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        i0 = 10;
        ((api.java.lang.StringBuilder) arg2).append$3(i0);
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return arg2;
    }

    /** d(LA8/G;LA8/G;LB8/v;)LA8/G; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "subtype";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "supertype";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "typeCheckingProcedureCallbacks";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    o1 = api.B8.s.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.B8.s) o1).$init(arg1, o2);
                    ((api.java.util.ArrayDeque) o0).add(o1);
                    arg1 = ((api.A8.KotlinType$G) arg2).J0();
                case 1:
                    iA1 = ((api.java.util.ArrayDeque) o0).isEmpty();
                    if (iA1 != 0) { block = 25; continue; }
                case 2:
                    arg2 = ((api.java.util.ArrayDeque) o0).poll();
                    arg2 = bridge.Runtime.cast(arg2, api.B8.s.class);
                    o1 = ((api.B8.s) arg2).b();
                    o3 = ((api.A8.KotlinType$G) o1).J0();
                    i4 = ((api.B8.TypeCheckingProcedureCallbacks) arg3).a(o3, arg1);
                    if (i4 == 0) { block = 22; continue; }
                case 3:
                    i0 = ((api.A8.KotlinType$G) o1).K0();
                    arg2 = ((api.B8.s) arg2).a();
                case 4:
                    if (arg2 == null) { block = 19; continue; }
                case 5:
                    o3 = ((api.B8.s) arg2).b();
                    o4 = ((api.A8.KotlinType$G) o3).H0();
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
                    o5 = bridge.Runtime.cast(o5, api.A8.TypeProjection.class);
                    o5 = ((api.A8.TypeProjection) o5).a();
                    o8 = api.A8.Variance.INVARIANT;
                    if (o5 == o8) { block = 9; continue; }
                case 11:
                    o4 = api.A8.TypeSubstitution$i0.c;
                    o4 = ((api.A8.TypeSubstitution$a$i0$a) o4).a(o3);
                    o4 = api.n8.CapturedTypeConstructor$d.f(o4, i7, i6, o2);
                    o4 = ((api.A8.TypeSubstitution$o0) o4).c();
                    o1 = ((api.A8.TypeSubstitutor) o4).n(o1, o8);
                    o4 = "safeSubstitute(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    o1 = api.B8.y.a(o1);
                    block = 13; continue;
                case 12:
                    o4 = api.A8.TypeSubstitution$i0.c;
                    o4 = ((api.A8.TypeSubstitution$a$i0$a) o4).a(o3);
                    o4 = ((api.A8.TypeSubstitution$o0) o4).c();
                    o5 = api.A8.Variance.INVARIANT;
                    o1 = ((api.A8.TypeSubstitutor) o4).n(o1, o5);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                case 13:
                    if (i0 != 0) { block = 17; continue; }
                case 14:
                    i0 = ((api.A8.KotlinType$G) o3).K0();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i7;
                    block = 18; continue;
                case 17:
                    i0 = i6;
                case 18:
                    arg2 = ((api.B8.s) arg2).a();
                    block = 4; continue;
                case 19:
                    arg2 = ((api.A8.KotlinType$G) o1).J0();
                    i2 = ((api.B8.TypeCheckingProcedureCallbacks) arg3).a(arg2, arg1);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.A8.TypeUtils.p(o1, i0);
                    return arg1;
                case 21:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type constructors should be equals!\nsubstitutedSuperType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.B8.y.b(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", \n\nsupertype: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.B8.y.b(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " \n";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.B8.TypeCheckingProcedureCallbacks) arg3).a(arg2, arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
                case 22:
                    o1 = ((api.A8.TypeConstructor) o3).p();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 23:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 24:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
                    o4 = api.B8.s.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    ((api.B8.s) o4).$init(o3, arg2);
                    ((api.java.util.ArrayDeque) o0).add(o4);
                    block = 23; continue;
                case 25:
                    return o2;
            }
        }
    }
}
