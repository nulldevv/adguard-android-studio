package lowered.D7;

/** KClassImpl.kt (D7.k$a) */
public final class KClassImpl$a {
    /** [LA7/k; */
    public static Object[] w;
    /** LD7/H$a; */
    public Object descriptor;
    /** LD7/H$a; */
    public Object annotations;
    /** LD7/H$a; */
    public Object simpleName;
    /** LD7/H$a; */
    public Object qualifiedName;
    /** LD7/H$a; */
    public Object constructors;
    /** LD7/H$a; */
    public Object nestedClasses;
    /** Le7/g; */
    public Object objectInstance;
    /** LD7/H$a; */
    public Object typeParameters;
    /** LD7/H$a; */
    public Object supertypes;
    /** LD7/H$a; */
    public Object sealedSubclasses;
    /** LD7/H$a; */
    public Object declaredNonStaticMembers;
    /** LD7/H$a; */
    public Object declaredStaticMembers;
    /** LD7/H$a; */
    public Object inheritedNonStaticMembers;
    /** LD7/H$a; */
    public Object inheritedStaticMembers;
    /** LD7/H$a; */
    public Object allNonStaticMembers;
    /** LD7/H$a; */
    public Object allStaticMembers;
    /** LD7/H$a; */
    public Object declaredMembers;
    /** LD7/H$a; */
    public Object allMembers;
    /** LD7/k; */
    public Object v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i13 = 0, i14 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.D7.KClassImpl$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "descriptor";
        o4 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "annotations";
        o5 = "getAnnotations()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.Reflection.h(o2);
        o3 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o4 = api.kotlin.jvm.internal.Reflection.b(o1);
        o5 = "simpleName";
        o6 = "getSimpleName()Ljava/lang/String;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o3).$init(o4, o5, o6);
        o3 = api.kotlin.jvm.internal.Reflection.h(o3);
        o4 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o5 = api.kotlin.jvm.internal.Reflection.b(o1);
        o6 = "qualifiedName";
        o7 = "getQualifiedName()Ljava/lang/String;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o4).$init(o5, o6, o7);
        o4 = api.kotlin.jvm.internal.Reflection.h(o4);
        o5 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o6 = api.kotlin.jvm.internal.Reflection.b(o1);
        o7 = "constructors";
        o8 = "getConstructors()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o5).$init(o6, o7, o8);
        o5 = api.kotlin.jvm.internal.Reflection.h(o5);
        o6 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o7 = api.kotlin.jvm.internal.Reflection.b(o1);
        o8 = "nestedClasses";
        o9 = "getNestedClasses()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o6).$init(o7, o8, o9);
        o6 = api.kotlin.jvm.internal.Reflection.h(o6);
        o7 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o8 = api.kotlin.jvm.internal.Reflection.b(o1);
        o9 = "typeParameters";
        o10 = "getTypeParameters()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o7).$init(o8, o9, o10);
        o7 = api.kotlin.jvm.internal.Reflection.h(o7);
        o8 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o9 = api.kotlin.jvm.internal.Reflection.b(o1);
        o10 = "supertypes";
        o11 = "getSupertypes()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o8).$init(o9, o10, o11);
        o8 = api.kotlin.jvm.internal.Reflection.h(o8);
        o9 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o10 = api.kotlin.jvm.internal.Reflection.b(o1);
        o11 = "sealedSubclasses";
        o12 = "getSealedSubclasses()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o9).$init(o10, o11, o12);
        o9 = api.kotlin.jvm.internal.Reflection.h(o9);
        o10 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o11 = api.kotlin.jvm.internal.Reflection.b(o1);
        o12 = "declaredNonStaticMembers";
        o13 = "getDeclaredNonStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o10).$init(o11, o12, o13);
        o10 = api.kotlin.jvm.internal.Reflection.h(o10);
        o11 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o12 = api.kotlin.jvm.internal.Reflection.b(o1);
        o13 = "declaredStaticMembers";
        o14 = "getDeclaredStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o11).$init(o12, o13, o14);
        o11 = api.kotlin.jvm.internal.Reflection.h(o11);
        o12 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o13 = api.kotlin.jvm.internal.Reflection.b(o1);
        o14 = "inheritedNonStaticMembers";
        o15 = "getInheritedNonStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o12).$init(o13, o14, o15);
        o12 = api.kotlin.jvm.internal.Reflection.h(o12);
        o13 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o14 = api.kotlin.jvm.internal.Reflection.b(o1);
        o15 = "inheritedStaticMembers";
        o16 = o12;
        o12 = "getInheritedStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o13).$init(o14, o15, o12);
        o12 = api.kotlin.jvm.internal.Reflection.h(o13);
        o13 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o14 = api.kotlin.jvm.internal.Reflection.b(o1);
        o15 = "allNonStaticMembers";
        o17 = o12;
        o12 = "getAllNonStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o13).$init(o14, o15, o12);
        o12 = api.kotlin.jvm.internal.Reflection.h(o13);
        o13 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o14 = api.kotlin.jvm.internal.Reflection.b(o1);
        o15 = "allStaticMembers";
        o18 = o12;
        o12 = "getAllStaticMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o13).$init(o14, o15, o12);
        o12 = api.kotlin.jvm.internal.Reflection.h(o13);
        o13 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o14 = api.kotlin.jvm.internal.Reflection.b(o1);
        o15 = "declaredMembers";
        o19 = o12;
        o12 = "getDeclaredMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o13).$init(o14, o15, o12);
        o12 = api.kotlin.jvm.internal.Reflection.h(o13);
        o13 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o14 = "allMembers";
        o15 = "getAllMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o13).$init(o1, o14, o15);
        o1 = api.kotlin.jvm.internal.Reflection.h(o13);
        i13 = 17;
        o13 = new api.A7.KProperty$k[i13];
        i14 = 0;
        o14 = null;
        ((Object[]) o13)[i14] = o0;
        i0 = 1;
        ((Object[]) o13)[i0] = o2;
        i0 = 2;
        ((Object[]) o13)[i0] = o3;
        i0 = 3;
        ((Object[]) o13)[i0] = o4;
        i0 = 4;
        ((Object[]) o13)[i0] = o5;
        i0 = 5;
        ((Object[]) o13)[i0] = o6;
        i0 = 6;
        ((Object[]) o13)[i0] = o7;
        i0 = 7;
        ((Object[]) o13)[i0] = o8;
        i0 = 8;
        ((Object[]) o13)[i0] = o9;
        i0 = 9;
        ((Object[]) o13)[i0] = o10;
        i0 = 10;
        ((Object[]) o13)[i0] = o11;
        i0 = 11;
        ((Object[]) o13)[i0] = o16;
        i0 = 12;
        ((Object[]) o13)[i0] = o17;
        i0 = 13;
        ((Object[]) o13)[i0] = o18;
        i0 = 14;
        ((Object[]) o13)[i0] = o19;
        i0 = 15;
        ((Object[]) o13)[i0] = o12;
        i0 = 16;
        ((Object[]) o13)[i0] = o1;
        api.D7.KClassImpl$a.w = o13;
        return;
    }

    /** <init>(LD7/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.D7.KClassImpl$a) self).v = arg1;
        ((api.D7.KDeclarationContainerImpl$b) self).$init(arg1);
        o0 = api.D7.KClassImpl$a$i.$allocate();
        ((api.D7.KClassImpl$a$i) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).descriptor = o0;
        o0 = api.D7.KClassImpl$a$d.$allocate();
        ((api.D7.KClassImpl$a$d) o0).$init(self);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).annotations = o0;
        o0 = api.D7.KClassImpl$a$p.$allocate();
        ((api.D7.KClassImpl$a$p) o0).$init(arg1, self);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).simpleName = o0;
        o0 = api.D7.KClassImpl$a$n.$allocate();
        ((api.D7.KClassImpl$a$n) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).qualifiedName = o0;
        o0 = api.D7.KClassImpl$a$e.$allocate();
        ((api.D7.KClassImpl$a$e) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).constructors = o0;
        o0 = api.D7.KClassImpl$a$l.$allocate();
        ((api.D7.KClassImpl$a$l) o0).$init(self);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).nestedClasses = o0;
        o0 = api.e7.Lazy$k.PUBLICATION;
        o1 = api.D7.KClassImpl$a$m.$allocate();
        ((api.D7.KClassImpl$a$m) o1).$init(self, arg1);
        o0 = api.e7.h.a(o0, o1);
        ((api.D7.KClassImpl$a) self).objectInstance = o0;
        o0 = api.D7.KClassImpl$a$r.$allocate();
        ((api.D7.KClassImpl$a$r) o0).$init(self, arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).typeParameters = o0;
        o0 = api.D7.KClassImpl$a$q.$allocate();
        ((api.D7.KClassImpl$a$q) o0).$init(self, arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).supertypes = o0;
        o0 = api.D7.KClassImpl$a$o.$allocate();
        ((api.D7.KClassImpl$a$o) o0).$init(self);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).sealedSubclasses = o0;
        o0 = api.D7.KClassImpl$a$g.$allocate();
        ((api.D7.KClassImpl$a$g) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).declaredNonStaticMembers = o0;
        o0 = api.D7.KClassImpl$a$h.$allocate();
        ((api.D7.KClassImpl$a$h) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).declaredStaticMembers = o0;
        o0 = api.D7.KClassImpl$a$j.$allocate();
        ((api.D7.KClassImpl$a$j) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).inheritedNonStaticMembers = o0;
        o0 = api.D7.KClassImpl$a$k.$allocate();
        ((api.D7.KClassImpl$a$k) o0).$init(arg1);
        arg1 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KClassImpl$a) self).inheritedStaticMembers = arg1;
        arg1 = api.D7.KClassImpl$a$b.$allocate();
        ((api.D7.KClassImpl$a$b) arg1).$init(self);
        arg1 = api.D7.ReflectProperties.c(arg1);
        ((api.D7.KClassImpl$a) self).allNonStaticMembers = arg1;
        arg1 = api.D7.KClassImpl$a$c.$allocate();
        ((api.D7.KClassImpl$a$c) arg1).$init(self);
        arg1 = api.D7.ReflectProperties.c(arg1);
        ((api.D7.KClassImpl$a) self).allStaticMembers = arg1;
        arg1 = api.D7.KClassImpl$a$f.$allocate();
        ((api.D7.KClassImpl$a$f) arg1).$init(self);
        arg1 = api.D7.ReflectProperties.c(arg1);
        ((api.D7.KClassImpl$a) self).declaredMembers = arg1;
        arg1 = api.D7.KClassImpl$a$a.$allocate();
        ((api.D7.KClassImpl$a$a) arg1).$init(self);
        arg1 = api.D7.ReflectProperties.c(arg1);
        ((api.D7.KClassImpl$a) self).allMembers = arg1;
        return;
    }

    /** b(LD7/k$a;Ljava/lang/Class;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.KClassImpl$a) arg1).f(arg2);
        return arg1;
    }

    /** c(LD7/k$a;)Ljava/util/Collection; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.D7.KClassImpl$a) arg1).getDeclaredStaticMembers();
        return arg1;
    }

    /** d(LD7/k$a;)Ljava/util/Collection; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.D7.KClassImpl$a) arg1).getInheritedNonStaticMembers();
        return arg1;
    }

    /** e(LD7/k$a;)Ljava/util/Collection; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.D7.KClassImpl$a) arg1).getInheritedStaticMembers();
        return arg1;
    }

    /** f(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object f(Object self, Object jClass) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) jClass).getSimpleName();
                    o1 = ((api.java.lang.Class) jClass).getEnclosingMethod();
                    i2 = 2;
                    i3 = 36;
                    i4 = 0;
                    o4 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    jClass = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) jClass).$init();
                    o1 = ((api.java.lang.reflect.Method) o1).getName();
                    ((api.java.lang.StringBuilder) jClass).append(o1);
                    ((api.java.lang.StringBuilder) jClass).append$3(i3);
                    jClass = ((api.java.lang.StringBuilder) jClass).$toString();
                    jClass = api.N8.o.Q0(o0, jClass, o4, i2, o4);
                    return jClass;
                case 2:
                    jClass = ((api.java.lang.Class) jClass).getEnclosingConstructor();
                    if (jClass == null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    jClass = ((api.java.lang.reflect.Constructor) jClass).getName();
                    ((api.java.lang.StringBuilder) o1).append(jClass);
                    ((api.java.lang.StringBuilder) o1).append$3(i3);
                    jClass = ((api.java.lang.StringBuilder) o1).$toString();
                    jClass = api.N8.o.Q0(o0, jClass, o4, i2, o4);
                    return jClass;
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    jClass = api.N8.o.P0(o0, i3, o4, i2, o4);
                    return jClass;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object getAllMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).allMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 16;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** h()Ljava/util/Collection; */
    public static Object getAllNonStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).allNonStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 13;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** i()Ljava/util/Collection; */
    public static Object getAllStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).allStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 14;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** j()Ljava/util/Collection; */
    public static Object getConstructors(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).constructors;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 4;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** k()Ljava/util/Collection; */
    public static Object getDeclaredMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).declaredMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 15;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** l()Ljava/util/Collection; */
    public static Object getDeclaredNonStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).declaredNonStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 9;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** m()Ljava/util/Collection; */
    public static Object getDeclaredStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).declaredStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 10;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** n()LJ7/e; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).descriptor;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object getInheritedNonStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).inheritedNonStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 11;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** p()Ljava/util/Collection; */
    public static Object getInheritedStaticMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).inheritedStaticMembers;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 12;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** q()Ljava/util/Collection; */
    public static Object getNestedClasses(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).nestedClasses;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 5;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** r()Ljava/lang/Object; */
    public static Object getObjectInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl$a) self).objectInstance;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        return o0;
    }

    /** s()Ljava/lang/String; */
    public static Object getQualifiedName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).qualifiedName;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 3;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object getSealedSubclasses(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).sealedSubclasses;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 8;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object getSimpleName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KClassImpl$a) self).simpleName;
        o1 = api.D7.KClassImpl$a.w;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }
}
