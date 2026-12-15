package lowered.androidx.navigation;

/** NavType.kt (androidx.navigation.NavType$Companion) */
public final class NavType$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavType$Companion) self).$init();
        return;
    }

    /** fromArgType(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType; */
    public static Object fromArgType(Object self, Object arg1, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.NavType.IntType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.androidx.navigation.NavType.IntArrayType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.androidx.navigation.NavType.LongType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = api.androidx.navigation.NavType.LongArrayType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    o0 = api.androidx.navigation.NavType.BoolType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    o0 = api.androidx.navigation.NavType.BoolArrayType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = api.androidx.navigation.NavType.StringType;
                    o1 = ((api.androidx.navigation.NavType) o0).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    o1 = api.androidx.navigation.NavType.StringArrayType;
                    o2 = ((api.androidx.navigation.NavType) o1).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    return o1;
                case 16:
                    o1 = api.androidx.navigation.NavType.FloatType;
                    o2 = ((api.androidx.navigation.NavType) o1).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    return o1;
                case 18:
                    o1 = api.androidx.navigation.NavType.FloatArrayType;
                    o2 = ((api.androidx.navigation.NavType) o1).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    return o1;
                case 20:
                    o1 = api.androidx.navigation.NavType.ReferenceType;
                    o2 = ((api.androidx.navigation.NavType) o1).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 22; continue; }
                case 21:
                    return o1;
                case 22:
                    if (arg1 == null) { block = 44; continue; }
                case 23:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    block = 44; continue;
                case 25:
                    try {
                        o0 = ".";
                        i1 = 0;
                        o1 = null;
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        i0 = api.N8.o.K(arg1, o0, i3, i2, o1);
                        if (i0 == 0) { block = 29; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 26:
                    try {
                        if (packageName == null) { block = 29; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(packageName);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        packageName = ((api.java.lang.StringBuilder) o0).$toString();
                        block = 30; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        arg1 = caughtError;
                        block = 43; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 29:
                    try {
                        packageName = arg1;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 30:
                    try {
                        o0 = "[]";
                        iA1 = api.N8.o.w(arg1, o0, i3, i2, o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 31:
                    o0 = "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>";
                    o1 = api.java.io.Serializable.class;
                    o4 = api.android.os.Parcelable.class;
                    if (iA1 == 0) { block = 36; continue; }
                case 32:
                    try {
                        iA1 = ((api.java.lang.String) packageName).length();
                        iA1 = iA1 - i2;
                        packageName = ((api.java.lang.String) packageName).substring(i3, iA1);
                        arg1 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                        api.kotlin.jvm.internal.Intrinsics.f(packageName, arg1);
                        arg1 = api.java.lang.Class.forName(packageName);
                        i2 = ((api.java.lang.Class) o4).isAssignableFrom(arg1);
                        if (i2 == 0) { block = 34; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 33:
                    try {
                        packageName = api.androidx.navigation.NavType$ParcelableArrayType.$allocate();
                        o0 = "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.androidx.navigation.NavType$ParcelableArrayType) packageName).$init(arg1);
                        return packageName;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 34:
                    try {
                        i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                        if (i1 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 35:
                    try {
                        packageName = api.androidx.navigation.NavType$SerializableArrayType.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.androidx.navigation.NavType$SerializableArrayType) packageName).$init(arg1);
                        return packageName;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 36:
                    try {
                        arg1 = api.java.lang.Class.forName(packageName);
                        i2 = ((api.java.lang.Class) o4).isAssignableFrom(arg1);
                        if (i2 == 0) { block = 38; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 37:
                    try {
                        packageName = api.androidx.navigation.NavType$ParcelableType.$allocate();
                        o0 = "null cannot be cast to non-null type java.lang.Class<kotlin.Any?>";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.androidx.navigation.NavType$ParcelableType) packageName).$init(arg1);
                        return packageName;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 38:
                    try {
                        o2 = api.java.lang.Enum.class;
                        i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg1);
                        if (i2 == 0) { block = 40; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 39:
                    try {
                        packageName = api.androidx.navigation.NavType$EnumType.$allocate();
                        o0 = "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>>";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.androidx.navigation.NavType$EnumType) packageName).$init(arg1);
                        return packageName;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 40:
                    try {
                        i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                        if (i1 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 41:
                    try {
                        packageName = api.androidx.navigation.NavType$SerializableType.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.androidx.navigation.NavType$SerializableType) packageName).$init(arg1);
                        return packageName;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 42:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(packageName);
                        packageName = " is not Serializable or Parcelable.";
                        ((api.java.lang.StringBuilder) o0).append(packageName);
                        packageName = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(packageName);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 43:
                    packageName = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) packageName).$init$2(arg1);
                    throw (Throwable) packageName;
                case 44:
                    return o0;
            }
        }
    }

    /** inferFromValue(Ljava/lang/String;)Landroidx/navigation/NavType; */
    public static Object inferFromValue(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>";
                    o1 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o1);
                case 1:
                    try {
                        o1 = api.androidx.navigation.NavType.IntType;
                        ((api.androidx.navigation.NavType) o1).parseValue(value);
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    try {
                        o1 = api.androidx.navigation.NavType.LongType;
                        ((api.androidx.navigation.NavType) o1).parseValue(value);
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o1;
                case 5:
                    try {
                        o1 = api.androidx.navigation.NavType.FloatType;
                        ((api.androidx.navigation.NavType) o1).parseValue(value);
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return o1;
                case 7:
                    try {
                        o1 = api.androidx.navigation.NavType.BoolType;
                        ((api.androidx.navigation.NavType) o1).parseValue(value);
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return o1;
                case 9:
                    value = api.androidx.navigation.NavType.StringType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o0);
                    return value;
            }
        }
    }

    /** inferFromValueType(Ljava/lang/Object;)Landroidx/navigation/NavType; */
    public static Object inferFromValueType(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (value instanceof api.java.lang.Integer ? 1 : 0);
                    o1 = "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    value = api.androidx.navigation.NavType.IntType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 2:
                    i0 = (value instanceof int[] ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    value = api.androidx.navigation.NavType.IntArrayType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 4:
                    i0 = (value instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    value = api.androidx.navigation.NavType.LongType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 6:
                    i0 = (value instanceof long[] ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    value = api.androidx.navigation.NavType.LongArrayType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 8:
                    i0 = (value instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    value = api.androidx.navigation.NavType.FloatType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 10:
                    i0 = (value instanceof float[] ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    value = api.androidx.navigation.NavType.FloatArrayType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 12:
                    i0 = (value instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    value = api.androidx.navigation.NavType.BoolType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 14:
                    i0 = (value instanceof boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    value = api.androidx.navigation.NavType.BoolArrayType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 16:
                    i0 = (value instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 36; continue; }
                case 17:
                    if (value != null) { block = 19; continue; }
                case 18:
                    block = 36; continue;
                case 19:
                    i0 = (value instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    o0 = value;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    i0 = (o0 instanceof api.java.lang.String[] ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    value = api.androidx.navigation.NavType.StringArrayType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    block = 37; continue;
                case 22:
                    o0 = ((api.java.lang.Object) value).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 26; continue; }
                case 23:
                    o0 = ((api.java.lang.Object) value).$getClass();
                    o0 = ((api.java.lang.Class) o0).getComponentType();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.android.os.Parcelable.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    o0 = api.androidx.navigation.NavType$ParcelableArrayType.$allocate();
                    value = ((api.java.lang.Object) value).$getClass();
                    value = ((api.java.lang.Class) value).getComponentType();
                    o1 = "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>";
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    ((api.androidx.navigation.NavType$ParcelableArrayType) o0).$init(value);
                case 25:
                    value = o0;
                    block = 37; continue;
                case 26:
                    o0 = ((api.java.lang.Object) value).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    o0 = ((api.java.lang.Object) value).$getClass();
                    o0 = ((api.java.lang.Class) o0).getComponentType();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.java.io.Serializable.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    o0 = api.androidx.navigation.NavType$SerializableArrayType.$allocate();
                    value = ((api.java.lang.Object) value).$getClass();
                    value = ((api.java.lang.Class) value).getComponentType();
                    o1 = "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>";
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                    ((api.androidx.navigation.NavType$SerializableArrayType) o0).$init(value);
                    block = 25; continue;
                case 29:
                    i0 = (value instanceof api.android.os.Parcelable ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = api.androidx.navigation.NavType$ParcelableType.$allocate();
                    value = ((api.java.lang.Object) value).$getClass();
                    ((api.androidx.navigation.NavType$ParcelableType) o0).$init(value);
                    block = 25; continue;
                case 31:
                    i0 = (value instanceof api.java.lang.Enum ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    o0 = api.androidx.navigation.NavType$EnumType.$allocate();
                    value = ((api.java.lang.Object) value).$getClass();
                    ((api.androidx.navigation.NavType$EnumType) o0).$init(value);
                    block = 25; continue;
                case 33:
                    i0 = (value instanceof api.java.io.Serializable ? 1 : 0);
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = api.androidx.navigation.NavType$SerializableType.$allocate();
                    value = ((api.java.lang.Object) value).$getClass();
                    ((api.androidx.navigation.NavType$SerializableType) o0).$init(value);
                    block = 25; continue;
                case 35:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Object of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    value = ((api.java.lang.Object) value).$getClass();
                    value = ((api.java.lang.Class) value).getName();
                    ((api.java.lang.StringBuilder) o1).append(value);
                    value = " is not supported for navigation arguments.";
                    ((api.java.lang.StringBuilder) o1).append(value);
                    value = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(value);
                    throw (Throwable) o0;
                case 36:
                    value = api.androidx.navigation.NavType.StringType;
                    api.kotlin.jvm.internal.Intrinsics.e(value, o1);
                case 37:
                    return value;
            }
        }
    }
}
