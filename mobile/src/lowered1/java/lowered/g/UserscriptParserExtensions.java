package lowered.g;

/** UserscriptParserExtensions.kt (g.r) */
public final class UserscriptParserExtensions {
    /** LC3/n; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.corelibs.proxy.userscripts.UserscriptParser.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.g.UserscriptParserExtensions.LOG = o0;
        return;
    }

    /** a(Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "version";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "updateUrl";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.g.UserscriptParserExtensions.LOG;
                case 1:
                    try {
                        iA0 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) arg1).isUpdateAvailable(arg2, arg3);
                        arg1 = api.java.lang.Boolean.valueOf(iA0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = "The error occurred while getting known whether update is available or not";
                    ((api.C3.Logger) o0).error(arg2, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "userscript";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.g.UserscriptParserExtensions.LOG;
                case 1:
                    try {
                        arg1 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) arg1).makeMetaJson(arg2, arg3, arg5, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = "The error occurred while making meta json";
                    ((api.C3.Logger) o0).error(arg2, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
