package K;

/** IconsProvider.kt */
public final class a$d$b extends kotlin.jvm.internal.r implements t7.a {
    public final K.a e;
    public final String i;

    public a$d$b(K.a item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final E5.b a() {
        K.a item = this.e;
        String text = this.i;
        k5.e item2 = K.a.a(item, text);
        return new E5.b((android.graphics.drawable.Drawable) item2);
    }

    public Object invoke() {
        E5.b item = this.a();
        return item;
    }
}
