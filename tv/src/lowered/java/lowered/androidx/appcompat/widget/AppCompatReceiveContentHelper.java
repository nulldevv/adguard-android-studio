package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatReceiveContentHelper */
public final class AppCompatReceiveContentHelper {
    public static final String LOG_TAG = "ReceiveContent";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** maybeHandleDragEventViaPerformReceiveContent(Landroid/view/View;Landroid/view/DragEvent;)Z */
    public static int maybeHandleDragEventViaPerformReceiveContent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 13; continue; }
                case 1:
                    o0 = ((api.android.view.DragEvent) arg2).getLocalState();
                    if (o0 != null) { block = 13; continue; }
                case 2:
                    o0 = api.androidx.core.view.ViewCompat.getOnReceiveContentMimeTypes(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    o0 = api.androidx.appcompat.widget.AppCompatReceiveContentHelper.tryGetActivity(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Can\'t handle drop: no activity: view=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = "ReceiveContent";
                    api.android.util.Log.i(arg2, arg1);
                    return i2;
                case 6:
                    i1 = ((api.android.view.DragEvent) arg2).getAction();
                    i3 = 1;
                    if (i1 != i3) { block = 8; continue; }
                case 7:
                    iA0 = (arg1 instanceof api.android.widget.TextView ? 1 : 0);
                    iA0 = iA0 ^ i3;
                    return iA0;
                case 8:
                    i1 = ((api.android.view.DragEvent) arg2).getAction();
                    i3 = 3;
                    if (i1 != i3) { block = 13; continue; }
                case 9:
                    i1 = (arg1 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    iA0 = api.androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView(arg2, arg1, o0);
                    block = 12; continue;
                case 11:
                    iA0 = api.androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView(arg2, arg1, o0);
                case 12:
                    return iA0;
                case 13:
                    return i2;
            }
        }
    }

    /** maybeHandleMenuActionViaPerformReceiveContent(Landroid/widget/TextView;I)Z */
    public static int maybeHandleMenuActionViaPerformReceiveContent(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 15; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat.getOnReceiveContentMimeTypes(arg1);
                    if (o0 == null) { block = 15; continue; }
                case 2:
                    i0 = 0x1020022;
                    if (arg2 == i0) { block = 5; continue; }
                case 3:
                    i1 = 0x1020031;
                    if (arg2 == i1) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    o1 = ((api.android.view.View) arg1).getContext();
                    o3 = "clipboard";
                    o1 = ((api.android.content.Context) o1).getSystemService(o3);
                    o1 = bridge.Runtime.cast(o1, api.android.content.ClipboardManager.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = 0;
                    o1 = null;
                    block = 8; continue;
                case 7:
                    o1 = ((api.android.content.ClipboardManager) o1).getPrimaryClip();
                case 8:
                    i3 = 1;
                    if (o1 == null) { block = 14; continue; }
                case 9:
                    i4 = ((api.android.content.ClipData) o1).getItemCount();
                    if (i4 <= 0) { block = 14; continue; }
                case 10:
                    o4 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
                    ((api.androidx.core.view.ContentInfoCompat$Builder) o4).$init(o1, i3);
                    if (arg2 != i0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    oA1 = ((api.androidx.core.view.ContentInfoCompat$Builder) o4).setFlags(i2);
                    oA1 = ((api.androidx.core.view.ContentInfoCompat$Builder) oA1).build();
                    api.androidx.core.view.ViewCompat.performReceiveContent(arg1, oA1);
                case 14:
                    return i3;
                case 15:
                    return i2;
            }
        }
    }

    /** tryGetActivity(Landroid/view/View;)Landroid/app/Activity; */
    public static Object tryGetActivity(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getContext();
                case 1:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    return arg1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
