package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.MenuPopupWindow */
public final class MenuPopupWindow {
    public static final String TAG = "MenuPopupWindow";
    /** Ljava/lang/reflect/Method; */
    public static Object sSetTouchModalMethod;
    /** Landroidx/appcompat/widget/MenuItemHoverListener; */
    public Object mHoverListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.android.os.Build$VERSION.SDK_INT;
                        i1 = 28;
                        if (i0 > i1) { block = 4; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = api.android.widget.PopupWindow.class;
                        o1 = "setTouchModal";
                        o2 = api.java.lang.Boolean.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        api.androidx.appcompat.widget.MenuPopupWindow.sSetTouchModalMethod = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = "MenuPopupWindow";
                    o1 = "Could not find method setTouchModal() on PopupWindow. Oh well.";
                    api.android.util.Log.i(o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** createDropDownListView(Landroid/content/Context;Z)Landroidx/appcompat/widget/DropDownListView; */
    public static Object createDropDownListView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView.$allocate();
        ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) o0).$init(arg1, arg2);
        ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) o0).setHoverListener(self);
        return o0;
    }

    /** onItemHoverEnter(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)V */
    public static void onItemHoverEnter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.MenuPopupWindow) self).mHoverListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.MenuItemHoverListener) o0).onItemHoverEnter(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onItemHoverExit(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)V */
    public static void onItemHoverExit(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.MenuPopupWindow) self).mHoverListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.MenuItemHoverListener) o0).onItemHoverExit(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setEnterTransition(Ljava/lang/Object;)V */
    public static void setEnterTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
        api.androidx.appcompat.widget.MenuPopupWindow$Api23Impl.setEnterTransition(o0, arg1);
        return;
    }

    /** setExitTransition(Ljava/lang/Object;)V */
    public static void setExitTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
        api.androidx.appcompat.widget.MenuPopupWindow$Api23Impl.setExitTransition(o0, arg1);
        return;
    }

    /** setHoverListener(Landroidx/appcompat/widget/MenuItemHoverListener;)V */
    public static void setHoverListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.MenuPopupWindow) self).mHoverListener = arg1;
        return;
    }

    /** setTouchModal(Z)V */
    public static void setTouchModal(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 > i1) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.MenuPopupWindow.sSetTouchModalMethod;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                        oA1 = api.java.lang.Boolean.valueOf(arg1);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, oA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    oA1 = "MenuPopupWindow";
                    o0 = "Could not invoke setTouchModal() on PopupWindow. Oh well.";
                    api.android.util.Log.i(oA1, o0);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    api.androidx.appcompat.widget.MenuPopupWindow$Api29Impl.setTouchModal(o0, arg1);
                case 6:
                    return;
            }
        }
    }
}
