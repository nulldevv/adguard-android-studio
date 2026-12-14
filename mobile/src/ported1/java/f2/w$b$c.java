package f2;

/** OpenedTabsFragment.kt */
public final class w$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final android.graphics.drawable.Drawable j;

    public w$b$c(String text, String text2, android.graphics.drawable.Drawable drawable) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = drawable;
    }

    public final Boolean a(f2.w$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.k();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.l();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        android.graphics.drawable.Drawable drawable = this.j;
        android.graphics.drawable.Drawable drawable2 = it.i();
        boolean flag3 = kotlin.jvm.internal.p.b((Object) drawable, (Object) drawable2);
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        f2.w$b item = (f2.w$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
