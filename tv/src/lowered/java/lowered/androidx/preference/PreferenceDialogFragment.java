package lowered.androidx.preference;

/** androidx.preference.PreferenceDialogFragment */
public abstract class PreferenceDialogFragment {
    public static final String ARG_KEY = "key";
    public static final String SAVE_STATE_ICON = "PreferenceDialogFragment.icon";
    public static final String SAVE_STATE_LAYOUT = "PreferenceDialogFragment.layout";
    public static final String SAVE_STATE_MESSAGE = "PreferenceDialogFragment.message";
    public static final String SAVE_STATE_NEGATIVE_TEXT = "PreferenceDialogFragment.negativeText";
    public static final String SAVE_STATE_POSITIVE_TEXT = "PreferenceDialogFragment.positiveText";
    public static final String SAVE_STATE_TITLE = "PreferenceDialogFragment.title";
    /** Landroid/graphics/drawable/BitmapDrawable; */
    public Object mDialogIcon;
    public int mDialogLayoutRes;
    /** Ljava/lang/CharSequence; */
    public Object mDialogMessage;
    /** Ljava/lang/CharSequence; */
    public Object mDialogTitle;
    /** Ljava/lang/CharSequence; */
    public Object mNegativeButtonText;
    /** Ljava/lang/CharSequence; */
    public Object mPositiveButtonText;
    /** Landroidx/preference/DialogPreference; */
    public Object mPreference;
    public int mWhichButtonClicked;

    /** onDialogClosed(Z)V */
    public abstract void onDialogClosed(boolean arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.DialogFragment) self).$init();
        return;
    }

    /** requestInputMethod(Landroid/app/Dialog;)V */
    public static void requestInputMethod(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.app.Dialog) arg1).getWindow();
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.preference.PreferenceDialogFragment$Api30Impl.showIme(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 5;
                    ((api.android.view.Window) arg1).setSoftInputMode(i0);
                case 3:
                    return;
            }
        }
    }

    /** getPreference()Landroidx/preference/DialogPreference; */
    public static Object getPreference(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.app.Fragment) self).getArguments();
                    o1 = "key";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o1);
                    o1 = ((api.android.app.Fragment) self).getTargetFragment();
                    o1 = bridge.Runtime.cast(o1, api.androidx.preference.DialogPreference$TargetFragment.class);
                    o0 = ((api.androidx.preference.DialogPreference$TargetFragment) o1).findPreference(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.DialogPreference.class);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mPreference = o0;
                case 2:
                    o0 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    return o0;
            }
        }
    }

    /** needInputMethod()Z */
    public static int needInputMethod(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** onBindDialogView(Landroid/view/View;)V */
    public static void onBindDialogView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x102000b;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogMessage;
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = (arg1 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.android.widget.TextView) o1).setText(o0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 8;
                case 6:
                    i1 = ((api.android.view.View) arg1).getVisibility();
                    if (i1 == i0) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 8:
                    return;
            }
        }
    }

    /** onClick(Landroid/content/DialogInterface;I)V */
    public static void onClick(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.preference.PreferenceDialogFragment) self).mWhichButtonClicked = arg2;
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.DialogFragment) self).$parent$onCreate(arg1);
                    o0 = ((api.android.app.Fragment) self).getTargetFragment();
                    i1 = (o0 instanceof api.androidx.preference.DialogPreference$TargetFragment ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.DialogPreference$TargetFragment.class);
                    o1 = ((api.android.app.Fragment) self).getArguments();
                    o2 = "key";
                    o1 = ((api.android.os.BaseBundle) o1).getString(o2);
                    i2 = 0;
                    o2 = null;
                    if (arg1 != null) { block = 7; continue; }
                case 2:
                    arg1 = ((api.androidx.preference.DialogPreference$TargetFragment) o0).findPreference(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.DialogPreference.class);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mPreference = arg1;
                    arg1 = ((api.androidx.preference.DialogPreference) arg1).getDialogTitle();
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogTitle = arg1;
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    arg1 = ((api.androidx.preference.DialogPreference) arg1).getPositiveButtonText();
                    ((api.androidx.preference.PreferenceDialogFragment) self).mPositiveButtonText = arg1;
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    arg1 = ((api.androidx.preference.DialogPreference) arg1).getNegativeButtonText();
                    ((api.androidx.preference.PreferenceDialogFragment) self).mNegativeButtonText = arg1;
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    arg1 = ((api.androidx.preference.DialogPreference) arg1).getDialogMessage();
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogMessage = arg1;
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    iA1 = ((api.androidx.preference.DialogPreference) arg1).getDialogLayoutResource();
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogLayoutRes = iA1;
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPreference;
                    arg1 = ((api.androidx.preference.DialogPreference) arg1).getDialogIcon();
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    i0 = (arg1 instanceof api.android.graphics.drawable.BitmapDrawable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    o3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = api.android.graphics.Bitmap.createBitmap(i0, i1, o3);
                    o1 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o1).$init(o0);
                    i3 = ((api.android.graphics.Canvas) o1).getWidth();
                    i4 = ((api.android.graphics.Canvas) o1).getHeight();
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i2, i2, i3, i4);
                    ((api.android.graphics.drawable.Drawable) arg1).draw(o1);
                    arg1 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    o1 = ((api.android.app.Fragment) self).getResources();
                    ((api.android.graphics.drawable.BitmapDrawable) arg1).$init(o1, o0);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogIcon = arg1;
                    block = 9; continue;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.BitmapDrawable.class);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogIcon = arg1;
                    block = 9; continue;
                case 7:
                    o0 = "PreferenceDialogFragment.title";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogTitle = o0;
                    o0 = "PreferenceDialogFragment.positiveText";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mPositiveButtonText = o0;
                    o0 = "PreferenceDialogFragment.negativeText";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mNegativeButtonText = o0;
                    o0 = "PreferenceDialogFragment.message";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogMessage = o0;
                    o0 = "PreferenceDialogFragment.layout";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogLayoutRes = i0;
                    o0 = "PreferenceDialogFragment.icon";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Bitmap.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    o1 = ((api.android.app.Fragment) self).getResources();
                    ((api.android.graphics.drawable.BitmapDrawable) o0).$init(o1, arg1);
                    ((api.androidx.preference.PreferenceDialogFragment) self).mDialogIcon = o0;
                case 9:
                    return;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Target fragment must implement TargetFragment interface";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog; */
    public static Object onCreateDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.app.Fragment) self).getActivity();
                    i0 = -2;
                    ((api.androidx.preference.PreferenceDialogFragment) self).mWhichButtonClicked = i0;
                    o0 = api.android.app.AlertDialog$Builder.$allocate();
                    ((api.android.app.AlertDialog$Builder) o0).$init(arg1);
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogTitle;
                    o0 = ((api.android.app.AlertDialog$Builder) o0).setTitle(o1);
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogIcon;
                    o0 = ((api.android.app.AlertDialog$Builder) o0).setIcon(o1);
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPositiveButtonText;
                    o0 = ((api.android.app.AlertDialog$Builder) o0).setPositiveButton(o1, self);
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mNegativeButtonText;
                    o0 = ((api.android.app.AlertDialog$Builder) o0).setNegativeButton(o1, self);
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).onCreateDialogView(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceDialogFragment) self).onBindDialogView(arg1);
                    ((api.android.app.AlertDialog$Builder) o0).setView(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogMessage;
                    ((api.android.app.AlertDialog$Builder) o0).setMessage(arg1);
                case 3:
                    ((api.androidx.preference.PreferenceDialogFragment) self).onPrepareDialogBuilder(o0);
                    arg1 = ((api.android.app.AlertDialog$Builder) o0).create();
                    i0 = ((api.androidx.preference.PreferenceDialogFragment) self).needInputMethod();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.preference.PreferenceDialogFragment) self).requestInputMethod(arg1);
                case 5:
                    return arg1;
            }
        }
    }

    /** onCreateDialogView(Landroid/content/Context;)Landroid/view/View; */
    public static Object onCreateDialogView(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogLayoutRes;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = api.android.view.LayoutInflater.from(arg1);
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(i0, o1);
                    return arg1;
            }
        }
    }

    /** onDismiss(Landroid/content/DialogInterface;)V */
    public static void onDismiss(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.DialogFragment) self).$parent$onDismiss(arg1);
                    iA1 = ((api.androidx.preference.PreferenceDialogFragment) self).mWhichButtonClicked;
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.androidx.preference.PreferenceDialogFragment) self).onDialogClosed(iA1);
                    return;
            }
        }
    }

    /** onPrepareDialogBuilder(Landroid/app/AlertDialog$Builder;)V */
    public static void onPrepareDialogBuilder(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.DialogFragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = "PreferenceDialogFragment.title";
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogTitle;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "PreferenceDialogFragment.positiveText";
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mPositiveButtonText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "PreferenceDialogFragment.negativeText";
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mNegativeButtonText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "PreferenceDialogFragment.message";
                    o1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogMessage;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "PreferenceDialogFragment.layout";
                    i1 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogLayoutRes;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = ((api.androidx.preference.PreferenceDialogFragment) self).mDialogIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "PreferenceDialogFragment.icon";
                    o0 = ((api.android.graphics.drawable.BitmapDrawable) o0).getBitmap();
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                case 2:
                    return;
            }
        }
    }
}
