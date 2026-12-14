package P4;

/** GradientFill.java */
public class e implements P4.c {
    public final P4.g a;
    public final android.graphics.Path.FillType b;
    public final O4.c c;
    public final O4.d d;
    public final O4.f e;
    public final O4.f f;
    public final String g;
    public final O4.b h;
    public final O4.b i;
    public final boolean j;

    public e(String text, P4.g item, android.graphics.Path.FillType fillType, O4.c item2, O4.d item3, O4.f item4, O4.f item5, O4.b item6, O4.b item7, boolean flag) {
        this.a = item;
        this.b = fillType;
        this.c = item2;
        this.d = item3;
        this.e = item4;
        this.f = item5;
        this.g = text;
        this.h = item6;
        this.i = item7;
        this.j = flag;
    }

    public K4.c a(com.airbnb.lottie.D item, Q4.b item2) {
        K4.h item3 = new K4.h(item, item2, this);
        return item3;
    }

    public O4.f b() {
        return this.f;
    }

    public android.graphics.Path.FillType c() {
        return this.b;
    }

    public O4.c d() {
        return this.c;
    }

    public P4.g e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public O4.d g() {
        return this.d;
    }

    public O4.f h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
