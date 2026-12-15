package lowered.Z0;

/** SamsungPayManagerImpl.kt (Z0.b) */
public final class SamsungPayManagerImpl {
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/S; */
    public Object storage;
    /** LZ0/b$a; */
    public Object assistant;

    /** <init>(Landroid/content/Context;LE1/S;)V */
    public static void initialize(Object self, Object context, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z0.SamsungPayManagerImpl) self).context = context;
        ((api.Z0.SamsungPayManagerImpl) self).storage = storage;
        context = api.Z0.SamsungPayManagerImpl$a.$allocate();
        ((api.Z0.SamsungPayManagerImpl$a) context).$init();
        ((api.Z0.SamsungPayManagerImpl) self).assistant = context;
        return;
    }

    /** A9(Z)V */
    public static void setEnableSamsungPayDetection(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Z0.SamsungPayManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.SamsungPaySettingsStorage) o0).C0(oA1);
        return;
    }

    /** B0()Z */
    public static int getEnableSamsungPayDetection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z0.SamsungPayManagerImpl) self).storage;
                    o0 = ((api.E1.SamsungPaySettingsStorage) o0).B0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Z0.SamsungPayManagerImpl) self).assistant;
                    i0 = ((api.Z0.SamsungPayManagerImpl$a) o0).getDefaultSamsungPayDetection();
                case 3:
                    return i0;
            }
        }
    }

    /** D()Lf0/a; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f0.SamsungPaySettingsImpExData.$allocate();
        i1 = ((api.Z0.SamsungPayManagerImpl) self).getEnableSamsungPayDetection();
        o1 = api.java.lang.Boolean.valueOf(i1);
        ((api.f0.SamsungPaySettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** S5()V */
    public static void S5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Z0.SamsungPayManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.SamsungPaySettingsStorage) o0).C0(o1);
        return;
    }

    /** Y7()Z */
    public static int Y7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z0.SamsungPayManager.a;
                    o0 = ((api.Z0.SamsungPayManager$a) o0).getSAMSUNG_PAY_PACKAGE_NAMES();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.T3.PackageManagerWrapper.a;
                    o4 = ((api.Z0.SamsungPayManagerImpl) self).context;
                    i1 = ((api.T3.PackageManagerWrapper) o3).j(o4, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f0.SamsungPaySettingsImpExData.class);
        ((api.Z0.SamsungPayManagerImpl) self).z(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z0.SamsungPayManagerImpl) self).D();
        return o0;
    }

    /** z(Lf0/a;)V */
    public static void z(Object self, Object params) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    params = ((api.f0.SamsungPaySettingsImpExData) params).b();
                    if (params == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) params).booleanValue();
                    i0 = ((api.Z0.SamsungPayManagerImpl) self).getEnableSamsungPayDetection();
                    if (i0 == iA1) { block = 3; continue; }
                case 2:
                    ((api.Z0.SamsungPayManagerImpl) self).setEnableSamsungPayDetection(iA1);
                case 3:
                    return;
            }
        }
    }
}
