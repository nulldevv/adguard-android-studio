package lowered.androidx.navigation;

/** androidx.navigation.NavController$onBackPressedCallback$1 */
public final class NavController$onBackPressedCallback$1 {
    /** Landroidx/navigation/NavController; */
    public Object this$0;

    /** <init>(Landroidx/navigation/NavController;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavController$onBackPressedCallback$1) self).this$0 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.activity.OnBackPressedCallback) self).$init(iA1);
        return;
    }

    /** handleOnBackPressed()V */
    public static void handleOnBackPressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController$onBackPressedCallback$1) self).this$0;
        ((api.androidx.navigation.NavController) o0).popBackStack();
        return;
    }
}
