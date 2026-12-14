package E5;

/** Icon.android.kt */
public final class b {
    public final android.graphics.drawable.Drawable a;

    public b(android.graphics.drawable.Drawable drawable) {
        kotlin.jvm.internal.p.g((Object) drawable, "drawable");
        this.a = drawable;
    }

    public final android.graphics.drawable.Drawable a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof E5.b;
            if (flag) {
                E5.b item = (E5.b) object;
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
        return drawable.hashCode();
    }

    public String toString() {
        android.graphics.drawable.Drawable drawable = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(drawable=");
        stringBuilder.append((Object) drawable);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
