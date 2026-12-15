package lowered.androidx.navigation;

/** NavAction.kt (androidx.navigation.NavAction) */
public final class NavAction {
    /** Landroid/os/Bundle; */
    public Object defaultArguments;
    public int destinationId;
    /** Landroidx/navigation/NavOptions; */
    public Object navOptions;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        i1 = arg1;
        ((api.androidx.navigation.NavAction) o0).$init(i1, o2, o3, i4, o5);
        return;
    }

    /** <init>(ILandroidx/navigation/NavOptions;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        i1 = arg1;
        o2 = arg2;
        ((api.androidx.navigation.NavAction) o0).$init(i1, o2, o3, i4, o5);
        return;
    }

    /** <init>(ILandroidx/navigation/NavOptions;Landroid/os/Bundle;)V */
    public static void initialize$3(Object self, int destinationId, Object navOptions, Object defaultArguments) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavAction) self).destinationId = destinationId;
        ((api.androidx.navigation.NavAction) self).navOptions = navOptions;
        ((api.androidx.navigation.NavAction) self).defaultArguments = defaultArguments;
        return;
    }

    /** <init>(ILandroidx/navigation/NavOptions;Landroid/os/Bundle;ILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, int arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.androidx.navigation.NavAction) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 22; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.NavAction ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavAction) self).destinationId;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavAction.class);
                    i3 = ((api.androidx.navigation.NavAction) other).destinationId;
                    if (i2 != i3) { block = 20; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.NavAction) self).navOptions;
                    o3 = ((api.androidx.navigation.NavAction) other).navOptions;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 20; continue; }
                case 7:
                    o2 = ((api.androidx.navigation.NavAction) self).defaultArguments;
                    o3 = ((api.androidx.navigation.NavAction) other).defaultArguments;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 != 0) { block = 21; continue; }
                case 8:
                    o2 = ((api.androidx.navigation.NavAction) self).defaultArguments;
                    if (o2 == null) { block = 20; continue; }
                case 9:
                    o2 = ((api.android.os.BaseBundle) o2).keySet();
                    if (o2 == null) { block = 20; continue; }
                case 10:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.androidx.navigation.NavAction) self).defaultArguments;
                    i5 = 0;
                    o5 = null;
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    o4 = ((api.android.os.BaseBundle) o4).get(o3);
                    block = 17; continue;
                case 16:
                    o4 = o5;
                case 17:
                    o6 = ((api.androidx.navigation.NavAction) other).defaultArguments;
                    if (o6 == null) { block = 19; continue; }
                case 18:
                    o5 = ((api.android.os.BaseBundle) o6).get(o3);
                case 19:
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i3 != 0) { block = 13; continue; }
                case 20:
                    i0 = i1;
                case 21:
                    return i0;
                case 22:
                    return i1;
            }
        }
    }

    /** getDefaultArguments()Landroid/os/Bundle; */
    public static Object getDefaultArguments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavAction) self).defaultArguments;
        return o0;
    }

    /** getDestinationId()I */
    public static int getDestinationId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavAction) self).destinationId;
        return i0;
    }

    /** getNavOptions()Landroidx/navigation/NavOptions; */
    public static Object getNavOptions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavAction) self).navOptions;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavAction) self).destinationId;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavAction) self).navOptions;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    o1 = ((api.androidx.navigation.NavAction) self).defaultArguments;
                    if (o1 == null) { block = 14; continue; }
                case 4:
                    o1 = ((api.android.os.BaseBundle) o1).keySet();
                    if (o1 == null) { block = 14; continue; }
                case 5:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i0 = i0 * 31;
                    o4 = ((api.androidx.navigation.NavAction) self).defaultArguments;
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.android.os.BaseBundle) o4).get(o3);
                    block = 10; continue;
                case 9:
                    i3 = 0;
                    o3 = null;
                case 10:
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 13; continue;
                case 12:
                    i3 = i2;
                case 13:
                    i0 = i0 + i3;
                    block = 6; continue;
                case 14:
                    return i0;
            }
        }
    }

    /** setDefaultArguments(Landroid/os/Bundle;)V */
    public static void setDefaultArguments(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavAction) self).defaultArguments = arg1;
        return;
    }

    /** setNavOptions(Landroidx/navigation/NavOptions;)V */
    public static void setNavOptions(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavAction) self).navOptions = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.androidx.navigation.NavAction.class;
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "(0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavAction) self).destinationId;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavAction) self).navOptions;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = " navOptions=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavAction) self).navOptions;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 2:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
