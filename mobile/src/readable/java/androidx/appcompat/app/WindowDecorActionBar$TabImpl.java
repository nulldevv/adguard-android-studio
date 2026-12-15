package androidx.appcompat.app;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.ActionBar$Tab;
import androidx.appcompat.app.ActionBar$TabListener;
import androidx.appcompat.content.res.AppCompatResources;

/** WindowDecorActionBar.java */
public class WindowDecorActionBar$TabImpl extends ActionBar$Tab {
    private ActionBar$TabListener mCallback;
    private CharSequence mContentDesc;
    private View mCustomView;
    private Drawable mIcon;
    private int mPosition;
    private Object mTag;
    private CharSequence mText;
    final WindowDecorActionBar this$0;

    public WindowDecorActionBar$TabImpl(WindowDecorActionBar this$0) {
        this.this$0 = this$0;
        this.mPosition = -1;
    }

    public ActionBar$TabListener getCallback() {
        return this.mCallback;
    }

    public CharSequence getContentDescription() {
        return this.mContentDesc;
    }

    public View getCustomView() {
        return this.mCustomView;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public Object getTag() {
        return this.mTag;
    }

    public CharSequence getText() {
        return this.mText;
    }

    public void select() {
        this.this$0.selectTab(this);
    }

    public ActionBar$Tab setContentDescription(int number) {
        return this.setContentDescription(this.this$0.mContext.getResources().getText(number));
    }

    public ActionBar$Tab setContentDescription(CharSequence mContentDesc) {
        this.mContentDesc = mContentDesc;
        int mPosition = this.mPosition;
        if (mPosition >= 0) {
            this.this$0.mTabScrollView.updateTab(mPosition);
        }

        return this;
    }

    public ActionBar$Tab setCustomView(int number) {
        return this.setCustomView(LayoutInflater.from(this.this$0.getThemedContext()).inflate(number, null));
    }

    public ActionBar$Tab setCustomView(View mCustomView) {
        this.mCustomView = mCustomView;
        int mPosition = this.mPosition;
        if (mPosition >= 0) {
            this.this$0.mTabScrollView.updateTab(mPosition);
        }

        return this;
    }

    public ActionBar$Tab setIcon(int number) {
        return this.setIcon(AppCompatResources.getDrawable(this.this$0.mContext, number));
    }

    public ActionBar$Tab setIcon(Drawable mIcon) {
        this.mIcon = mIcon;
        int mPosition = this.mPosition;
        if (mPosition >= 0) {
            this.this$0.mTabScrollView.updateTab(mPosition);
        }

        return this;
    }

    public void setPosition(int mPosition) {
        this.mPosition = mPosition;
    }

    public ActionBar$Tab setTabListener(ActionBar$TabListener mCallback) {
        this.mCallback = mCallback;
        return this;
    }

    public ActionBar$Tab setTag(Object mTag) {
        this.mTag = mTag;
        return this;
    }

    public ActionBar$Tab setText(int number) {
        return this.setText(this.this$0.mContext.getResources().getText(number));
    }

    public ActionBar$Tab setText(CharSequence mText) {
        this.mText = mText;
        int mPosition = this.mPosition;
        if (mPosition >= 0) {
            this.this$0.mTabScrollView.updateTab(mPosition);
        }

        return this;
    }
}
