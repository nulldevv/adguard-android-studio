package lowered.com.skydoves.balloon;

/** com.skydoves.balloon.Balloon */
public final class Balloon {
    /** Landroid/widget/PopupWindow; */
    public Object e;
    /** Landroid/widget/PopupWindow; */
    public Object i;
    public boolean j;

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.skydoves.balloon.Balloon) self).j = i0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).i;
        ((api.android.widget.PopupWindow) o0).dismiss();
        o0 = ((api.com.skydoves.balloon.Balloon) self).e;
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
