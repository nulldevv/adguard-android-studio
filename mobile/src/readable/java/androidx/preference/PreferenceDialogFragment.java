package androidx.preference;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.preference.DialogPreference$TargetFragment;
import androidx.preference.PreferenceDialogFragment$Api30Impl;

@java.lang.Deprecated
public abstract class PreferenceDialogFragment extends DialogFragment implements OnClickListener {
    protected static final String ARG_KEY = "key";
    private static final String SAVE_STATE_ICON = "PreferenceDialogFragment.icon";
    private static final String SAVE_STATE_LAYOUT = "PreferenceDialogFragment.layout";
    private static final String SAVE_STATE_MESSAGE = "PreferenceDialogFragment.message";
    private static final String SAVE_STATE_NEGATIVE_TEXT = "PreferenceDialogFragment.negativeText";
    private static final String SAVE_STATE_POSITIVE_TEXT = "PreferenceDialogFragment.positiveText";
    private static final String SAVE_STATE_TITLE = "PreferenceDialogFragment.title";
    private BitmapDrawable mDialogIcon;
    private int mDialogLayoutRes;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;
    private DialogPreference mPreference;
    private int mWhichButtonClicked;

    private void requestInputMethod(Dialog dialog) {
        Window window = dialog.getWindow();
        if (VERSION.SDK_INT >= 30) {
            PreferenceDialogFragment$Api30Impl.showIme(window);
        } else {
            window.setSoftInputMode(5);
        }
    }

    public DialogPreference getPreference() {
        if (this.mPreference == null) {
            String arguments = this.getArguments().getString("key");
            this.mPreference = (DialogPreference)((DialogPreference$TargetFragment)this.getTargetFragment()).findPreference(arguments);
        }

        return this.mPreference;
    }

    public boolean needInputMethod() {
        return false;
    }

    public void onBindDialogView(View view) {
        View view2 = view.findViewById(16908299);
        if (view2 != null) {
            CharSequence mDialogMessage = this.mDialogMessage;
            byte octet;
            if (!TextUtils.isEmpty(mDialogMessage)) {
                if (view2 instanceof TextView) {
                    ((TextView)view2).setText(mDialogMessage);
                }

                octet = 0;
            } else {
                octet = 8;
            }

            if (view2.getVisibility() != octet) {
                view2.setVisibility(octet);
            }
        }
    }

    public void onClick(DialogInterface dialogInterface, int mWhichButtonClicked) {
        this.mWhichButtonClicked = mWhichButtonClicked;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment targetFragment = this.getTargetFragment();
        if (!(targetFragment instanceof DialogPreference$TargetFragment)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        } else {
            DialogPreference$TargetFragment targetFragment2 = (DialogPreference$TargetFragment)targetFragment;
            String arguments = this.getArguments().getString("key");
            if (bundle == null) {
                DialogPreference dialogPreference = (DialogPreference)targetFragment2.findPreference(arguments);
                this.mPreference = dialogPreference;
                this.mDialogTitle = dialogPreference.getDialogTitle();
                this.mPositiveButtonText = this.mPreference.getPositiveButtonText();
                this.mNegativeButtonText = this.mPreference.getNegativeButtonText();
                this.mDialogMessage = this.mPreference.getDialogMessage();
                this.mDialogLayoutRes = this.mPreference.getDialogLayoutResource();
                Drawable dialogIcon = this.mPreference.getDialogIcon();
                if (dialogIcon != null && !(dialogIcon instanceof BitmapDrawable)) {
                    Bitmap bitmap = Bitmap.createBitmap(dialogIcon.getIntrinsicWidth(), dialogIcon.getIntrinsicHeight(), Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    dialogIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    dialogIcon.draw(canvas);
                    this.mDialogIcon = new BitmapDrawable(this.getResources(), bitmap);
                } else {
                    this.mDialogIcon = (BitmapDrawable)dialogIcon;
                }
            } else {
                this.mDialogTitle = bundle.getCharSequence("PreferenceDialogFragment.title");
                this.mPositiveButtonText = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
                this.mNegativeButtonText = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
                this.mDialogMessage = bundle.getCharSequence("PreferenceDialogFragment.message");
                this.mDialogLayoutRes = bundle.getInt("PreferenceDialogFragment.layout", 0);
                Bitmap bitmap2 = (Bitmap)bundle.getParcelable("PreferenceDialogFragment.icon");
                if (bitmap2 != null) {
                    this.mDialogIcon = new BitmapDrawable(this.getResources(), bitmap2);
                }
            }
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Activity activity = this.getActivity();
        this.mWhichButtonClicked = -2;
        Builder builder = new Builder(activity)
            .setTitle(this.mDialogTitle)
            .setIcon(this.mDialogIcon)
            .setPositiveButton(this.mPositiveButtonText, this)
            .setNegativeButton(this.mNegativeButtonText, this);
        View view = this.onCreateDialogView(activity);
        if (view != null) {
            this.onBindDialogView(view);
            builder.setView(view);
        } else {
            builder.setMessage(this.mDialogMessage);
        }

        this.onPrepareDialogBuilder(builder);
        AlertDialog alertDialog = builder.create();
        if (this.needInputMethod()) {
            this.requestInputMethod(alertDialog);
        }

        return alertDialog;
    }

    public View onCreateDialogView(Context context) {
        int mDialogLayoutRes = this.mDialogLayoutRes;
        return mDialogLayoutRes == 0 ? null : LayoutInflater.from(context).inflate(mDialogLayoutRes, null);
    }

    public abstract void onDialogClosed(boolean flag);

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        boolean flag = this.mWhichButtonClicked == -1;

        this.onDialogClosed(flag);
    }

    public void onPrepareDialogBuilder(Builder builder) {
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.mDialogTitle);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.mPositiveButtonText);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.mNegativeButtonText);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.mDialogMessage);
        bundle.putInt("PreferenceDialogFragment.layout", this.mDialogLayoutRes);
        BitmapDrawable mDialogIcon = this.mDialogIcon;
        if (mDialogIcon != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", mDialogIcon.getBitmap());
        }
    }
}
