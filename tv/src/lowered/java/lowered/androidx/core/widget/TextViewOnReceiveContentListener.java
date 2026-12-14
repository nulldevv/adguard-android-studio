package lowered.androidx.core.widget;

/** androidx.core.widget.TextViewOnReceiveContentListener */
public final class TextViewOnReceiveContentListener {
    public static final String LOG_TAG = "ReceiveContent";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** coerceToText(Landroid/content/Context;Landroid/content/ClipData$Item;I)Ljava/lang/CharSequence; */
    public static Object coerceToText(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.android.content.ClipData$Item) arg2).coerceToText(arg1);
                    iA1 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.android.content.ClipData$Item) arg2).coerceToStyledText(arg1);
                    return arg1;
            }
        }
    }

    /** replaceSelection(Landroid/text/Editable;Ljava/lang/CharSequence;)V */
    public static void replaceSelection(Object arg1, Object arg2) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.android.text.Selection.getSelectionStart(arg1);
        i1 = api.android.text.Selection.getSelectionEnd(arg1);
        i2 = api.java.lang.Math.min(i0, i1);
        i3 = 0;
        o3 = null;
        i2 = api.java.lang.Math.max(i3, i2);
        i0 = api.java.lang.Math.max(i0, i1);
        i0 = api.java.lang.Math.max(i3, i0);
        api.android.text.Selection.setSelection(arg1, i0);
        ((api.android.text.Editable) arg1).replace(i2, i0, arg2);
        return;
    }

    /** onReceiveContent(Landroid/view/View;Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object onReceiveContent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = "ReceiveContent";
                    i0 = api.android.util.Log.isLoggable(o1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "onReceive: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o1, o0);
                case 2:
                    i0 = ((api.androidx.core.view.ContentInfoCompat) arg2).getSource();
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    o0 = ((api.androidx.core.view.ContentInfoCompat) arg2).getClip();
                    iA2 = ((api.androidx.core.view.ContentInfoCompat) arg2).getFlags();
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    o1 = ((api.android.widget.TextView) arg1).getText();
                    o1 = bridge.Runtime.cast(o1, api.android.text.Editable.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 5:
                    i4 = ((api.android.content.ClipData) o0).getItemCount();
                    if (i2 >= i4) { block = 11; continue; }
                case 6:
                    o4 = ((api.android.content.ClipData) o0).getItemAt(i2);
                    o4 = api.androidx.core.widget.TextViewOnReceiveContentListener.coerceToText(arg1, o4, iA2);
                    if (o4 == null) { block = 10; continue; }
                case 7:
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    api.androidx.core.widget.TextViewOnReceiveContentListener.replaceSelection(o1, o4);
                    i3 = 1;
                    block = 10; continue;
                case 9:
                    i5 = api.android.text.Selection.getSelectionEnd(o1);
                    o6 = "\n";
                    ((api.android.text.Editable) o1).insert(i5, o6);
                    i5 = api.android.text.Selection.getSelectionEnd(o1);
                    ((api.android.text.Editable) o1).insert(i5, o4);
                case 10:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
