package lowered.D7;

/** KPackageImpl.kt (D7.t$a) */
public final class KPackageImpl$a {
    /** [LA7/k; */
    public static Object[] j;
    /** LD7/H$a; */
    public Object kotlinClass;
    /** LD7/H$a; */
    public Object scope;
    /** Le7/g; */
    public Object multifileFacade;
    /** Le7/g; */
    public Object metadata;
    /** LD7/H$a; */
    public Object members;
    /** LD7/t; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.D7.KPackageImpl$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "kotlinClass";
        o4 = "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "scope";
        o5 = "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.Reflection.h(o2);
        o3 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "members";
        o5 = "getMembers()Ljava/util/Collection;";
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
        api.D7.KPackageImpl$a.j = o3;
        return;
    }

    /** <init>(LD7/t;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.D7.KPackageImpl$a) self).i = arg1;
        ((api.D7.KDeclarationContainerImpl$b) self).$init(arg1);
        o0 = api.D7.KPackageImpl$a$a.$allocate();
        ((api.D7.KPackageImpl$a$a) o0).$init(arg1);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KPackageImpl$a) self).kotlinClass = o0;
        o0 = api.D7.KPackageImpl$a$e.$allocate();
        ((api.D7.KPackageImpl$a$e) o0).$init(self);
        o0 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KPackageImpl$a) self).scope = o0;
        o0 = api.e7.Lazy$k.PUBLICATION;
        o1 = api.D7.KPackageImpl$a$d.$allocate();
        ((api.D7.KPackageImpl$a$d) o1).$init(self, arg1);
        o1 = api.e7.h.a(o0, o1);
        ((api.D7.KPackageImpl$a) self).multifileFacade = o1;
        o1 = api.D7.KPackageImpl$a$c.$allocate();
        ((api.D7.KPackageImpl$a$c) o1).$init(self);
        o0 = api.e7.h.a(o0, o1);
        ((api.D7.KPackageImpl$a) self).metadata = o0;
        o0 = api.D7.KPackageImpl$a$b.$allocate();
        ((api.D7.KPackageImpl$a$b) o0).$init(arg1, self);
        arg1 = api.D7.ReflectProperties.c(o0);
        ((api.D7.KPackageImpl$a) self).members = arg1;
        return;
    }

    /** b(LD7/t$a;)LO7/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.D7.KPackageImpl$a) arg1).c();
        return arg1;
    }

    /** c()LO7/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.KPackageImpl$a) self).kotlinClass;
        o1 = api.D7.KPackageImpl$a.j;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.O7.ReflectKotlinClass$f.class);
        return o0;
    }

    /** d()Ljava/util/Collection; */
    public static Object getMembers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KPackageImpl$a) self).members;
        o1 = api.D7.KPackageImpl$a.j;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** e()Le7/s; */
    public static Object getMetadata(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KPackageImpl$a) self).metadata;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.e7.Tuples$s.class);
        return o0;
    }

    /** f()Ljava/lang/Class; */
    public static Object getMultifileFacade(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KPackageImpl$a) self).multifileFacade;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
        return o0;
    }

    /** g()Lt8/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KPackageImpl$a) self).scope;
        o1 = api.D7.KPackageImpl$a.j;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.t8.MemberScope$h.class);
        return o0;
    }
}
