package androidx.appcompat.view;

/** SupportActionModeWrapper.java */
public class SupportActionModeWrapper extends android.view.ActionMode {
    final android.content.Context mContext;
    final androidx.appcompat.view.ActionMode mWrappedObject;

    public SupportActionModeWrapper(android.content.Context context, androidx.appcompat.view.ActionMode actionMode) {
        super();
        this.mContext = context;
        this.mWrappedObject = actionMode;
    }

    public void finish() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.finish();
    }

    public android.view.View getCustomView() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getCustomView();
    }

    public android.view.Menu getMenu() {
        android.content.Context context = this.mContext;
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        android.view.Menu menu = actionMode.getMenu();
        androidx.core.internal.view.SupportMenu supportMenu = (androidx.core.internal.view.SupportMenu) menu;
        androidx.appcompat.view.menu.MenuWrapperICS menuWrapperICS = new androidx.appcompat.view.menu.MenuWrapperICS(context, supportMenu);
        return menuWrapperICS;
    }

    public android.view.MenuInflater getMenuInflater() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getMenuInflater();
    }

    public CharSequence getSubtitle() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getSubtitle();
    }

    public Object getTag() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getTag();
    }

    public CharSequence getTitle() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getTitle();
    }

    public boolean getTitleOptionalHint() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.getTitleOptionalHint();
    }

    public void invalidate() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.invalidate();
    }

    public boolean isTitleOptional() {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        return actionMode.isTitleOptional();
    }

    public void setCustomView(android.view.View view) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setCustomView(view);
    }

    public void setSubtitle(int value) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setSubtitle(value);
    }

    public void setSubtitle(CharSequence charSequence) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setSubtitle(charSequence);
    }

    public void setTag(Object object) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setTag(object);
    }

    public void setTitle(int value) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setTitle(value);
    }

    public void setTitle(CharSequence charSequence) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setTitle(charSequence);
    }

    public void setTitleOptionalHint(boolean flag) {
        androidx.appcompat.view.ActionMode actionMode = this.mWrappedObject;
        actionMode.setTitleOptionalHint(flag);
    }
}
