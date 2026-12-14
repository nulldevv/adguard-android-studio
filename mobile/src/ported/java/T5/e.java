package T5;

/** GradientFill.java */
public class e implements T5.c {
    public final T5.g a;
    public final android.graphics.Path.FillType b;
    public final S5.c c;
    public final S5.d d;
    public final S5.f e;
    public final S5.f f;
    public final String g;
    public final S5.b h;
    public final S5.b i;
    public final boolean j;

    public e(String text, T5.g item, android.graphics.Path.FillType fillType, S5.c item2, S5.d item3, S5.f item4, S5.f item5, S5.b item6, S5.b item7, boolean flag) {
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

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        O5.h item3 = new O5.h(item, item2, this);
        return item3;
    }

    public S5.f b() {
        return this.f;
    }

    public android.graphics.Path.FillType c() {
        return this.b;
    }

    public S5.c d() {
        return this.c;
    }

    public T5.g e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public S5.d g() {
        return this.d;
    }

    public S5.f h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
