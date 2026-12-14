package lowered.androidx.core.os;

/** androidx.core.os.UserHandleCompat */
public final class UserHandleCompat {
    /** Ljava/lang/reflect/Method; */
    public static Object sGetUserIdMethod;
    /** Ljava/lang/reflect/Constructor; */
    public static Object sUserHandleConstructor;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getGetUserIdMethod()Ljava/lang/reflect/Method; */
    public static Object getGetUserIdMethod() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.os.UserHandleCompat.sGetUserIdMethod;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Integer.TYPE;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                    o1 = api.android.os.UserHandle.class;
                    o2 = "getUserId";
                    o0 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o0);
                    api.androidx.core.os.UserHandleCompat.sGetUserIdMethod = o0;
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                case 2:
                    o0 = api.androidx.core.os.UserHandleCompat.sGetUserIdMethod;
                    return o0;
            }
        }
    }

    /** getUserHandleConstructor()Ljava/lang/reflect/Constructor; */
    public static Object getUserHandleConstructor() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.os.UserHandleCompat.sUserHandleConstructor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Integer.TYPE;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                    o1 = api.android.os.UserHandle.class;
                    o0 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                    api.androidx.core.os.UserHandleCompat.sUserHandleConstructor = o0;
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                case 2:
                    o0 = api.androidx.core.os.UserHandleCompat.sUserHandleConstructor;
                    return o0;
            }
        }
    }

    /** getUserHandleForUid(I)Landroid/os/UserHandle; */
    public static Object getUserHandleForUid(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.androidx.core.os.UserHandleCompat$Api24Impl.getUserHandleForUid(arg1);
        return oA0;
    }
}
