package lowered.U7;

/** JavaForKotlinOverridePropertyDescriptor.kt (U7.d) */
public final class JavaForKotlinOverridePropertyDescriptor {
    /** LJ7/a0; */
    public Object M;
    /** LJ7/a0; */
    public Object N;
    /** LJ7/V; */
    public Object O;

    /** <init>(LJ7/e;LJ7/a0;LJ7/a0;LJ7/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i5 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o12 = self;
                    o13 = arg2;
                    o14 = arg3;
                    o15 = arg4;
                    o0 = "ownerDescriptor";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
                    o0 = "getterMethod";
                    api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
                    o0 = "overriddenProperty";
                    api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
                    o0 = api.K7.Annotations$g.a;
                    o2 = ((api.K7.Annotations$a$g$a) o0).b();
                    o3 = ((api.J7.MemberDescriptor) arg2).k();
                    o4 = ((api.J7.MemberDescriptor) arg2).getVisibility();
                    if (o14 == null) { block = 3; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    i5 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o6 = ((api.J7.Named) arg4).getName();
                    o7 = ((api.J7.DeclarationDescriptorWithSource) arg2).getSource();
                    o9 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = self;
                    o1 = arg1;
                    ((api.U7.JavaPropertyDescriptor) o0).$init(o1, o2, o3, o4, i5, o6, o7, o8, o9, i10, o11);
                    ((api.U7.JavaForKotlinOverridePropertyDescriptor) o12).M = o13;
                    ((api.U7.JavaForKotlinOverridePropertyDescriptor) o12).N = o14;
                    ((api.U7.JavaForKotlinOverridePropertyDescriptor) o12).O = o15;
                    return;
            }
        }
    }
}
