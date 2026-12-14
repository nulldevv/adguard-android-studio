package androidx.preference;

/** PreferenceDialogFragmentCompat.java */
public abstract class PreferenceDialogFragmentCompat extends androidx.fragment.app.DialogFragment implements android.content.DialogInterface.OnClickListener {
    protected static final String ARG_KEY = "key";
    private static final String SAVE_STATE_ICON = "PreferenceDialogFragment.icon";
    private static final String SAVE_STATE_LAYOUT = "PreferenceDialogFragment.layout";
    private static final String SAVE_STATE_MESSAGE = "PreferenceDialogFragment.message";
    private static final String SAVE_STATE_NEGATIVE_TEXT = "PreferenceDialogFragment.negativeText";
    private static final String SAVE_STATE_POSITIVE_TEXT = "PreferenceDialogFragment.positiveText";
    private static final String SAVE_STATE_TITLE = "PreferenceDialogFragment.title";
    private android.graphics.drawable.BitmapDrawable mDialogIcon;
    private int mDialogLayoutRes;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;
    private androidx.preference.DialogPreference mPreference;
    private int mWhichButtonClicked;

    public PreferenceDialogFragmentCompat() {
        super();
    }

    private void requestInputMethod(android.app.Dialog dialog) {
        android.view.Window window = dialog.getWindow();
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            this.scheduleShowSoftInput();
            return;
        }
        androidx.preference.PreferenceDialogFragmentCompat$Api30Impl.showIme(window);
    }

    public androidx.preference.DialogPreference getPreference() {
        androidx.preference.DialogPreference dialogPreference = this.mPreference;
        if (dialogPreference != null) {
            return this.mPreference;
        }
        android.os.Bundle bundle = this.requireArguments();
        String text = ((android.os.BaseBundle) bundle).getString("key");
        androidx.fragment.app.Fragment fragment = this.getTargetFragment();
        androidx.preference.DialogPreference$TargetFragment targetFragment = (androidx.preference.DialogPreference$TargetFragment) fragment;
        androidx.preference.Preference preference = targetFragment.findPreference((CharSequence) text);
        androidx.preference.DialogPreference dialogPreference2 = (androidx.preference.DialogPreference) preference;
        this.mPreference = dialogPreference2;
        return this.mPreference;
    }

    public boolean needInputMethod() {
        return false;
    }

    public void onBindDialogView(android.view.View view) {
        android.view.View view2 = view.findViewById(0x102000b);
        if (view2 == null) {
            return;
        }
        CharSequence charSequence = this.mDialogMessage;
        boolean flag = android.text.TextUtils.isEmpty(charSequence);
        if (flag) {
            int value = view2.getVisibility();
            if (value == 8) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        boolean flag2 = view2 instanceof android.widget.TextView;
        if (!flag2) {
            int value2 = view2.getVisibility();
            if (value2 == 0) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        android.widget.TextView textView = (android.widget.TextView) view2;
        textView.setText(charSequence);
        int value3 = view2.getVisibility();
        if (value3 == 0) {
            return;
        }
        view2.setVisibility(0);
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value) {
        this.mWhichButtonClicked = value;
    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        androidx.fragment.app.Fragment fragment = this.getTargetFragment();
        boolean flag = fragment instanceof androidx.preference.DialogPreference$TargetFragment;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Target fragment must implement TargetFragment interface");
            throw illegalStateException;
        }
        androidx.preference.DialogPreference$TargetFragment targetFragment = (androidx.preference.DialogPreference$TargetFragment) fragment;
        android.os.Bundle bundle2 = this.requireArguments();
        String text = ((android.os.BaseBundle) bundle2).getString("key");
        if (bundle != null) {
            CharSequence charSequence = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.mDialogTitle = charSequence;
            CharSequence charSequence2 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.mPositiveButtonText = charSequence2;
            CharSequence charSequence3 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.mNegativeButtonText = charSequence3;
            CharSequence charSequence4 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.mDialogMessage = charSequence4;
            int value = ((android.os.BaseBundle) bundle).getInt("PreferenceDialogFragment.layout", 0);
            this.mDialogLayoutRes = value;
            android.os.Parcelable parcelable = bundle.getParcelable("PreferenceDialogFragment.icon");
            android.graphics.Bitmap bitmap = (android.graphics.Bitmap) parcelable;
            if (bitmap == null) {
                return;
            }
            android.content.res.Resources resources = this.getResources();
            android.graphics.drawable.BitmapDrawable bitmapDrawable = new android.graphics.drawable.BitmapDrawable(resources, bitmap);
            this.mDialogIcon = bitmapDrawable;
            return;
        }
        androidx.preference.Preference preference = targetFragment.findPreference((CharSequence) text);
        androidx.preference.DialogPreference dialogPreference = (androidx.preference.DialogPreference) preference;
        this.mPreference = dialogPreference;
        CharSequence charSequence5 = dialogPreference.getDialogTitle();
        this.mDialogTitle = charSequence5;
        androidx.preference.DialogPreference dialogPreference2 = this.mPreference;
        CharSequence charSequence6 = dialogPreference2.getPositiveButtonText();
        this.mPositiveButtonText = charSequence6;
        androidx.preference.DialogPreference dialogPreference3 = this.mPreference;
        CharSequence charSequence7 = dialogPreference3.getNegativeButtonText();
        this.mNegativeButtonText = charSequence7;
        androidx.preference.DialogPreference dialogPreference4 = this.mPreference;
        CharSequence charSequence8 = dialogPreference4.getDialogMessage();
        this.mDialogMessage = charSequence8;
        androidx.preference.DialogPreference dialogPreference5 = this.mPreference;
        int value2 = dialogPreference5.getDialogLayoutResource();
        this.mDialogLayoutRes = value2;
        androidx.preference.DialogPreference dialogPreference6 = this.mPreference;
        android.graphics.drawable.Drawable drawable = dialogPreference6.getDialogIcon();
        if (drawable == null) {
            android.graphics.drawable.BitmapDrawable bitmapDrawable2 = (android.graphics.drawable.BitmapDrawable) drawable;
            this.mDialogIcon = bitmapDrawable2;
            return;
        }
        boolean flag2 = drawable instanceof android.graphics.drawable.BitmapDrawable;
        if (!flag2) {
            int value3 = drawable.getIntrinsicWidth();
            int value4 = drawable.getIntrinsicHeight();
            android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value3, value4, config);
            android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap2);
            int value5 = canvas.getWidth();
            int value6 = canvas.getHeight();
            drawable.setBounds(0, 0, value5, value6);
            drawable.draw(canvas);
            android.content.res.Resources resources2 = this.getResources();
            android.graphics.drawable.BitmapDrawable bitmapDrawable3 = new android.graphics.drawable.BitmapDrawable(resources2, bitmap2);
            this.mDialogIcon = bitmapDrawable3;
            return;
        }
        android.graphics.drawable.BitmapDrawable bitmapDrawable4 = (android.graphics.drawable.BitmapDrawable) drawable;
        this.mDialogIcon = bitmapDrawable4;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle bundle) {
        this.mWhichButtonClicked = -2;
        android.content.Context context = this.requireContext();
        androidx.appcompat.app.AlertDialog$Builder builder = new androidx.appcompat.app.AlertDialog$Builder(context);
        CharSequence charSequence = this.mDialogTitle;
        androidx.appcompat.app.AlertDialog$Builder builder2 = builder.setTitle(charSequence);
        android.graphics.drawable.BitmapDrawable bitmapDrawable = this.mDialogIcon;
        androidx.appcompat.app.AlertDialog$Builder builder3 = builder2.setIcon((android.graphics.drawable.Drawable) bitmapDrawable);
        CharSequence charSequence2 = this.mPositiveButtonText;
        androidx.appcompat.app.AlertDialog$Builder builder4 = builder3.setPositiveButton(charSequence2, (android.content.DialogInterface.OnClickListener) this);
        CharSequence charSequence3 = this.mNegativeButtonText;
        androidx.appcompat.app.AlertDialog$Builder builder5 = builder4.setNegativeButton(charSequence3, (android.content.DialogInterface.OnClickListener) this);
        android.content.Context context2 = this.requireContext();
        android.view.View view = this.onCreateDialogView(context2);
        if (view == null) {
            CharSequence charSequence4 = this.mDialogMessage;
            builder5.setMessage(charSequence4);
            this.onPrepareDialogBuilder(builder5);
            androidx.appcompat.app.AlertDialog alertDialog = builder5.create();
            boolean flag = this.needInputMethod();
            if (!flag) {
                return alertDialog;
            }
            this.requestInputMethod((android.app.Dialog) alertDialog);
            return alertDialog;
        }
        this.onBindDialogView(view);
        builder5.setView(view);
        this.onPrepareDialogBuilder(builder5);
        androidx.appcompat.app.AlertDialog alertDialog2 = builder5.create();
        boolean flag2 = this.needInputMethod();
        if (!flag2) {
            return alertDialog2;
        }
        this.requestInputMethod((android.app.Dialog) alertDialog2);
        return alertDialog2;
    }

    public android.view.View onCreateDialogView(android.content.Context context) {
        int value = this.mDialogLayoutRes;
        if (value != 0) {
            android.view.LayoutInflater layoutInflater = this.getLayoutInflater();
            return layoutInflater.inflate(value, (android.view.ViewGroup) null);
        }
        return null;
    }

    public abstract void onDialogClosed(boolean flag);

    public void onDismiss(android.content.DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        int value = this.mWhichButtonClicked;
        if (value != -1) {
            this.onDialogClosed(false);
            return;
        }
        this.onDialogClosed(true);
    }

    public void onPrepareDialogBuilder(androidx.appcompat.app.AlertDialog$Builder builder) {

    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CharSequence charSequence = this.mDialogTitle;
        bundle.putCharSequence("PreferenceDialogFragment.title", charSequence);
        CharSequence charSequence2 = this.mPositiveButtonText;
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", charSequence2);
        CharSequence charSequence3 = this.mNegativeButtonText;
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", charSequence3);
        CharSequence charSequence4 = this.mDialogMessage;
        bundle.putCharSequence("PreferenceDialogFragment.message", charSequence4);
        int value = this.mDialogLayoutRes;
        ((android.os.BaseBundle) bundle).putInt("PreferenceDialogFragment.layout", value);
        android.graphics.drawable.BitmapDrawable bitmapDrawable = this.mDialogIcon;
        if (bitmapDrawable == null) {
            return;
        }
        android.graphics.Bitmap bitmap = bitmapDrawable.getBitmap();
        bundle.putParcelable("PreferenceDialogFragment.icon", (android.os.Parcelable) bitmap);
    }

    public void scheduleShowSoftInput() {

    }
}
