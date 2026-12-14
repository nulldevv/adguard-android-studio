package com.google.android.material.tabs;

/** TabItem.java */
public class TabItem extends android.view.View {
    public final int customLayout;
    public final android.graphics.drawable.Drawable icon;
    public final CharSequence text;

    public TabItem(android.content.Context context) {
        this(context, (android.util.AttributeSet) null);
    }

    public TabItem(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] array = com.google.android.material.R.styleable.TabItem;
        androidx.appcompat.widget.TintTypedArray tintTypedArray = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(context, attributeSet, array);
        int value = com.google.android.material.R.styleable.TabItem_android_text;
        CharSequence charSequence = tintTypedArray.getText(value);
        this.text = charSequence;
        int value2 = com.google.android.material.R.styleable.TabItem_android_icon;
        android.graphics.drawable.Drawable drawable = tintTypedArray.getDrawable(value2);
        this.icon = drawable;
        int value3 = com.google.android.material.R.styleable.TabItem_android_layout;
        int value4 = tintTypedArray.getResourceId(value3, 0);
        this.customLayout = value4;
        tintTypedArray.recycle();
    }
}
