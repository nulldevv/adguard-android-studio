package lowered.o2;

/** CatalogSupply.kt (o2.m$k) */
public final class CatalogSupply$k {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "onIntegrationStateSynchronized(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V";
        i6 = 0;
        o6 = null;
        i1 = 1;
        o3 = api.o2.CatalogSupply.class;
        o4 = "onIntegrationStateSynchronized";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.FunctionReferenceImpl) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** b(Ln0/b$a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.o2.CatalogSupply.class);
        api.o2.CatalogSupply.f(o0, arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.n0.IntegrationManager$a.class);
        ((api.o2.CatalogSupply$k) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
