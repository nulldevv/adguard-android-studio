package androidx.appcompat.view;

/** ActionMode.java */
public abstract class ActionMode {
    private Object mTag;
    private boolean mTitleOptionalHint;

    public ActionMode() {}

    public abstract void finish();

    public abstract android.view.View getCustomView();

    public abstract android.view.Menu getMenu();

    public abstract android.view.MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public Object getTag() {
        return this.mTag;
    }

    public abstract CharSequence getTitle();

    public boolean getTitleOptionalHint() {
        return this.mTitleOptionalHint;
    }

    public abstract void invalidate();

    public boolean isTitleOptional() {
        return false;
    }

    public boolean isUiFocusable() {
        return true;
    }

    public abstract void setCustomView(android.view.View view);

    public abstract void setSubtitle(int value);

    public abstract void setSubtitle(CharSequence charSequence);

    public void setTag(Object object) {
        this.mTag = object;
    }

    public abstract void setTitle(int value);

    public abstract void setTitle(CharSequence charSequence);

    public void setTitleOptionalHint(boolean flag) {
        this.mTitleOptionalHint = flag;
    }
}
