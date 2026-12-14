package R4;

/** SwipeBackground.kt */
public final class f {
    public static final R4.f$a e;
    public final android.graphics.drawable.Drawable a;
    public final R4.h b;
    public final boolean c;
    public final android.graphics.Rect d;

    static {
        R4.f$a item = new R4.f$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public f(android.graphics.drawable.Drawable drawable, R4.h item, boolean flag, android.graphics.Rect itemBounds) {
        kotlin.jvm.internal.p.g((Object) itemBounds, "itemBounds");
        this.a = drawable;
        this.b = item;
        this.c = flag;
        this.d = itemBounds;
    }

    public final android.graphics.drawable.Drawable a() {
        return this.a;
    }

    public final R4.h b() {
        return this.b;
    }

    public final android.graphics.Rect c() {
        return this.d;
    }

    public final boolean d() {
        return this.c;
    }
}
