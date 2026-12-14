package androidx.appcompat.app;

/** ActionBar.java */
public abstract class ActionBar$Tab {
    public static final int INVALID_POSITION = -1;

    public ActionBar$Tab() {}

    public abstract CharSequence getContentDescription();

    public abstract android.view.View getCustomView();

    public abstract android.graphics.drawable.Drawable getIcon();

    public abstract int getPosition();

    public abstract Object getTag();

    public abstract CharSequence getText();

    public abstract void select();

    public abstract androidx.appcompat.app.ActionBar$Tab setContentDescription(int value);

    public abstract androidx.appcompat.app.ActionBar$Tab setContentDescription(CharSequence charSequence);

    public abstract androidx.appcompat.app.ActionBar$Tab setCustomView(int value);

    public abstract androidx.appcompat.app.ActionBar$Tab setCustomView(android.view.View view);

    public abstract androidx.appcompat.app.ActionBar$Tab setIcon(int value);

    public abstract androidx.appcompat.app.ActionBar$Tab setIcon(android.graphics.drawable.Drawable drawable);

    public abstract androidx.appcompat.app.ActionBar$Tab setTabListener(androidx.appcompat.app.ActionBar$TabListener tabListener);

    public abstract androidx.appcompat.app.ActionBar$Tab setTag(Object object);

    public abstract androidx.appcompat.app.ActionBar$Tab setText(int value);

    public abstract androidx.appcompat.app.ActionBar$Tab setText(CharSequence charSequence);
}
