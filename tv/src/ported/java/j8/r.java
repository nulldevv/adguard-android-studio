package j8;

/** ParagraphParser.java */
public class r extends o8.a {
    public final m8.t a;
    public j8.o b;

    public r() {
        super();
        m8.t item = new m8.t();
        this.a = item;
        j8.o item2 = new j8.o();
        this.b = item2;
    }

    public void b() {
        j8.o item = this.b;
        CharSequence charSequence = item.d();
        int value = charSequence.length();
        if (value != 0) {
            return;
        }
        m8.t item2 = this.a;
        ((m8.r) item2).l();
    }

    public void c(n8.a item) {
        j8.o item2 = this.b;
        CharSequence charSequence = item2.d();
        int value = charSequence.length();
        if (value <= 0) {
            return;
        }
        String text = charSequence.toString();
        m8.t item3 = this.a;
        item.a(text, (m8.r) item3);
    }

    public o8.c d(o8.h item) {
        boolean flag = item.a();
        if (flag) {
            return o8.c.d();
        }
        int value = item.f();
        return o8.c.b(value);
    }

    public boolean e() {
        return true;
    }

    public m8.a g() {
        m8.t item = this.a;
        return item;
    }

    public void h(CharSequence charSequence) {
        j8.o item = this.b;
        item.f(charSequence);
    }

    public CharSequence i() {
        j8.o item = this.b;
        return item.d();
    }

    public java.util.List j() {
        j8.o item = this.b;
        return item.c();
    }
}
