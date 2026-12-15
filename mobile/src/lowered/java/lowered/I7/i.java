package lowered.I7;

/** JvmBuiltInsCustomizer.kt (I7.i) */
public final class i {
    /** [LA7/k; */
    public static Object[] i;
    /** LJ7/H; */
    public Object a;
    /** LI7/d; */
    public Object b;
    /** Lz8/i; */
    public Object c;
    /** LA8/G; */
    public Object d;
    /** Lz8/i; */
    public Object e;
    /** Lz8/a; */
    public Object f;
    /** Lz8/i; */
    public Object g;
    /** Lz8/g; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.I7.i.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "settings";
        o4 = "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "cloneableType";
        o5 = "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.Reflection.h(o2);
        o3 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "notConsideredDeprecation";
        o5 = "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o3).$init(o1, o4, o5);
        o1 = api.kotlin.jvm.internal.Reflection.h(o3);
        i3 = 3;
        o3 = new api.A7.KProperty$k[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o0;
        i0 = 1;
        ((Object[]) o3)[i0] = o2;
        i0 = 2;
        ((Object[]) o3)[i0] = o1;
        api.I7.i.i = o3;
        return;
    }

    /** <init>(LJ7/H;Lz8/n;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "moduleDescriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "settingsComputation";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I7.i) self).a = arg1;
        arg1 = api.I7.JavaToKotlinClassMapper.a;
        ((api.I7.i) self).b = arg1;
        arg1 = ((api.z8.StorageManager) arg2).f(arg3);
        ((api.I7.i) self).c = arg1;
        arg1 = ((api.I7.i) self).l(arg2);
        ((api.I7.i) self).d = arg1;
        arg1 = api.I7.JvmBuiltInsCustomizer$c.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$c) arg1).$init(self, arg2);
        arg1 = ((api.z8.StorageManager) arg2).f(arg1);
        ((api.I7.i) self).e = arg1;
        arg1 = ((api.z8.StorageManager) arg2).d();
        ((api.I7.i) self).f = arg1;
        arg1 = api.I7.JvmBuiltInsCustomizer$k.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$k) arg1).$init(self);
        arg1 = ((api.z8.StorageManager) arg2).f(arg1);
        ((api.I7.i) self).g = arg1;
        arg1 = api.I7.JvmBuiltInsCustomizer$f.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$f) arg1).$init(self);
        arg1 = ((api.z8.StorageManager) arg2).h(arg1);
        ((api.I7.i) self).h = arg1;
        return;
    }

    /** f(LI7/i;)LI7/d; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I7.i) arg1).b;
        return arg1;
    }

    /** g(LI7/i;)LJ7/H; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I7.i) arg1).a;
        return arg1;
    }

    /** h(LI7/i;)LI7/f$b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I7.i) arg1).u();
        return arg1;
    }

    /** i(LJ7/b;)Ljava/lang/Iterable; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = api.I7.i.w(arg1);
        return arg1;
    }

    /** j(LI7/i;LJ7/e;)Ljava/lang/Iterable; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = api.I7.i.s(arg1, arg2);
        return arg1;
    }

    /** o(LJ7/l;LA8/q0;LJ7/l;)Z */
    public static int o(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.J7.ConstructorDescriptor) arg3).c(arg2);
                    arg1 = api.m8.OverridingUtil.x(arg1, arg2);
                    arg2 = api.m8.OverridingUtil$i$a.OVERRIDABLE;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** s(LI7/i;LJ7/e;)Ljava/lang/Iterable; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg2 = ((api.J7.ClassifierDescriptor) arg2).h();
                    arg2 = ((api.A8.TypeConstructor) arg2).p();
                    o0 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    o1 = ((api.A8.KotlinType$G) o1).J0();
                    o1 = ((api.A8.TypeConstructor) o1).r();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.J7.ClassifierDescriptor) o1).a();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i3 = (o1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    block = 8; continue;
                case 7:
                    o1 = o2;
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o2 = ((api.I7.i) arg1).q(o1);
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    if (o2 == null) { block = 1; continue; }
                case 14:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** w(LJ7/b;)Ljava/lang/Iterable; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.J7.CallableMemberDescriptor) arg1).a();
        arg1 = ((api.J7.CallableMemberDescriptor) arg1).e();
        return arg1;
    }

    /** a(LJ7/e;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    o0 = api.I7.JvmBuiltInsSignatures.a;
                    i1 = ((api.I7.JvmBuiltInsSignatures) o0).j(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.i) self).n();
                    o0 = "<get-cloneableType>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I7.i) self).d;
                    i1 = 2;
                    o1 = new api.A8.KotlinType$G[i1];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i2] = arg1;
                    iA1 = 1;
                    ((Object[]) o1)[iA1] = o0;
                    arg1 = api.f7.q.p(o1);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.I7.JvmBuiltInsSignatures) o0).k(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.I7.i) self).d;
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Li8/f;LJ7/e;)Ljava/util/Collection; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.I7.CloneableClassScope.e;
                    o0 = ((api.I7.CloneableClassScope$a) o0).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    i0 = (arg2 instanceof api.y8.DeserializedClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    i0 = api.G7.KotlinBuiltIns.e0(arg2);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.y8.DeserializedClassDescriptor.class);
                    o0 = ((api.y8.DeserializedClassDescriptor) arg2).X0();
                    o0 = ((api.d8.ProtoBuf$c) o0).I0();
                    o1 = "getFunctionList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.d8.ProtoBuf$i.class);
                    o2 = ((api.y8.DeserializedClassDescriptor) arg2).W0();
                    o2 = ((api.w8.m) o2).g();
                    i1 = ((api.d8.ProtoBuf$i) o1).e0();
                    o1 = api.w8.NameResolverUtil.b(o2, i1);
                    o2 = api.I7.CloneableClassScope.e;
                    o2 = ((api.I7.CloneableClassScope$a) o2).a();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 10:
                    o0 = ((api.I7.i) self).n();
                    o0 = ((api.A8.KotlinType$G) o0).p();
                    o1 = api.R7.LookupLocation$d.FROM_BUILTINS;
                    arg1 = ((api.t8.MemberScope$h) o0).c(arg1, o1);
                    arg1 = api.f7.q.L0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.SimpleFunctionDescriptor.class);
                    arg1 = ((api.I7.i) self).k(arg2, arg1);
                    arg1 = api.f7.q.e(arg1);
                    return arg1;
                case 11:
                    o0 = ((api.I7.i) self).u();
                    i0 = ((api.I7.JvmBuiltIns$b) o0).b();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 13:
                    o0 = api.I7.JvmBuiltInsCustomizer$h.$allocate();
                    ((api.I7.JvmBuiltInsCustomizer$h) o0).$init(arg1);
                    arg1 = ((api.I7.i) self).m(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 33; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.SimpleFunctionDescriptor.class);
                    o2 = ((api.J7.FunctionDescriptor) o1).b();
                    o3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                    o2 = api.I7.m.a(o2, arg2);
                    o2 = ((api.A8.TypeSubstitution$o0) o2).c();
                    o2 = ((api.J7.FunctionDescriptor) o1).c(o2);
                    o3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.J7.SimpleFunctionDescriptor.class);
                    o2 = ((api.J7.SimpleFunctionDescriptor) o2).s();
                    ((api.J7.FunctionDescriptor$a) o2).j(arg2);
                    o3 = ((api.J7.ClassDescriptor) arg2).F0();
                    ((api.J7.FunctionDescriptor$a) o2).d(o3);
                    ((api.J7.FunctionDescriptor$a) o2).e();
                    o3 = ((api.I7.i) self).r(o1);
                    o4 = api.I7.JvmBuiltInsCustomizer$b.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (i3 == i4) { block = 27; continue; }
                case 16:
                    i4 = 2;
                    if (i3 == i4) { block = 21; continue; }
                case 17:
                    i1 = 3;
                    if (i3 == i1) { block = 20; continue; }
                case 18:
                    i1 = 4;
                    if (i3 == i1) { block = 31; continue; }
                case 19:
                    block = 30; continue;
                case 20:
                    o1 = ((api.I7.i) self).t();
                    ((api.J7.FunctionDescriptor$a) o2).n(o1);
                    block = 30; continue;
                case 21:
                    o3 = ((api.J7.Named) o1).getName();
                    o4 = api.I7.JvmBuiltInsCustomizer$j.a();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.I7.i) self).h;
                    o1 = ((api.J7.Named) o1).getName();
                    o1 = ((api.i8.Name) o1).d();
                    o4 = "first";
                    o1 = api.e7.Tuples$t.a(o1, o4);
                    o1 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.K7.Annotations$g.class);
                    block = 25; continue;
                case 23:
                    o4 = api.I7.JvmBuiltInsCustomizer$j.b();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 26; continue; }
                case 24:
                    o3 = ((api.I7.i) self).h;
                    o1 = ((api.J7.Named) o1).getName();
                    o1 = ((api.i8.Name) o1).d();
                    o4 = "last";
                    o1 = api.e7.Tuples$t.a(o1, o4);
                    o1 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.K7.Annotations$g.class);
                case 25:
                    ((api.J7.FunctionDescriptor$a) o2).n(o1);
                    block = 30; continue;
                case 26:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unexpected name: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.J7.Named) o1).getName();
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 27:
                    i1 = api.J7.ModalityUtils.a(arg2);
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    block = 31; continue;
                case 29:
                    ((api.J7.FunctionDescriptor$a) o2).h();
                case 30:
                    o1 = ((api.J7.FunctionDescriptor$a) o2).build();
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.J7.SimpleFunctionDescriptor.class);
                case 31:
                    if (o5 == null) { block = 14; continue; }
                case 32:
                    ((api.java.util.Collection) o0).add(o5);
                    block = 14; continue;
                case 33:
                    return o0;
            }
        }
    }

    /** c(LJ7/e;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.ClassDescriptor) arg1).j();
                    o1 = api.J7.ClassKind.CLASS;
                    if (o0 != o1) { block = 27; continue; }
                case 1:
                    o0 = ((api.I7.i) self).u();
                    i0 = ((api.I7.JvmBuiltIns$b) o0).b();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 27; continue;
                case 3:
                    o0 = ((api.I7.i) self).q(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 5:
                    o1 = ((api.I7.i) self).b;
                    o2 = api.q8.DescriptorUtils.l(o0);
                    o3 = api.I7.b.h;
                    o3 = ((api.I7.JvmBuiltInsCustomizer$a$b$a) o3).a();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = api.I7.JavaToKotlinClassMapper.f(o1, o2, o3, o4, i5, o6);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 7:
                    o2 = api.I7.m.a(o1, o0);
                    o2 = ((api.A8.TypeSubstitution$o0) o2).c();
                    o3 = ((api.W7.LazyJavaClassDescriptor) o0).L0();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    i6 = 0;
                    o6 = null;
                    i7 = 3;
                    i8 = 0;
                    o8 = null;
                    if (i5 == 0) { block = 21; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o9 = o5;
                    o9 = bridge.Runtime.cast(o9, api.J7.ClassConstructorDescriptor.class);
                    o10 = ((api.J7.MemberDescriptor) o9).getVisibility();
                    i10 = ((api.J7.DescriptorVisibility$u) o10).d();
                    if (i10 == 0) { block = 8; continue; }
                case 10:
                    o10 = ((api.J7.ClassDescriptor) o1).g();
                    o11 = "getConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o11);
                    i11 = (o10 instanceof api.java.util.Collection ? 1 : 0);
                    if (i11 == 0) { block = 13; continue; }
                case 11:
                    i11 = ((api.java.util.Collection) o10).isEmpty();
                    if (i11 == 0) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o10 = ((api.java.lang.Iterable) o10).iterator();
                case 14:
                    i11 = ((api.java.util.Iterator) o10).hasNext();
                    if (i11 == 0) { block = 17; continue; }
                case 15:
                    o11 = ((api.java.util.Iterator) o10).next();
                    o11 = bridge.Runtime.cast(o11, api.J7.ClassConstructorDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o11);
                    i11 = api.I7.i.o(o11, o2, o9);
                    if (i11 == 0) { block = 14; continue; }
                case 16:
                    block = 8; continue;
                case 17:
                    i10 = ((api.I7.i) self).x(o9, arg1);
                    if (i10 != 0) { block = 8; continue; }
                case 18:
                    i10 = api.G7.KotlinBuiltIns.k0(o9);
                    if (i10 != 0) { block = 8; continue; }
                case 19:
                    o10 = api.I7.JvmBuiltInsSignatures.a;
                    o10 = ((api.I7.JvmBuiltInsSignatures) o10).e();
                    o11 = api.b8.SignatureBuildingComponents.a;
                    o6 = api.b8.y.c(o9, i8, i8, i7, o6);
                    o6 = api.b8.x.a(o11, o0, o6);
                    i6 = ((api.java.util.Set) o10).contains(o6);
                    if (i6 != 0) { block = 8; continue; }
                case 20:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 8; continue;
                case 21:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o4, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 22:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 26; continue; }
                case 23:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.ClassConstructorDescriptor.class);
                    o5 = ((api.J7.FunctionDescriptor) o4).s();
                    ((api.J7.FunctionDescriptor$a) o5).j(arg1);
                    o9 = ((api.J7.ClassDescriptor) arg1).r();
                    ((api.J7.FunctionDescriptor$a) o5).s(o9);
                    ((api.J7.FunctionDescriptor$a) o5).e();
                    o9 = ((api.A8.TypeSubstitutor) o2).j();
                    ((api.J7.FunctionDescriptor$a) o5).b(o9);
                    o9 = api.I7.JvmBuiltInsSignatures.a;
                    o9 = ((api.I7.JvmBuiltInsSignatures) o9).h();
                    o10 = api.b8.SignatureBuildingComponents.a;
                    o4 = api.b8.y.c(o4, i8, i8, i7, o6);
                    o4 = api.b8.x.a(o10, o0, o4);
                    i4 = ((api.java.util.Set) o9).contains(o4);
                    if (i4 != 0) { block = 25; continue; }
                case 24:
                    o4 = ((api.I7.i) self).t();
                    ((api.J7.FunctionDescriptor$a) o5).n(o4);
                case 25:
                    o4 = ((api.J7.FunctionDescriptor$a) o5).build();
                    o5 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.J7.ClassConstructorDescriptor.class);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 22; continue;
                case 26:
                    return o1;
                case 27:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** d(LJ7/e;LJ7/a0;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.I7.i) self).q(arg1);
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.K7.Annotations$a) arg2).getAnnotations();
                    o2 = api.L7.PlatformDependentDeclarationFilter$d.a();
                    i1 = ((api.K7.Annotations$g) o1).E0(o2);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.I7.i) self).u();
                    i1 = ((api.I7.JvmBuiltIns$b) o1).b();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = 3;
                    i3 = 0;
                    o3 = null;
                    o4 = api.b8.y.c(arg2, i2, i2, i1, o3);
                    arg1 = ((api.W7.LazyJavaClassDescriptor) arg1).P0();
                    arg2 = ((api.J7.Named) arg2).getName();
                    o5 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o5);
                    o5 = api.R7.LookupLocation$d.FROM_BUILTINS;
                    arg1 = ((api.W7.LazyJavaClassMemberScope) arg1).c(arg2, o5);
                    iA2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    i0 = i2;
                    block = 12; continue;
                case 9:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 8; continue; }
                case 11:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.J7.SimpleFunctionDescriptor.class);
                    arg2 = api.b8.y.c(arg2, i2, i2, i1, o3);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o4);
                    if (iA2 == 0) { block = 10; continue; }
                case 12:
                    return i0;
            }
        }
    }

    /** e(LJ7/e;)Ljava/util/Collection; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.i) self).p(arg1);
        return arg1;
    }

    /** k(Ly8/d;LJ7/a0;)LJ7/a0; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.J7.SimpleFunctionDescriptor) arg2).s();
        ((api.J7.FunctionDescriptor$a) arg2).j(arg1);
        o0 = api.J7.DescriptorVisibilities.e;
        ((api.J7.FunctionDescriptor$a) arg2).k(o0);
        o0 = ((api.M7.AbstractClassDescriptor) arg1).r();
        ((api.J7.FunctionDescriptor$a) arg2).s(o0);
        arg1 = ((api.M7.AbstractClassDescriptor) arg1).F0();
        ((api.J7.FunctionDescriptor$a) arg2).d(arg1);
        arg1 = ((api.J7.FunctionDescriptor$a) arg2).build();
        api.kotlin.jvm.internal.Intrinsics.d(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.SimpleFunctionDescriptor.class);
        return arg1;
    }

    /** l(Lz8/n;)LA8/G; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i10 = 0;
        o0 = ((api.I7.i) self).a;
        o1 = api.i8.FqName.$allocate();
        o2 = "java.io";
        ((api.i8.FqName) o1).$init(o2);
        o4 = api.I7.JvmBuiltInsCustomizer$d.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$d) o4).$init(o0, o1);
        o0 = api.A8.SpecialTypes$J.$allocate();
        o1 = api.I7.JvmBuiltInsCustomizer$e.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$e) o1).$init(self);
        ((api.A8.SpecialTypes$J) o0).$init(arg1, o1);
        o8 = api.f7.q.e(o0);
        o0 = api.M7.ClassDescriptorImpl.$allocate();
        o1 = "Serializable";
        o5 = api.i8.Name.j(o1);
        o6 = api.J7.Modality.ABSTRACT;
        o7 = api.J7.ClassKind.INTERFACE;
        o9 = api.J7.SourceElement.a;
        i10 = 0;
        o10 = null;
        o3 = o0;
        o11 = arg1;
        ((api.M7.ClassDescriptorImpl) o3).$init(o4, o5, o6, o7, o8, o9, i10, o11);
        arg1 = api.t8.MemberScope$b$h$b.b;
        o1 = api.f7.V.d();
        i2 = 0;
        o2 = null;
        ((api.M7.ClassDescriptorImpl) o0).H0(arg1, o1, o2);
        arg1 = ((api.M7.AbstractClassDescriptor) o0).r();
        o0 = "getDefaultType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** m(LJ7/e;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.i) self).q(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o1 = ((api.I7.i) self).b;
                    o2 = api.q8.DescriptorUtils.l(o0);
                    o3 = api.I7.b.h;
                    o3 = ((api.I7.JvmBuiltInsCustomizer$a$b$a) o3).a();
                    o1 = ((api.I7.JavaToKotlinClassMapper) o1).g(o2, o3);
                    o2 = api.f7.q.x0(o1);
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 4:
                    o3 = api.K8.SmartSet.j;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.J7.ClassDescriptor.class);
                    o5 = api.q8.DescriptorUtils.l(o5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 5; continue;
                case 7:
                    o1 = ((api.K8.SmartSet$b) o3).b(o4);
                    o3 = ((api.I7.i) self).b;
                    iA1 = ((api.I7.JavaToKotlinClassMapper) o3).c(arg1);
                    o3 = ((api.I7.i) self).f;
                    o4 = api.q8.DescriptorUtils.l(o0);
                    o5 = api.I7.JvmBuiltInsCustomizer$g.$allocate();
                    ((api.I7.JvmBuiltInsCustomizer$g) o5).$init(o0, o2);
                    o0 = ((api.z8.a) o3).a(o4, o5);
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    o0 = ((api.J7.ClassDescriptor) o0).x0();
                    o2 = "getUnsubstitutedMemberScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.J7.SimpleFunctionDescriptor.class);
                    o4 = ((api.J7.CallableMemberDescriptor) o3).j();
                    o5 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    if (o4 == o5) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    o4 = ((api.J7.MemberDescriptor) o3).getVisibility();
                    i4 = ((api.J7.DescriptorVisibility$u) o4).d();
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    i4 = api.G7.KotlinBuiltIns.k0(o3);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    block = 8; continue;
                case 15:
                    o4 = ((api.J7.FunctionDescriptor) o3).e();
                    o5 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 18; continue; }
                case 16:
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    block = 22; continue;
                case 18:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 19:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 22; continue; }
                case 20:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.J7.FunctionDescriptor.class);
                    o5 = ((api.J7.FunctionDescriptor) o5).b();
                    o6 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o5 = api.q8.DescriptorUtils.l(o5);
                    i5 = ((api.K8.SmartSet) o1).contains(o5);
                    if (i5 == 0) { block = 19; continue; }
                case 21:
                    block = 8; continue;
                case 22:
                    i3 = ((api.I7.i) self).v(o3, iA1);
                    if (i3 != 0) { block = 8; continue; }
                case 23:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 8; continue;
                case 24:
                    return o0;
            }
        }
    }

    /** n()LA8/O; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I7.i) self).e;
        o1 = api.I7.i.i;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
        return o0;
    }

    /** p(LJ7/e;)Ljava/util/Set; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I7.i) self).u();
                    i0 = ((api.I7.JvmBuiltIns$b) o0).b();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.d();
                    return arg1;
                case 2:
                    arg1 = ((api.I7.i) self).q(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.W7.LazyJavaClassDescriptor) arg1).P0();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.W7.LazyJavaScope) arg1).b();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.f7.V.d();
                case 6:
                    return arg1;
            }
        }
    }

    /** q(LJ7/e;)LW7/f; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.G7.KotlinBuiltIns.a0(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = api.G7.KotlinBuiltIns.B0(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    i0 = ((api.i8.FqNameUnsafe) arg1).f();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = api.I7.JavaToKotlinClassMap.a;
                    arg1 = ((api.I7.JavaToKotlinClassMap) o0).n(arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    arg1 = ((api.i8.ClassId) arg1).b();
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    o0 = ((api.I7.i) self).u();
                    o0 = ((api.I7.JvmBuiltIns$b) o0).a();
                    o2 = api.R7.LookupLocation$d.FROM_BUILTINS;
                    arg1 = api.J7.s.d(o0, arg1, o2);
                    i0 = (arg1 instanceof api.W7.LazyJavaClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.W7.LazyJavaClassDescriptor.class);
                case 11:
                    return o1;
            }
        }
    }

    /** r(LJ7/y;)LI7/i$a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.J7.FunctionDescriptor) arg1).b();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
        i1 = 3;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        arg1 = api.b8.y.c(arg1, i3, i3, i1, o2);
        o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o1).$init();
        o0 = api.f7.q.e(o0);
        o2 = api.I7.h.$allocate();
        ((api.I7.h) o2).$init(self);
        o3 = api.I7.JvmBuiltInsCustomizer$i.$allocate();
        ((api.I7.JvmBuiltInsCustomizer$i) o3).$init(arg1, o1);
        arg1 = api.K8.DFS.b(o0, o2, o3);
        o0 = "dfs(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.I7.JvmBuiltInsCustomizer$a$i$a.class);
        return arg1;
    }

    /** t()LK7/g; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I7.i) self).g;
        o1 = api.I7.i.i;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.K7.Annotations$g.class);
        return o0;
    }

    /** u()LI7/f$b; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.I7.i) self).c;
        o1 = api.I7.i.i;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.I7.JvmBuiltIns$b.class);
        return o0;
    }

    /** v(LJ7/a0;Z)Z */
    public static int v(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.FunctionDescriptor) arg1).b();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = api.b8.y.c(arg1, i3, i3, i1, o2);
                    o2 = api.I7.JvmBuiltInsSignatures.a;
                    o2 = ((api.I7.JvmBuiltInsSignatures) o2).g();
                    o3 = api.b8.SignatureBuildingComponents.a;
                    o0 = api.b8.x.a(o3, o0, o1);
                    i0 = ((api.java.util.Set) o2).contains(o0);
                    arg2 = arg2 ^ i0;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = api.f7.q.e(arg1);
                    oA2 = api.I7.g.a;
                    o0 = api.I7.i$j.$allocate();
                    ((api.I7.i$j) o0).$init(self);
                    arg1 = api.K8.DFS.e(arg1, oA2, o0);
                    oA2 = "ifAny(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
            }
        }
    }

    /** x(LJ7/l;LJ7/e;)Z */
    public static int x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.CallableDescriptor) arg1).i();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 1:
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    o0 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.f7.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ValueParameterDescriptor.class);
                    arg1 = ((api.J7.ValueDescriptor) arg1).getType();
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    arg2 = api.q8.DescriptorUtils.m(arg2);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }
}
