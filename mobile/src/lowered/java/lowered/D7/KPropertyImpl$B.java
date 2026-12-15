package lowered.D7;

/** KPropertyImpl.kt (D7.B) */
public final class KPropertyImpl$B {

    /** a(LD7/A$a;Z)LE7/e; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = api.D7.KPropertyImpl$B.b(arg1, arg2);
        return arg1;
    }

    /** b(LD7/A$a;Z)LE7/e; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D7.KDeclarationContainerImpl.e;
                    o0 = ((api.D7.KDeclarationContainerImpl$a) o0).a();
                    o1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o1 = ((api.D7.KPropertyImpl$A) o1).getSignature();
                    i0 = ((api.N8.Regex$k) o0).e(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.E7.ThrowingCaller.a;
                    return arg1;
                case 2:
                    o0 = api.D7.RuntimeTypeMapper$K.a;
                    o1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o1 = ((api.D7.KPropertyImpl$A) o1).M();
                    o0 = ((api.D7.RuntimeTypeMapper$K) o0).f(o1);
                    i1 = (o0 instanceof api.D7.RuntimeTypeMapper$c$i$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 36; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$c$i$c.class);
                    o1 = ((api.D7.RuntimeTypeMapper$c$i$c) o0).f();
                    if (arg2 == 0) { block = 7; continue; }
                case 4:
                    i3 = ((api.g8.JvmProtoBuf$d) o1).G();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.g8.JvmProtoBuf$d) o1).B();
                    block = 9; continue;
                case 6:
                    o1 = o2;
                    block = 9; continue;
                case 7:
                    i3 = ((api.g8.JvmProtoBuf$d) o1).H();
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    o1 = ((api.g8.JvmProtoBuf$d) o1).C();
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o3 = ((api.D7.KPropertyImpl$A) o3).getContainer();
                    o4 = ((api.D7.RuntimeTypeMapper$c$i$c) o0).d();
                    i5 = ((api.g8.JvmProtoBuf$c) o1).x();
                    o4 = ((api.f8.NameResolver) o4).getString(i5);
                    o0 = ((api.D7.RuntimeTypeMapper$c$i$c) o0).d();
                    i1 = ((api.g8.JvmProtoBuf$c) o1).w();
                    o0 = ((api.f8.NameResolver) o0).getString(i1);
                    o0 = ((api.D7.KDeclarationContainerImpl) o3).A(o4, o0);
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    if (o0 != null) { block = 24; continue; }
                case 13:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).M();
                    i0 = api.m8.h.e(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 14:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).M();
                    o0 = ((api.J7.MemberDescriptor) o0).getVisibility();
                    o1 = api.J7.DescriptorVisibilities.d;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    oA1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    oA1 = ((api.D7.KPropertyImpl$A) oA1).M();
                    oA1 = ((api.J7.ValueDescriptor) oA1).b();
                    oA1 = api.E7.ValueClassAwareCaller$k.s(oA1);
                    if (oA1 == null) { block = 20; continue; }
                case 16:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).M();
                    oA1 = api.E7.ValueClassAwareCaller$k.l(oA1, o0);
                    if (oA1 == null) { block = 20; continue; }
                case 17:
                    i0 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.E7.InternalUnderlyingValOfInlineClass$a.$allocate();
                    o1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.InternalUnderlyingValOfInlineClass$a) o0).$init(oA1, o1);
                    block = 45; continue;
                case 19:
                    o0 = api.E7.InternalUnderlyingValOfInlineClass$b.$allocate();
                    ((api.E7.InternalUnderlyingValOfInlineClass$b) o0).$init(oA1);
                    block = 45; continue;
                case 20:
                    oA1 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Underlying property of inline class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " should have a field";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 21:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).getJavaField();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o0 = api.D7.KPropertyImpl$B.c(arg1, arg2, o0);
                    block = 45; continue;
                case 23:
                    oA1 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No accessors or field is found for property ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 24:
                    arg2 = ((api.java.lang.reflect.Method) o0).getModifiers();
                    arg2 = api.java.lang.reflect.Modifier.isStatic(arg2);
                    if (arg2 != 0) { block = 29; continue; }
                case 25:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 28; continue; }
                case 26:
                    oA1 = api.E7.CallerImpl$h$a.$allocate();
                    o1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$h$a) oA1).$init(o0, o1);
                case 27:
                    o0 = oA1;
                    block = 45; continue;
                case 28:
                    oA1 = api.E7.CallerImpl$h$e.$allocate();
                    ((api.E7.CallerImpl$h$e) oA1).$init(o0);
                    block = 27; continue;
                case 29:
                    arg2 = api.D7.KPropertyImpl$B.d(arg1);
                    if (arg2 == 0) { block = 33; continue; }
                case 30:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 32; continue; }
                case 31:
                    oA1 = api.E7.CallerImpl$h$b.$allocate();
                    ((api.E7.CallerImpl$h$b) oA1).$init(o0);
                    block = 27; continue;
                case 32:
                    oA1 = api.E7.CallerImpl$h$f.$allocate();
                    ((api.E7.CallerImpl$h$f) oA1).$init(o0);
                    block = 27; continue;
                case 33:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 35; continue; }
                case 34:
                    oA1 = api.E7.CallerImpl$h$c.$allocate();
                    o1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$h$c) oA1).$init(o0, o1);
                    block = 27; continue;
                case 35:
                    oA1 = api.E7.CallerImpl$h$g.$allocate();
                    ((api.E7.CallerImpl$h$g) oA1).$init(o0);
                    block = 27; continue;
                case 36:
                    i1 = (o0 instanceof api.D7.RuntimeTypeMapper$a$i$a ? 1 : 0);
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$a$i$a.class);
                    o0 = ((api.D7.RuntimeTypeMapper$a$i$a) o0).b();
                    o0 = api.D7.KPropertyImpl$B.c(arg1, arg2, o0);
                    block = 45; continue;
                case 38:
                    i1 = (o0 instanceof api.D7.RuntimeTypeMapper$b$i$b ? 1 : 0);
                    if (i1 == 0) { block = 47; continue; }
                case 39:
                    if (arg2 == 0) { block = 41; continue; }
                case 40:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$b$i$b.class);
                    oA1 = ((api.D7.RuntimeTypeMapper$b$i$b) o0).b();
                    block = 42; continue;
                case 41:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$b$i$b.class);
                    oA1 = ((api.D7.RuntimeTypeMapper$b$i$b) o0).c();
                    if (oA1 == null) { block = 46; continue; }
                case 42:
                    i0 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    o0 = api.E7.CallerImpl$h$a.$allocate();
                    o1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$h$a) o0).$init(oA1, o1);
                    block = 45; continue;
                case 44:
                    o0 = api.E7.CallerImpl$h$e.$allocate();
                    ((api.E7.CallerImpl$h$e) o0).$init(oA1);
                case 45:
                    arg1 = ((api.D7.KPropertyImpl$a) arg1).J();
                    arg2 = 0;
                    oA1 = null;
                    i1 = 2;
                    arg1 = api.E7.ValueClassAwareCaller$k.i(o0, arg1, arg2, i1, o2);
                    return arg1;
                case 46:
                    arg1 = api.D7.KotlinReflectionInternalError.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = "No source found for setter of Java method property: ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    o0 = ((api.D7.RuntimeTypeMapper$b$i$b) o0).b();
                    ((api.java.lang.StringBuilder) oA1).append$2(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.D7.KotlinReflectionInternalError) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 47:
                    i1 = (o0 instanceof api.D7.RuntimeTypeMapper$d$i$d ? 1 : 0);
                    if (i1 == 0) { block = 58; continue; }
                case 48:
                    if (arg2 == 0) { block = 50; continue; }
                case 49:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$d$i$d.class);
                    oA1 = ((api.D7.RuntimeTypeMapper$d$i$d) o0).b();
                    block = 51; continue;
                case 50:
                    o0 = bridge.Runtime.cast(o0, api.D7.RuntimeTypeMapper$d$i$d.class);
                    oA1 = ((api.D7.RuntimeTypeMapper$d$i$d) o0).c();
                    if (oA1 == null) { block = 57; continue; }
                case 51:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).getContainer();
                    o1 = ((api.D7.RuntimeTypeMapper$e) oA1).c();
                    oA1 = ((api.D7.RuntimeTypeMapper$e) oA1).b();
                    oA1 = ((api.D7.KDeclarationContainerImpl) o0).A(o1, oA1);
                    if (oA1 == null) { block = 56; continue; }
                case 52:
                    i0 = ((api.java.lang.reflect.Method) oA1).getModifiers();
                    api.java.lang.reflect.Modifier.isStatic(i0);
                    i0 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    o0 = api.E7.CallerImpl$h$a.$allocate();
                    arg1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$h$a) o0).$init(oA1, arg1);
                    block = 55; continue;
                case 54:
                    o0 = api.E7.CallerImpl$h$e.$allocate();
                    ((api.E7.CallerImpl$h$e) o0).$init(oA1);
                case 55:
                    return o0;
                case 56:
                    oA1 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No accessor found for property ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 57:
                    oA1 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No setter found for property ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 58:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LD7/A$a;ZLjava/lang/reflect/Field;)LE7/f; */
    public static Object c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KPropertyImpl$a) arg1).K();
                    o0 = ((api.D7.KPropertyImpl$A) o0).M();
                    i0 = api.D7.KPropertyImpl$B.g(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 1:
                    i0 = ((api.java.lang.reflect.Field) arg3).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    i0 = api.D7.KPropertyImpl$B.d(arg1);
                    if (i0 == 0) { block = 12; continue; }
                case 4:
                    if (arg2 == 0) { block = 8; continue; }
                case 5:
                    iA0 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.E7.CallerImpl$f$b.$allocate();
                    ((api.E7.CallerImpl$f$b) arg1).$init(arg3);
                    block = 22; continue;
                case 7:
                    arg1 = api.E7.CallerImpl$f$d.$allocate();
                    ((api.E7.CallerImpl$f$d) arg1).$init(arg3);
                    block = 22; continue;
                case 8:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 11; continue; }
                case 9:
                    oA1 = api.E7.CallerImpl$g$b.$allocate();
                    iA0 = api.D7.KPropertyImpl$B.e(arg1);
                    ((api.E7.CallerImpl$g$b) oA1).$init(arg3, iA0);
                case 10:
                    arg1 = oA1;
                    block = 22; continue;
                case 11:
                    oA1 = api.E7.CallerImpl$g$d.$allocate();
                    iA0 = api.D7.KPropertyImpl$B.e(arg1);
                    ((api.E7.CallerImpl$g$d) oA1).$init(arg3, iA0);
                    block = 10; continue;
                case 12:
                    if (arg2 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.E7.CallerImpl$f$e.$allocate();
                    ((api.E7.CallerImpl$f$e) arg1).$init(arg3);
                    block = 22; continue;
                case 14:
                    oA1 = api.E7.CallerImpl$g$e.$allocate();
                    iA0 = api.D7.KPropertyImpl$B.e(arg1);
                    ((api.E7.CallerImpl$g$e) oA1).$init(arg3, iA0);
                    block = 10; continue;
                case 15:
                    if (arg2 == 0) { block = 19; continue; }
                case 16:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    oA1 = api.E7.CallerImpl$f$a.$allocate();
                    arg1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$f$a) oA1).$init(arg3, arg1);
                    block = 10; continue;
                case 18:
                    arg1 = api.E7.CallerImpl$f$c.$allocate();
                    ((api.E7.CallerImpl$f$c) arg1).$init(arg3);
                    block = 22; continue;
                case 19:
                    arg2 = ((api.D7.KPropertyImpl$a) arg1).I();
                    if (arg2 == 0) { block = 21; continue; }
                case 20:
                    oA1 = api.E7.CallerImpl$g$a.$allocate();
                    i0 = api.D7.KPropertyImpl$B.e(arg1);
                    arg1 = api.D7.KPropertyImpl$B.getBoundReceiver(arg1);
                    ((api.E7.CallerImpl$g$a) oA1).$init(arg3, i0, arg1);
                    block = 10; continue;
                case 21:
                    oA1 = api.E7.CallerImpl$g$c.$allocate();
                    iA0 = api.D7.KPropertyImpl$B.e(arg1);
                    ((api.E7.CallerImpl$g$c) oA1).$init(arg3, iA0);
                    block = 10; continue;
                case 22:
                    return arg1;
            }
        }
    }

    /** d(LD7/A$a;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
        arg1 = ((api.D7.KPropertyImpl$A) arg1).M();
        arg1 = ((api.K7.Annotations$a) arg1).getAnnotations();
        o0 = api.D7.N.l();
        iA0 = ((api.K7.Annotations$g) arg1).E0(o0);
        return iA0;
    }

    /** e(LD7/A$a;)Z */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
        arg1 = ((api.D7.KPropertyImpl$A) arg1).M();
        arg1 = ((api.J7.ValueDescriptor) arg1).getType();
        iA0 = api.A8.TypeUtils.l(arg1);
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** f(LD7/A$a;)Ljava/lang/Object; */
    public static Object getBoundReceiver(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.D7.KPropertyImpl$a) arg1).K();
        arg1 = ((api.D7.KPropertyImpl$A) arg1).getBoundReceiver();
        return arg1;
    }

    /** g(LJ7/V;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.ValueDescriptor) arg1).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.m8.DescriptorUtils.x(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.J7.DeclarationDescriptor) o0).b();
                    i1 = api.m8.DescriptorUtils.C(o0);
                    i3 = 1;
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    i0 = api.m8.DescriptorUtils.t(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i3;
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.y8.DeserializedMemberDescriptor$j ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.y8.DeserializedMemberDescriptor$j.class);
                    arg1 = ((api.y8.DeserializedMemberDescriptor$j) arg1).c1();
                    iA0 = api.h8.JvmProtoBufUtil.f(arg1);
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    block = 5; continue;
                case 9:
                    return i2;
            }
        }
    }
}
