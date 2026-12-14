package lowered.androidx.fragment.app;

/** androidx.fragment.app.DialogFragment$5 */
public final class DialogFragment$5 {
    /** Landroidx/fragment/app/DialogFragment; */
    public Object this$0;
    /** Landroidx/fragment/app/FragmentContainer; */
    public Object val$fragmentContainer;

    /** <init>(Landroidx/fragment/app/DialogFragment;Landroidx/fragment/app/FragmentContainer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.DialogFragment$5) self).this$0 = arg1;
        ((api.androidx.fragment.app.DialogFragment$5) self).val$fragmentContainer = arg2;
        ((api.androidx.fragment.app.FragmentContainer) self).$init();
        return;
    }

    /** onFindViewById(I)Landroid/view/View; */
    public static Object onFindViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.DialogFragment$5) self).val$fragmentContainer;
                    i0 = ((api.androidx.fragment.app.FragmentContainer) o0).onHasView();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.DialogFragment$5) self).val$fragmentContainer;
                    oA1 = ((api.androidx.fragment.app.FragmentContainer) o0).onFindViewById(arg1);
                    return oA1;
                case 2:
                    o0 = ((api.androidx.fragment.app.DialogFragment$5) self).this$0;
                    oA1 = ((api.androidx.fragment.app.DialogFragment) o0).onFindViewById(arg1);
                    return oA1;
            }
        }
    }

    /** onHasView()Z */
    public static int onHasView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.DialogFragment$5) self).val$fragmentContainer;
                    i0 = ((api.androidx.fragment.app.FragmentContainer) o0).onHasView();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.DialogFragment$5) self).this$0;
                    i0 = ((api.androidx.fragment.app.DialogFragment) o0).onHasView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
