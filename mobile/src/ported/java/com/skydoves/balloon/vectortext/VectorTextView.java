package com.skydoves.balloon.vectortext;

/** VectorTextView.kt */
public final class VectorTextView extends androidx.appcompat.widget.AppCompatTextView {
    public D6.a e;

    public VectorTextView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a(context, attributeSet);
    }

    public final void a(android.content.Context context, android.util.AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        int[] array = z6.t.P;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        kotlin.jvm.internal.p.f((Object) typedArray, "context.obtainStyledAttr\u2026styleable.VectorTextView)");
        int value = z6.t.V;
        int value2 = typedArray.getResourceId(value, -2147483648);
        Integer integer = z6.i.a(value2);
        int value3 = z6.t.R;
        int value4 = typedArray.getResourceId(value3, -2147483648);
        Integer integer2 = z6.i.a(value4);
        int value5 = z6.t.Q;
        int value6 = typedArray.getResourceId(value5, -2147483648);
        Integer integer3 = z6.i.a(value6);
        int value7 = z6.t.X;
        int value8 = typedArray.getResourceId(value7, -2147483648);
        Integer integer4 = z6.i.a(value8);
        int value9 = z6.t.T;
        int value10 = typedArray.getResourceId(value9, -2147483648);
        Integer integer5 = z6.i.a(value10);
        int value11 = z6.t.W;
        int value12 = typedArray.getResourceId(value11, -2147483648);
        Integer integer6 = z6.i.a(value12);
        int value13 = z6.t.Y;
        int value14 = typedArray.getResourceId(value13, -2147483648);
        Integer integer7 = z6.i.a(value14);
        int value15 = z6.t.S;
        int value16 = typedArray.getResourceId(value15, -2147483648);
        Integer integer8 = z6.i.a(value16);
        int value17 = z6.t.U;
        int value18 = typedArray.getResourceId(value17, -2147483648);
        Integer integer9 = z6.i.a(value18);
        D6.a item = new D6.a(integer, integer2, integer3, integer4, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, false, (Integer) null, (Integer) null, (Integer) null, integer5, integer6, integer7, integer8, integer9, 4080, (kotlin.jvm.internal.h) null);
        this.setDrawableTextViewParams(item);
        typedArray.recycle();
    }

    public final void b(boolean flag) {
        D6.a item = this.e;
        if (item == null) {
            return;
        }
        item.z(flag);
        B6.d.a((android.widget.TextView) this, item);
    }

    public final D6.a getDrawableTextViewParams() {
        return this.e;
    }

    public final void setDrawableTextViewParams(D6.a item) {
        if (item == null) {
            this.e = null;
            return;
        }
        B6.d.a((android.widget.TextView) this, item);
        e7.E item2 = e7.E.a;
        this.e = item;
    }
}
