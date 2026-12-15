package lowered.m8;

/** SealedClassInheritorsProvider.kt (m8.a) */
public final class SealedClassInheritorsProvider$a {
    /** Lm8/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.m8.SealedClassInheritorsProvider$a.$allocate();
        ((api.m8.SealedClassInheritorsProvider$a) o0).$init();
        api.m8.SealedClassInheritorsProvider$a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.m8.SealedClassInheritorsProvider$q) self).$init();
        return;
    }

    /** b(LJ7/e;Ljava/util/LinkedHashSet;Lt8/h;Z)V */
    public static void b(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t8.MemberScope$d.t;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    o0 = api.t8.ResolutionScope$a.a(arg3, o0, o2, i1, o2);
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.DeclarationDescriptor.class);
                    i3 = (o1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    i3 = ((api.J7.MemberDescriptor) o1).J();
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.J7.Named) o1).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = api.R7.LookupLocation$d.WHEN_GET_ALL_DESCRIPTORS;
                    o1 = ((api.t8.ResolutionScope) arg3).e(o1, o3);
                    i3 = (o1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    block = 9; continue;
                case 6:
                    i3 = (o1 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeAliasDescriptor.class);
                    o1 = ((api.J7.TypeAliasDescriptor) o1).q();
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    i3 = api.m8.DescriptorUtils.z(o1, arg1);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    ((api.java.util.AbstractCollection) arg2).add(o1);
                case 13:
                    if (arg4 == 0) { block = 1; continue; }
                case 14:
                    o1 = ((api.J7.ClassDescriptor) o1).s0();
                    o3 = "getUnsubstitutedInnerClassesScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    api.m8.SealedClassInheritorsProvider$a.b(arg1, arg2, o1, arg4);
                    block = 1; continue;
                case 15:
                    return;
            }
        }
    }

    /** a(LJ7/e;Z)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sealedClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.ClassDescriptor) arg1).k();
                    o1 = api.J7.Modality.SEALED;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.J7.ClassDescriptor) arg1).b();
                    block = 10; continue;
                case 4:
                    o1 = api.q8.DescriptorUtils.r(arg1);
                    o1 = ((api.M8.Sequence) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.J7.DeclarationDescriptor.class);
                    i3 = (o3 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o1 = o2;
                    o1 = bridge.Runtime.cast(o1, api.J7.DeclarationDescriptor.class);
                case 10:
                    i2 = (o1 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.J7.PackageFragmentDescriptor.class);
                    o1 = ((api.J7.PackageFragmentDescriptor) o1).p();
                    api.m8.SealedClassInheritorsProvider$a.b(arg1, o0, o1, arg2);
                case 12:
                    oA2 = ((api.J7.ClassDescriptor) arg1).s0();
                    o1 = "getUnsubstitutedInnerClassesScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o1);
                    i1 = 1;
                    api.m8.SealedClassInheritorsProvider$a.b(arg1, o0, oA2, i1);
                    arg1 = api.m8.Comparisons$a.$allocate();
                    ((api.m8.Comparisons$a) arg1).$init();
                    arg1 = api.f7.q.S0(o0, arg1);
                    return arg1;
            }
        }
    }
}
