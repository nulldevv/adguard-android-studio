package androidx.appcompat.widget;

/** PopupMenu.java */
public class PopupMenu {
    private final android.view.View mAnchor;
    private final android.content.Context mContext;
    private android.view.View.OnTouchListener mDragListener;
    private final androidx.appcompat.view.menu.MenuBuilder mMenu;
    androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener mMenuItemClickListener;
    androidx.appcompat.widget.PopupMenu$OnDismissListener mOnDismissListener;
    final androidx.appcompat.view.menu.MenuPopupHelper mPopup;

    public PopupMenu(android.content.Context context, android.view.View view) {
        this(context, view, 0);
    }

    public PopupMenu(android.content.Context context, android.view.View view, int value) {
        this(context, view, value, androidx.appcompat.R.attr.popupMenuStyle, 0);
    }

    public PopupMenu(android.content.Context context, android.view.View view, int value, int value2, int value3) {
        this.mContext = context;
        this.mAnchor = view;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = new androidx.appcompat.view.menu.MenuBuilder(context);
        this.mMenu = menuBuilder;
        androidx.appcompat.widget.PopupMenu$1 item = new androidx.appcompat.widget.PopupMenu$1(this);
        menuBuilder.setCallback((androidx.appcompat.view.menu.MenuBuilder$Callback) item);
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = new androidx.appcompat.view.menu.MenuPopupHelper(context, menuBuilder, view, false, value2, value3);
        this.mPopup = menuPopupHelper;
        menuPopupHelper.setGravity(value);
        androidx.appcompat.widget.PopupMenu$2 item2 = new androidx.appcompat.widget.PopupMenu$2(this);
        menuPopupHelper.setOnDismissListener((android.widget.PopupWindow.OnDismissListener) item2);
    }

    public void dismiss() {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        menuPopupHelper.dismiss();
    }

    public android.view.View.OnTouchListener getDragToOpenListener() {
        android.view.View.OnTouchListener onTouchListener = this.mDragListener;
        if (onTouchListener != null) {
            return this.mDragListener;
        }
        android.view.View view = this.mAnchor;
        androidx.appcompat.widget.PopupMenu$3 item = new androidx.appcompat.widget.PopupMenu$3(this, view);
        this.mDragListener = item;
        return this.mDragListener;
    }

    public int getGravity() {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        return menuPopupHelper.getGravity();
    }

    public android.view.Menu getMenu() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        return menuBuilder;
    }

    public android.view.MenuInflater getMenuInflater() {
        android.content.Context context = this.mContext;
        androidx.appcompat.view.SupportMenuInflater supportMenuInflater = new androidx.appcompat.view.SupportMenuInflater(context);
        return supportMenuInflater;
    }

    public android.widget.ListView getMenuListView() {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        boolean flag = menuPopupHelper.isShowing();
        if (flag) {
            androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper2 = this.mPopup;
            return menuPopupHelper2.getListView();
        }
        return null;
    }

    public void inflate(int value) {
        android.view.MenuInflater menuInflater = this.getMenuInflater();
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        menuInflater.inflate(value, (android.view.Menu) menuBuilder);
    }

    public void setForceShowIcon(boolean flag) {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        menuPopupHelper.setForceShowIcon(flag);
    }

    public void setGravity(int value) {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        menuPopupHelper.setGravity(value);
    }

    public void setOnDismissListener(androidx.appcompat.widget.PopupMenu$OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setOnMenuItemClickListener(androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener onMenuItemClickListener) {
        this.mMenuItemClickListener = onMenuItemClickListener;
    }

    public void show() {
        androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = this.mPopup;
        menuPopupHelper.show();
    }
}
