package lowered.L6;

/** KDeclarationContainerImpl.kt (L6.n) */
public abstract class KDeclarationContainerImpl {
    /** LL6/n$a; */
    public static Object e;
    /** Ljava/lang/Class; */
    public static Object i;
    /** LV7/k; */
    public static Object j;

    /** D()Ljava/util/Collection; */
    public abstract Object getConstructorDescriptors();

    /** E(Lq7/f;)Ljava/util/Collection; */
    public abstract Object E(Object name);

    /** F(I)LR6/V; */
    public abstract Object F(int index);

    /** I(Lq7/f;)Ljava/util/Collection; */
    public abstract Object I(Object name);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L6.KDeclarationContainerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L6.KDeclarationContainerImpl$a) o0).$init(o1);
        api.L6.KDeclarationContainerImpl.e = o0;
        o0 = api.kotlin.jvm.internal.DefaultConstructorMarker.class;
        api.L6.KDeclarationContainerImpl.i = o0;
        o0 = api.V7.Regex$k.$allocate();
        o1 = "<v#(\\d+)>";
        ((api.V7.Regex$k) o0).$init(o1);
        api.L6.KDeclarationContainerImpl.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** C(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int C(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** t()LV7/k; */
    public static Object t() throws Throwable {
        Object o0 = null;
        o0 = api.L6.KDeclarationContainerImpl.j;
        return o0;
    }

    /** u(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int u(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.L6.KDeclarationContainerImpl.C(arg1, arg2, arg3);
        return iA0;
    }

    /** A(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object A(Object self, Object name, Object desc) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "desc";
                    api.kotlin.jvm.internal.Intrinsics.f(desc, o0);
                    o0 = "<init>";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(name, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.L6.KDeclarationContainerImpl) self).J(desc);
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Class[i2];
                    o0 = ((api.java.util.Collection) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class[].class);
                    desc = ((api.L6.KDeclarationContainerImpl) self).K(desc);
                    o3 = ((api.L6.KDeclarationContainerImpl) self).getMethodOwner();
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o4 = name;
                    o5 = o0;
                    o6 = desc;
                    o2 = ((api.L6.KDeclarationContainerImpl) o2).L(o3, o4, o5, o6, i7);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o2 = ((api.L6.KDeclarationContainerImpl) self).getMethodOwner();
                    i2 = ((api.java.lang.Class) o2).isInterface();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o3 = api.java.lang.Object.class;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o4 = name;
                    o5 = o0;
                    o6 = desc;
                    name = ((api.L6.KDeclarationContainerImpl) o2).L(o3, o4, o5, o6, i7);
                    if (name == null) { block = 7; continue; }
                case 6:
                    return name;
                case 7:
                    return o1;
            }
        }
    }

    /** B(Ljava/lang/String;Ljava/lang/String;)LR6/V; */
    public static Object B(Object self, Object name, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = name;
                    o2 = arg2;
                    o3 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = "signature";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.L6.KDeclarationContainerImpl.j;
                    o3 = ((api.V7.Regex$k) o3).d(o2);
                    i4 = 1;
                    if (o3 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.V7.MatchResult$i) o3).a();
                    o1 = ((api.V7.MatchResult$b) o1).a();
                    o1 = ((api.V7.MatchResult$i) o1).b();
                    o1 = ((api.java.util.List) o1).get(i4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = api.java.lang.Integer.parseInt(o1);
                    o2 = ((api.L6.KDeclarationContainerImpl) o0).F(i2);
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o2 = api.L6.KotlinReflectionInternalError.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Local property #";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " not found in ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.L6.KotlinReflectionInternalError) o2).$init(o1);
                    throw (Throwable) o2;
                case 4:
                    o3 = api.q7.Name.j(name);
                    o5 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    o3 = ((api.L6.KDeclarationContainerImpl) o0).I(o3);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 6:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.R6.PropertyDescriptor.class);
                    o9 = api.L6.RuntimeTypeMapper$K.a;
                    o8 = ((api.L6.RuntimeTypeMapper$K) o9).f(o8);
                    o8 = ((api.L6.RuntimeTypeMapper$i) o8).a();
                    i8 = api.kotlin.jvm.internal.Intrinsics.a(o8, o2);
                    if (i8 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 5; continue;
                case 8:
                    i3 = ((api.java.util.List) o6).isEmpty();
                    o7 = ") not resolved in ";
                    o8 = "\' (JVM signature: ";
                    o9 = "Property \'";
                    if (i3 != 0) { block = 22; continue; }
                case 9:
                    i3 = ((api.java.util.List) o6).size();
                    if (i3 == i4) { block = 21; continue; }
                case 10:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 11:
                    i10 = ((api.java.util.Iterator) o6).hasNext();
                    if (i10 == 0) { block = 15; continue; }
                case 12:
                    o10 = ((api.java.util.Iterator) o6).next();
                    o11 = o10;
                    o11 = bridge.Runtime.cast(o11, api.R6.PropertyDescriptor.class);
                    o11 = ((api.R6.MemberDescriptor) o11).getVisibility();
                    o12 = ((api.java.util.Map) o3).get(o11);
                    if (o12 != null) { block = 14; continue; }
                case 13:
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    ((api.java.util.Map) o3).put(o11, o12);
                case 14:
                    o12 = bridge.Runtime.cast(o12, api.java.util.List.class);
                    ((api.java.util.List) o12).add(o10);
                    block = 11; continue;
                case 15:
                    o6 = api.L6.KDeclarationContainerImpl$f.e;
                    o10 = api.L6.m.$allocate();
                    ((api.L6.m) o10).$init(o6);
                    o3 = api.n6.L.g(o3, o10);
                    o3 = ((api.java.util.SortedMap) o3).values();
                    o6 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o6);
                    o3 = api.n6.q.w0(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i6 = ((api.java.util.List) o3).size();
                    if (i6 != i4) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o1 = api.n6.q.m0(o3);
                    o1 = bridge.Runtime.cast(o1, api.R6.PropertyDescriptor.class);
                    return o1;
                case 17:
                    o3 = api.q7.Name.j(name);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    o10 = ((api.L6.KDeclarationContainerImpl) o0).I(o3);
                    o16 = api.L6.KDeclarationContainerImpl$e.e;
                    i17 = 30;
                    i18 = 0;
                    o18 = null;
                    o11 = "\n";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o3 = api.n6.q.v0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                    o4 = api.L6.KotlinReflectionInternalError.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o9);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o8);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append$2(o0);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o5).append$2(i1);
                    i1 = ((api.java.lang.CharSequence) o3).length();
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    o1 = " no members found";
                    block = 20; continue;
                case 19:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 20:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.L6.KotlinReflectionInternalError) o4).$init(o1);
                    throw (Throwable) o4;
                case 21:
                    o1 = api.n6.q.M0(o6);
                    o1 = bridge.Runtime.cast(o1, api.R6.PropertyDescriptor.class);
                    return o1;
                case 22:
                    o3 = api.L6.KotlinReflectionInternalError.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o9);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o8);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.L6.KotlinReflectionInternalError) o3).$init(o1);
                    throw (Throwable) o3;
            }
        }
    }

    /** G(LB7/h;LL6/n$c;)Ljava/util/Collection; */
    public static Object G(Object self, Object scope, Object belonginess) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scope";
                    api.kotlin.jvm.internal.Intrinsics.f(scope, o0);
                    o0 = "belonginess";
                    api.kotlin.jvm.internal.Intrinsics.f(belonginess, o0);
                    o0 = api.L6.KDeclarationContainerImpl$g.$allocate();
                    ((api.L6.KDeclarationContainerImpl$g) o0).$init(self);
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    scope = api.B7.ResolutionScope$a.a(scope, o2, o2, i1, o2);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    scope = ((api.java.lang.Iterable) scope).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) scope).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) scope).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.DeclarationDescriptor.class);
                    i4 = (o3 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.R6.CallableMemberDescriptor.class);
                    o5 = ((api.R6.MemberDescriptor) o4).getVisibility();
                    o6 = api.R6.DescriptorVisibilities.h;
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 != 0) { block = 6; continue; }
                case 4:
                    i4 = ((api.L6.KDeclarationContainerImpl$c) belonginess).accept(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = api.m6.Unit.a;
                    o3 = ((api.R6.DeclarationDescriptor) o3).N(o0, o4);
                    o3 = bridge.Runtime.cast(o3, api.L6.KCallableImpl.class);
                    block = 7; continue;
                case 6:
                    o3 = o2;
                case 7:
                    if (o3 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 9:
                    scope = api.n6.q.Z0(o1);
                    return scope;
            }
        }
    }

    /** H()Ljava/lang/Class; */
    public static Object getMethodOwner(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
                    o0 = api.X6.d.f(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
                case 2:
                    return o0;
            }
        }
    }

    /** J(Ljava/lang/String;)Ljava/util/List; */
    public static Object J(Object self, Object desc) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 1;
                    i8 = i1;
                case 1:
                    i2 = ((api.java.lang.String) desc).charAt(i8);
                    i3 = 41;
                    if (i2 == i3) { block = 11; continue; }
                case 2:
                    i2 = i8;
                case 3:
                    i3 = ((api.java.lang.String) desc).charAt(i2);
                    i4 = 91;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i3 = ((api.java.lang.String) desc).charAt(i2);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o6 = "VZCBSIFJD";
                    i7 = 0;
                    o7 = null;
                    i4 = api.V7.o.O(o6, i3, i7, i4, o5);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 7:
                    i2 = 76;
                    if (i3 != i2) { block = 10; continue; }
                case 8:
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 59;
                    i5 = 0;
                    o5 = null;
                    o2 = desc;
                    i4 = i8;
                    i2 = api.V7.o.b0(o2, i3, i4, i5, i6, o7);
                    i2 = i2 + i1;
                case 9:
                    o3 = ((api.L6.KDeclarationContainerImpl) self).M(desc, i8, i2);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i8 = i2;
                    block = 1; continue;
                case 10:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown type prefix in the method signature: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(desc);
                    desc = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(desc);
                    throw (Throwable) o0;
                case 11:
                    return o0;
            }
        }
    }

    /** K(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object K(Object self, Object desc) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i1 = 41;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = desc;
        i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
        i0 = i0 + 1;
        i1 = ((api.java.lang.String) desc).length();
        desc = ((api.L6.KDeclarationContainerImpl) self).M(desc, i0, i1);
        return desc;
    }

    /** L(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method; */
    public static Object L(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    ((Object[]) arg3)[i0] = arg1;
                case 2:
                    o1 = ((api.L6.KDeclarationContainerImpl) self).O(arg1, arg2, arg3, arg4);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o3 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o2 = self;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    i7 = arg5;
                    o1 = ((api.L6.KDeclarationContainerImpl) o2).L(o3, o4, o5, o6, i7);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = ((api.java.lang.Class) arg1).getInterfaces();
                    o1 = "getInterfaces(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 8:
                    if (i2 >= i1) { block = 16; continue; }
                case 9:
                    o9 = ((Object[]) arg1)[i2];
                    api.kotlin.jvm.internal.Intrinsics.c(o9);
                    o3 = self;
                    o4 = o9;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    i8 = arg5;
                    o3 = ((api.L6.KDeclarationContainerImpl) o3).L(o4, o5, o6, o7, i8);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    return o3;
                case 11:
                    if (arg5 == 0) { block = 15; continue; }
                case 12:
                    o3 = api.X6.d.e(o9);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ((api.java.lang.Class) o9).getName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = "$DefaultImpls";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o3 = api.W6.ReflectJavaClassFinder$e.a(o3, o4);
                    if (o3 == null) { block = 15; continue; }
                case 13:
                    ((Object[]) arg3)[i0] = o9;
                    o3 = ((api.L6.KDeclarationContainerImpl) self).O(o3, arg2, arg3, arg4);
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    return o3;
                case 15:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** M(Ljava/lang/String;II)Ljava/lang/Class; */
    public static Object M(Object self, Object desc, int begin, int end) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) desc).charAt(begin);
                    i1 = 76;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
                    o0 = api.X6.d.e(o0);
                    begin = begin + 1;
                    end = end + -1;
                    o1 = ((api.java.lang.String) desc).substring(begin, end);
                    desc = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, desc);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 47;
                    i3 = 46;
                    i4 = 0;
                    o4 = null;
                    desc = api.V7.o.D(o1, i2, i3, i4, i5, o6);
                    desc = ((api.java.lang.ClassLoader) o0).loadClass(desc);
                    oA2 = "loadClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(desc, oA2);
                    block = 22; continue;
                case 2:
                    i1 = 91;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    begin = begin + 1;
                    desc = ((api.L6.KDeclarationContainerImpl) self).M(desc, begin, end);
                    desc = api.L6.N.f(desc);
                    block = 22; continue;
                case 4:
                    begin = 86;
                    if (i0 != begin) { block = 6; continue; }
                case 5:
                    desc = api.java.lang.Void.TYPE;
                    oA2 = "TYPE";
                    api.kotlin.jvm.internal.Intrinsics.e(desc, oA2);
                    block = 22; continue;
                case 6:
                    begin = 90;
                    if (i0 != begin) { block = 8; continue; }
                case 7:
                    desc = api.java.lang.Boolean.TYPE;
                    block = 22; continue;
                case 8:
                    begin = 67;
                    if (i0 != begin) { block = 10; continue; }
                case 9:
                    desc = api.java.lang.Character.TYPE;
                    block = 22; continue;
                case 10:
                    begin = 66;
                    if (i0 != begin) { block = 12; continue; }
                case 11:
                    desc = api.java.lang.Byte.TYPE;
                    block = 22; continue;
                case 12:
                    begin = 83;
                    if (i0 != begin) { block = 14; continue; }
                case 13:
                    desc = api.java.lang.Short.TYPE;
                    block = 22; continue;
                case 14:
                    begin = 73;
                    if (i0 != begin) { block = 16; continue; }
                case 15:
                    desc = api.java.lang.Integer.TYPE;
                    block = 22; continue;
                case 16:
                    begin = 70;
                    if (i0 != begin) { block = 18; continue; }
                case 17:
                    desc = api.java.lang.Float.TYPE;
                    block = 22; continue;
                case 18:
                    begin = 74;
                    if (i0 != begin) { block = 20; continue; }
                case 19:
                    desc = api.java.lang.Long.TYPE;
                    block = 22; continue;
                case 20:
                    begin = 68;
                    if (i0 != begin) { block = 23; continue; }
                case 21:
                    desc = api.java.lang.Double.TYPE;
                case 22:
                    return desc;
                case 23:
                    oA2 = api.L6.KotlinReflectionInternalError.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Unknown type prefix in the method signature: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(desc);
                    desc = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.L6.KotlinReflectionInternalError) oA2).$init(desc);
                    throw (Throwable) oA2;
            }
        }
    }

    /** N(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o0 = new api.java.lang.Class[i0];
                        arg2 = ((api.java.util.Collection) arg2).toArray(o0);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class[].class);
                        i0 = java.lang.reflect.Array.getLength(arg2);
                        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class[].class);
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** O(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object O(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg3);
                        o1 = api.java.util.Arrays.copyOf$2(arg3, i1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Class[].class);
                        o1 = ((api.java.lang.Class) arg1).getDeclaredMethod(arg2, o1);
                        o2 = ((api.java.lang.reflect.Method) o1).getReturnType();
                        i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg4);
                        if (i2 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        o0 = o1;
                        block = 11; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                        o1 = "getDeclaredMethods(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        if (i2 >= i1) { block = 11; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        o4 = ((api.java.lang.reflect.Method) o3).getName();
                        i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, arg2);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.java.lang.reflect.Method) o3).getReturnType();
                        i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, arg4);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.lang.reflect.Method) o3).getParameterTypes();
                        i4 = api.java.util.Arrays.$equals$2(o4, arg3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o0 = o3;
                    block = 11; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** v(Ljava/util/List;Ljava/lang/String;Z)V */
    public static void v(Object self, Object arg1, Object desc, int isConstructor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    desc = ((api.L6.KDeclarationContainerImpl) self).J(desc);
                    ((api.java.util.List) arg1).addAll(desc);
                    iA2 = ((api.java.util.List) desc).size();
                    iA2 = iA2 + 31;
                    iA2 = iA2 / 32;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.Integer.TYPE;
                    o2 = "TYPE";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.java.util.List) arg1).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    if (isConstructor == 0) { block = 5; continue; }
                case 4:
                    desc = api.L6.KDeclarationContainerImpl.i;
                    ((api.java.util.List) arg1).remove(desc);
                    oA3 = "DEFAULT_CONSTRUCTOR_MARKER";
                    api.kotlin.jvm.internal.Intrinsics.e(desc, oA3);
                    ((api.java.util.List) arg1).add(desc);
                    block = 6; continue;
                case 5:
                    desc = api.java.lang.Object.class;
                    ((api.java.util.List) arg1).add(desc);
                case 6:
                    return;
            }
        }
    }

    /** w(Ljava/lang/String;)Ljava/lang/reflect/Constructor; */
    public static Object w(Object self, Object desc) throws Throwable {
        Object o0 = null;
        o0 = "desc";
        api.kotlin.jvm.internal.Intrinsics.f(desc, o0);
        o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
        desc = ((api.L6.KDeclarationContainerImpl) self).J(desc);
        desc = ((api.L6.KDeclarationContainerImpl) self).N(o0, desc);
        return desc;
    }

    /** x(Ljava/lang/String;)Ljava/lang/reflect/Constructor; */
    public static Object x(Object self, Object desc) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "desc";
        api.kotlin.jvm.internal.Intrinsics.f(desc, o0);
        o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        i2 = 1;
        ((api.L6.KDeclarationContainerImpl) self).v(o1, desc, i2);
        desc = api.m6.Unit.a;
        desc = ((api.L6.KDeclarationContainerImpl) self).N(o0, o1);
        return desc;
    }

    /** y(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method; */
    public static Object y(Object self, Object name, Object desc, int isMember) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "desc";
                    api.kotlin.jvm.internal.Intrinsics.f(desc, o0);
                    o0 = "<init>";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    name = null;
                    return name;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    if (isMember == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) self).i();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.L6.KDeclarationContainerImpl) self).v(o0, desc, i1);
                    o3 = ((api.L6.KDeclarationContainerImpl) self).getMethodOwner();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(name);
                    name = "$default";
                    ((api.java.lang.StringBuilder) o2).append(name);
                    o4 = ((api.java.lang.StringBuilder) o2).$toString();
                    name = new api.java.lang.Class[i1];
                    name = ((api.java.util.Collection) o0).toArray(name);
                    o5 = name;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Class[].class);
                    o6 = ((api.L6.KDeclarationContainerImpl) self).K(desc);
                    o2 = self;
                    i7 = isMember;
                    name = ((api.L6.KDeclarationContainerImpl) o2).L(o3, o4, o5, o6, i7);
                    return name;
            }
        }
    }

    /** z(Ljava/lang/String;Ljava/lang/String;)LR6/y; */
    public static Object z(Object self, Object name, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = name;
                    o2 = arg2;
                    o3 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = "signature";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = "<init>";
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i3 == 0) { block = 13; continue; }
                case 1:
                    o3 = ((api.L6.KDeclarationContainerImpl) self).getConstructorDescriptors();
                    o3 = api.n6.q.Z0(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 3:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.R6.ConstructorDescriptor.class);
                    i8 = ((api.R6.ConstructorDescriptor) o7).x();
                    if (i8 == 0) { block = 9; continue; }
                case 4:
                    o8 = ((api.R6.ConstructorDescriptor) o7).b();
                    o9 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o9);
                    i8 = api.u7.h.d(o8);
                    if (i8 == 0) { block = 9; continue; }
                case 5:
                    o8 = api.L6.RuntimeTypeMapper$K.a;
                    o8 = ((api.L6.RuntimeTypeMapper$K) o8).g(o7);
                    o8 = ((api.L6.RuntimeTypeMapper$h) o8).a();
                    o10 = "constructor-impl";
                    i11 = 0;
                    o11 = null;
                    i12 = 2;
                    i13 = 0;
                    o13 = null;
                    i10 = api.V7.o.K(o8, o10, i11, i12, o13);
                    if (i10 == 0) { block = 8; continue; }
                case 6:
                    o10 = ")V";
                    i10 = api.V7.o.w(o8, o10, i11, i12, o13);
                    if (i10 == 0) { block = 8; continue; }
                case 7:
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o11 = "V";
                    o8 = api.V7.o.u0(o8, o11);
                    ((api.java.lang.StringBuilder) o10).append(o8);
                    o7 = ((api.R6.ConstructorDescriptor) o7).b();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o9);
                    o7 = api.M6.ValueClassAwareCaller$k.t(o7);
                    ((api.java.lang.StringBuilder) o10).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o10).$toString();
                    block = 10; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid signature of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o7);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o8);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                    throw (Throwable) o2;
                case 9:
                    o8 = api.L6.RuntimeTypeMapper$K.a;
                    o7 = ((api.L6.RuntimeTypeMapper$K) o8).g(o7);
                    o7 = ((api.L6.RuntimeTypeMapper$h) o7).a();
                case 10:
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o2);
                    if (i7 == 0) { block = 2; continue; }
                case 11:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 2; continue;
                case 12:
                    o8 = o3;
                    block = 17; continue;
                case 13:
                    o3 = api.q7.Name.j(name);
                    o4 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o3 = ((api.L6.KDeclarationContainerImpl) o0).E(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 15:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.R6.FunctionDescriptor.class);
                    o8 = api.L6.RuntimeTypeMapper$K.a;
                    o7 = ((api.L6.RuntimeTypeMapper$K) o8).g(o7);
                    o7 = ((api.L6.RuntimeTypeMapper$h) o7).a();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o2);
                    if (i7 == 0) { block = 14; continue; }
                case 16:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 14; continue;
                case 17:
                    i3 = ((api.java.util.List) o4).size();
                    i5 = 1;
                    if (i3 == i5) { block = 22; continue; }
                case 18:
                    o14 = api.L6.KDeclarationContainerImpl$d.e;
                    i15 = 30;
                    i16 = 0;
                    o16 = null;
                    o9 = "\n";
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = api.n6.q.v0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    o4 = api.L6.KotlinReflectionInternalError.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Function \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = "\' (JVM signature: ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o1 = ") not resolved in ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append$2(o0);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o5).append$2(i1);
                    i1 = ((api.java.lang.CharSequence) o3).length();
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    o1 = " no members found";
                    block = 21; continue;
                case 20:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 21:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.L6.KotlinReflectionInternalError) o4).$init(o1);
                    throw (Throwable) o4;
                case 22:
                    o1 = api.n6.q.M0(o4);
                    o1 = bridge.Runtime.cast(o1, api.R6.FunctionDescriptor.class);
                    return o1;
            }
        }
    }
}
