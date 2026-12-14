package K2;

/** TabAssistant.kt */
public final class g$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final K2.g e;
    public final android.graphics.Bitmap i;
    public final String j;

    public g$e$a(K2.g item, android.graphics.Bitmap bitmap, String text) {
        super(0);
        this.e = item;
        this.i = bitmap;
        this.j = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        K2.g item = this.e;
        s1.d item2 = K2.g.y(item);
        android.graphics.Bitmap bitmap = this.i;
        if (bitmap == null) {
            item2.m((android.graphics.drawable.Drawable) null);
            K2.g item3 = this.e;
            String text = this.j;
            K2.g.z(item3, text);
            return;
        }
        K2.g item4 = this.e;
        android.content.Context context = K2.g.t(item4);
        android.content.res.Resources resources = context.getResources();
        kotlin.jvm.internal.p.f((Object) resources, "getResources(...)");
        android.graphics.drawable.BitmapDrawable bitmapDrawable = new android.graphics.drawable.BitmapDrawable(resources, bitmap);
        item2.m((android.graphics.drawable.Drawable) bitmapDrawable);
        K2.g item5 = this.e;
        String text2 = this.j;
        K2.g.z(item5, text2);
    }
}
