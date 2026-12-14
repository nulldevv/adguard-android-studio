package lowered.com.fasterxml.jackson.$module.kotlin;

/** com.fasterxml.jackson.module.kotlin.MissingKotlinParameterException */
public final class MissingKotlinParameterException {
    /** LA7/j; */
    public Object parameter;

    /** <init>(LA7/j;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "parameter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "msg";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.com.fasterxml.jackson.databind.exc.MismatchedInputException) self).$init(arg2, arg3);
        ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) self).parameter = arg1;
        return;
    }

    /** <init>(LA7/j;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(LA7/j;Ljava/io/Closeable;Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parameter";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "msg";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.core.JsonParser.class);
                    ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) self).$init(arg1, arg2, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "null cannot be cast to non-null type com.fasterxml.jackson.core.JsonParser";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(LA7/j;Ljava/io/Closeable;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) self).$init$2(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** getParameter()LA7/j; */
    public static Object getParameter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) self).parameter;
        return o0;
    }
}
