package lowered.R3;

/** DefaultHttpClient.kt (R3.a) */
public final class DefaultHttpClient {
    /** LQ3/i; */
    public Object executor;
    /** Lkotlin/jvm/functions/Function1; */
    public Object log;

    /** <init>(LQ3/i;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object executor, Object log) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
        o0 = "log";
        api.kotlin.jvm.internal.Intrinsics.g(log, o0);
        ((api.java.lang.Object) self).$init();
        ((api.R3.DefaultHttpClient) self).executor = executor;
        ((api.R3.DefaultHttpClient) self).log = log;
        return;
    }

    /** a(LQ3/f;)LQ3/l; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.R3.DefaultHttpClient) self).executor;
                        arg1 = ((api.Q3.HttpRequestExecutor) o0).a(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.Q3.HttpRequest) arg1).getUrl();
                    o1 = api.Q3.HttpUrls$p.b(o1);
                    o2 = ((api.java.lang.Throwable) o0).getMessage();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The request to \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\' could not be performed: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.R3.DefaultHttpClient) self).e(o1);
                    o1 = api.Q3.HttpResponse.f;
                    arg1 = ((api.Q3.HttpResponse$a) o1).a(arg1, o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.Q3.HttpClient$a.g(self, arg1, arg2);
        return arg1;
    }

    /** c(Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;)LQ3/l; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.Q3.HttpClient$a.c(self, arg1, arg2, arg3);
        return arg1;
    }

    /** d(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.Q3.HttpClient$a.e(self, arg1, arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object message) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.R3.DefaultHttpClient) self).log;
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(message);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }
}
