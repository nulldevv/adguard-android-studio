package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.activity.ComponentDialog;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ActionMode$Callback;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.KeyEventDispatcher$Component;

public class AppCompatDialog extends ComponentDialog implements AppCompatCallback {
    private AppCompatDelegate mDelegate;
    private final KeyEventDispatcher$Component mKeyDispatcher = new j(this);

    public AppCompatDialog(Context context) {
        this(context, 0);
    }

    public AppCompatDialog(Context context, int number) {
        super(context, getThemeResId(context, number));
        AppCompatDelegate delegate = this.getDelegate();
        delegate.setTheme(getThemeResId(context, number));
        delegate.onCreate(null);
    }

    public AppCompatDialog(Context context, boolean flag, OnCancelListener onCancelListener) {
        super(context);
        this.setCancelable(flag);
        this.setOnCancelListener(onCancelListener);
    }

    private static int getThemeResId(Context context, int number) {
        int number2 = number;
        if (number == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(attr.dialogTheme, typedValue, true);
            number2 = typedValue.resourceId;
        }

        return number2;
    }

    public void addContentView(View view, LayoutParams layoutParams) {
        this.initializeViewTreeOwners();
        this.getDelegate().addContentView(view, layoutParams);
    }

    public void dismiss() {
        super.dismiss();
        this.getDelegate().onDestroy();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View window = this.getWindow().getDecorView();
        return KeyEventDispatcher.dispatchKeyEvent(this.mKeyDispatcher, window, this, keyEvent);
    }

    public View findViewById(int number) {
        return this.getDelegate().findViewById(number);
    }

    public AppCompatDelegate getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AppCompatDelegate.create(this, this);
        }

        return this.mDelegate;
    }

    public ActionBar getSupportActionBar() {
        return this.getDelegate().getSupportActionBar();
    }

    public void invalidateOptionsMenu() {
        this.getDelegate().invalidateOptionsMenu();
    }

    public void onCreate(Bundle bundle) {
        this.getDelegate().installViewFactory();
        super.onCreate(bundle);
        this.getDelegate().onCreate(bundle);
    }

    public void onStop() {
        super.onStop();
        this.getDelegate().onStop();
    }

    public void onSupportActionModeFinished(ActionMode actionMode) {
    }

    public void onSupportActionModeStarted(ActionMode actionMode) {
    }

    public ActionMode onWindowStartingSupportActionMode(ActionMode$Callback callback) {
        return null;
    }

    public void setContentView(int number) {
        this.initializeViewTreeOwners();
        this.getDelegate().setContentView(number);
    }

    public void setContentView(View view) {
        this.initializeViewTreeOwners();
        this.getDelegate().setContentView(view);
    }

    public void setContentView(View view, LayoutParams layoutParams) {
        this.initializeViewTreeOwners();
        this.getDelegate().setContentView(view, layoutParams);
    }

    public void setTitle(int number) {
        super.setTitle(number);
        this.getDelegate().setTitle(this.getContext().getString(number));
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.getDelegate().setTitle(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int number) {
        return this.getDelegate().requestWindowFeature(number);
    }
}
