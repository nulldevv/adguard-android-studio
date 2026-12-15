package lowered.F7;

/** BuiltInsLoaderImpl.kt (F7.b) */
public final class BuiltInsLoaderImpl {
    /** LF7/d; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.F7.BuiltInsResourceLoader.$allocate();
        ((api.F7.BuiltInsResourceLoader) o0).$init();
        ((api.F7.BuiltInsLoaderImpl) self).b = o0;
        return;
    }

    /** a(LH7/n;LR6/H;Ljava/lang/Iterable;LT6/c;LT6/a;Z)LR6/M; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o0 = "storageManager";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "builtInsModule";
        o3 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "classDescriptorFactories";
        o5 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "platformDependentDeclarationFilter";
        o6 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "additionalClassPartsProvider";
        o7 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        o4 = api.O6.StandardNames.F;
        o9 = api.F7.BuiltInsLoaderImpl$a.$allocate();
        o0 = self;
        o1 = ((api.F7.BuiltInsLoaderImpl) o0).b;
        ((api.F7.BuiltInsLoaderImpl$a) o9).$init(o1);
        o1 = self;
        i8 = arg6;
        o1 = ((api.F7.BuiltInsLoaderImpl) o1).b(o2, o3, o4, o5, o6, o7, i8, o9);
        return o1;
    }

    /** b(LH7/n;LR6/H;Ljava/util/Set;Ljava/lang/Iterable;LT6/c;LT6/a;ZLkotlin/jvm/functions/Function1;)LR6/M; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null, o24 = null, o25 = null;
        int i0 = 0, i1 = 0, i5 = 0, i17 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = arg1;
                    o14 = arg2;
                    o0 = arg3;
                    o6 = arg8;
                    o1 = "storageManager";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o1);
                    o1 = "module";
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o1);
                    o1 = "packageFqNames";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "classDescriptorFactories";
                    o15 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
                    o1 = "platformDependentDeclarationFilter";
                    o13 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o1);
                    o1 = "additionalClassPartsProvider";
                    o10 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o1);
                    o1 = "loadResource";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    o9 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o0, i1);
                    ((api.java.util.ArrayList) o9).$init(i1);
                    o7 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o7).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o7).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.q7.FqName.class);
                    o0 = api.F7.BuiltInSerializerProtocol.r;
                    o0 = ((api.F7.BuiltInSerializerProtocol) o0).r(o1);
                    o2 = ((api.kotlin.jvm.functions.Function1) o6).invoke(o0);
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.java.io.InputStream.class);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o0 = api.F7.BuiltInsPackageFragmentImpl.v;
                    o2 = arg1;
                    o3 = arg2;
                    i5 = arg7;
                    o0 = ((api.F7.BuiltInsPackageFragmentImpl$a) o0).a(o1, o2, o3, o4, i5);
                    ((api.java.util.Collection) o9).add(o0);
                    block = 1; continue;
                case 4:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Resource not found in classpath: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 5:
                    o2 = api.R6.PackageFragmentProviderImpl.$allocate();
                    o6 = o2;
                    ((api.R6.PackageFragmentProviderImpl) o2).$init(o9);
                    o1 = api.R6.NotFoundClasses.$allocate();
                    o12 = o1;
                    ((api.R6.NotFoundClasses) o1).$init(o11, o14);
                    o8 = api.E7.k.$allocate();
                    o0 = o8;
                    o3 = api.E7.DeserializationConfiguration$a.a;
                    o5 = api.E7.DeserializedClassDataFinder.$allocate();
                    o4 = o5;
                    ((api.E7.DeserializedClassDataFinder) o5).$init(o2);
                    o7 = api.E7.AnnotationAndConstantLoaderImpl.$allocate();
                    o5 = o7;
                    arg3 = o2;
                    o2 = api.F7.BuiltInSerializerProtocol.r;
                    ((api.E7.AnnotationAndConstantLoaderImpl) o7).$init(o14, o1, o2);
                    o7 = api.E7.LocalClassifierTypeSettings$a.a;
                    o1 = api.E7.ErrorReporter.a;
                    o23 = o8;
                    o8 = o1;
                    o16 = o9;
                    o9 = "DO_NOTHING";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
                    o9 = api.Z6.LookupTracker$a.a;
                    o24 = o16;
                    o1 = api.E7.FlexibleTypeDeserializer$a.a;
                    o10 = o1;
                    o1 = api.E7.ContractDeserializer.a;
                    o1 = ((api.E7.ContractDeserializer$a) o1).a();
                    o13 = o1;
                    o16 = ((api.D7.SerializerExtensionProtocol) o2).e();
                    o1 = api.A7.SamConversionResolverImpl.$allocate();
                    o18 = o1;
                    o2 = api.n6.q.m();
                    ((api.A7.SamConversionResolverImpl) o1).$init(o11, o2);
                    i21 = 0xd0000;
                    i22 = 0;
                    o22 = null;
                    i17 = 0;
                    o17 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o1 = arg1;
                    o25 = arg3;
                    o2 = arg2;
                    o11 = arg4;
                    o14 = arg6;
                    o15 = arg5;
                    ((api.E7.k) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
                    o0 = ((api.java.util.List) o24).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.F7.BuiltInsPackageFragmentImpl.class);
                    o2 = o23;
                    ((api.E7.DeserializedPackageFragmentImpl) o1).I0(o2);
                    block = 6; continue;
                case 8:
                    return o25;
            }
        }
    }
}
