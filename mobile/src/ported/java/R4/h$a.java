package R4;

/** SwipeContent.kt */
public final class h$a implements R4.h {
    public final android.graphics.drawable.Drawable a;

    public h$a(android.graphics.drawable.Drawable drawable) {
        this.a = drawable;
    }

    public void a(android.graphics.Canvas canvas, android.graphics.Rect bounds, boolean flag, R4.i drawContext) {
        kotlin.jvm.internal.p.g((Object) canvas, "canvas");
        kotlin.jvm.internal.p.g((Object) bounds, "bounds");
        kotlin.jvm.internal.p.g((Object) drawContext, "drawContext");
        android.graphics.drawable.Drawable drawable = this.a;
        if (drawable != null) {
            int value = bounds.top;
            float value2 = drawContext.c();
            int value3 = (int) value2;
            int value4 = (value + value3);
            int value5 = bounds.bottom;
            float value6 = drawContext.a();
            int value7 = (int) value6;
            int value8 = (value5 - value7);
            int value9 = (value8 - value4);
            float value10 = drawContext.b();
            int value11 = (int) value10;
            int value12 = drawable.getIntrinsicHeight();
            int value13 = (value9 - value12);
            int value14 = (value13 / 2);
            int value15 = (value4 + value14);
            int value16 = drawable.getIntrinsicHeight();
            int value17 = (value16 + value15);
            if (!flag) {
                int value18 = bounds.left;
                int value19 = (value18 + value11);
                if (!flag) {
                    int value20 = bounds.left;
                    int value21 = (value20 + value11);
                    int value22 = drawable.getIntrinsicWidth();
                    int value23 = (value21 + value22);
                    drawable.setBounds(value19, value15, value23, value17);
                    drawable.draw(canvas);
                    return;
                }
                int value24 = bounds.right;
                int value25 = (value24 - value11);
                drawable.setBounds(value19, value15, value25, value17);
                drawable.draw(canvas);
                return;
            }
            int value26 = bounds.right;
            int value27 = (value26 - value11);
            int value28 = drawable.getIntrinsicWidth();
            int value29 = (value27 - value28);
            if (!flag) {
                int value30 = bounds.left;
                int value31 = (value30 + value11);
                int value32 = drawable.getIntrinsicWidth();
                int value33 = (value31 + value32);
                drawable.setBounds(value29, value15, value33, value17);
                drawable.draw(canvas);
                return;
            }
            int value34 = bounds.right;
            int value35 = (value34 - value11);
            drawable.setBounds(value29, value15, value35, value17);
            drawable.draw(canvas);
            return;
        }
    }

    public R4.h b() {
        android.graphics.drawable.Drawable drawable = this.a;
        if (drawable == null) {
            R4.h$a item = this.c((android.graphics.drawable.Drawable) null);
            return item;
        }
        android.graphics.drawable.Drawable drawable2 = com.adguard.mobile.multikit.common.ui.extension.g.a(drawable);
        R4.h$a item2 = this.c(drawable2);
        return item2;
    }

    public final R4.h$a c(android.graphics.drawable.Drawable drawable) {
        return new R4.h$a(drawable);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R4.h$a;
            if (flag) {
                R4.h$a item = (R4.h$a) object;
                android.graphics.drawable.Drawable drawable = this.a;
                android.graphics.drawable.Drawable drawable2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) drawable, (Object) drawable2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.graphics.drawable.Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.hashCode();
        }
        return 0;
    }

    public String toString() {
        android.graphics.drawable.Drawable drawable = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(icon=");
        stringBuilder.append((Object) drawable);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
