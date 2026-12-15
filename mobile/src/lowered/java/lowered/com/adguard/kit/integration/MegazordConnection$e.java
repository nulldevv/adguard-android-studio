package lowered.com.adguard.kit.integration;

/** MegazordConnection.kt (com.adguard.kit.integration.b$e) */
public final class MegazordConnection$e {
    /** Lcom/adguard/kit/integration/b; */
    public Object e;

    /** <init>(Lcom/adguard/kit/integration/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.kit.integration.MegazordConnection$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.kit.integration.MegazordConnection$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.kit.integration.MegazordConnection.e();
                    o1 = "Request \'react to service disconnected\' is starting to process...";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                case 1:
                    try {
                        o0 = ((api.com.adguard.kit.integration.MegazordConnection$e) self).e;
                        o0 = api.com.adguard.kit.integration.MegazordConnection.f(o0);
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.adguard.kit.integration.MegazordConnection$e) self).e;
                        o1 = api.com.adguard.kit.integration.MegazordConnection.g(o1);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.com.adguard.kit.integration.Megazord) o1).f(o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.adguard.kit.integration.MegazordConnection.e();
                        o1 = "Megazord listener has been unregistered";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.com.adguard.kit.integration.MegazordConnection.e();
                    o2 = "The error occurred while unregistering a Megazord listener";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                case 8:
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection$e) self).e;
                    i1 = 0;
                    o1 = null;
                    api.com.adguard.kit.integration.MegazordConnection.i(o0, o1);
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection$e) self).e;
                    api.com.adguard.kit.integration.MegazordConnection.j(o0, o1);
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection$e) self).e;
                    o0 = api.com.adguard.kit.integration.MegazordConnection.c(o0);
                    o1 = api.e3.Events$f.$allocate();
                    ((api.e3.Events$f) o1).$init();
                    o2 = api.e3.Events$f.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                    o0 = api.com.adguard.kit.integration.MegazordConnection.e();
                    o1 = "Megazord and its listener have been nullified";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return;
            }
        }
    }
}
