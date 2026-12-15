package lowered.androidx.navigation;

/** NavType.kt (androidx.navigation.NavType$EnumType) */
public final class NavType$EnumType {
    /** Ljava/lang/Class; */
    public Object type;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.navigation.NavType$SerializableType) self).$init(i0, arg1);
                    i0 = ((api.java.lang.Class) arg1).isEnum();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavType$EnumType) self).type = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is not an Enum type.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.navigation.NavType$EnumType) self).type;
        o0 = ((api.java.lang.Class) o0).getName();
        o1 = "type.name";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** parseValue(Ljava/lang/String;)Ljava/io/Serializable; */
    public static Object parseValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavType$EnumType) self).parseValue(arg1);
        return arg1;
    }

    /** parseValue(Ljava/lang/String;)Ljava/lang/Enum; */
    public static Object parseValue2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.navigation.NavType$EnumType) self).type;
                    o0 = ((api.java.lang.Class) o0).getEnumConstants();
                    o1 = "type.enumConstants";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Enum.class);
                    o4 = ((api.java.lang.Enum) o4).name();
                    i5 = 1;
                    i4 = api.V7.o.x(o4, arg1, i5);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Enum.class);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Enum value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " not found for type ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.androidx.navigation.NavType$EnumType) self).type;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** parseValue(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object parseValue$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavType$EnumType) self).parseValue(arg1);
        return arg1;
    }
}
