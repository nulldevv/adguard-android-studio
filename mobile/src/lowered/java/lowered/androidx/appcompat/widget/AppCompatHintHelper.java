package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatHintHelper */
public final class AppCompatHintHelper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroid/view/View;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.android.view.inputmethod.EditorInfo) arg2).hintText;
                    if (o0 != null) { block = 7; continue; }
                case 2:
                    arg3 = ((api.android.view.View) arg3).getParent();
                case 3:
                    i0 = (arg3 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    i0 = (arg3 instanceof api.androidx.appcompat.widget.WithHint ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.widget.WithHint.class);
                    arg3 = ((api.androidx.appcompat.widget.WithHint) arg3).getHint();
                    ((api.android.view.inputmethod.EditorInfo) arg2).hintText = arg3;
                    block = 7; continue;
                case 6:
                    arg3 = ((api.android.view.ViewParent) arg3).getParent();
                    block = 3; continue;
                case 7:
                    return arg1;
            }
        }
    }
}
