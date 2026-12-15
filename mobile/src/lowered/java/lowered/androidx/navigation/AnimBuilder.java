package lowered.androidx.navigation;

/** NavOptionsBuilder.kt (androidx.navigation.AnimBuilder) */
public final class AnimBuilder {
    public int enter;
    public int exit;
    public int popEnter;
    public int popExit;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.navigation.AnimBuilder) self).enter = i0;
        ((api.androidx.navigation.AnimBuilder) self).exit = i0;
        ((api.androidx.navigation.AnimBuilder) self).popEnter = i0;
        ((api.androidx.navigation.AnimBuilder) self).popExit = i0;
        return;
    }

    /** getEnter()I */
    public static int getEnter(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.AnimBuilder) self).enter;
        return i0;
    }

    /** getExit()I */
    public static int getExit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.AnimBuilder) self).exit;
        return i0;
    }

    /** getPopEnter()I */
    public static int getPopEnter(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.AnimBuilder) self).popEnter;
        return i0;
    }

    /** getPopExit()I */
    public static int getPopExit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.AnimBuilder) self).popExit;
        return i0;
    }

    /** setEnter(I)V */
    public static void setEnter(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.AnimBuilder) self).enter = arg1;
        return;
    }

    /** setExit(I)V */
    public static void setExit(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.AnimBuilder) self).exit = arg1;
        return;
    }

    /** setPopEnter(I)V */
    public static void setPopEnter(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.AnimBuilder) self).popEnter = arg1;
        return;
    }

    /** setPopExit(I)V */
    public static void setPopExit(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.AnimBuilder) self).popExit = arg1;
        return;
    }
}
