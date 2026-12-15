package lowered.L6;

/** KClassImpl.kt (L6.k) */
public final class KClassImpl {
    /** Ljava/lang/Class; */
    public Object jClass;
    /** Lm6/g; */
    public Object data;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
        ((api.L6.KDeclarationContainerImpl) self).$init();
        ((api.L6.KClassImpl) self).jClass = jClass;
        jClass = api.m6.Lazy$k.PUBLICATION;
        o0 = api.L6.KClassImpl$d.$allocate();
        ((api.L6.KClassImpl$d) o0).$init(self);
        jClass = api.m6.h.b(jClass, o0);
        ((api.L6.KClassImpl) self).data = jClass;
        return;
    }

    /** P(LL6/k;Lq7/b;LW6/k;)LR6/e; */
    public static Object P(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L6.KClassImpl) arg1).S(arg2, arg3);
        return arg1;
    }

    /** Q(LL6/k;)Lq7/b; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.L6.KClassImpl) arg1).T();
        return arg1;
    }

    /** D()Ljava/util/Collection; */
    public static Object getConstructorDescriptors(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl) self).V();
                    o1 = ((api.R6.ClassDescriptor) o0).j();
                    o2 = api.R6.ClassKind.INTERFACE;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o1 = ((api.R6.ClassDescriptor) o0).j();
                    o2 = api.R6.ClassKind.OBJECT;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.R6.ClassDescriptor) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
                case 4:
                    o0 = api.n6.q.m();
                    return o0;
            }
        }
    }

    /** E(Lq7/f;)Ljava/util/Collection; */
    public static Object E(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = ((api.L6.KClassImpl) self).W();
        o1 = api.Z6.LookupLocation$d.FROM_REFLECTION;
        o0 = ((api.B7.MemberScope$h) o0).a(name, o1);
        o2 = ((api.L6.KClassImpl) self).X();
        name = ((api.B7.MemberScope$h) o2).a(name, o1);
        name = api.n6.q.H0(o0, name);
        return name;
    }

    /** F(I)LR6/V; */
    public static Object F(Object self, int index) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl) self).getJClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    o1 = "DefaultImpls";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.L6.KClassImpl) self).getJClass();
                    o0 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.Class) o0).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o1 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl.class);
                    oA1 = ((api.L6.KClassImpl) o0).F(index);
                    return oA1;
                case 4:
                    o0 = ((api.L6.KClassImpl) self).V();
                    i1 = (o0 instanceof api.G7.DeserializedClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.G7.DeserializedClassDescriptor.class);
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.G7.DeserializedClassDescriptor) o0).X0();
                    o3 = api.o7.JvmProtoBuf.j;
                    o4 = "classLocalVariable";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    oA1 = api.n7.ProtoBufUtil.b(o1, o3, index);
                    o4 = oA1;
                    o4 = bridge.Runtime.cast(o4, api.l7.ProtoBuf$n.class);
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.L6.KClassImpl) self).getJClass();
                    oA1 = ((api.G7.DeserializedClassDescriptor) o0).W0();
                    o5 = ((api.E7.m) oA1).g();
                    oA1 = ((api.G7.DeserializedClassDescriptor) o0).W0();
                    o6 = ((api.E7.m) oA1).j();
                    o7 = ((api.G7.DeserializedClassDescriptor) o0).Z0();
                    o8 = api.L6.KClassImpl$e.e;
                    oA1 = api.L6.N.h(o3, o4, o5, o6, o7, o8);
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.R6.PropertyDescriptor.class);
                case 10:
                    return o2;
            }
        }
    }

    /** I(Lq7/f;)Ljava/util/Collection; */
    public static Object I(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = ((api.L6.KClassImpl) self).W();
        o1 = api.Z6.LookupLocation$d.FROM_REFLECTION;
        o0 = ((api.B7.MemberScope$h) o0).c(name, o1);
        o2 = ((api.L6.KClassImpl) self).X();
        name = ((api.B7.MemberScope$h) o2).c(name, o1);
        name = api.n6.q.H0(o0, name);
        return name;
    }

    /** R(Lq7/b;LW6/k;)LR6/e; */
    public static Object R(Object self, Object classId, Object moduleData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0;
        o9 = api.U6.ClassDescriptorImpl.$allocate();
        o1 = api.U6.EmptyPackageFragmentDesciptor.$allocate();
        o0 = ((api.W6.RuntimeModuleData) moduleData).b();
        o2 = ((api.q7.ClassId) classId).h();
        o3 = "getPackageFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        ((api.U6.EmptyPackageFragmentDesciptor) o1).$init(o0, o2);
        o2 = ((api.q7.ClassId) classId).j();
        o3 = api.R6.Modality.FINAL;
        o4 = api.R6.ClassKind.CLASS;
        classId = ((api.W6.RuntimeModuleData) moduleData).b();
        classId = ((api.R6.ModuleDescriptor) classId).n();
        classId = ((api.O6.KotlinBuiltIns) classId).h();
        classId = ((api.R6.ClassDescriptor) classId).r();
        o5 = api.n6.q.e(classId);
        o6 = api.R6.SourceElement.a;
        classId = ((api.W6.RuntimeModuleData) moduleData).a();
        o8 = ((api.E7.k) classId).u();
        i7 = 0;
        o7 = null;
        o0 = o9;
        ((api.U6.ClassDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        classId = ((api.W6.RuntimeModuleData) moduleData).a();
        classId = ((api.E7.k) classId).u();
        moduleData = api.L6.KClassImpl$c.$allocate();
        ((api.L6.KClassImpl$c) moduleData).$init(o9, classId);
        classId = api.n6.V.d();
        i0 = 0;
        o0 = null;
        ((api.U6.ClassDescriptorImpl) o9).H0(moduleData, classId, o0);
        return o9;
    }

    /** S(Lq7/b;LW6/k;)LR6/e; */
    public static Object S(Object self, Object classId, Object moduleData) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl) self).getJClass();
                    i0 = ((api.java.lang.Class) o0).isSynthetic();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    classId = ((api.L6.KClassImpl) self).R(classId, moduleData);
                    return classId;
                case 2:
                    o0 = api.W6.ReflectKotlinClass$f.c;
                    o1 = ((api.L6.KClassImpl) self).getJClass();
                    o0 = ((api.W6.ReflectKotlinClass$a) o0).a(o1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.W6.ReflectKotlinClass$f) o0).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.k7.KotlinClassHeader) o0).c();
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i1 = -1;
                    block = 9; continue;
                case 8:
                    o1 = api.L6.KClassImpl$b.a;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                case 9:
                    i2 = 41;
                    o3 = " (kind = ";
                    switch (i1) {
                        case -1: block = 13; continue;
                        case 0: block = 10; continue;
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 12; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 13; continue;
                    }
                case 10:
                    classId = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) classId).$init();
                    throw (Throwable) classId;
                case 11:
                    classId = api.L6.KotlinReflectionInternalError.$allocate();
                    moduleData = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) moduleData).$init();
                    o1 = "Unknown class: ";
                    ((api.java.lang.StringBuilder) moduleData).append(o1);
                    o1 = ((api.L6.KClassImpl) self).getJClass();
                    ((api.java.lang.StringBuilder) moduleData).append$2(o1);
                    ((api.java.lang.StringBuilder) moduleData).append(o3);
                    ((api.java.lang.StringBuilder) moduleData).append$2(o0);
                    ((api.java.lang.StringBuilder) moduleData).append$2(i2);
                    moduleData = ((api.java.lang.StringBuilder) moduleData).$toString();
                    ((api.L6.KotlinReflectionInternalError) classId).$init(moduleData);
                    throw (Throwable) classId;
                case 12:
                    classId = ((api.L6.KClassImpl) self).R(classId, moduleData);
                    return classId;
                case 13:
                    classId = api.L6.KotlinReflectionInternalError.$allocate();
                    moduleData = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) moduleData).$init();
                    o1 = "Unresolved class: ";
                    ((api.java.lang.StringBuilder) moduleData).append(o1);
                    o1 = ((api.L6.KClassImpl) self).getJClass();
                    ((api.java.lang.StringBuilder) moduleData).append$2(o1);
                    ((api.java.lang.StringBuilder) moduleData).append(o3);
                    ((api.java.lang.StringBuilder) moduleData).append$2(o0);
                    ((api.java.lang.StringBuilder) moduleData).append$2(i2);
                    moduleData = ((api.java.lang.StringBuilder) moduleData).$toString();
                    ((api.L6.KotlinReflectionInternalError) classId).$init(moduleData);
                    throw (Throwable) classId;
            }
        }
    }

    /** T()Lq7/b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.RuntimeTypeMapper$K.a;
        o1 = ((api.L6.KClassImpl) self).getJClass();
        o0 = ((api.L6.RuntimeTypeMapper$K) o0).c(o1);
        return o0;
    }

    /** U()Lm6/g; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        return o0;
    }

    /** V()LR6/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).n();
        return o0;
    }

    /** W()LB7/h; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).V();
        o0 = ((api.R6.ClassDescriptor) o0).r();
        o0 = ((api.I7.KotlinType$G) o0).o();
        return o0;
    }

    /** X()LB7/h; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KClassImpl) self).V();
        o0 = ((api.R6.ClassDescriptor) o0).P();
        o1 = "getStaticScope(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** a()Ljava/util/Collection; */
    public static Object getMembers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getAllMembers();
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getQualifiedName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getQualifiedName();
        return o0;
    }

    /** c()Z */
    public static int isSealed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl) self).V();
                    o0 = ((api.R6.ClassDescriptor) o0).k();
                    o1 = api.R6.Modality.SEALED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** d()Ljava/util/Collection; */
    public static Object getNestedClasses(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getNestedClasses();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.L6.KClassImpl ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.A6.JvmClassMapping.c(self);
                    other = bridge.Runtime.cast(other, api.kotlin.reflect.KClass.class);
                    other = api.A6.JvmClassMapping.c(other);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object getConstructors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getConstructors();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.A6.JvmClassMapping.c(self);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** i()Ljava/lang/Class; */
    public static Object getJClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).jClass;
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object getSealedSubclasses(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getSealedSubclasses();
        return o0;
    }

    /** n()LR6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).V();
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object getSimpleName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getSimpleName();
        return o0;
    }

    /** p()Ljava/lang/Object; */
    public static Object getObjectInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl) self).data;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KClassImpl$a.class);
        o0 = ((api.L6.KClassImpl$a) o0).getObjectInstance();
        return o0;
    }

    /** r()Z */
    public static int isCompanion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KClassImpl) self).V();
        i0 = ((api.R6.ClassDescriptor) o0).v();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.L6.KClassImpl) self).T();
                    o2 = ((api.q7.ClassId) o1).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i3 = ((api.q7.FqName) o2).d();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = "";
                    block = 3; continue;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o2 = ((api.q7.FqName) o2).b();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 3:
                    o1 = ((api.q7.ClassId) o1).i();
                    o3 = ((api.q7.FqName) o1).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 46;
                    i5 = 36;
                    i6 = 0;
                    o6 = null;
                    o1 = api.V7.o.D(o3, i4, i5, i6, i7, o8);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
