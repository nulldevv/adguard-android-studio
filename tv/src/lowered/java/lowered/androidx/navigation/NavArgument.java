package lowered.androidx.navigation;

/** androidx.navigation.NavArgument */
public final class NavArgument {
    /** Ljava/lang/Object; */
    public Object defaultValue;
    public boolean isDefaultValuePresent;
    public boolean isNullable;
    /** Landroidx/navigation/NavType; */
    public Object type;

    /** <init>(Landroidx/navigation/NavType;ZLjava/lang/Object;Z)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.androidx.navigation.NavType) arg1).isNullableAllowed();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg1 = ((api.androidx.navigation.NavType) arg1).getName();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " does not allow nullable values";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    if (arg2 != 0) { block = 9; continue; }
                case 5:
                    if (arg4 == 0) { block = 9; continue; }
                case 6:
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg3 = "Argument with type ";
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    arg1 = ((api.androidx.navigation.NavType) arg1).getName();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " has null value but is not nullable.";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 9:
                    ((api.androidx.navigation.NavArgument) self).type = arg1;
                    ((api.androidx.navigation.NavArgument) self).isNullable = arg2;
                    ((api.androidx.navigation.NavArgument) self).defaultValue = arg3;
                    ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent = arg4;
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 17; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.androidx.navigation.NavArgument.class;
                    i2 = api.kotlin.jvm.internal.p.a(o3, o2);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 17; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavArgument.class);
                    i2 = ((api.androidx.navigation.NavArgument) self).isNullable;
                    i3 = ((api.androidx.navigation.NavArgument) arg1).isNullable;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i2 = ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent;
                    i3 = ((api.androidx.navigation.NavArgument) arg1).isDefaultValuePresent;
                    if (i2 == i3) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    o2 = ((api.androidx.navigation.NavArgument) self).type;
                    o3 = ((api.androidx.navigation.NavArgument) arg1).type;
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o2 = ((api.androidx.navigation.NavArgument) self).defaultValue;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.androidx.navigation.NavArgument) arg1).defaultValue;
                    i0 = api.kotlin.jvm.internal.p.a(o2, arg1);
                    block = 16; continue;
                case 13:
                    arg1 = ((api.androidx.navigation.NavArgument) arg1).defaultValue;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
                case 17:
                    return i1;
            }
        }
    }

    /** getDefaultValue()Ljava/lang/Object; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavArgument) self).defaultValue;
        return o0;
    }

    /** getType()Landroidx/navigation/NavType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavArgument) self).type;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavArgument) self).type;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavArgument) self).isNullable;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavArgument) self).defaultValue;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isDefaultValuePresent()Z */
    public static int isDefaultValuePresent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent;
        return i0;
    }

    /** isNullable()Z */
    public static int isNullable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavArgument) self).isNullable;
        return i0;
    }

    /** putDefaultValue(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void putDefaultValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "bundle";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavArgument) self).type;
                    o1 = ((api.androidx.navigation.NavArgument) self).defaultValue;
                    ((api.androidx.navigation.NavType) o0).put(arg2, arg1, o1);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.androidx.navigation.NavArgument.class;
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " Type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.navigation.NavArgument) self).type;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " Nullable: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.navigation.NavArgument) self).isNullable;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavArgument) self).isDefaultValuePresent;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " DefaultValue: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.navigation.NavArgument) self).defaultValue;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
            }
        }
    }

    /** verify(Ljava/lang/String;Landroid/os/Bundle;)Z */
    public static int verify(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "bundle";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.androidx.navigation.NavArgument) self).isNullable;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.os.BaseBundle) arg2).containsKey(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.os.BaseBundle) arg2).get(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    try {
                        o0 = ((api.androidx.navigation.NavArgument) self).type;
                        ((api.androidx.navigation.NavType) o0).get(arg2, arg1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i1;
            }
        }
    }
}
