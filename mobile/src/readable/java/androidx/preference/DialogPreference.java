package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.R.attr;
import androidx.preference.R.styleable;

public abstract class DialogPreference extends Preference {
    private Drawable mDialogIcon;
    private int mDialogLayoutResId;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;

    public DialogPreference(Context context) {
        this(context, null);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.getAttr(context, attr.dialogPreferenceStyle, 16842897));
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.DialogPreference, number, number2);
        String string = TypedArrayUtils.getString(typedArray, styleable.DialogPreference_dialogTitle, styleable.DialogPreference_android_dialogTitle);
        this.mDialogTitle = string;
        if (string == null) {
            this.mDialogTitle = this.getTitle();
        }

        this.mDialogMessage = TypedArrayUtils.getString(typedArray, styleable.DialogPreference_dialogMessage, styleable.DialogPreference_android_dialogMessage);
        this.mDialogIcon = TypedArrayUtils.getDrawable(typedArray, styleable.DialogPreference_dialogIcon, styleable.DialogPreference_android_dialogIcon);
        this.mPositiveButtonText = TypedArrayUtils.getString(
            typedArray, styleable.DialogPreference_positiveButtonText, styleable.DialogPreference_android_positiveButtonText
        );
        this.mNegativeButtonText = TypedArrayUtils.getString(
            typedArray, styleable.DialogPreference_negativeButtonText, styleable.DialogPreference_android_negativeButtonText
        );
        this.mDialogLayoutResId = TypedArrayUtils.getResourceId(
            typedArray, styleable.DialogPreference_dialogLayout, styleable.DialogPreference_android_dialogLayout, 0
        );
        typedArray.recycle();
    }

    public Drawable getDialogIcon() {
        return this.mDialogIcon;
    }

    public int getDialogLayoutResource() {
        return this.mDialogLayoutResId;
    }

    public CharSequence getDialogMessage() {
        return this.mDialogMessage;
    }

    public CharSequence getDialogTitle() {
        return this.mDialogTitle;
    }

    public CharSequence getNegativeButtonText() {
        return this.mNegativeButtonText;
    }

    public CharSequence getPositiveButtonText() {
        return this.mPositiveButtonText;
    }

    public void onClick() {
        this.getPreferenceManager().showDialog(this);
    }

    public void setDialogIcon(int number) {
        this.mDialogIcon = AppCompatResources.getDrawable(this.getContext(), number);
    }

    public void setDialogIcon(Drawable mDialogIcon) {
        this.mDialogIcon = mDialogIcon;
    }

    public void setDialogLayoutResource(int mDialogLayoutResId) {
        this.mDialogLayoutResId = mDialogLayoutResId;
    }

    public void setDialogMessage(int number) {
        this.setDialogMessage(this.getContext().getString(number));
    }

    public void setDialogMessage(CharSequence mDialogMessage) {
        this.mDialogMessage = mDialogMessage;
    }

    public void setDialogTitle(int number) {
        this.setDialogTitle(this.getContext().getString(number));
    }

    public void setDialogTitle(CharSequence mDialogTitle) {
        this.mDialogTitle = mDialogTitle;
    }

    public void setNegativeButtonText(int number) {
        this.setNegativeButtonText(this.getContext().getString(number));
    }

    public void setNegativeButtonText(CharSequence mNegativeButtonText) {
        this.mNegativeButtonText = mNegativeButtonText;
    }

    public void setPositiveButtonText(int number) {
        this.setPositiveButtonText(this.getContext().getString(number));
    }

    public void setPositiveButtonText(CharSequence mPositiveButtonText) {
        this.mPositiveButtonText = mPositiveButtonText;
    }
}
