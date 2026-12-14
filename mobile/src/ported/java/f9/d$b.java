package f9;

/** Parser.java */
public class d$b {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.List c;
    public java.util.Set d;
    public f9.c e;

    public d$b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.b = arrayList2;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        this.c = arrayList3;
        java.util.Set set = b9.h.t();
        this.d = set;
    }

    public static java.util.List a(f9.d$b item) {
        return item.a;
    }

    public static java.util.Set b(f9.d$b item) {
        return item.d;
    }

    public static f9.c c(f9.d$b item) {
        return item.g();
    }

    public static java.util.List d(f9.d$b item) {
        return item.c;
    }

    public static java.util.List e(f9.d$b item) {
        return item.b;
    }

    public f9.d f() {
        return new f9.d(this, (f9.d$a) null);
    }

    public final f9.c g() {
        f9.c item = this.e;
        if (item == null) {
            f9.d$b$a item2 = new f9.d$b$a(this);
            return item2;
        }
        return item;
    }
}
