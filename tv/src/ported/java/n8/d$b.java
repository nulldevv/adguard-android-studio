package n8;

/** Parser.java */
public class d$b {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.List c;
    public java.util.Set d;
    public n8.c e;

    public d$b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.b = arrayList2;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        this.c = arrayList3;
        java.util.Set set = j8.h.t();
        this.d = set;
    }

    public static java.util.List a(n8.d$b item) {
        return item.a;
    }

    public static java.util.Set b(n8.d$b item) {
        return item.d;
    }

    public static n8.c c(n8.d$b item) {
        return item.g();
    }

    public static java.util.List d(n8.d$b item) {
        return item.c;
    }

    public static java.util.List e(n8.d$b item) {
        return item.b;
    }

    public n8.d f() {
        return new n8.d(this, (n8.d$a) null);
    }

    public final n8.c g() {
        n8.c item = this.e;
        if (item == null) {
            n8.d$b$a item2 = new n8.d$b$a(this);
            return item2;
        }
        return item;
    }
}
