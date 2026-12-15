package lowered.M7;

/** EnumEntrySyntheticClassDescriptor.java (M7.n$a) */
public final class EnumEntrySyntheticClassDescriptor$a {
    /** Lz8/g; */
    public Object b;
    /** Lz8/g; */
    public Object c;
    /** Lz8/i; */
    public Object d;
    /** LM7/n; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LM7/n;Lz8/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e = arg1;
                    ((api.t8.MemberScopeImpl) self).$init();
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor$a$a.$allocate();
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a$a) o0).$init(self, arg1);
                    o0 = ((api.z8.StorageManager) arg2).h(o0);
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).b = o0;
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor$a$b.$allocate();
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a$b) o0).$init(self, arg1);
                    o0 = ((api.z8.StorageManager) arg2).h(o0);
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).c = o0;
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor$a$c.$allocate();
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a$c) o0).$init(self, arg1);
                    arg1 = ((api.z8.StorageManager) arg2).f(o0);
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).d = arg1;
                    return;
            }
        }
    }

    /** h(I)V */
    public static void h(int arg1) throws Throwable {
        Object o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    i1 = 9;
                    i2 = 7;
                    i3 = 3;
                    if (arg1 == i3) { block = 6; continue; }
                case 1:
                    if (arg1 == i2) { block = 6; continue; }
                case 2:
                    if (arg1 == i1) { block = 6; continue; }
                case 3:
                    if (arg1 == i0) { block = 6; continue; }
                case 4:
                    switch (arg1) {
                        case 15: block = 6; continue;
                        case 16: block = 6; continue;
                        case 17: block = 6; continue;
                        case 18: block = 6; continue;
                        case 19: block = 6; continue;
                    }
                case 5:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 7; continue;
                case 6:
                    o4 = "@NotNull method %s.%s must not return null";
                case 7:
                    i5 = 2;
                    if (arg1 == i3) { block = 13; continue; }
                case 8:
                    if (arg1 == i2) { block = 13; continue; }
                case 9:
                    if (arg1 == i1) { block = 13; continue; }
                case 10:
                    if (arg1 == i0) { block = 13; continue; }
                case 11:
                    switch (arg1) {
                        case 15: block = 13; continue;
                        case 16: block = 13; continue;
                        case 17: block = 13; continue;
                        case 18: block = 13; continue;
                        case 19: block = 13; continue;
                    }
                case 12:
                    i6 = i3;
                    block = 14; continue;
                case 13:
                    i6 = i5;
                case 14:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                        case 4: block = 22; continue;
                        case 5: block = 22; continue;
                        case 6: block = 21; continue;
                        case 7: block = 20; continue;
                        case 8: block = 22; continue;
                        case 9: block = 20; continue;
                        case 10: block = 22; continue;
                        case 11: block = 19; continue;
                        case 12: block = 20; continue;
                        case 13: block = 18; continue;
                        case 14: block = 17; continue;
                        case 15: block = 20; continue;
                        case 16: block = 20; continue;
                        case 17: block = 20; continue;
                        case 18: block = 20; continue;
                        case 19: block = 20; continue;
                        case 20: block = 16; continue;
                    }
                case 15:
                    o9 = "storageManager";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 16:
                    o9 = "p";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 17:
                    o9 = "nameFilter";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 18:
                    o9 = "kindFilter";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 19:
                    o9 = "fromSupertypes";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 20:
                    ((Object[]) o6)[i8] = o7;
                    block = 23; continue;
                case 21:
                    o9 = "location";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 22:
                    o9 = "name";
                    ((Object[]) o6)[i8] = o9;
                case 23:
                    o8 = "getContributedVariables";
                    o9 = "getContributedFunctions";
                    o10 = "resolveFakeOverrides";
                    o11 = "getContributedDescriptors";
                    i12 = 1;
                    if (arg1 == i3) { block = 37; continue; }
                case 24:
                    if (arg1 == i2) { block = 36; continue; }
                case 25:
                    if (arg1 == i1) { block = 35; continue; }
                case 26:
                    if (arg1 == i0) { block = 34; continue; }
                case 27:
                    switch (arg1) {
                        case 15: block = 33; continue;
                        case 16: block = 32; continue;
                        case 17: block = 31; continue;
                        case 18: block = 30; continue;
                        case 19: block = 29; continue;
                    }
                case 28:
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 29:
                    o7 = "getVariableNames";
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 30:
                    o7 = "getClassifierNames";
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 31:
                    o7 = "getFunctionNames";
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 32:
                    o7 = "computeAllDeclarations";
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 33:
                    ((Object[]) o6)[i12] = o11;
                    block = 38; continue;
                case 34:
                    ((Object[]) o6)[i12] = o10;
                    block = 38; continue;
                case 35:
                    o7 = "getSupertypeScope";
                    ((Object[]) o6)[i12] = o7;
                    block = 38; continue;
                case 36:
                    ((Object[]) o6)[i12] = o9;
                    block = 38; continue;
                case 37:
                    ((Object[]) o6)[i12] = o8;
                case 38:
                    switch (arg1) {
                        case 1: block = 46; continue;
                        case 2: block = 46; continue;
                        case 3: block = 47; continue;
                        case 4: block = 45; continue;
                        case 5: block = 44; continue;
                        case 6: block = 44; continue;
                        case 7: block = 47; continue;
                        case 8: block = 43; continue;
                        case 9: block = 47; continue;
                        case 10: block = 42; continue;
                        case 11: block = 42; continue;
                        case 12: block = 47; continue;
                        case 13: block = 41; continue;
                        case 14: block = 41; continue;
                        case 15: block = 47; continue;
                        case 16: block = 47; continue;
                        case 17: block = 47; continue;
                        case 18: block = 47; continue;
                        case 19: block = 47; continue;
                        case 20: block = 40; continue;
                    }
                case 39:
                    o7 = "<init>";
                    ((Object[]) o6)[i5] = o7;
                    block = 47; continue;
                case 40:
                    o7 = "printScopeStructure";
                    ((Object[]) o6)[i5] = o7;
                    block = 47; continue;
                case 41:
                    ((Object[]) o6)[i5] = o11;
                    block = 47; continue;
                case 42:
                    ((Object[]) o6)[i5] = o10;
                    block = 47; continue;
                case 43:
                    o7 = "computeFunctions";
                    ((Object[]) o6)[i5] = o7;
                    block = 47; continue;
                case 44:
                    ((Object[]) o6)[i5] = o9;
                    block = 47; continue;
                case 45:
                    o7 = "computeProperties";
                    ((Object[]) o6)[i5] = o7;
                    block = 47; continue;
                case 46:
                    ((Object[]) o6)[i5] = o8;
                case 47:
                    o4 = api.java.lang.String.format(o4, o6);
                    if (arg1 == i3) { block = 53; continue; }
                case 48:
                    if (arg1 == i2) { block = 53; continue; }
                case 49:
                    if (arg1 == i1) { block = 53; continue; }
                case 50:
                    if (arg1 == i0) { block = 53; continue; }
                case 51:
                    switch (arg1) {
                        case 15: block = 53; continue;
                        case 16: block = 53; continue;
                        case 17: block = 53; continue;
                        case 18: block = 53; continue;
                        case 19: block = 53; continue;
                    }
                case 52:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 54; continue;
                case 53:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 54:
                    throw (Throwable) oA0;
            }
        }
    }

    /** i(LM7/n$a;Li8/f;)Ljava/util/Collection; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) arg1).m(arg2);
        return arg1;
    }

    /** j(LM7/n$a;Li8/f;)Ljava/util/Collection; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) arg1).n(arg2);
        return arg1;
    }

    /** k(LM7/n$a;)Ljava/util/Collection; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) arg1).l();
        return arg1;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA2 = 2;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA2);
                case 4:
                    arg2 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).c;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA2 = 3;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e;
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor.H0(o0);
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 17;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA2 = 6;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA2);
                case 4:
                    arg2 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).b;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA2 = 7;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e;
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor.H0(o0);
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptySet();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 18;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 13;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 14;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA1);
                case 4:
                    arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).d;
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA2 = 15;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(iA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** l()Ljava/util/Collection; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e;
                    o1 = api.M7.EnumEntrySyntheticClassDescriptor.H0(o1);
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Set.class);
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.Name.class);
                    o3 = api.R7.LookupLocation$d.FOR_NON_TRACKED_SCOPE;
                    o4 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).c(o2, o3);
                    ((api.java.util.Collection) o0).addAll(o4);
                    o2 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).a(o2, o3);
                    ((api.java.util.Collection) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** m(Li8/f;)Ljava/util/Collection; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).o();
                    o1 = api.R7.LookupLocation$d.FOR_NON_TRACKED_SCOPE;
                    o0 = ((api.t8.MemberScope$h) o0).c(arg1, o1);
                    arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).p(arg1, o0);
                    return arg1;
            }
        }
    }

    /** n(Li8/f;)Ljava/util/Collection; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).o();
                    o1 = api.R7.LookupLocation$d.FOR_NON_TRACKED_SCOPE;
                    o0 = ((api.t8.MemberScope$h) o0).a(arg1, o1);
                    arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).p(arg1, o0);
                    return arg1;
            }
        }
    }

    /** o()Lt8/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e;
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor) o0).h();
                    o0 = ((api.A8.TypeConstructor) o0).p();
                    o0 = ((api.java.util.Collection) o0).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    o0 = ((api.A8.KotlinType$G) o0).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 9;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** p(Li8/f;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 11;
                    api.M7.EnumEntrySyntheticClassDescriptor$a.h(i0);
                case 4:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    o1 = api.m8.OverridingUtil.f;
                    o4 = api.java.util.Collections.emptySet();
                    o5 = ((api.M7.EnumEntrySyntheticClassDescriptor$a) self).e;
                    o6 = api.M7.EnumEntrySyntheticClassDescriptor$a$d.$allocate();
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a$d) o6).$init(self, o0);
                    o2 = arg1;
                    o3 = arg2;
                    ((api.m8.OverridingUtil) o1).v(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
