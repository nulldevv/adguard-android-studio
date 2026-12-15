package lowered.m8;

/** DescriptorFactory.java (m8.e$a) */
public final class DescriptorFactory$a {

    /** <init>(LJ7/e;LJ7/b0;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.m8.DescriptorFactory$a.G(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.m8.DescriptorFactory$a.G(i0);
                case 4:
                    o0 = api.K7.Annotations$g.a;
                    o4 = ((api.K7.Annotations$a$g$a) o0).b();
                    i5 = 1;
                    o6 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    i3 = 0;
                    o3 = null;
                    o1 = self;
                    o2 = arg1;
                    o7 = arg2;
                    ((api.M7.ClassConstructorDescriptorImpl) o1).$init(o2, o3, o4, i5, o6, o7);
                    arg2 = api.java.util.Collections.emptyList();
                    arg1 = api.m8.DescriptorUtils.k(arg1, arg3);
                    ((api.M7.ClassConstructorDescriptorImpl) self).n1(arg2, arg1);
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == i2) { block = 2; continue; }
                case 1:
                    oA0 = "containingClass";
                    ((Object[]) o0)[i1] = oA0;
                    block = 3; continue;
                case 2:
                    oA0 = "source";
                    ((Object[]) o0)[i1] = oA0;
                case 3:
                    oA0 = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
                    ((Object[]) o0)[i2] = oA0;
                    arg1 = 2;
                    o1 = "<init>";
                    ((Object[]) o0)[arg1] = o1;
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }
}
