package lowered.kotlin.jvm.internal;

/** FunctionReferenceImpl.java (kotlin.jvm.internal.n) */
public final class FunctionReferenceImpl {

    /** <init>(ILA7/e;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i6 = 0, iA2 = 0;
        o2 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        o0 = arg2;
        o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.internal.ClassBasedDeclarationContainer.class);
        o3 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).k();
        iA2 = (arg2 instanceof api.kotlin.reflect.KClass ? 1 : 0);
        i6 = iA2 ^ 1;
        o0 = self;
        i1 = arg1;
        o4 = arg3;
        o5 = arg4;
        ((api.kotlin.jvm.internal.FunctionReference) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** <init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i6 = 0;
        o2 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        o0 = self;
        i1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        ((api.kotlin.jvm.internal.FunctionReference) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        ((api.kotlin.jvm.internal.FunctionReference) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }
}
