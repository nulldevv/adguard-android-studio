package com.google.android.material.datepicker;

/** CalendarItemStyle.java */
final class CalendarItemStyle {
    private final android.content.res.ColorStateList backgroundColor;
    private final android.graphics.Rect insets;
    private final com.google.android.material.shape.ShapeAppearanceModel itemShape;
    private final android.content.res.ColorStateList strokeColor;
    private final int strokeWidth;
    private final android.content.res.ColorStateList textColor;

    private CalendarItemStyle(android.content.res.ColorStateList colorStateList, android.content.res.ColorStateList colorStateList2, android.content.res.ColorStateList colorStateList3, int value, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, android.graphics.Rect rect) {
        int value2 = rect.left;
        androidx.core.util.Preconditions.checkArgumentNonnegative(value2);
        int value3 = rect.top;
        androidx.core.util.Preconditions.checkArgumentNonnegative(value3);
        int value4 = rect.right;
        androidx.core.util.Preconditions.checkArgumentNonnegative(value4);
        int value5 = rect.bottom;
        androidx.core.util.Preconditions.checkArgumentNonnegative(value5);
        this.insets = rect;
        this.textColor = colorStateList2;
        this.backgroundColor = colorStateList;
        this.strokeColor = colorStateList3;
        this.strokeWidth = value;
        this.itemShape = shapeAppearanceModel;
    }

    public static com.google.android.material.datepicker.CalendarItemStyle create(android.content.Context context, int value) {
        if (value == 0) {
            androidx.core.util.Preconditions.checkArgument(false, (Object) "Cannot create a CalendarItemStyle with a styleResId of 0");
            int[] array = com.google.android.material.R.styleable.MaterialCalendarItem;
            android.content.res.TypedArray typedArray = context.obtainStyledAttributes(value, array);
            int value2 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetLeft;
            int value3 = typedArray.getDimensionPixelOffset(value2, 0);
            int value4 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetTop;
            int value5 = typedArray.getDimensionPixelOffset(value4, 0);
            int value6 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetRight;
            int value7 = typedArray.getDimensionPixelOffset(value6, 0);
            int value8 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetBottom;
            int value9 = typedArray.getDimensionPixelOffset(value8, 0);
            android.graphics.Rect rect = new android.graphics.Rect(value3, value5, value7, value9);
            int value10 = com.google.android.material.R.styleable.MaterialCalendarItem_itemFillColor;
            android.content.res.ColorStateList colorStateList = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray, value10);
            int value11 = com.google.android.material.R.styleable.MaterialCalendarItem_itemTextColor;
            android.content.res.ColorStateList colorStateList2 = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray, value11);
            int value12 = com.google.android.material.R.styleable.MaterialCalendarItem_itemStrokeColor;
            android.content.res.ColorStateList colorStateList3 = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray, value12);
            int value13 = com.google.android.material.R.styleable.MaterialCalendarItem_itemStrokeWidth;
            int value14 = typedArray.getDimensionPixelSize(value13, 0);
            int value15 = com.google.android.material.R.styleable.MaterialCalendarItem_itemShapeAppearance;
            int value16 = typedArray.getResourceId(value15, 0);
            int value17 = com.google.android.material.R.styleable.MaterialCalendarItem_itemShapeAppearanceOverlay;
            int value18 = typedArray.getResourceId(value17, 0);
            com.google.android.material.shape.ShapeAppearanceModel$Builder builder = com.google.android.material.shape.ShapeAppearanceModel.builder(context, value16, value18);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = builder.build();
            typedArray.recycle();
            com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle = new com.google.android.material.datepicker.CalendarItemStyle(colorStateList, colorStateList2, colorStateList3, value14, shapeAppearanceModel, rect);
            return calendarItemStyle;
        }
        androidx.core.util.Preconditions.checkArgument(true, (Object) "Cannot create a CalendarItemStyle with a styleResId of 0");
        int[] array2 = com.google.android.material.R.styleable.MaterialCalendarItem;
        android.content.res.TypedArray typedArray2 = context.obtainStyledAttributes(value, array2);
        int value19 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetLeft;
        int value20 = typedArray2.getDimensionPixelOffset(value19, 0);
        int value21 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetTop;
        int value22 = typedArray2.getDimensionPixelOffset(value21, 0);
        int value23 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetRight;
        int value24 = typedArray2.getDimensionPixelOffset(value23, 0);
        int value25 = com.google.android.material.R.styleable.MaterialCalendarItem_android_insetBottom;
        int value26 = typedArray2.getDimensionPixelOffset(value25, 0);
        android.graphics.Rect rect2 = new android.graphics.Rect(value20, value22, value24, value26);
        int value27 = com.google.android.material.R.styleable.MaterialCalendarItem_itemFillColor;
        android.content.res.ColorStateList colorStateList4 = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray2, value27);
        int value28 = com.google.android.material.R.styleable.MaterialCalendarItem_itemTextColor;
        android.content.res.ColorStateList colorStateList5 = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray2, value28);
        int value29 = com.google.android.material.R.styleable.MaterialCalendarItem_itemStrokeColor;
        android.content.res.ColorStateList colorStateList6 = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray2, value29);
        int value30 = com.google.android.material.R.styleable.MaterialCalendarItem_itemStrokeWidth;
        int value31 = typedArray2.getDimensionPixelSize(value30, 0);
        int value32 = com.google.android.material.R.styleable.MaterialCalendarItem_itemShapeAppearance;
        int value33 = typedArray2.getResourceId(value32, 0);
        int value34 = com.google.android.material.R.styleable.MaterialCalendarItem_itemShapeAppearanceOverlay;
        int value35 = typedArray2.getResourceId(value34, 0);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder2 = com.google.android.material.shape.ShapeAppearanceModel.builder(context, value33, value35);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = builder2.build();
        typedArray2.recycle();
        com.google.android.material.datepicker.CalendarItemStyle calendarItemStyle2 = new com.google.android.material.datepicker.CalendarItemStyle(colorStateList4, colorStateList5, colorStateList6, value31, shapeAppearanceModel2, rect2);
        return calendarItemStyle2;
    }

    public int getBottomInset() {
        android.graphics.Rect rect = this.insets;
        return rect.bottom;
    }

    public int getLeftInset() {
        android.graphics.Rect rect = this.insets;
        return rect.left;
    }

    public int getRightInset() {
        android.graphics.Rect rect = this.insets;
        return rect.right;
    }

    public int getTopInset() {
        android.graphics.Rect rect = this.insets;
        return rect.top;
    }

    public void styleItem(android.widget.TextView textView) {
        this.styleItem(textView, (android.content.res.ColorStateList) null);
    }

    public void styleItem(android.widget.TextView textView, android.content.res.ColorStateList colorStateList) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = new com.google.android.material.shape.MaterialShapeDrawable();
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = new com.google.android.material.shape.MaterialShapeDrawable();
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = this.itemShape;
        materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.itemShape;
        materialShapeDrawable2.setShapeAppearanceModel(shapeAppearanceModel2);
        if (colorStateList == null) {
            android.content.res.ColorStateList colorStateList2 = this.backgroundColor;
            materialShapeDrawable.setFillColor(colorStateList2);
            int value = this.strokeWidth;
            float value2 = (float) value;
            android.content.res.ColorStateList colorStateList3 = this.strokeColor;
            materialShapeDrawable.setStroke(value2, colorStateList3);
            android.content.res.ColorStateList colorStateList4 = this.textColor;
            textView.setTextColor(colorStateList4);
            android.content.res.ColorStateList colorStateList5 = this.textColor;
            android.content.res.ColorStateList colorStateList6 = colorStateList5.withAlpha(30);
            android.graphics.drawable.RippleDrawable rippleDrawable = new android.graphics.drawable.RippleDrawable(colorStateList6, (android.graphics.drawable.Drawable) materialShapeDrawable, (android.graphics.drawable.Drawable) materialShapeDrawable2);
            android.graphics.Rect rect = this.insets;
            int value3 = rect.left;
            int value4 = rect.top;
            int value5 = rect.right;
            int value6 = rect.bottom;
            android.graphics.drawable.InsetDrawable insetDrawable = new android.graphics.drawable.InsetDrawable((android.graphics.drawable.Drawable) rippleDrawable, value3, value4, value5, value6);
            androidx.core.view.ViewCompat.setBackground((android.view.View) textView, (android.graphics.drawable.Drawable) insetDrawable);
            return;
        }
        materialShapeDrawable.setFillColor(colorStateList);
        int value7 = this.strokeWidth;
        float value8 = (float) value7;
        android.content.res.ColorStateList colorStateList7 = this.strokeColor;
        materialShapeDrawable.setStroke(value8, colorStateList7);
        android.content.res.ColorStateList colorStateList8 = this.textColor;
        textView.setTextColor(colorStateList8);
        android.content.res.ColorStateList colorStateList9 = this.textColor;
        android.content.res.ColorStateList colorStateList10 = colorStateList9.withAlpha(30);
        android.graphics.drawable.RippleDrawable rippleDrawable2 = new android.graphics.drawable.RippleDrawable(colorStateList10, (android.graphics.drawable.Drawable) materialShapeDrawable, (android.graphics.drawable.Drawable) materialShapeDrawable2);
        android.graphics.Rect rect2 = this.insets;
        int value9 = rect2.left;
        int value10 = rect2.top;
        int value11 = rect2.right;
        int value12 = rect2.bottom;
        android.graphics.drawable.InsetDrawable insetDrawable2 = new android.graphics.drawable.InsetDrawable((android.graphics.drawable.Drawable) rippleDrawable2, value9, value10, value11, value12);
        androidx.core.view.ViewCompat.setBackground((android.view.View) textView, (android.graphics.drawable.Drawable) insetDrawable2);
    }
}
