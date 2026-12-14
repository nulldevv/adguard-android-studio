package K;

/** IconsProvider.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final K.a e;
    public final String i;

    public a$b(K.a item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final E5.b a() {
        K.a item = this.e;
        String text = this.i;
        android.graphics.drawable.Drawable drawable = K.a.d(item, text);
        if (drawable == null) {
            return null;
        }
        E5.b item2 = new E5.b(drawable);
        return item2;
    }

    public Object invoke() {
        E5.b item = this.a();
        return item;
    }
}
