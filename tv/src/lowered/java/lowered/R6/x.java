package lowered.R6;

/** findClassInModule.kt (R6.x) */
public final class x {

    /** a(LR6/H;Lq7/b;)LR6/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = api.R6.x.b(arg1, arg2);
                    iA1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(LR6/H;Lq7/b;)LR6/h; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.u7.ResolutionAnchorProvider$p.a(arg1);
                    i1 = 1;
                    o2 = "first(...)";
                    o3 = "pathSegments(...)";
                    o4 = "getPackageFqName(...)";
                    i5 = 0;
                    o5 = null;
                    if (o0 != null) { block = 13; continue; }
                case 1:
                    o0 = ((api.q7.ClassId) arg2).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    arg1 = ((api.R6.ModuleDescriptor) arg1).r0(o0);
                    arg2 = ((api.q7.ClassId) arg2).i();
                    arg2 = ((api.q7.FqName) arg2).f();
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o3);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).o();
                    o0 = api.n6.q.m0(arg2);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.q7.Name.class);
                    o2 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    arg1 = ((api.B7.ResolutionScope) arg1).e(o0, o2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 37; continue;
                case 3:
                    i0 = ((api.java.util.List) arg2).size();
                    arg2 = ((api.java.util.List) arg2).subList(i1, i0);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.q7.Name.class);
                    i1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    block = 37; continue;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).w0();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    arg1 = ((api.B7.ResolutionScope) arg1).e(o0, o1);
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 10; continue;
                case 9:
                    arg1 = o5;
                case 10:
                    if (arg1 == null) { block = 37; continue; }
                case 11:
                    block = 4; continue;
                case 12:
                    o5 = arg1;
                    block = 37; continue;
                case 13:
                    o6 = ((api.q7.ClassId) arg2).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o4);
                    o0 = ((api.R6.ModuleDescriptor) o0).r0(o6);
                    o6 = ((api.q7.ClassId) arg2).i();
                    o6 = ((api.q7.FqName) o6).f();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o3);
                    o0 = ((api.R6.PackageViewDescriptor) o0).o();
                    o7 = api.n6.q.m0(o6);
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o2);
                    o7 = bridge.Runtime.cast(o7, api.q7.Name.class);
                    o8 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    o0 = ((api.B7.ResolutionScope) o0).e(o7, o8);
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = o5;
                    block = 24; continue;
                case 15:
                    i7 = ((api.java.util.List) o6).size();
                    o6 = ((api.java.util.List) o6).subList(i1, i7);
                    o6 = ((api.java.util.List) o6).iterator();
                case 16:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 24; continue; }
                case 17:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.q7.Name.class);
                    i8 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i8 != 0) { block = 19; continue; }
                case 18:
                    block = 14; continue;
                case 19:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o0 = ((api.R6.ClassDescriptor) o0).w0();
                    api.kotlin.jvm.internal.Intrinsics.c(o7);
                    o8 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    o0 = ((api.B7.ResolutionScope) o0).e(o7, o8);
                    i7 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 22; continue;
                case 21:
                    o0 = o5;
                case 22:
                    if (o0 == null) { block = 14; continue; }
                case 23:
                    block = 16; continue;
                case 24:
                    if (o0 != null) { block = 36; continue; }
                case 25:
                    o0 = ((api.q7.ClassId) arg2).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    arg1 = ((api.R6.ModuleDescriptor) arg1).r0(o0);
                    arg2 = ((api.q7.ClassId) arg2).i();
                    arg2 = ((api.q7.FqName) arg2).f();
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o3);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).o();
                    o0 = api.n6.q.m0(arg2);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.q7.Name.class);
                    o2 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    arg1 = ((api.B7.ResolutionScope) arg1).e(o0, o2);
                    if (arg1 != null) { block = 27; continue; }
                case 26:
                    block = 37; continue;
                case 27:
                    i0 = ((api.java.util.List) arg2).size();
                    arg2 = ((api.java.util.List) arg2).subList(i1, i0);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 28:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 29:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.q7.Name.class);
                    i1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 31; continue; }
                case 30:
                    block = 37; continue;
                case 31:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).w0();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = api.Z6.LookupLocation$d.FROM_DESERIALIZATION;
                    arg1 = ((api.B7.ResolutionScope) arg1).e(o0, o1);
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 34; continue;
                case 33:
                    arg1 = o5;
                case 34:
                    if (arg1 == null) { block = 37; continue; }
                case 35:
                    block = 28; continue;
                case 36:
                    o5 = o0;
                case 37:
                    return o5;
            }
        }
    }

    /** c(LR6/H;Lq7/b;LR6/K;)LR6/e; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "notFoundClasses";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    arg1 = api.R6.x.a(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.R6.x$a.e;
                    arg1 = api.U7.k.i(arg2, arg1);
                    o0 = api.R6.x$b.e;
                    arg1 = api.U7.k.y(arg1, o0);
                    arg1 = api.U7.k.E(arg1);
                    arg1 = ((api.R6.NotFoundClasses) arg3).d(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** d(LR6/H;Lq7/b;)LR6/f0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = api.R6.x.b(arg1, arg2);
                    iA1 = (arg1 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeAliasDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
