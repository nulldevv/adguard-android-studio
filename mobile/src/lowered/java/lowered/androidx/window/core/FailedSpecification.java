package lowered.androidx.window.core;

/** androidx.window.core.FailedSpecification */
public final class FailedSpecification {
    /** Landroidx/window/core/WindowStrictModeException; */
    public Object exception;
    /** Landroidx/window/core/Logger; */
    public Object logger;
    public String message;
    public String tag;
    /** Ljava/lang/Object; */
    public Object value;
    /** Landroidx/window/core/SpecificationComputer$VerificationMode; */
    public Object verificationMode;

    /** <init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Landroidx/window/core/Logger;Landroidx/window/core/SpecificationComputer$VerificationMode;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "tag";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "message";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "logger";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "verificationMode";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    ((api.androidx.window.core.SpecificationComputer) self).$init();
                    ((api.androidx.window.core.FailedSpecification) self).value = arg1;
                    ((api.androidx.window.core.FailedSpecification) self).tag = arg2;
                    ((api.androidx.window.core.FailedSpecification) self).message = arg3;
                    ((api.androidx.window.core.FailedSpecification) self).logger = arg4;
                    ((api.androidx.window.core.FailedSpecification) self).verificationMode = arg5;
                    arg2 = api.androidx.window.core.WindowStrictModeException.$allocate();
                    arg1 = ((api.androidx.window.core.SpecificationComputer) self).createMessage(arg1, arg3);
                    ((api.androidx.window.core.WindowStrictModeException) arg2).$init(arg1);
                    arg1 = ((api.java.lang.Throwable) arg2).getStackTrace();
                    arg3 = "stackTrace";
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    iA3 = 2;
                    arg1 = api.f7.i.F(arg1, iA3);
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.StackTraceElement[iA3];
                    arg1 = ((api.java.util.Collection) arg1).toArray(arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.StackTraceElement[].class);
                    ((api.java.lang.Throwable) arg2).setStackTrace(arg1);
                    ((api.androidx.window.core.FailedSpecification) self).exception = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** compute()Ljava/lang/Object; */
    public static Object compute(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.core.FailedSpecification) self).verificationMode;
                    o1 = api.androidx.window.core.FailedSpecification$WhenMappings.$EnumSwitchMapping$0;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.androidx.window.core.FailedSpecification) self).logger;
                    o1 = ((api.androidx.window.core.FailedSpecification) self).tag;
                    o2 = ((api.androidx.window.core.FailedSpecification) self).value;
                    o3 = ((api.androidx.window.core.FailedSpecification) self).message;
                    o2 = ((api.androidx.window.core.SpecificationComputer) self).createMessage(o2, o3);
                    ((api.androidx.window.core.Logger) o0).debug(o1, o2);
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 7:
                    o0 = ((api.androidx.window.core.FailedSpecification) self).exception;
                    throw (Throwable) o0;
            }
        }
    }

    /** getException()Landroidx/window/core/WindowStrictModeException; */
    public static Object getException(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).exception;
        return o0;
    }

    /** getLogger()Landroidx/window/core/Logger; */
    public static Object getLogger(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).logger;
        return o0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).message;
        return o0;
    }

    /** getTag()Ljava/lang/String; */
    public static Object getTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).tag;
        return o0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).value;
        return o0;
    }

    /** getVerificationMode()Landroidx/window/core/SpecificationComputer$VerificationMode; */
    public static Object getVerificationMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.FailedSpecification) self).verificationMode;
        return o0;
    }

    /** require(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/window/core/SpecificationComputer; */
    public static Object require(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "condition";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        return self;
    }
}
