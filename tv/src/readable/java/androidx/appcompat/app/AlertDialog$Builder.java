package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.AdapterView.OnItemSelectedListener;
import androidx.appcompat.app.AlertController$AlertParams;

/** AlertDialog.java */
public class AlertDialog$Builder {
    private final AlertController$AlertParams P;
    private final int mTheme;

    public AlertDialog$Builder(Context context) {
        this(context, AlertDialog.resolveDialogTheme(context, 0));
    }

    public AlertDialog$Builder(Context context, int mTheme) {
        this.P = new AlertController$AlertParams(new ContextThemeWrapper(context, AlertDialog.resolveDialogTheme(context, mTheme)));
        this.mTheme = mTheme;
    }

    public AlertDialog create() {
        AlertDialog alertDialog = new AlertDialog(this.P.mContext, this.mTheme);
        this.P.apply(alertDialog.mAlert);
        alertDialog.setCancelable(this.P.mCancelable);
        if (this.P.mCancelable) {
            alertDialog.setCanceledOnTouchOutside(true);
        }

        alertDialog.setOnCancelListener(this.P.mOnCancelListener);
        alertDialog.setOnDismissListener(this.P.mOnDismissListener);
        OnKeyListener onKeyListener = this.P.mOnKeyListener;
        if (onKeyListener != null) {
            alertDialog.setOnKeyListener(onKeyListener);
        }

        return alertDialog;
    }

    public Context getContext() {
        return this.P.mContext;
    }

    public AlertDialog$Builder setAdapter(ListAdapter listAdapter, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mAdapter = listAdapter;
        alertParams.mOnClickListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setCancelable(boolean flag) {
        this.P.mCancelable = flag;
        return this;
    }

    public AlertDialog$Builder setCursor(Cursor cursor, OnClickListener onClickListener, String text) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mCursor = cursor;
        alertParams.mLabelColumn = text;
        alertParams.mOnClickListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setCustomTitle(View view) {
        this.P.mCustomTitleView = view;
        return this;
    }

    public AlertDialog$Builder setIcon(int number) {
        this.P.mIconId = number;
        return this;
    }

    public AlertDialog$Builder setIcon(Drawable drawable) {
        this.P.mIcon = drawable;
        return this;
    }

    public AlertDialog$Builder setIconAttribute(int number) {
        TypedValue typedValue = new TypedValue();
        this.P.mContext.getTheme().resolveAttribute(number, typedValue, true);
        this.P.mIconId = typedValue.resourceId;
        return this;
    }

    public AlertDialog$Builder setInverseBackgroundForced(boolean flag) {
        this.P.mForceInverseBackground = flag;
        return this;
    }

    public AlertDialog$Builder setItems(int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = alertParams.mContext.getResources().getTextArray(number);
        this.P.mOnClickListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setItems(CharSequence[] values, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = values;
        alertParams.mOnClickListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setMessage(int number) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mMessage = alertParams.mContext.getText(number);
        return this;
    }

    public AlertDialog$Builder setMessage(CharSequence charSequence) {
        this.P.mMessage = charSequence;
        return this;
    }

    public AlertDialog$Builder setMultiChoiceItems(int number, boolean[] values, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = alertParams.mContext.getResources().getTextArray(number);
        alertParams = this.P;
        alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
        alertParams.mCheckedItems = values;
        alertParams.mIsMultiChoice = true;
        return this;
    }

    public AlertDialog$Builder setMultiChoiceItems(Cursor cursor, String text, String text2, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mCursor = cursor;
        alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
        alertParams.mIsCheckedColumn = text;
        alertParams.mLabelColumn = text2;
        alertParams.mIsMultiChoice = true;
        return this;
    }

    public AlertDialog$Builder setMultiChoiceItems(CharSequence[] values, boolean[] values2, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = values;
        alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
        alertParams.mCheckedItems = values2;
        alertParams.mIsMultiChoice = true;
        return this;
    }

    public AlertDialog$Builder setNegativeButton(int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mNegativeButtonText = alertParams.mContext.getText(number);
        this.P.mNegativeButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setNegativeButton(CharSequence charSequence, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mNegativeButtonText = charSequence;
        alertParams.mNegativeButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setNegativeButtonIcon(Drawable drawable) {
        this.P.mNegativeButtonIcon = drawable;
        return this;
    }

    public AlertDialog$Builder setNeutralButton(int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mNeutralButtonText = alertParams.mContext.getText(number);
        this.P.mNeutralButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setNeutralButton(CharSequence charSequence, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mNeutralButtonText = charSequence;
        alertParams.mNeutralButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setNeutralButtonIcon(Drawable drawable) {
        this.P.mNeutralButtonIcon = drawable;
        return this;
    }

    public AlertDialog$Builder setOnCancelListener(OnCancelListener onCancelListener) {
        this.P.mOnCancelListener = onCancelListener;
        return this;
    }

    public AlertDialog$Builder setOnDismissListener(OnDismissListener onDismissListener) {
        this.P.mOnDismissListener = onDismissListener;
        return this;
    }

    public AlertDialog$Builder setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        this.P.mOnItemSelectedListener = onItemSelectedListener;
        return this;
    }

    public AlertDialog$Builder setOnKeyListener(OnKeyListener onKeyListener) {
        this.P.mOnKeyListener = onKeyListener;
        return this;
    }

    public AlertDialog$Builder setPositiveButton(int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mPositiveButtonText = alertParams.mContext.getText(number);
        this.P.mPositiveButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setPositiveButton(CharSequence charSequence, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mPositiveButtonText = charSequence;
        alertParams.mPositiveButtonListener = onClickListener;
        return this;
    }

    public AlertDialog$Builder setPositiveButtonIcon(Drawable drawable) {
        this.P.mPositiveButtonIcon = drawable;
        return this;
    }

    public AlertDialog$Builder setRecycleOnMeasureEnabled(boolean flag) {
        this.P.mRecycleOnMeasure = flag;
        return this;
    }

    public AlertDialog$Builder setSingleChoiceItems(int number, int number2, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = alertParams.mContext.getResources().getTextArray(number);
        alertParams = this.P;
        alertParams.mOnClickListener = onClickListener;
        alertParams.mCheckedItem = number2;
        alertParams.mIsSingleChoice = true;
        return this;
    }

    public AlertDialog$Builder setSingleChoiceItems(Cursor cursor, int number, String text, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mCursor = cursor;
        alertParams.mOnClickListener = onClickListener;
        alertParams.mCheckedItem = number;
        alertParams.mLabelColumn = text;
        alertParams.mIsSingleChoice = true;
        return this;
    }

    public AlertDialog$Builder setSingleChoiceItems(ListAdapter listAdapter, int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mAdapter = listAdapter;
        alertParams.mOnClickListener = onClickListener;
        alertParams.mCheckedItem = number;
        alertParams.mIsSingleChoice = true;
        return this;
    }

    public AlertDialog$Builder setSingleChoiceItems(CharSequence[] values, int number, OnClickListener onClickListener) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mItems = values;
        alertParams.mOnClickListener = onClickListener;
        alertParams.mCheckedItem = number;
        alertParams.mIsSingleChoice = true;
        return this;
    }

    public AlertDialog$Builder setTitle(int number) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mTitle = alertParams.mContext.getText(number);
        return this;
    }

    public AlertDialog$Builder setTitle(CharSequence charSequence) {
        this.P.mTitle = charSequence;
        return this;
    }

    public AlertDialog$Builder setView(int number) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mView = null;
        alertParams.mViewLayoutResId = number;
        alertParams.mViewSpacingSpecified = false;
        return this;
    }

    public AlertDialog$Builder setView(View view) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mView = view;
        alertParams.mViewLayoutResId = 0;
        alertParams.mViewSpacingSpecified = false;
        return this;
    }

    public AlertDialog$Builder setView(View view, int number, int number2, int number3, int number4) {
        AlertController$AlertParams alertParams = this.P;
        alertParams.mView = view;
        alertParams.mViewLayoutResId = 0;
        alertParams.mViewSpacingSpecified = true;
        alertParams.mViewSpacingLeft = number;
        alertParams.mViewSpacingTop = number2;
        alertParams.mViewSpacingRight = number3;
        alertParams.mViewSpacingBottom = number4;
        return this;
    }

    public AlertDialog show() {
        AlertDialog alertDialog = this.create();
        alertDialog.show();
        return alertDialog;
    }
}
