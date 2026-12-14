package androidx.appcompat.view.menu;

/** MenuPopupHelper.java */
public class MenuPopupHelper implements androidx.appcompat.view.menu.MenuHelper {
    private static final int TOUCH_EPICENTER_SIZE_DP = 48;
    private android.view.View mAnchorView;
    private final android.content.Context mContext;
    private int mDropDownGravity;
    private boolean mForceShowIcon;
    private final android.widget.PopupWindow.OnDismissListener mInternalOnDismissListener;
    private final androidx.appcompat.view.menu.MenuBuilder mMenu;
    private android.widget.PopupWindow.OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private androidx.appcompat.view.menu.MenuPopup mPopup;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;

    public MenuPopupHelper(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        this(context, menuBuilder, (android.view.View) null, false, androidx.appcompat.R.attr.popupMenuStyle, 0);
    }

    public MenuPopupHelper(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.View view) {
        this(context, menuBuilder, view, false, androidx.appcompat.R.attr.popupMenuStyle, 0);
    }

    public MenuPopupHelper(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.View view, boolean flag, int value) {
        this(context, menuBuilder, view, flag, value, 0);
    }

    public MenuPopupHelper(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.View view, boolean flag, int value, int value2) {
        this.mDropDownGravity = 0x800003;
        androidx.appcompat.view.menu.MenuPopupHelper$1 item = new androidx.appcompat.view.menu.MenuPopupHelper$1(this);
        this.mInternalOnDismissListener = item;
        this.mContext = context;
        this.mMenu = menuBuilder;
        this.mAnchorView = view;
        this.mOverflowOnly = flag;
        this.mPopupStyleAttr = value;
        this.mPopupStyleRes = value2;
    }

    private androidx.appcompat.view.menu.MenuPopup createPopup() {
        android.content.Context context = this.mContext;
        Object object = context.getSystemService("window");
        android.view.WindowManager windowManager = (android.view.WindowManager) object;
        android.view.Display display = windowManager.getDefaultDisplay();
        android.graphics.Point point = new android.graphics.Point();
        display.getRealSize(point);
        int value = point.x;
        int value2 = point.y;
        int value3 = Math.min(value, value2);
        android.content.Context context2 = this.mContext;
        android.content.res.Resources resources = context2.getResources();
        int value4 = androidx.appcompat.R.dimen.abc_cascading_menus_min_smallest_width;
        int value5 = resources.getDimensionPixelSize(value4);
        if (value3 < value5) {
            android.content.Context context3 = this.mContext;
            androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
            android.view.View view = this.mAnchorView;
            int value6 = this.mPopupStyleAttr;
            int value7 = this.mPopupStyleRes;
            boolean flag = this.mOverflowOnly;
            androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup = new androidx.appcompat.view.menu.StandardMenuPopup(context3, menuBuilder, view, value6, value7, flag);
            androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.mMenu;
            ((androidx.appcompat.view.menu.MenuPopup) standardMenuPopup).addMenu(menuBuilder2);
            android.widget.PopupWindow.OnDismissListener onDismissListener = this.mInternalOnDismissListener;
            ((androidx.appcompat.view.menu.MenuPopup) standardMenuPopup).setOnDismissListener(onDismissListener);
            android.view.View view2 = this.mAnchorView;
            ((androidx.appcompat.view.menu.MenuPopup) standardMenuPopup).setAnchorView(view2);
            androidx.appcompat.view.menu.MenuPresenter$Callback callback = this.mPresenterCallback;
            ((androidx.appcompat.view.menu.MenuPresenter) standardMenuPopup).setCallback(callback);
            boolean flag2 = this.mForceShowIcon;
            ((androidx.appcompat.view.menu.MenuPopup) standardMenuPopup).setForceShowIcon(flag2);
            int value8 = this.mDropDownGravity;
            ((androidx.appcompat.view.menu.MenuPopup) standardMenuPopup).setGravity(value8);
            return standardMenuPopup;
        }
        android.content.Context context4 = this.mContext;
        android.view.View view3 = this.mAnchorView;
        int value9 = this.mPopupStyleAttr;
        int value10 = this.mPopupStyleRes;
        boolean flag3 = this.mOverflowOnly;
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup = new androidx.appcompat.view.menu.CascadingMenuPopup(context4, view3, value9, value10, flag3);
        androidx.appcompat.view.menu.MenuBuilder menuBuilder3 = this.mMenu;
        ((androidx.appcompat.view.menu.MenuPopup) cascadingMenuPopup).addMenu(menuBuilder3);
        android.widget.PopupWindow.OnDismissListener onDismissListener2 = this.mInternalOnDismissListener;
        ((androidx.appcompat.view.menu.MenuPopup) cascadingMenuPopup).setOnDismissListener(onDismissListener2);
        android.view.View view4 = this.mAnchorView;
        ((androidx.appcompat.view.menu.MenuPopup) cascadingMenuPopup).setAnchorView(view4);
        androidx.appcompat.view.menu.MenuPresenter$Callback callback2 = this.mPresenterCallback;
        ((androidx.appcompat.view.menu.MenuPresenter) cascadingMenuPopup).setCallback(callback2);
        boolean flag4 = this.mForceShowIcon;
        ((androidx.appcompat.view.menu.MenuPopup) cascadingMenuPopup).setForceShowIcon(flag4);
        int value11 = this.mDropDownGravity;
        ((androidx.appcompat.view.menu.MenuPopup) cascadingMenuPopup).setGravity(value11);
        return cascadingMenuPopup;
    }

    private void showPopup(int value, int value2, boolean flag, boolean flag2) {
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.getPopup();
        menuPopup.setShowTitle(flag2);
        if (!flag) {
            ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).show();
            return;
        }
        int value3 = this.mDropDownGravity;
        android.view.View view = this.mAnchorView;
        int value4 = view.getLayoutDirection();
        int value5 = androidx.core.view.GravityCompat.getAbsoluteGravity(value3, value4);
        int value6 = (value5 & 7);
        if (value6 != 5) {
            menuPopup.setHorizontalOffset(value);
            menuPopup.setVerticalOffset(value2);
            android.content.Context context = this.mContext;
            android.content.res.Resources resources = context.getResources();
            android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float value7 = displayMetrics.density;
            float value8 = (value7 * 48.0f);
            float value9 = (value8 / 2.0f);
            int value10 = (int) value9;
            int value11 = (value - value10);
            int value12 = (value2 - value10);
            int value13 = (value + value10);
            int value14 = (value2 + value10);
            android.graphics.Rect rect = new android.graphics.Rect(value11, value12, value13, value14);
            menuPopup.setEpicenterBounds(rect);
            ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).show();
            return;
        }
        android.view.View view2 = this.mAnchorView;
        int value15 = view2.getWidth();
        int value16 = (value - value15);
        menuPopup.setHorizontalOffset(value16);
        menuPopup.setVerticalOffset(value2);
        android.content.Context context2 = this.mContext;
        android.content.res.Resources resources2 = context2.getResources();
        android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
        float value17 = displayMetrics2.density;
        float value18 = (value17 * 48.0f);
        float value19 = (value18 / 2.0f);
        int value20 = (int) value19;
        int value21 = (value16 - value20);
        int value22 = (value2 - value20);
        int value23 = (value16 + value20);
        int value24 = (value2 + value20);
        android.graphics.Rect rect2 = new android.graphics.Rect(value21, value22, value23, value24);
        menuPopup.setEpicenterBounds(rect2);
        ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).show();
    }

    public void dismiss() {
        boolean flag = this.isShowing();
        if (!flag) {
            return;
        }
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.mPopup;
        ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).dismiss();
    }

    public int getGravity() {
        return this.mDropDownGravity;
    }

    public android.widget.ListView getListView() {
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.getPopup();
        return ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).getListView();
    }

    public androidx.appcompat.view.menu.MenuPopup getPopup() {
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.mPopup;
        if (menuPopup != null) {
            return this.mPopup;
        }
        androidx.appcompat.view.menu.MenuPopup menuPopup2 = this.createPopup();
        this.mPopup = menuPopup2;
        return this.mPopup;
    }

    public boolean isShowing() {
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.mPopup;
        if (menuPopup == null) {
            return false;
        }
        boolean flag = ((androidx.appcompat.view.menu.ShowableListMenu) menuPopup).isShowing();
        if (!flag) {
            return false;
        }
        return true;
    }

    public void onDismiss() {
        this.mPopup = null;
        android.widget.PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener == null) {
            return;
        }
        onDismissListener.onDismiss();
    }

    public void setAnchorView(android.view.View view) {
        this.mAnchorView = view;
    }

    public void setForceShowIcon(boolean flag) {
        this.mForceShowIcon = flag;
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.mPopup;
        if (menuPopup == null) {
            return;
        }
        menuPopup.setForceShowIcon(flag);
    }

    public void setGravity(int value) {
        this.mDropDownGravity = value;
    }

    public void setOnDismissListener(android.widget.PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setPresenterCallback(androidx.appcompat.view.menu.MenuPresenter$Callback callback) {
        this.mPresenterCallback = callback;
        androidx.appcompat.view.menu.MenuPopup menuPopup = this.mPopup;
        if (menuPopup == null) {
            return;
        }
        ((androidx.appcompat.view.menu.MenuPresenter) menuPopup).setCallback(callback);
    }

    public void show() {
        boolean flag = this.tryShow();
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            throw illegalStateException;
        }
    }

    public void show(int value, int value2) {
        boolean flag = this.tryShow(value, value2);
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            throw illegalStateException;
        }
    }

    public boolean tryShow() {
        boolean flag = this.isShowing();
        if (!flag) {
            android.view.View view = this.mAnchorView;
            if (view != null) {
                this.showPopup(0, 0, false, false);
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean tryShow(int value, int value2) {
        boolean flag = this.isShowing();
        if (!flag) {
            android.view.View view = this.mAnchorView;
            if (view != null) {
                this.showPopup(value, value2, true, true);
                return true;
            }
            return false;
        }
        return true;
    }
}
