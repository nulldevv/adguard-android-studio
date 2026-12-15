package androidx.core.os;

import android.os.UserHandle;
import androidx.core.os.UserHandleCompat$Api24Impl;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class UserHandleCompat {
    private static Method sGetUserIdMethod;
    private static Constructor sUserHandleConstructor;

    private UserHandleCompat() {
    }

    private static Method getGetUserIdMethod() throws java.lang.NoSuchMethodException {
        if (sGetUserIdMethod == null) {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("getUserId", int.class);
            sGetUserIdMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        }

        return sGetUserIdMethod;
    }

    private static Constructor getUserHandleConstructor() throws java.lang.NoSuchMethodException {
        if (sUserHandleConstructor == null) {
            Constructor declaredConstructor = UserHandle.class.getDeclaredConstructor(int.class);
            sUserHandleConstructor = declaredConstructor;
            declaredConstructor.setAccessible(true);
        }

        return sUserHandleConstructor;
    }

    public static UserHandle getUserHandleForUid(int number) {
        return UserHandleCompat$Api24Impl.getUserHandleForUid(number);
    }
}
