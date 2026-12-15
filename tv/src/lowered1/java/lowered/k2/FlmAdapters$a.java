package lowered.k2;

/** FlmAdapters.kt (k2.d$a) */
public final class FlmAdapters$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k2.FlmAdapters$a) self).$init();
        return;
    }

    /** a(Lk2/e;)Lk2/d; */
    public static Object a(Object self, Object configFactory) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configFactory";
                    api.kotlin.jvm.internal.Intrinsics.f(configFactory, o0);
                    o0 = api.com.adguard.flm.FlmAdapterFactory.INSTANCE;
                    o1 = ((api.k2.FlmConfigurationFactory) configFactory).b();
                    o1 = ((api.com.adguard.flm.FlmAdapterFactory) o0).create(o1);
                    if (o1 == null) { block = 10; continue; }
                case 1:
                    try {
                        configFactory = ((api.k2.FlmConfigurationFactory) configFactory).a();
                        configFactory = ((api.com.adguard.flm.FlmAdapterFactory) o0).create(configFactory);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (configFactory == null) { block = 4; continue; }
                case 3:
                    o0 = api.k2.FlmAdapters.$allocate();
                    ((api.k2.FlmAdapters) o0).$init(o1, configFactory);
                    return o0;
                case 4:
                    try {
                        configFactory = api.java.lang.IllegalStateException.$allocate();
                        o0 = "Failed to create DNS FlmAdapter";
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalStateException) configFactory).$init(o0);
                        throw (Throwable) configFactory;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    configFactory = caughtError;
                case 6:
                    try {
                        o0 = api.m6.Result$o.e;
                        ((api.java.lang.AutoCloseable) o1).close();
                        o0 = api.m6.Unit.a;
                        api.m6.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = caughtError;
                    o1 = api.m6.Result$o.e;
                    o0 = api.m6.Result$p.a(o0);
                    api.m6.Result$o.a(o0);
                case 9:
                    throw (Throwable) configFactory;
                case 10:
                    configFactory = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Failed to create standard FlmAdapter";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) configFactory).$init(o0);
                    throw (Throwable) configFactory;
            }
        }
    }
}
