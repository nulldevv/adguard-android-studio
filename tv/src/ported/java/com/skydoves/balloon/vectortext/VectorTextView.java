package com.skydoves.balloon.vectortext;

/** VectorTextView.kt */
public final class VectorTextView extends androidx.appcompat.widget.AppCompatTextView {
    public L5.a e;

    public VectorTextView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.a(context, attributeSet);
    }

    public final void a(android.content.Context context, android.util.AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        int[] array = I5.b.P;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        kotlin.jvm.internal.p.e((Object) typedArray, "context.obtainStyledAttr\u2026styleable.VectorTextView)");
        int value = I5.b.V;
        int value2 = typedArray.getResourceId(value, -2147483648);
        Integer integer = I5.a.a(value2);
        int value3 = I5.b.R;
        int value4 = typedArray.getResourceId(value3, -2147483648);
        Integer integer2 = I5.a.a(value4);
        int value5 = I5.b.Q;
        int value6 = typedArray.getResourceId(value5, -2147483648);
        Integer integer3 = I5.a.a(value6);
        int value7 = I5.b.X;
        int value8 = typedArray.getResourceId(value7, -2147483648);
        Integer integer4 = I5.a.a(value8);
        int value9 = I5.b.T;
        int value10 = typedArray.getResourceId(value9, -2147483648);
        Integer integer5 = I5.a.a(value10);
        int value11 = I5.b.W;
        int value12 = typedArray.getResourceId(value11, -2147483648);
        Integer integer6 = I5.a.a(value12);
        int value13 = I5.b.Y;
        int value14 = typedArray.getResourceId(value13, -2147483648);
        Integer integer7 = I5.a.a(value14);
        int value15 = I5.b.S;
        int value16 = typedArray.getResourceId(value15, -2147483648);
        Integer integer8 = I5.a.a(value16);
        int value17 = I5.b.U;
        int value18 = typedArray.getResourceId(value17, -2147483648);
        Integer integer9 = I5.a.a(value18);
        L5.a item = new L5.a(integer, integer2, integer3, integer4, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, false, (Integer) null, (Integer) null, (Integer) null, integer5, integer6, integer7, integer8, integer9, 4080, (kotlin.jvm.internal.h) null);
        this.setDrawableTextViewParams(item);
        typedArray.recycle();
    }

    public final L5.a getDrawableTextViewParams() {
        return this.e;
    }

    public final void setDrawableTextViewParams(L5.a item) {
        if (item == null) {
            this.e = null;
            return;
        }
        J5.c.a((android.widget.TextView) this, item);
        m6.E item2 = m6.E.a;
        this.e = item;
    }
}
