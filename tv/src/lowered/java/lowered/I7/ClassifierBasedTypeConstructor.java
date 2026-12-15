package lowered.I7;

/** ClassifierBasedTypeConstructor.kt (I7.m) */
public abstract class ClassifierBasedTypeConstructor {
    public int a;

    /** e(LR6/h;)Z */
    public abstract boolean e(Object arg1);

    /** q()LR6/h; */
    public abstract Object q();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(LR6/h;LR6/h;)Z */
    public static int c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "first";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "second";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.R6.Named) arg1).getName();
                    o1 = ((api.R6.Named) arg2).getName();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    arg2 = ((api.R6.DeclarationDescriptorNonRoot) arg2).b();
                case 3:
                    i0 = 1;
                    if (arg1 == null) { block = 19; continue; }
                case 4:
                    if (arg2 == null) { block = 19; continue; }
                case 5:
                    i2 = (arg1 instanceof api.R6.ModuleDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    iA1 = (arg2 instanceof api.R6.ModuleDescriptor ? 1 : 0);
                    return iA1;
                case 7:
                    i2 = (arg2 instanceof api.R6.ModuleDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    i2 = (arg1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 10:
                    i2 = (arg2 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageFragmentDescriptor.class);
                    arg1 = ((api.R6.PackageFragmentDescriptor) arg1).d();
                    arg2 = bridge.Runtime.cast(arg2, api.R6.PackageFragmentDescriptor.class);
                    arg2 = ((api.R6.PackageFragmentDescriptor) arg2).d();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    i1 = i0;
                case 13:
                    return i1;
                case 14:
                    i0 = (arg2 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o0 = ((api.R6.Named) arg1).getName();
                    o2 = ((api.R6.Named) arg2).getName();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    arg2 = ((api.R6.DeclarationDescriptor) arg2).b();
                    block = 3; continue;
                case 19:
                    return i0;
            }
        }
    }

    /** d(LR6/h;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.K7.ErrorUtils.m(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    iA1 = api.u7.DescriptorUtils.E(arg1);
                    if (iA1 != 0) { block = 3; continue; }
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

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.I7.TypeConstructor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.java.lang.Object) arg1).$hashCode();
                    i2 = ((api.I7.ClassifierBasedTypeConstructor) self).$hashCode();
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.TypeConstructor.class);
                    o0 = ((api.I7.TypeConstructor) arg1).getParameters();
                    i0 = ((api.java.util.List) o0).size();
                    o2 = ((api.I7.TypeConstructor) self).getParameters();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.I7.ClassifierBasedTypeConstructor) self).q();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    i0 = ((api.I7.ClassifierBasedTypeConstructor) self).d(o0);
                    if (i0 == 0) { block = 14; continue; }
                case 11:
                    i0 = ((api.I7.ClassifierBasedTypeConstructor) self).d(arg1);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    iA1 = ((api.I7.ClassifierBasedTypeConstructor) self).e(arg1);
                    return iA1;
                case 14:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I7.ClassifierBasedTypeConstructor) self).a;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.I7.ClassifierBasedTypeConstructor) self).q();
                    i1 = ((api.I7.ClassifierBasedTypeConstructor) self).d(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.u7.DescriptorUtils.m(o0);
                    i0 = ((api.q7.FqNameUnsafe) o0).$hashCode();
                    block = 5; continue;
                case 4:
                    i0 = api.java.lang.System.identityHashCode(self);
                case 5:
                    ((api.I7.ClassifierBasedTypeConstructor) self).a = i0;
                    return i0;
            }
        }
    }
}
