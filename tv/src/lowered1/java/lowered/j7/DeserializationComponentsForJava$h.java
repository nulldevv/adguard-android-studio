package lowered.j7;

/** DeserializationComponentsForJava.kt (j7.h) */
public final class DeserializationComponentsForJava$h {
    /** Lj7/h$a; */
    public static Object b;
    /** LE7/k; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j7.DeserializationComponentsForJava$a$h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j7.DeserializationComponentsForJava$a$h$a) o0).$init(o1);
        api.j7.DeserializationComponentsForJava$h.b = o0;
        return;
    }

    /** <init>(LH7/n;LR6/H;LE7/l;Lj7/k;Lj7/e;Ld7/f;LR6/K;LE7/r;LZ6/c;LE7/j;LJ7/l;LL7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "storageManager";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o0 = "moduleDescriptor";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    o0 = "configuration";
                    o3 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = "classDataFinder";
                    o4 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = "annotationAndConstantLoader";
                    o5 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = "packageFragmentProvider";
                    o6 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    o0 = "notFoundClasses";
                    o12 = arg7;
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o0);
                    o0 = "errorReporter";
                    o8 = arg8;
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o0 = "lookupTracker";
                    o9 = arg9;
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
                    o0 = "contractDeserializer";
                    o13 = arg10;
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
                    o0 = "kotlinTypeChecker";
                    o15 = arg11;
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
                    o0 = "typeAttributeTranslators";
                    o7 = arg12;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.R6.ModuleDescriptor) arg2).n();
                    i10 = (o0 instanceof api.Q6.JvmBuiltIns ? 1 : 0);
                    if (i10 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.Q6.JvmBuiltIns.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o14 = api.E7.k.$allocate();
                    o10 = api.E7.LocalClassifierTypeSettings$a.a;
                    o11 = api.j7.JavaFlexibleTypeDeserializer.a;
                    o17 = api.n6.q.m();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o16 = ((api.Q6.JvmBuiltIns) o0).I0();
                    if (o16 == null) { block = 6; continue; }
                case 5:
                    o21 = o16;
                    block = 7; continue;
                case 6:
                    o16 = api.T6.AdditionalClassPartsProvider$a.a;
                    block = 5; continue;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.Q6.JvmBuiltIns) o0).I0();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o22 = o0;
                    block = 11; continue;
                case 10:
                    o0 = api.T6.PlatformDependentDeclarationFilter$b.a;
                    block = 9; continue;
                case 11:
                    o0 = api.p7.JvmProtoBufUtil.a;
                    o16 = ((api.p7.JvmProtoBufUtil) o0).a();
                    o0 = api.A7.SamConversionResolverImpl.$allocate();
                    o18 = o0;
                    o2 = api.n6.q.m();
                    ((api.A7.SamConversionResolverImpl) o0).$init(o1, o2);
                    o19 = ((api.L7.TypeAttributeTranslators) arg12).a();
                    o20 = api.E7.EnumEntriesDeserializationSupport$u.a;
                    o0 = o14;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = o10;
                    o8 = arg8;
                    o9 = arg9;
                    o10 = o11;
                    o11 = o17;
                    o12 = arg7;
                    o13 = arg10;
                    o23 = o14;
                    o14 = o21;
                    o15 = o22;
                    o17 = arg11;
                    ((api.E7.k) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    o0 = self;
                    o1 = o23;
                    ((api.j7.DeserializationComponentsForJava$h) o0).a = o1;
                    return;
            }
        }
    }

    /** a()LE7/k; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.DeserializationComponentsForJava$h) self).a;
        return o0;
    }
}
