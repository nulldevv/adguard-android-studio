package lowered.w8;

/** DeserializedPackageFragment.kt (w8.o) */
public abstract class DeserializedPackageFragment {
    /** Lz8/n; */
    public Object n;

    /** G0()Lw8/h; */
    public abstract Object G0();

    /** I0(Lw8/k;)V */
    public abstract void I0(Object arg1);

    /** <init>(Li8/c;Lz8/n;LJ7/H;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.M7.PackageFragmentDescriptorImpl) self).$init(arg3, arg1);
        ((api.w8.DeserializedPackageFragment) self).n = arg2;
        return;
    }

    /** H0(Li8/f;)Z */
    public static int H0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.PackageFragmentDescriptor) self).p();
                    i1 = (o0 instanceof api.y8.DeserializedMemberScope ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.y8.DeserializedMemberScope.class);
                    o0 = ((api.y8.DeserializedMemberScope) o0).q();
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
