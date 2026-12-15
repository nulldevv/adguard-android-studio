package lowered.androidx.navigation;

/** NavType.kt (androidx.navigation.NavType) */
public abstract class NavType {
    /** Landroidx/navigation/NavType; */
    public static Object BoolArrayType;
    /** Landroidx/navigation/NavType; */
    public static Object BoolType;
    /** Landroidx/navigation/NavType$Companion; */
    public static Object Companion;
    /** Landroidx/navigation/NavType; */
    public static Object FloatArrayType;
    /** Landroidx/navigation/NavType; */
    public static Object FloatType;
    /** Landroidx/navigation/NavType; */
    public static Object IntArrayType;
    /** Landroidx/navigation/NavType; */
    public static Object IntType;
    /** Landroidx/navigation/NavType; */
    public static Object LongArrayType;
    /** Landroidx/navigation/NavType; */
    public static Object LongType;
    /** Landroidx/navigation/NavType; */
    public static Object ReferenceType;
    /** Landroidx/navigation/NavType; */
    public static Object StringArrayType;
    /** Landroidx/navigation/NavType; */
    public static Object StringType;
    public boolean isNullableAllowed;
    public String name;

    /** get(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object; */
    public abstract Object get(Object bundle, String key);

    /** parseValue(Ljava/lang/String;)Ljava/lang/Object; */
    public abstract Object parseValue2(String value);

    /** put(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V */
    public abstract void put(Object bundle, String key, Object value);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavType$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavType$Companion) o0).$init(o1);
        api.androidx.navigation.NavType.Companion = o0;
        o0 = api.androidx.navigation.NavType$Companion$IntType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$IntType$1) o0).$init();
        api.androidx.navigation.NavType.IntType = o0;
        o0 = api.androidx.navigation.NavType$Companion$ReferenceType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$ReferenceType$1) o0).$init();
        api.androidx.navigation.NavType.ReferenceType = o0;
        o0 = api.androidx.navigation.NavType$Companion$IntArrayType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$IntArrayType$1) o0).$init();
        api.androidx.navigation.NavType.IntArrayType = o0;
        o0 = api.androidx.navigation.NavType$Companion$LongType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$LongType$1) o0).$init();
        api.androidx.navigation.NavType.LongType = o0;
        o0 = api.androidx.navigation.NavType$Companion$LongArrayType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$LongArrayType$1) o0).$init();
        api.androidx.navigation.NavType.LongArrayType = o0;
        o0 = api.androidx.navigation.NavType$Companion$FloatType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$FloatType$1) o0).$init();
        api.androidx.navigation.NavType.FloatType = o0;
        o0 = api.androidx.navigation.NavType$Companion$FloatArrayType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$FloatArrayType$1) o0).$init();
        api.androidx.navigation.NavType.FloatArrayType = o0;
        o0 = api.androidx.navigation.NavType$Companion$BoolType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$BoolType$1) o0).$init();
        api.androidx.navigation.NavType.BoolType = o0;
        o0 = api.androidx.navigation.NavType$Companion$BoolArrayType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$BoolArrayType$1) o0).$init();
        api.androidx.navigation.NavType.BoolArrayType = o0;
        o0 = api.androidx.navigation.NavType$Companion$StringType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$StringType$1) o0).$init();
        api.androidx.navigation.NavType.StringType = o0;
        o0 = api.androidx.navigation.NavType$Companion$StringArrayType$1.$allocate();
        ((api.androidx.navigation.NavType$Companion$StringArrayType$1) o0).$init();
        api.androidx.navigation.NavType.StringArrayType = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int isNullableAllowed) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavType) self).isNullableAllowed = isNullableAllowed;
        oA1 = "nav_type";
        ((api.androidx.navigation.NavType) self).name = oA1;
        return;
    }

    /** fromArgType(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType; */
    public static Object fromArgType(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavType.Companion;
        arg1 = ((api.androidx.navigation.NavType$Companion) o0).fromArgType(arg1, arg2);
        return arg1;
    }

    /** inferFromValue(Ljava/lang/String;)Landroidx/navigation/NavType; */
    public static Object inferFromValue(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavType.Companion;
        arg1 = ((api.androidx.navigation.NavType$Companion) o0).inferFromValue(arg1);
        return arg1;
    }

    /** inferFromValueType(Ljava/lang/Object;)Landroidx/navigation/NavType; */
    public static Object inferFromValueType(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavType.Companion;
        arg1 = ((api.androidx.navigation.NavType$Companion) o0).inferFromValueType(arg1);
        return arg1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavType) self).name;
        return o0;
    }

    /** isNullableAllowed()Z */
    public static int isNullableAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavType) self).isNullableAllowed;
        return i0;
    }

    /** parseAndPut(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object parseAndPut(Object self, Object bundle, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        value = ((api.androidx.navigation.NavType) self).parseValue(value);
        ((api.androidx.navigation.NavType) self).put(bundle, key, value);
        return value;
    }

    /** parseAndPut(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object parseAndPut2(Object self, Object arg1, Object key, Object arg3, Object previousValue) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(key);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    arg3 = ((api.androidx.navigation.NavType) self).parseValue(arg3, previousValue);
                    ((api.androidx.navigation.NavType) self).put(arg1, key, arg3);
                    return arg3;
                case 3:
                    return previousValue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    key = "There is no previous value in this bundle.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(key);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseValue(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object parseValue(Object self, Object value, Object previousValue) throws Throwable {
        previousValue = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, previousValue);
        value = ((api.androidx.navigation.NavType) self).parseValue(value);
        return value;
    }

    /** serializeAsValue(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object serializeAsValue(Object self, Object value) throws Throwable {
        value = api.java.lang.String.valueOf(value);
        return value;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavType) self).getName();
        return o0;
    }
}
