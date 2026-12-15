package lowered.com.skydoves.balloon;

/** Balloon.kt (com.skydoves.balloon.Balloon) */
public final class Balloon {
    /** Landroid/widget/PopupWindow; */
    public Object bodyWindow;
    /** Landroid/widget/PopupWindow; */
    public Object overlayWindow;
    public boolean destroyed;

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.skydoves.balloon.Balloon) self).destroyed = i0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
        ((api.android.widget.PopupWindow) o0).dismiss();
        o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
        ((api.android.widget.PopupWindow) o0).dismiss();
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }
}
