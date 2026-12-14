package lowered.androidx.core.view.inputmethod;

/** androidx.core.view.inputmethod.InputConnectionCompat$1 */
public final class InputConnectionCompat$1 {
    /** Landroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener; */
    public Object val$listener;

    /** <init>(Landroid/view/inputmethod/InputConnection;ZLandroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.core.view.inputmethod.InputConnectionCompat$1) self).val$listener = arg3;
        ((api.android.view.inputmethod.InputConnectionWrapper) self).$init(arg1, arg2);
        return;
    }

    /** commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z */
    public static int commitContent(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.inputmethod.InputConnectionCompat$1) self).val$listener;
                    o1 = api.androidx.core.view.inputmethod.InputContentInfoCompat.wrap(arg1);
                    i0 = ((api.androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener) o0).onCommitContent(o1, arg2, arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.inputmethod.InputConnectionWrapper) self).$parent$commitContent(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
