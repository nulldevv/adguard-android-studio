package lowered.P6;

/** BuiltInFictitiousFunctionClassFactory.kt (P6.a) */
public final class BuiltInFictitiousFunctionClassFactory {
    /** LH7/n; */
    public Object a;
    /** LR6/H; */
    public Object b;

    /** <init>(LH7/n;LR6/H;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.P6.BuiltInFictitiousFunctionClassFactory) self).a = arg1;
        ((api.P6.BuiltInFictitiousFunctionClassFactory) self).b = arg2;
        return;
    }

    /** a(Lq7/c;Lq7/f;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageFqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.q7.Name) arg2).e();
                    o0 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    o0 = "Function";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.K(arg2, o0, i1, i2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "KFunction";
                    i0 = api.V7.o.K(arg2, o0, i1, i2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = "SuspendFunction";
                    i0 = api.V7.o.K(arg2, o0, i1, i2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "KSuspendFunction";
                    i0 = api.V7.o.K(arg2, o0, i1, i2, o3);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.P6.FunctionTypeKindExtractor.c;
                    o0 = ((api.P6.FunctionTypeKindExtractor$a) o0).a();
                    arg1 = ((api.P6.FunctionTypeKindExtractor) o0).c(arg1, arg2);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** b(Lq7/c;)Ljava/util/Collection; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "packageFqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.n6.V.d();
        return arg1;
    }

    /** c(Lq7/b;)LR6/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.q7.ClassId) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 19; continue; }
                case 1:
                    i0 = ((api.q7.ClassId) arg1).l();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    o0 = ((api.q7.ClassId) arg1).i();
                    o0 = ((api.q7.FqName) o0).b();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    o4 = "Function";
                    i2 = api.V7.o.P(o0, o4, i2, i3, o1);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = ((api.q7.ClassId) arg1).h();
                    o2 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    o2 = api.P6.FunctionTypeKindExtractor.c;
                    o2 = ((api.P6.FunctionTypeKindExtractor$a) o2).a();
                    o0 = ((api.P6.FunctionTypeKindExtractor) o2).c(arg1, o0);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.P6.FunctionTypeKindExtractor$b) o0).a();
                    i0 = ((api.P6.FunctionTypeKindExtractor$b) o0).b();
                    o2 = ((api.P6.BuiltInFictitiousFunctionClassFactory) self).b;
                    arg1 = ((api.R6.ModuleDescriptor) o2).r0(arg1);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).F();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    i4 = (o3 instanceof api.O6.BuiltInsPackageFragment ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 8; continue;
                case 11:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = (o4 instanceof api.O6.FunctionInterfacePackageFragment ? 1 : 0);
                    if (i5 == 0) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) arg1).add(o4);
                    block = 12; continue;
                case 15:
                    arg1 = api.n6.q.o0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.O6.FunctionInterfacePackageFragment.class);
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg1 = api.n6.q.m0(o2);
                    arg1 = bridge.Runtime.cast(arg1, api.O6.BuiltInsPackageFragment.class);
                case 18:
                    o2 = api.P6.FunctionClassDescriptor.$allocate();
                    o3 = ((api.P6.BuiltInFictitiousFunctionClassFactory) self).a;
                    ((api.P6.FunctionClassDescriptor) o2).$init(o3, arg1, o1, i0);
                    return o2;
                case 19:
                    return o1;
            }
        }
    }
}
