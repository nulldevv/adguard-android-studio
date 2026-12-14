package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl */
public final class AppCompatReceiveContentHelper$OnDropApi24Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onDropForTextView(Landroid/view/DragEvent;Landroid/widget/TextView;Landroid/app/Activity;)Z */
    public static int onDropForTextView(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) arg3).requestDragAndDropPermissions(arg1);
                    iA2 = Float.floatToRawIntBits(((api.android.view.DragEvent) arg1).getX());
                    i0 = Float.floatToRawIntBits(((api.android.view.DragEvent) arg1).getY());
                    iA2 = ((api.android.widget.TextView) arg2).getOffsetForPosition(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0));
                    ((api.android.widget.TextView) arg2).beginBatchEdit();
                case 1:
                    try {
                        o0 = ((api.android.widget.TextView) arg2).getText();
                        o0 = bridge.Runtime.cast(o0, api.android.text.Spannable.class);
                        api.android.text.Selection.setSelection(o0, iA2);
                        arg3 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
                        arg1 = ((api.android.view.DragEvent) arg1).getClipData();
                        i0 = 3;
                        ((api.androidx.core.view.ContentInfoCompat$Builder) arg3).$init(arg1, i0);
                        arg1 = ((api.androidx.core.view.ContentInfoCompat$Builder) arg3).build();
                        api.androidx.core.view.ViewCompat.performReceiveContent(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.widget.TextView) arg2).endBatchEdit();
                    iA0 = 1;
                    return iA0;
                case 3:
                    arg1 = caughtError;
                    ((api.android.widget.TextView) arg2).endBatchEdit();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onDropForView(Landroid/view/DragEvent;Landroid/view/View;Landroid/app/Activity;)Z */
    public static int onDropForView(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        ((api.android.app.Activity) arg3).requestDragAndDropPermissions(arg1);
        arg3 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
        arg1 = ((api.android.view.DragEvent) arg1).getClipData();
        i0 = 3;
        ((api.androidx.core.view.ContentInfoCompat$Builder) arg3).$init(arg1, i0);
        arg1 = ((api.androidx.core.view.ContentInfoCompat$Builder) arg3).build();
        api.androidx.core.view.ViewCompat.performReceiveContent(arg2, arg1);
        iA0 = 1;
        return iA0;
    }
}
