package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;
    public final String i;

    public l$c$c(android.graphics.drawable.Drawable drawable, String text) {
        super(1);
        this.e = drawable;
        this.i = text;
    }

    public final Boolean a(f2.l$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.graphics.drawable.Drawable drawable = it.i();
        android.graphics.drawable.Drawable drawable2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) drawable, (Object) drawable2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text = it.j();
        String text2 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        f2.l$c item = (f2.l$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
