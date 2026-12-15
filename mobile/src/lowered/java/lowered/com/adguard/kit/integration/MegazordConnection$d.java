package lowered.com.adguard.kit.integration;

/** MegazordConnection.kt (com.adguard.kit.integration.b$d) */
public final class MegazordConnection$d {
    /** Landroid/os/IBinder; */
    public Object e;
    /** Lcom/adguard/kit/integration/b; */
    public Object i;

    /** <init>(Landroid/os/IBinder;Lcom/adguard/kit/integration/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.kit.integration.MegazordConnection$d) self).e = arg1;
        ((api.com.adguard.kit.integration.MegazordConnection$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.kit.integration.MegazordConnection$d) self).invoke();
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
                    o1 = "Request \'react to service connected\' is starting to process...";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                case 1:
                    try {
                        o0 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).e;
                        o0 = api.com.adguard.kit.integration.Megazord$a.n0(o0);
                        o1 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                        api.com.adguard.kit.integration.MegazordConnection.j(o1, o0);
                        o1 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                        o1 = api.com.adguard.kit.integration.MegazordConnection.f(o1);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.com.adguard.kit.integration.MegazordConnection.e();
                        o2 = "Megazord listener hasn\'t been created yet, let\'s create it and register";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o1 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                        o1 = api.com.adguard.kit.integration.MegazordConnection.d(o1);
                        o1 = ((api.t7.Functions$a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.kit.integration.MegazordListener.class);
                        o2 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                        api.com.adguard.kit.integration.MegazordConnection.i(o2, o1);
                        i1 = ((api.com.adguard.kit.integration.Megazord) o0).X(o1);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.com.adguard.kit.integration.MegazordConnection.e();
                        o2 = "Megazord listener has been created and registered";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.com.adguard.kit.integration.MegazordConnection.e();
                        o2 = "Megazord listener hasn\'t been registered, something is wrong";
                        ((api.C3.AsyncLoggerDecorator) o1).warn(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                        o1 = api.com.adguard.kit.integration.MegazordConnection.c(o1);
                        o2 = api.com.adguard.kit.integration.MegazordConnection$c.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.d(o0);
                        ((api.com.adguard.kit.integration.MegazordConnection$c) o2).$init(o0);
                        o0 = api.com.adguard.kit.integration.MegazordConnection$c.class;
                        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                        ((api.m3.Bus$e) o1).a(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = api.com.adguard.kit.integration.MegazordConnection.e();
                    o2 = "The error occurred while processing the \'react to service connected\' request";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                    i1 = 0;
                    o1 = null;
                    api.com.adguard.kit.integration.MegazordConnection.i(o0, o1);
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection$d) self).i;
                    api.com.adguard.kit.integration.MegazordConnection.j(o0, o1);
                case 9:
                    return;
            }
        }
    }
}
