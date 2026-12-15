package lowered.T7;

/** DescriptorResolverUtils.java (T7.a$a) */
public final class DescriptorResolverUtils$a {
    /** Lw8/r; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    public boolean c;

    /** <init>(Lw8/r;Ljava/util/Set;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.T7.DescriptorResolverUtils$a) self).a = arg1;
        ((api.T7.DescriptorResolverUtils$a) self).b = arg2;
        ((api.T7.DescriptorResolverUtils$a) self).c = arg3;
        ((api.m8.OverridingStrategy$j) self).$init();
        return;
    }

    /** f(I)V */
    public static void f(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = new api.java.lang.Object[i0];
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    if (arg1 == i3) { block = 8; continue; }
                case 1:
                    if (arg1 == i5) { block = 7; continue; }
                case 2:
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    o6 = "fakeOverride";
                    ((Object[]) o1)[i4] = o6;
                    block = 9; continue;
                case 5:
                    o6 = "overridden";
                    ((Object[]) o1)[i4] = o6;
                    block = 9; continue;
                case 6:
                    o6 = "member";
                    ((Object[]) o1)[i4] = o6;
                    block = 9; continue;
                case 7:
                    o6 = "fromCurrent";
                    ((Object[]) o1)[i4] = o6;
                    block = 9; continue;
                case 8:
                    o6 = "fromSuper";
                    ((Object[]) o1)[i4] = o6;
                case 9:
                    o4 = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
                    ((Object[]) o1)[i3] = o4;
                    if (arg1 == i3) { block = 15; continue; }
                case 10:
                    if (arg1 == i5) { block = 15; continue; }
                case 11:
                    if (arg1 == i0) { block = 14; continue; }
                case 12:
                    if (arg1 == i2) { block = 14; continue; }
                case 13:
                    oA0 = "addFakeOverride";
                    ((Object[]) o1)[i5] = oA0;
                    block = 16; continue;
                case 14:
                    oA0 = "setOverriddenDescriptors";
                    ((Object[]) o1)[i5] = oA0;
                    block = 16; continue;
                case 15:
                    oA0 = "conflict";
                    ((Object[]) o1)[i5] = oA0;
                case 16:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o1);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** a(LJ7/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.T7.DescriptorResolverUtils$a.f(i0);
                case 2:
                    o0 = api.T7.DescriptorResolverUtils$a$a.$allocate();
                    ((api.T7.DescriptorResolverUtils$a$a) o0).$init(self);
                    api.m8.OverridingUtil.K(arg1, o0);
                    o0 = ((api.T7.DescriptorResolverUtils$a) self).b;
                    ((api.java.util.Set) o0).add(arg1);
                    return;
            }
        }
    }

    /** d(LJ7/b;Ljava/util/Collection;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.T7.DescriptorResolverUtils$a.f(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.T7.DescriptorResolverUtils$a.f(i0);
                case 4:
                    i0 = ((api.T7.DescriptorResolverUtils$a) self).c;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    o1 = api.J7.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    if (o0 == o1) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.m8.OverridingStrategy$k) self).$parent$d(arg1, arg2);
                    return;
            }
        }
    }

    /** e(LJ7/b;LJ7/b;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    api.T7.DescriptorResolverUtils$a.f(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 2;
                    api.T7.DescriptorResolverUtils$a.f(iA1);
                case 4:
                    return;
            }
        }
    }
}
