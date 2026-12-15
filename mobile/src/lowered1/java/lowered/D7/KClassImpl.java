package lowered.D7;

/** KClassImpl.kt (D7.k) */
public final class KClassImpl {
    /** Ljava/lang/Class; */
    public Object jClass;
    /** Le7/g; */
    public Object data;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.g(jClass, o0);
        ((api.D7.KDeclarationContainerImpl) self).$init();
        ((api.D7.KClassImpl) self).jClass = jClass;
        jClass = api.e7.Lazy$k.PUBLICATION;
        o0 = api.D7.KClassImpl$d.$allocate();
        ((api.D7.KClassImpl$d) o0).$init(self);
        jClass = api.e7.h.a(jClass, o0);
        ((api.D7.KClassImpl) self).data = jClass;
        return;
    }

    /** P(LD7/k;Li8/b;LO7/k;)LJ7/e; */
    public static Object P(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.D7.KClassImpl) arg1).S(arg2, arg3);
        return arg1;
    }

    /** Q(LD7/k;)Li8/b; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.D7.KClassImpl) arg1).T();
        return arg1;
    }

    /** D()Ljava/util/Collection; */
    public static Object getConstructorDescriptors(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KClassImpl) self).V();
                    o1 = ((api.J7.ClassDescriptor) o0).j();
                    o2 = api.J7.ClassKind.INTERFACE;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o1 = ((api.J7.ClassDescriptor) o0).j();
                    o2 = api.J7.ClassKind.OBJECT;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.J7.ClassDescriptor) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
                case 4:
                    o0 = api.f7.q.m();
                    return o0;
            }
        }
    }

    /** E(Li8/f;)Ljava/util/Collection; */
    public static Object E(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.D7.KClassImpl) self).W();
        o1 = api.R7.LookupLocation$d.FROM_REFLECTION;
        o0 = ((api.t8.MemberScope$h) o0).c(name, o1);
        o2 = ((api.D7.KClassImpl) self).X();
        name = ((api.t8.MemberScope$h) o2).c(name, o1);
        name = api.f7.q.H0(o0, name);
        return name;
    }

    /** F(I)LJ7/V; */
    public static Object F(Object self, int index) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KClassImpl) self).getJClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    o1 = "DefaultImpls";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.D7.KClassImpl) self).getJClass();
                    o0 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.Class) o0).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.s7.JvmClassMapping.e(o0);
                    o1 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl.class);
                    oA1 = ((api.D7.KClassImpl) o0).F(index);
                    return oA1;
                case 4:
                    o0 = ((api.D7.KClassImpl) self).V();
                    i1 = (o0 instanceof api.y8.DeserializedClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.y8.DeserializedClassDescriptor.class);
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.y8.DeserializedClassDescriptor) o0).X0();
                    o3 = api.g8.JvmProtoBuf.j;
                    o4 = "classLocalVariable";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    oA1 = api.f8.ProtoBufUtil.b(o1, o3, index);
                    o4 = oA1;
                    o4 = bridge.Runtime.cast(o4, api.d8.ProtoBuf$n.class);
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.D7.KClassImpl) self).getJClass();
                    oA1 = ((api.y8.DeserializedClassDescriptor) o0).W0();
                    o5 = ((api.w8.m) oA1).g();
                    oA1 = ((api.y8.DeserializedClassDescriptor) o0).W0();
                    o6 = ((api.w8.m) oA1).j();
                    o7 = ((api.y8.DeserializedClassDescriptor) o0).Z0();
                    o8 = api.D7.KClassImpl$e.e;
                    oA1 = api.D7.N.h(o3, o4, o5, o6, o7, o8);
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.J7.PropertyDescriptor.class);
                case 10:
                    return o2;
            }
        }
    }

    /** I(Li8/f;)Ljava/util/Collection; */
    public static Object I(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.D7.KClassImpl) self).W();
        o1 = api.R7.LookupLocation$d.FROM_REFLECTION;
        o0 = ((api.t8.MemberScope$h) o0).a(name, o1);
        o2 = ((api.D7.KClassImpl) self).X();
        name = ((api.t8.MemberScope$h) o2).a(name, o1);
        name = api.f7.q.H0(o0, name);
        return name;
    }

    /** R(Li8/b;LO7/k;)LJ7/e; */
    public static Object R(Object self, Object classId, Object moduleData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0;
        o9 = api.M7.ClassDescriptorImpl.$allocate();
        o1 = api.M7.EmptyPackageFragmentDesciptor.$allocate();
        o0 = ((api.O7.RuntimeModuleData) moduleData).b();
        o2 = ((api.i8.ClassId) classId).h();
        o3 = "getPackageFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        ((api.M7.EmptyPackageFragmentDesciptor) o1).$init(o0, o2);
        o2 = ((api.i8.ClassId) classId).j();
        o3 = api.J7.Modality.FINAL;
        o4 = api.J7.ClassKind.CLASS;
        classId = ((api.O7.RuntimeModuleData) moduleData).b();
        classId = ((api.J7.ModuleDescriptor) classId).o();
        classId = ((api.G7.KotlinBuiltIns) classId).h();
        classId = ((api.J7.ClassDescriptor) classId).r();
        o5 = api.f7.q.e(classId);
        o6 = api.J7.SourceElement.a;
        classId = ((api.O7.RuntimeModuleData) moduleData).a();
        o8 = ((api.w8.k) classId).u();
        i7 = 0;
        o7 = null;
        o0 = o9;
        ((api.M7.ClassDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        classId = ((api.O7.RuntimeModuleData) moduleData).a();
        classId = ((api.w8.k) classId).u();
        moduleData = api.D7.KClassImpl$c.$allocate();
        ((api.D7.KClassImpl$c) moduleData).$init(o9, classId);
        classId = api.f7.V.d();
        i0 = 0;
        o0 = null;
        ((api.M7.ClassDescriptorImpl) o9).H0(moduleData, classId, o0);
        return o9;
    }

    /** S(Li8/b;LO7/k;)LJ7/e; */
    public static Object S(Object self, Object classId, Object moduleData) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KClassImpl) self).getJClass();
                    i0 = ((api.java.lang.Class) o0).isSynthetic();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    classId = ((api.D7.KClassImpl) self).R(classId, moduleData);
                    return classId;
                case 2:
                    o0 = api.O7.ReflectKotlinClass$f.c;
                    o1 = ((api.D7.KClassImpl) self).getJClass();
                    o0 = ((api.O7.ReflectKotlinClass$a) o0).a(o1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.O7.ReflectKotlinClass$f) o0).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.c8.KotlinClassHeader) o0).c();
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
                    o1 = api.D7.KClassImpl$b.a;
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
                    classId = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) classId).$init();
                    throw (Throwable) classId;
                case 11:
                    classId = api.D7.KotlinReflectionInternalError.$allocate();
                    moduleData = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) moduleData).$init();
                    o1 = "Unknown class: ";
                    ((api.java.lang.StringBuilder) moduleData).append(o1);
                    o1 = ((api.D7.KClassImpl) self).getJClass();
                    ((api.java.lang.StringBuilder) moduleData).append$2(o1);
                    ((api.java.lang.StringBuilder) moduleData).append(o3);
                    ((api.java.lang.StringBuilder) moduleData).append$2(o0);
                    ((api.java.lang.StringBuilder) moduleData).append$3(i2);
                    moduleData = ((api.java.lang.StringBuilder) moduleData).$toString();
                    ((api.D7.KotlinReflectionInternalError) classId).$init(moduleData);
                    throw (Throwable) classId;
                case 12:
                    classId = ((api.D7.KClassImpl) self).R(classId, moduleData);
                    return classId;
                case 13:
                    classId = api.D7.KotlinReflectionInternalError.$allocate();
                    moduleData = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) moduleData).$init();
                    o1 = "Unresolved class: ";
                    ((api.java.lang.StringBuilder) moduleData).append(o1);
                    o1 = ((api.D7.KClassImpl) self).getJClass();
                    ((api.java.lang.StringBuilder) moduleData).append$2(o1);
                    ((api.java.lang.StringBuilder) moduleData).append(o3);
                    ((api.java.lang.StringBuilder) moduleData).append$2(o0);
                    ((api.java.lang.StringBuilder) moduleData).append$3(i2);
                    moduleData = ((api.java.lang.StringBuilder) moduleData).$toString();
                    ((api.D7.KotlinReflectionInternalError) classId).$init(moduleData);
                    throw (Throwable) classId;
            }
        }
    }

    /** T()Li8/b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.RuntimeTypeMapper$K.a;
        o1 = ((api.D7.KClassImpl) self).getJClass();
        o0 = ((api.D7.RuntimeTypeMapper$K) o0).c(o1);
        return o0;
    }

    /** U()Le7/g; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        return o0;
    }

    /** V()LJ7/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).n();
        return o0;
    }

    /** W()Lt8/h; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).V();
        o0 = ((api.J7.ClassDescriptor) o0).r();
        o0 = ((api.A8.KotlinType$G) o0).p();
        return o0;
    }

    /** X()Lt8/h; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.KClassImpl) self).V();
        o0 = ((api.J7.ClassDescriptor) o0).O();
        o1 = "getStaticScope(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** a()Ljava/util/Collection; */
    public static Object getMembers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getAllMembers();
        return o0;
    }

    /** b()LJ7/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).V();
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
                    o0 = ((api.D7.KClassImpl) self).V();
                    o0 = ((api.J7.ClassDescriptor) o0).k();
                    o1 = api.J7.Modality.SEALED;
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

    /** d()Ljava/lang/String; */
    public static Object getQualifiedName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getQualifiedName();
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
                    i0 = (other instanceof api.D7.KClassImpl ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.s7.JvmClassMapping.c(self);
                    other = bridge.Runtime.cast(other, api.kotlin.reflect.KClass.class);
                    other = api.s7.JvmClassMapping.c(other);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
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
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getConstructors();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.s7.JvmClassMapping.c(self);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** i()Ljava/util/Collection; */
    public static Object getNestedClasses(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getNestedClasses();
        return o0;
    }

    /** k()Ljava/lang/Class; */
    public static Object getJClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).jClass;
        return o0;
    }

    /** m()Ljava/util/List; */
    public static Object getSealedSubclasses(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getSealedSubclasses();
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object getSimpleName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getSimpleName();
        return o0;
    }

    /** p()Ljava/lang/Object; */
    public static Object getObjectInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl) self).data;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl$a.class);
        o0 = ((api.D7.KClassImpl$a) o0).getObjectInstance();
        return o0;
    }

    /** r()Z */
    public static int isCompanion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KClassImpl) self).V();
        i0 = ((api.J7.ClassDescriptor) o0).w();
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
                    o1 = ((api.D7.KClassImpl) self).T();
                    o2 = ((api.i8.ClassId) o1).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = ((api.i8.FqName) o2).d();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = "";
                    block = 3; continue;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o2 = ((api.i8.FqName) o2).b();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o3).append$3(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 3:
                    o1 = ((api.i8.ClassId) o1).i();
                    o3 = ((api.i8.FqName) o1).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 46;
                    i5 = 36;
                    i6 = 0;
                    o6 = null;
                    o1 = api.N8.o.D(o3, i4, i5, i6, i7, o8);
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
