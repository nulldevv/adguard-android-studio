package lowered.I7;

/** SpecialTypes.kt (I7.p$a) */
public final class SpecialTypes$a$p$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I7.SpecialTypes$a$p$a) self).$init();
        return;
    }

    /** c(LI7/p$a;LI7/w0;ZZILjava/lang/Object;)LI7/p; */
    public static Object c(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg1 = ((api.I7.SpecialTypes$a$p$a) arg1).b(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(LI7/w0;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    i0 = (o0 instanceof api.J7.n ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i0 = (o0 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = (arg1 instanceof api.J7.NewCapturedType$i ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA1 = (arg1 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** b(LI7/w0;ZZ)LI7/p; */
    public static Object b(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I7.SpecialTypes$p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.SpecialTypes$p.class);
                    block = 9; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != 0) { block = 6; continue; }
                case 3:
                    arg3 = ((api.I7.SpecialTypes$a$p$a) self).d(arg1, arg2);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o0;
                    block = 9; continue;
                case 6:
                    arg3 = (arg1 instanceof api.I7.KotlinType$A ? 1 : 0);
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    oA3 = arg1;
                    oA3 = bridge.Runtime.cast(oA3, api.I7.KotlinType$A.class);
                    o1 = ((api.I7.KotlinType$A) oA3).R0();
                    o1 = ((api.I7.KotlinType$G) o1).J0();
                    oA3 = ((api.I7.KotlinType$A) oA3).S0();
                    oA3 = ((api.I7.KotlinType$G) oA3).J0();
                    api.kotlin.jvm.internal.Intrinsics.a(o1, oA3);
                case 8:
                    oA3 = api.I7.SpecialTypes$p.$allocate();
                    arg1 = api.I7.D.c(arg1);
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.I7.KotlinType$O) arg1).Q0(i1);
                    ((api.I7.SpecialTypes$p) oA3).$init(arg1, arg2, o0);
                    arg1 = oA3;
                case 9:
                    return arg1;
            }
        }
    }

    /** d(LI7/w0;Z)Z */
    public static int d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I7.SpecialTypes$a$p$a) self).a(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.I7.TypeUtils.l(arg1);
                    return iA1;
                case 4:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = (o0 instanceof api.U6.TypeParameterDescriptorImpl ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.U6.TypeParameterDescriptorImpl.class);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    i1 = 1;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    i0 = ((api.U6.TypeParameterDescriptorImpl) o0).Q0();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    if (arg2 == 0) { block = 13; continue; }
                case 11:
                    oA2 = ((api.I7.KotlinType$G) arg1).J0();
                    oA2 = ((api.I7.TypeConstructor) oA2).q();
                    arg2 = (oA2 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    iA1 = api.I7.TypeUtils.l(arg1);
                    return iA1;
                case 13:
                    oA2 = api.J7.NewKotlinTypeChecker$o.a;
                    iA1 = ((api.J7.NewKotlinTypeChecker$o) oA2).a(arg1);
                    iA1 = iA1 ^ i1;
                    return iA1;
            }
        }
    }
}
