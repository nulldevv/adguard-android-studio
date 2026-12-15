package lowered.androidx.navigation;

/** NavOptionsBuilder.kt (androidx.navigation.PopUpToBuilder) */
public final class PopUpToBuilder {
    public boolean inclusive;
    public boolean saveState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getInclusive()Z */
    public static int getInclusive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.PopUpToBuilder) self).inclusive;
        return i0;
    }

    /** getSaveState()Z */
    public static int getSaveState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.PopUpToBuilder) self).saveState;
        return i0;
    }

    /** setInclusive(Z)V */
    public static void setInclusive(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.PopUpToBuilder) self).inclusive = arg1;
        return;
    }

    /** setSaveState(Z)V */
    public static void setSaveState(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.PopUpToBuilder) self).saveState = arg1;
        return;
    }
}
