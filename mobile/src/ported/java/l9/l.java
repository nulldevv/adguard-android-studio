package l9;

/** LeafNode.java */
public abstract class l extends l9.m {
    public static final java.util.List k;
    public Object j;

    static {
        java.util.List list = java.util.Collections.emptyList();
        k = list;
    }

    public l() {
        super();
    }

    public String R() {
        String text = this.u();
        return this.c(text);
    }

    public l9.l S(l9.m item) {
        l9.m item2 = super.l(item);
        l9.l item3 = (l9.l) item2;
        boolean flag = this.q();
        if (!flag) {
            return item3;
        }
        Object object = this.j;
        l9.b item4 = (l9.b) object;
        l9.b item5 = item4.k();
        item3.j = item5;
        return item3;
    }

    public final void T() {
        boolean flag = this.q();
        if (flag) {
            return;
        }
        Object object = this.j;
        l9.b item = new l9.b();
        this.j = item;
        if (object == null) {
            return;
        }
        String text = this.u();
        String text2 = (String) object;
        item.B(text, text2);
    }

    public String a(String text) {
        this.T();
        return super.a(text);
    }

    public String c(String text) {
        j9.d.j((Object) text);
        boolean flag = this.q();
        if (flag) {
            return super.c(text);
        }
        String text2 = this.u();
        boolean flag2 = text.equals((Object) text2);
        if (!flag2) {
            return "";
        }
        Object object = this.j;
        String text3 = (String) object;
        return text3;
    }

    public l9.m d(String text, String text2) {
        boolean flag = this.q();
        if (flag) {
            this.T();
            super.d(text, text2);
            return this;
        }
        String text3 = this.u();
        boolean flag2 = text.equals((Object) text3);
        if (!flag2) {
            this.T();
            super.d(text, text2);
            return this;
        }
        this.j = text2;
        return this;
    }

    public final l9.b e() {
        this.T();
        Object object = this.j;
        return (l9.b) object;
    }

    public String f() {
        boolean flag = this.r();
        if (!flag) {
            return "";
        }
        l9.m item = this.B();
        String text = item.f();
        return text;
    }

    public int i() {
        return 0;
    }

    public l9.m l(l9.m item) {
        l9.l item2 = this.S(item);
        return item2;
    }

    public void m(String text) {

    }

    public l9.m n() {
        return this;
    }

    public java.util.List o() {
        return l9.l.k;
    }

    public boolean p(String text) {
        this.T();
        return super.p(text);
    }

    public final boolean q() {
        Object object = this.j;
        return object instanceof l9.b;
    }
}
