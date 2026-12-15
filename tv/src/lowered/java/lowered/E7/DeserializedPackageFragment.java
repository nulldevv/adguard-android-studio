package lowered.E7;

/** DeserializedPackageFragment.kt (E7.o) */
public abstract class DeserializedPackageFragment {
    /** LH7/n; */
    public Object n;

    /** G0()LE7/h; */
    public abstract Object G0();

    /** I0(LE7/k;)V */
    public abstract void I0(Object arg1);

    /** <init>(Lq7/c;LH7/n;LR6/H;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.U6.PackageFragmentDescriptorImpl) self).$init(arg3, arg1);
        ((api.E7.DeserializedPackageFragment) self).n = arg2;
        return;
    }

    /** H0(Lq7/f;)Z */
    public static int H0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.PackageFragmentDescriptor) self).o();
                    i1 = (o0 instanceof api.G7.DeserializedMemberScope ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.G7.DeserializedMemberScope.class);
                    o0 = ((api.G7.DeserializedMemberScope) o0).q();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 == 0) { block = 3; continue; }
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
}
