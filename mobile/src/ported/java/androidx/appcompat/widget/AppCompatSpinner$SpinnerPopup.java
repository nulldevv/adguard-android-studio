package androidx.appcompat.widget;

/** AppCompatSpinner.java */
interface AppCompatSpinner$SpinnerPopup {
    void dismiss();

    android.graphics.drawable.Drawable getBackground();

    CharSequence getHintText();

    int getHorizontalOffset();

    int getHorizontalOriginalOffset();

    int getVerticalOffset();

    boolean isShowing();

    void setAdapter(android.widget.ListAdapter listAdapter);

    void setBackgroundDrawable(android.graphics.drawable.Drawable drawable);

    void setHorizontalOffset(int value);

    void setHorizontalOriginalOffset(int value);

    void setPromptText(CharSequence charSequence);

    void setVerticalOffset(int value);

    void show(int value, int value2);
}
