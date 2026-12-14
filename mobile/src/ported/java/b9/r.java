package b9;

/** ParagraphParser.java */
public class r extends g9.a {
    public final e9.t a;
    public b9.o b;

    public r() {
        super();
        e9.t item = new e9.t();
        this.a = item;
        b9.o item2 = new b9.o();
        this.b = item2;
    }

    public void a(f9.a item) {
        b9.o item2 = this.b;
        CharSequence charSequence = item2.d();
        int value = charSequence.length();
        if (value <= 0) {
            return;
        }
        String text = charSequence.toString();
        e9.t item3 = this.a;
        item.a(text, (e9.r) item3);
    }

    public void d() {
        b9.o item = this.b;
        CharSequence charSequence = item.d();
        int value = charSequence.length();
        if (value != 0) {
            return;
        }
        e9.t item2 = this.a;
        ((e9.r) item2).l();
    }

    public g9.c e(g9.h item) {
        boolean flag = item.a();
        if (flag) {
            return g9.c.d();
        }
        int value = item.f();
        return g9.c.b(value);
    }

    public boolean f() {
        return true;
    }

    public e9.a g() {
        e9.t item = this.a;
        return item;
    }

    public void h(CharSequence charSequence) {
        b9.o item = this.b;
        item.f(charSequence);
    }

    public CharSequence i() {
        b9.o item = this.b;
        return item.d();
    }

    public java.util.List j() {
        b9.o item = this.b;
        return item.c();
    }
}
