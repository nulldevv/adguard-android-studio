package c4;

/** QRCodeGenerator.kt */
public final class g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final android.widget.ImageView i;
    public final int j;
    public final int k;
    public final int l;

    public g$a(String text, android.widget.ImageView imageView, int value, int value2, int value3) {
        super(1);
        this.e = text;
        this.i = imageView;
        this.j = value;
        this.k = value2;
        this.l = value3;
    }

    public final void a(android.widget.ImageView it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        c4.g item = c4.g.a;
        String text = this.e;
        android.widget.ImageView imageView = this.i;
        int value = ((android.view.View) imageView).getHeight();
        android.widget.ImageView imageView2 = this.i;
        int value2 = ((android.view.View) imageView2).getWidth();
        int value3 = this.j;
        int value4 = this.k;
        int value5 = this.l;
        android.graphics.Bitmap bitmap = item.a(text, value, value2, value3, value4, value5);
        it.setImageBitmap(bitmap);
    }

    public Object invoke(Object object) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        this.a(imageView);
        m6.E item = m6.E.a;
        return item;
    }
}
