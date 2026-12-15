package lowered.b8;

/** AbstractBinaryClassAnnotationLoader.kt (b8.b$b) */
public final class AbstractBinaryClassAnnotationLoader$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.b8.AbstractBinaryClassAnnotationLoader$b) self).$init();
        return;
    }

    /** a(Lw8/A;ZZLjava/lang/Boolean;ZLb8/r;Lh8/e;)Lb8/t; */
    public static Object a(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "kotlinClassFinder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "jvmMetadataVersion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 16; continue; }
                case 1:
                    if (arg4 == null) { block = 15; continue; }
                case 2:
                    arg2 = (arg1 instanceof api.w8.ProtoContainer$a ? 1 : 0);
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.w8.ProtoContainer$a.class);
                    o1 = ((api.w8.ProtoContainer$a) oA2).g();
                    o2 = api.d8.ProtoBuf$c$c$c.INTERFACE;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.w8.ProtoContainer$a) oA2).e();
                    oA2 = "DefaultImpls";
                    oA2 = api.i8.Name.j(oA2);
                    arg1 = ((api.i8.ClassId) arg1).d(oA2);
                    oA2 = "createNestedClassId(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                    arg1 = api.b8.KotlinClassFinder$s.b(arg6, arg1, arg7);
                    return arg1;
                case 5:
                    arg2 = ((api.java.lang.Boolean) arg4).booleanValue();
                    if (arg2 == 0) { block = 16; continue; }
                case 6:
                    arg2 = (arg1 instanceof api.w8.ProtoContainer$b ? 1 : 0);
                    if (arg2 == 0) { block = 16; continue; }
                case 7:
                    oA2 = ((api.w8.ProtoContainer) arg1).c();
                    iA4 = (oA2 instanceof api.b8.JvmPackagePartSource ? 1 : 0);
                    if (iA4 == 0) { block = 9; continue; }
                case 8:
                    oA2 = bridge.Runtime.cast(oA2, api.b8.JvmPackagePartSource.class);
                    block = 10; continue;
                case 9:
                    oA2 = o0;
                case 10:
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    oA2 = ((api.b8.JvmPackagePartSource) oA2).f();
                    block = 13; continue;
                case 12:
                    oA2 = o0;
                case 13:
                    if (oA2 == null) { block = 16; continue; }
                case 14:
                    arg1 = api.i8.FqName.$allocate();
                    o0 = ((api.r8.JvmClassName) oA2).f();
                    oA2 = "getInternalName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, oA2);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i1 = 47;
                    i2 = 46;
                    i3 = 0;
                    o3 = null;
                    oA2 = api.N8.o.D(o0, i1, i2, i3, i4, o5);
                    ((api.i8.FqName) arg1).$init(oA2);
                    arg1 = api.i8.ClassId.m(arg1);
                    oA2 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                    arg1 = api.b8.KotlinClassFinder$s.b(arg6, arg1, arg7);
                    return arg1;
                case 15:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "isConst should not be null for property (container=";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) oA2).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 16:
                    if (arg3 == 0) { block = 31; continue; }
                case 17:
                    arg2 = (arg1 instanceof api.w8.ProtoContainer$a ? 1 : 0);
                    if (arg2 == 0) { block = 31; continue; }
                case 18:
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.w8.ProtoContainer$a.class);
                    oA3 = ((api.w8.ProtoContainer$a) oA2).g();
                    arg4 = api.d8.ProtoBuf$c$c$c.COMPANION_OBJECT;
                    if (oA3 != arg4) { block = 31; continue; }
                case 19:
                    oA2 = ((api.w8.ProtoContainer$a) oA2).h();
                    if (oA2 == null) { block = 31; continue; }
                case 20:
                    oA3 = ((api.w8.ProtoContainer$a) oA2).g();
                    arg4 = api.d8.ProtoBuf$c$c$c.CLASS;
                    if (oA3 == arg4) { block = 25; continue; }
                case 21:
                    oA3 = ((api.w8.ProtoContainer$a) oA2).g();
                    arg4 = api.d8.ProtoBuf$c$c$c.ENUM_CLASS;
                    if (oA3 == arg4) { block = 25; continue; }
                case 22:
                    if (arg5 == 0) { block = 31; continue; }
                case 23:
                    oA3 = ((api.w8.ProtoContainer$a) oA2).g();
                    arg4 = api.d8.ProtoBuf$c$c$c.INTERFACE;
                    if (oA3 == arg4) { block = 25; continue; }
                case 24:
                    oA3 = ((api.w8.ProtoContainer$a) oA2).g();
                    arg4 = api.d8.ProtoBuf$c$c$c.ANNOTATION_CLASS;
                    if (oA3 != arg4) { block = 31; continue; }
                case 25:
                    arg1 = ((api.w8.ProtoContainer) oA2).c();
                    arg2 = (arg1 instanceof api.b8.KotlinJvmBinarySourceElement ? 1 : 0);
                    if (arg2 == 0) { block = 27; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.b8.KotlinJvmBinarySourceElement.class);
                    block = 28; continue;
                case 27:
                    arg1 = o0;
                case 28:
                    if (arg1 == null) { block = 30; continue; }
                case 29:
                    o0 = ((api.b8.KotlinJvmBinarySourceElement) arg1).d();
                case 30:
                    return o0;
                case 31:
                    arg2 = (arg1 instanceof api.w8.ProtoContainer$b ? 1 : 0);
                    if (arg2 == 0) { block = 36; continue; }
                case 32:
                    oA2 = ((api.w8.ProtoContainer) arg1).c();
                    arg2 = (oA2 instanceof api.b8.JvmPackagePartSource ? 1 : 0);
                    if (arg2 == 0) { block = 36; continue; }
                case 33:
                    arg1 = ((api.w8.ProtoContainer) arg1).c();
                    oA2 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.b8.JvmPackagePartSource.class);
                    oA2 = ((api.b8.JvmPackagePartSource) arg1).g();
                    if (oA2 != null) { block = 35; continue; }
                case 34:
                    arg1 = ((api.b8.JvmPackagePartSource) arg1).d();
                    oA2 = api.b8.KotlinClassFinder$s.b(arg6, arg1, arg7);
                case 35:
                    return oA2;
                case 36:
                    return o0;
            }
        }
    }
}
