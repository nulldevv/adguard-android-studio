package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$c extends N4.v {
    public final android.graphics.drawable.Drawable g;
    public final String h;
    public final f2.l i;

    public l$c(f2.l item, android.graphics.drawable.Drawable drawable, String url) {
        super((t7.o) new f2.l$c$a(url, drawable, item), (t7.a) null, (kotlin.jvm.functions.Function1) f2.l$c$b.e, (kotlin.jvm.functions.Function1) new f2.l$c$c(drawable, url), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.i = item;
        this.g = drawable;
        this.h = url;
    }

    public final android.graphics.drawable.Drawable i() {
        return this.g;
    }

    public final String j() {
        return this.h;
    }
}
