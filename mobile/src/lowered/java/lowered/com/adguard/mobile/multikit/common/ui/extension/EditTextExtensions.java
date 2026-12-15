package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** EditTextExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.h) */
public final class EditTextExtensions {

    /** a(Landroid/widget/EditText;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.widget.EditText) arg1).getText();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.widget.EditText) arg1).getText();
                    ((api.android.text.Editable) o1).clear();
                    ((api.android.view.View) arg1).clearFocus();
                case 5:
                    return i0;
            }
        }
    }

    /** b(Landroid/widget/EditText;)Ljava/lang/CharSequence; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.android.widget.EditText) arg1).getText();
                        if (arg1 == null) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.N8.o.c1(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }
}
