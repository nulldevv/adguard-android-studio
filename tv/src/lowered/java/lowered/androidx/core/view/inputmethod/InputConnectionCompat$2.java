package lowered.androidx.core.view.inputmethod;

/** androidx.core.view.inputmethod.InputConnectionCompat$2 */
public final class InputConnectionCompat$2 {
    /** Landroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener; */
    public Object val$listener;

    /** <init>(Landroid/view/inputmethod/InputConnection;ZLandroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.core.view.inputmethod.InputConnectionCompat$2) self).val$listener = arg3;
        ((api.android.view.inputmethod.InputConnectionWrapper) self).$init(arg1, arg2);
        return;
    }

    /** performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z */
    public static int performPrivateCommand(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.inputmethod.InputConnectionCompat$2) self).val$listener;
                    i0 = api.androidx.core.view.inputmethod.InputConnectionCompat.handlePerformPrivateCommand(arg1, arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.inputmethod.InputConnectionWrapper) self).$parent$performPrivateCommand(arg1, arg2);
                    return iA1;
            }
        }
    }
}
