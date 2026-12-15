package lowered.T7;

/** DescriptorResolverUtils.java (T7.a) */
public final class DescriptorResolverUtils {

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 18;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = 3;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                    i5 = 0;
                    o5 = null;
                    switch (arg1) {
                        case 1: block = 14; continue;
                        case 2: block = 13; continue;
                        case 3: block = 12; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 7; continue;
                        case 7: block = 14; continue;
                        case 8: block = 13; continue;
                        case 9: block = 12; continue;
                        case 10: block = 11; continue;
                        case 11: block = 10; continue;
                        case 12: block = 7; continue;
                        case 13: block = 14; continue;
                        case 14: block = 13; continue;
                        case 15: block = 12; continue;
                        case 16: block = 11; continue;
                        case 17: block = 10; continue;
                        case 18: block = 9; continue;
                        case 19: block = 7; continue;
                        case 20: block = 8; continue;
                    }
                case 7:
                    o6 = "name";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 8:
                    o6 = "annotationClass";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 9:
                    ((Object[]) o3)[i5] = o4;
                    block = 15; continue;
                case 10:
                    o6 = "overridingUtil";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 11:
                    o6 = "errorReporter";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 12:
                    o6 = "classDescriptor";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 13:
                    o6 = "membersFromCurrent";
                    ((Object[]) o3)[i5] = o6;
                    block = 15; continue;
                case 14:
                    o6 = "membersFromSupertypes";
                    ((Object[]) o3)[i5] = o6;
                case 15:
                    o5 = "resolveOverrides";
                    i6 = 1;
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    ((Object[]) o3)[i6] = o4;
                    block = 18; continue;
                case 17:
                    ((Object[]) o3)[i6] = o5;
                case 18:
                    switch (arg1) {
                        case 6: block = 22; continue;
                        case 7: block = 22; continue;
                        case 8: block = 22; continue;
                        case 9: block = 22; continue;
                        case 10: block = 22; continue;
                        case 11: block = 22; continue;
                        case 12: block = 21; continue;
                        case 13: block = 21; continue;
                        case 14: block = 21; continue;
                        case 15: block = 21; continue;
                        case 16: block = 21; continue;
                        case 17: block = 21; continue;
                        case 18: block = 23; continue;
                        case 19: block = 20; continue;
                        case 20: block = 20; continue;
                    }
                case 19:
                    o4 = "resolveOverridesForNonStaticMembers";
                    ((Object[]) o3)[i2] = o4;
                    block = 23; continue;
                case 20:
                    o4 = "getAnnotationParameterByName";
                    ((Object[]) o3)[i2] = o4;
                    block = 23; continue;
                case 21:
                    ((Object[]) o3)[i2] = o5;
                    block = 23; continue;
                case 22:
                    o4 = "resolveOverridesForStaticMembers";
                    ((Object[]) o3)[i2] = o4;
                case 23:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 25; continue; }
                case 24:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 26; continue;
                case 25:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 26:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Li8/f;LJ7/e;)LJ7/k0; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 4:
                    arg2 = ((api.J7.ClassDescriptor) arg2).g();
                    i0 = ((api.java.util.Collection) arg2).size();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                    arg2 = ((api.java.util.Iterator) arg2).next();
                    arg2 = bridge.Runtime.cast(arg2, api.J7.ClassConstructorDescriptor.class);
                    arg2 = ((api.J7.CallableDescriptor) arg2).i();
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    o1 = ((api.J7.Named) o0).getName();
                    i1 = ((api.i8.Name) o1).$equals(arg1);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    return o0;
                case 10:
                    return o2;
            }
        }
    }

    /** c(Li8/f;Ljava/util/Collection;Ljava/util/Collection;LJ7/e;Lw8/r;Lm8/l;Z)Ljava/util/Collection; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 14;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 15;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 16;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 10:
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    i0 = 17;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 12:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    o6 = api.T7.DescriptorResolverUtils$a.$allocate();
                    ((api.T7.DescriptorResolverUtils$a) o6).$init(arg5, o0, arg7);
                    o1 = arg6;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.m8.OverridingUtil) o1).v(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** d(Li8/f;Ljava/util/Collection;Ljava/util/Collection;LJ7/e;Lw8/r;Lm8/l;)Ljava/util/Collection; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 10:
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 12:
                    i7 = 0;
                    o7 = null;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    arg1 = api.T7.DescriptorResolverUtils.c(o1, o2, o3, o4, o5, o6, i7);
                    return arg1;
            }
        }
    }

    /** e(Li8/f;Ljava/util/Collection;Ljava/util/Collection;LJ7/e;Lw8/r;Lm8/l;)Ljava/util/Collection; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 8;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 9;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 10;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 10:
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    i0 = 11;
                    api.T7.DescriptorResolverUtils.a(i0);
                case 12:
                    i7 = 1;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    arg1 = api.T7.DescriptorResolverUtils.c(o1, o2, o3, o4, o5, o6, i7);
                    return arg1;
            }
        }
    }
}
