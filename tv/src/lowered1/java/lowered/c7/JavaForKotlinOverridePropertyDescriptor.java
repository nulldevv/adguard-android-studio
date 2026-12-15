package lowered.c7;

/** JavaForKotlinOverridePropertyDescriptor.kt (c7.d) */
public final class JavaForKotlinOverridePropertyDescriptor {
    /** LR6/a0; */
    public Object M;
    /** LR6/a0; */
    public Object N;
    /** LR6/V; */
    public Object O;

    /** <init>(LR6/e;LR6/a0;LR6/a0;LR6/V;)V */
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
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o0 = "getterMethod";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
                    o0 = "overriddenProperty";
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
                    o0 = api.S6.Annotations$g.b;
                    o2 = ((api.S6.Annotations$a$g$a) o0).b();
                    o3 = ((api.R6.MemberDescriptor) arg2).k();
                    o4 = ((api.R6.MemberDescriptor) arg2).getVisibility();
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
                    o6 = ((api.R6.Named) arg4).getName();
                    o7 = ((api.R6.DeclarationDescriptorWithSource) arg2).getSource();
                    o9 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = self;
                    o1 = arg1;
                    ((api.c7.JavaPropertyDescriptor) o0).$init(o1, o2, o3, o4, i5, o6, o7, o8, o9, i10, o11);
                    ((api.c7.JavaForKotlinOverridePropertyDescriptor) o12).M = o13;
                    ((api.c7.JavaForKotlinOverridePropertyDescriptor) o12).N = o14;
                    ((api.c7.JavaForKotlinOverridePropertyDescriptor) o12).O = o15;
                    return;
            }
        }
    }
}
