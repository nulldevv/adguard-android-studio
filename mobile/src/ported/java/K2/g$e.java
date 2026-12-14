package K2;

/** TabAssistant.kt */
public final class g$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final K2.g e;

    public g$e(K2.g item) {
        super(2);
        this.e = item;
    }

    public final void a(String text, android.graphics.Bitmap bitmap) {
        K2.g item = this.e;
        m3.L item2 = ((K2.d) item).g();
        K2.g item3 = this.e;
        K2.g$e$a item4 = new K2.g$e$a(item3, bitmap, text);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        android.graphics.Bitmap bitmap = (android.graphics.Bitmap) object2;
        this.a(text, bitmap);
        e7.E item = e7.E.a;
        return item;
    }
}
