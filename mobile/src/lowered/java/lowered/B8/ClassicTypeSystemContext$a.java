package lowered.B8;

/** ClassicTypeSystemContext.kt (B8.b$a) */
public final class ClassicTypeSystemContext$a {

    /** A(LB8/b;LE8/n;)LE8/t; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.J7.TypeParameterDescriptor.class);
                    arg1 = ((api.J7.TypeParameterDescriptor) arg2).n();
                    arg2 = "getVariance(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = api.E8.TypeSystemContext$p.a(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** B(LB8/b;LE8/i;Li8/c;)Z */
    public static int B(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).getAnnotations();
                    iA0 = ((api.K7.Annotations$g) arg1).E0(arg3);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg3 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** C(LB8/b;LE8/n;LE8/m;)Z */
    public static int C(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    o0 = ", ";
                    o1 = "ClassicTypeSystemContext couldn\'t handle: ";
                    if (iA0 == 0) { block = 6; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = (arg3 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.J7.TypeParameterDescriptor.class);
                    arg3 = bridge.Runtime.cast(arg3, api.A8.TypeConstructor.class);
                    iA0 = 4;
                    i0 = 0;
                    o0 = null;
                    iA0 = api.F8.TypeUtils.m(arg2, arg3, o0, iA0, o0);
                    return iA0;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** D(LB8/b;LE8/j;LE8/j;)Z */
    public static int D(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "a";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "b";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    o0 = ", ";
                    o1 = "ClassicTypeSystemContext couldn\'t handle: ";
                    if (iA0 == 0) { block = 7; continue; }
                case 1:
                    iA0 = (arg3 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 6; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).H0();
                    arg3 = bridge.Runtime.cast(arg3, api.A8.KotlinType$O.class);
                    arg2 = ((api.A8.KotlinType$G) arg3).H0();
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg3).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** E(LB8/b;Ljava/util/List;)LE8/i; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        arg1 = "types";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = api.B8.d.a(arg2);
        return arg1;
    }

    /** F(LB8/b;LE8/m;)Z */
    public static int F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = api.G7.StandardNames$a.b;
                    iA0 = api.G7.KotlinBuiltIns.w0(arg2, arg1);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** G(LB8/b;LE8/m;)Z */
    public static int G(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    iA0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** H(LB8/b;LE8/m;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 11; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    iA1 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return iA1;
                case 6:
                    i0 = api.J7.ModalityUtils.a(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.J7.ClassDescriptor) arg1).j();
                    o1 = api.J7.ClassKind.ENUM_ENTRY;
                    if (o0 == o1) { block = 10; continue; }
                case 8:
                    arg1 = ((api.J7.ClassDescriptor) arg1).j();
                    o0 = api.J7.ClassKind.ANNOTATION_CLASS;
                    if (arg1 == o0) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                case 10:
                    return iA1;
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** I(LB8/b;LE8/m;)Z */
    public static int I(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    iA0 = ((api.A8.TypeConstructor) arg2).s();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** J(LB8/b;LE8/i;)Z */
    public static int J(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    iA0 = api.A8.KotlinType$I.a(arg2);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** K(LB8/b;LE8/m;)Z */
    public static int K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 7; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    iA1 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.J7.ClassDescriptor) arg1).t0();
                case 6:
                    iA0 = (o0 instanceof api.J7.InlineClassRepresentation ? 1 : 0);
                    return iA0;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** L(LB8/b;LE8/m;)Z */
    public static int L(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = (arg2 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** M(LB8/b;LE8/m;)Z */
    public static int M(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = (arg2 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** N(LB8/b;LE8/j;)Z */
    public static int N(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    iA0 = ((api.A8.KotlinType$G) arg2).K0();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** O(LB8/b;LE8/i;)Z */
    public static int O(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = "$receiver";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        iA0 = (arg2 instanceof api.A8.TypeCapabilities$L ? 1 : 0);
        return iA0;
    }

    /** P(LB8/b;LE8/m;)Z */
    public static int P(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = api.G7.StandardNames$a.c;
                    iA0 = api.G7.KotlinBuiltIns.w0(arg2, arg1);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** Q(LB8/b;LE8/i;)Z */
    public static int Q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    iA0 = api.A8.TypeUtils.l(arg2);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** R(LB8/b;LE8/d;)Z */
    public static int R(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = "$receiver";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        iA0 = (arg2 instanceof api.n8.a ? 1 : 0);
        return iA0;
    }

    /** S(LB8/b;LE8/j;)Z */
    public static int S(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    iA0 = api.G7.KotlinBuiltIns.s0(arg2);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** T(LB8/b;LE8/d;)Z */
    public static int T(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$i.class);
                    iA0 = ((api.B8.NewCapturedType$i) arg2).V0();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** U(LB8/b;LE8/i;)Z */
    public static int U(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = (arg2 instanceof api.A8.RawType ? 1 : 0);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** V(LB8/b;LE8/j;)Z */
    public static int V(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    i0 = api.A8.KotlinType$I.a(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
                    o1 = ((api.A8.KotlinType$G) o0).J0();
                    o1 = ((api.A8.TypeConstructor) o1).r();
                    i1 = (o1 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.A8.KotlinType$G) o0).J0();
                    o1 = ((api.A8.TypeConstructor) o1).r();
                    if (o1 != null) { block = 9; continue; }
                case 4:
                    i1 = (arg2 instanceof api.n8.a ? 1 : 0);
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    i1 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (i1 != 0) { block = 9; continue; }
                case 6:
                    i1 = (arg2 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (i1 != 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.A8.KotlinType$G) o0).J0();
                    i0 = (o0 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    iA0 = api.B8.ClassicTypeSystemContext$a.W(arg1, arg2);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = 1;
                    block = 11; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                case 11:
                    return iA0;
                case 12:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** W(LB8/b;LE8/j;)Z */
    public static int W(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.A8.TypeWithEnhancement$S ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeWithEnhancement$S.class);
                    arg2 = ((api.A8.TypeWithEnhancement$S) arg2).V0();
                    iA0 = ((api.B8.ClassicTypeSystemContext$b) arg1).d(arg2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** X(LB8/b;LE8/l;)Z */
    public static int X(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeProjection ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeProjection.class);
                    iA0 = ((api.A8.TypeProjection) arg2).b();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** Y(LB8/b;LE8/j;)Z */
    public static int Y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    iA0 = api.F8.TypeUtils.p(arg2);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** Z(LB8/b;LE8/j;)Z */
    public static int Z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    iA0 = api.F8.TypeUtils.q(arg2);
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a(LB8/b;LE8/m;LE8/m;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "c1";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "c2";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    o0 = ", ";
                    o1 = "ClassicTypeSystemContext couldn\'t handle: ";
                    if (iA0 == 0) { block = 4; continue; }
                case 1:
                    iA0 = (arg3 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, arg3);
                    return iA0;
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg3).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a0(LB8/b;LE8/i;)Z */
    public static int a0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$w0 ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$w0.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).J0();
                    iA0 = (arg1 instanceof api.B8.n ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** b(LB8/b;LE8/i;)I */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).H0();
                    iA0 = ((api.java.util.List) arg1).size();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** b0(LB8/b;LE8/m;)Z */
    public static int b0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    iA1 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA0 = api.G7.KotlinBuiltIns.B0(arg1);
                    i0 = 1;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    iA1 = i0;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(LB8/b;LE8/j;)LE8/k; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.E8.TypeSystemContext$k.class);
                    return arg2;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c0(LB8/b;LE8/g;)LE8/j; */
    public static Object c0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$A.class);
                    arg1 = ((api.A8.KotlinType$A) arg2).R0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** d(LB8/b;LE8/j;)LE8/d; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = (arg2 instanceof api.A8.TypeWithEnhancement$S ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeWithEnhancement$S.class);
                    arg2 = ((api.A8.TypeWithEnhancement$S) arg2).V0();
                    arg1 = ((api.B8.ClassicTypeSystemContext$b) arg1).a(arg2);
                    block = 6; continue;
                case 3:
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$i.class);
                    arg1 = arg2;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** d0(LB8/b;LE8/d;)LE8/i; */
    public static Object d0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$i.class);
                    arg1 = ((api.B8.NewCapturedType$i) arg2).U0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(LB8/b;LE8/j;)LE8/e; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    iA0 = (arg2 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.SpecialTypes$p.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg2 = null;
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e0(LB8/b;LE8/i;)LE8/i; */
    public static Object e0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$w0 ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$w0.class);
                    arg1 = api.B8.ClassicTypeSystemContext$c.a(arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** f(LB8/b;LE8/g;)LE8/f; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    iA0 = (arg2 instanceof api.A8.v ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.v.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg2 = null;
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** f0(LB8/b;ZZ)LA8/g0; */
    public static Object f0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 24;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i0 = arg2;
        i1 = arg3;
        o2 = arg1;
        arg1 = api.B8.ClassicTypeCheckerState.b(i0, i1, o2, o3, o4, i5, o6);
        return arg1;
    }

    /** g(LB8/b;LE8/i;)LE8/g; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).M0();
                    iA1 = (arg1 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$A.class);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** g0(LB8/b;LE8/e;)LE8/j; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.SpecialTypes$p.class);
                    arg1 = ((api.A8.SpecialTypes$p) arg2).V0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** h(LB8/b;LE8/i;)LE8/j; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).M0();
                    iA1 = (arg1 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** h0(LB8/b;LE8/m;)I */
    public static int h0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).getParameters();
                    iA0 = ((api.java.util.List) arg1).size();
                    return iA0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** i(LB8/b;LE8/i;)LE8/l; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = api.F8.TypeUtils.a(arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** i0(LB8/b;LE8/j;)Ljava/util/Collection; */
    public static Object i0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.B8.ClassicTypeSystemContext$b) arg1).c(arg2);
                    i0 = (arg1 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.IntegerLiteralTypeConstructor.class);
                    arg1 = ((api.o8.IntegerLiteralTypeConstructor) arg1).g();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** j(LB8/b;LE8/j;LE8/b;)LE8/j; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "status";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg1 = api.B8.NewCapturedType$k.b(arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg3 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** j0(LB8/b;LE8/c;)LE8/l; */
    public static Object j0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$j ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$j.class);
                    arg1 = ((api.B8.NewCapturedType$j) arg2).b();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** k(LB8/b;LE8/d;)LE8/b; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$i.class);
                    arg1 = ((api.B8.NewCapturedType$i) arg2).S0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** k0(LB8/b;LE8/j;)LA8/g0$c; */
    public static Object k0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.A8.TypeSubstitution$i0.c;
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg2 = ((api.A8.TypeSubstitution$a$i0$a) o0).a(arg2);
                    arg2 = ((api.A8.TypeSubstitution$o0) arg2).c();
                    o0 = api.B8.ClassicTypeSystemContext$a$a.$allocate();
                    ((api.B8.ClassicTypeSystemContext$a$a) o0).$init(arg1, arg2);
                    return o0;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** l(LB8/b;LE8/j;LE8/j;)LE8/i; */
    public static Object l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lowerBound";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "upperBound";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    o1 = ", ";
                    o2 = "ClassicTypeSystemContext couldn\'t handle: ";
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg3 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg3 = bridge.Runtime.cast(arg3, api.A8.KotlinType$O.class);
                    arg1 = api.A8.KotlinTypeFactory$H.d(arg2, arg3);
                    return arg1;
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** l0(LB8/b;LE8/m;)Ljava/util/Collection; */
    public static Object l0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).p();
                    arg2 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** m(LB8/b;LE8/i;I)LE8/l; */
    public static Object m(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).H0();
                    arg1 = ((api.java.util.List) arg1).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$l.class);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    oA2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** m0(LB8/b;LE8/d;)LE8/c; */
    public static Object m0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.NewCapturedType$i.class);
                    arg1 = ((api.B8.NewCapturedType$i) arg2).T0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** n(LB8/b;LE8/i;)Ljava/util/List; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).H0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** n0(LB8/b;LE8/j;)LE8/m; */
    public static Object n0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg1 = ((api.A8.KotlinType$G) arg2).J0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** o(LB8/b;LE8/m;)Li8/d; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** o0(LB8/b;LE8/g;)LE8/j; */
    public static Object o0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$A.class);
                    arg1 = ((api.A8.KotlinType$A) arg2).S0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** p(LB8/b;LE8/m;I)LE8/n; */
    public static Object p(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).getParameters();
                    arg1 = ((api.java.util.List) arg1).get(arg3);
                    arg2 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$n.class);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    oA2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** p0(LB8/b;LE8/i;Z)LE8/i; */
    public static Object p0(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.E8.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.E8.TypeSystemContext$j.class);
                    arg1 = ((api.B8.ClassicTypeSystemContext$b) arg1).e(arg2, arg3);
                    block = 4; continue;
                case 2:
                    i0 = (arg2 instanceof api.E8.TypeSystemContext$g ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.E8.TypeSystemContext$g.class);
                    o0 = ((api.B8.ClassicTypeSystemContext$b) arg1).g(arg2);
                    o0 = ((api.B8.ClassicTypeSystemContext$b) arg1).e(o0, arg3);
                    arg2 = ((api.B8.ClassicTypeSystemContext$b) arg1).b(arg2);
                    arg2 = ((api.B8.ClassicTypeSystemContext$b) arg1).e(arg2, arg3);
                    arg1 = ((api.B8.ClassicTypeSystemContext$b) arg1).l(o0, arg2);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "sealed";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(LB8/b;LE8/m;)Ljava/util/List; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).getParameters();
                    arg2 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** q0(LB8/b;LE8/j;Z)LE8/j; */
    public static Object q0(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg1 = ((api.A8.KotlinType$O) arg2).Q0(arg3);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    oA2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** r(LB8/b;LE8/m;)LG7/i; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = api.G7.KotlinBuiltIns.P(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** s(LB8/b;LE8/m;)LG7/i; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = api.G7.KotlinBuiltIns.S(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** t(LB8/b;LE8/n;)LE8/i; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.J7.TypeParameterDescriptor.class);
                    arg1 = api.F8.TypeUtils.j(arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** u(LB8/b;LE8/l;)LE8/i; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeProjection ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeProjection.class);
                    arg1 = ((api.A8.TypeProjection) arg2).getType();
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** v(LB8/b;LE8/s;)LE8/n; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.B8.n ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.B8.n.class);
                    arg1 = ((api.B8.n) arg2).a();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** w(LB8/b;LE8/m;)LE8/n; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    iA1 = (arg1 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeParameterDescriptor.class);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** x(LB8/b;LE8/i;)LE8/i; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    arg1 = api.m8.h.k(arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** y(LB8/b;LE8/n;)Ljava/util/List; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.J7.TypeParameterDescriptor.class);
                    arg1 = ((api.J7.TypeParameterDescriptor) arg2).getUpperBounds();
                    arg2 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** z(LB8/b;LE8/l;)LE8/t; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "$receiver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    iA0 = (arg2 instanceof api.A8.TypeProjection ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeProjection.class);
                    arg1 = ((api.A8.TypeProjection) arg2).a();
                    arg2 = "getProjectionKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = api.E8.TypeSystemContext$p.a(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ClassicTypeSystemContext couldn\'t handle: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = api.kotlin.jvm.internal.Reflection.b(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
