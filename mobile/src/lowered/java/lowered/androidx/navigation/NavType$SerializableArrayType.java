package lowered.androidx.navigation;

/** androidx.navigation.NavType$SerializableArrayType */
public final class NavType$SerializableArrayType {
    /** Ljava/lang/Class; */
    public Object arrayType;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 1;
                    ((api.androidx.navigation.NavType) self).$init(i0);
                    o0 = api.java.io.Serializable.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "[L";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        arg1 = ((api.java.lang.Class) arg1).getName();
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        iA1 = 59;
                        ((api.java.lang.StringBuilder) o0).append$3(iA1);
                        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                        arg1 = api.java.lang.Class.forName(arg1);
                        o0 = "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>";
                        api.kotlin.jvm.internal.p.e(arg1, o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.navigation.NavType$SerializableArrayType) self).arrayType = arg1;
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " does not implement Serializable.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.navigation.NavType$SerializableArrayType.class;
                    i0 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavType$SerializableArrayType.class);
                    o0 = ((api.androidx.navigation.NavType$SerializableArrayType) self).arrayType;
                    arg1 = ((api.androidx.navigation.NavType$SerializableArrayType) arg1).arrayType;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** get(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.navigation.NavType$SerializableArrayType) self).get(arg1, arg2);
        return arg1;
    }

    /** get(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/io/Serializable; */
    public static Object get$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg1 = ((api.android.os.BaseBundle) arg1).get(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.io.Serializable[].class);
        return arg1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.navigation.NavType$SerializableArrayType) self).arrayType;
        o0 = ((api.java.lang.Class) o0).getName();
        o1 = "arrayType.name";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.navigation.NavType$SerializableArrayType) self).arrayType;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** parseValue(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object parseValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavType$SerializableArrayType) self).parseValue(arg1);
        return arg1;
    }

    /** parseValue(Ljava/lang/String;)[Ljava/io/Serializable; */
    public static Object parseValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Arrays don\'t support default values.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** put(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void put(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.io.Serializable[].class);
        ((api.androidx.navigation.NavType$SerializableArrayType) self).put(arg1, arg2, arg3);
        return;
    }

    /** put(Landroid/os/Bundle;Ljava/lang/String;[Ljava/io/Serializable;)V */
    public static void put$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.androidx.navigation.NavType$SerializableArrayType) self).arrayType;
        ((api.java.lang.Class) o0).cast(arg3);
        ((api.android.os.Bundle) arg1).putSerializable(arg2, arg3);
        return;
    }
}
