package lowered.W4;

/** ConstructLEITExtensions.kt (W4.c) */
public final class ConstructLEITExtensions {

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;Landroid/view/View;Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.W4.ConstructLEITExtensions.d(arg1, arg2, arg3);
        return arg1;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lt7/a;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.W4.ConstructLEITExtensions$a.$allocate();
        ((api.W4.ConstructLEITExtensions$a) o0).$init(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).x(o0);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "text/html";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    o1 = api.W4.b.$allocate();
                    ((api.W4.b) o1).$init(arg1);
                    api.androidx.core.view.ViewCompat.setOnReceiveContentListener(arg1, o0, o1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;Landroid/view/View;Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_apply";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "contentInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = ((api.androidx.core.view.ContentInfoCompat) arg3).getClip();
                    i0 = ((api.android.content.ClipData) arg2).getItemCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = o1;
                case 3:
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.android.content.ClipData) arg2).getItemAt(i0);
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.android.content.ClipData$Item) arg2).coerceToText(o0);
                    block = 7; continue;
                case 6:
                    arg2 = o1;
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    return arg3;
                case 9:
                    arg3 = ((api.androidx.appcompat.widget.AppCompatEditText) arg1).getText();
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.android.widget.TextView) arg1).getSelectionStart();
                    i2 = ((api.android.widget.TextView) arg1).getSelectionEnd();
                    i0 = api.java.lang.Math.min(i0, i2);
                    i2 = ((api.android.widget.TextView) arg1).getSelectionStart();
                    iA0 = ((api.android.widget.TextView) arg1).getSelectionEnd();
                    iA0 = api.java.lang.Math.max(i2, iA0);
                    ((api.android.text.Editable) arg3).replace(i0, iA0, arg2);
                case 11:
                    return o1;
            }
        }
    }
}
