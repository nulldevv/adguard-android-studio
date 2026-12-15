package lowered.T0;

/** SamsungPayManagerImpl.kt (T0.b) */
public final class SamsungPayManagerImpl {
    /** Landroid/content/Context; */
    public Object context;
    /** Lt1/S; */
    public Object storage;
    /** LT0/b$a; */
    public Object assistant;

    /** <init>(Landroid/content/Context;Lt1/S;)V */
    public static void initialize(Object self, Object context, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T0.SamsungPayManagerImpl) self).context = context;
        ((api.T0.SamsungPayManagerImpl) self).storage = storage;
        context = api.T0.SamsungPayManagerImpl$a.$allocate();
        ((api.T0.SamsungPayManagerImpl$a) context).$init();
        ((api.T0.SamsungPayManagerImpl) self).assistant = context;
        return;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T0.SamsungPayManagerImpl) self).z0();
        return o0;
    }

    /** n1()Z */
    public static int n1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.SamsungPayManager.a;
                    o0 = ((api.T0.SamsungPayManager$a) o0).getSAMSUNG_PAY_PACKAGE_NAMES();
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
                    o3 = api.W2.PackageManagerWrapper.a;
                    o4 = ((api.T0.SamsungPayManagerImpl) self).context;
                    i1 = ((api.W2.PackageManagerWrapper) o3).j(o4, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** w()Z */
    public static int getEnableSamsungPayDetection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.SamsungPayManagerImpl) self).storage;
                    o0 = ((api.t1.SamsungPaySettingsStorage) o0).w();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.T0.SamsungPayManagerImpl) self).assistant;
                    i0 = ((api.T0.SamsungPayManagerImpl$a) o0).getDefaultSamsungPayDetection();
                case 3:
                    return i0;
            }
        }
    }

    /** z0()Lb0/a; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b0.SamsungPaySettingsImpExData.$allocate();
        i1 = ((api.T0.SamsungPayManagerImpl) self).getEnableSamsungPayDetection();
        o1 = api.java.lang.Boolean.valueOf(i1);
        ((api.b0.SamsungPaySettingsImpExData) o0).$init(o1);
        return o0;
    }
}
