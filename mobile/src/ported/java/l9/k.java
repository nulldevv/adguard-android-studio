package l9;

/** FormElement.java */
public class k extends l9.h {
    public final m9.c q;

    public k(org.jsoup.parser.h item, String text, l9.b item2) {
        super(item, text, item2);
        m9.c item3 = new m9.c();
        this.q = item3;
    }

    public void G(l9.m item) {
        super.G(item);
        m9.c item2 = this.q;
        ((java.util.AbstractCollection) item2).remove((Object) item);
    }

    public l9.k L0(l9.h item) {
        m9.c item2 = this.q;
        ((java.util.AbstractCollection) item2).add((Object) item);
        return this;
    }

    public l9.k M0() {
        l9.h item = super.d0();
        return (l9.k) item;
    }

    public Object clone() {
        l9.k item = this.M0();
        return item;
    }

    public l9.h d0() {
        l9.k item = this.M0();
        return item;
    }

    public l9.m k() {
        l9.k item = this.M0();
        return item;
    }
}
