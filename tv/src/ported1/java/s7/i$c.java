package s7;

/** GeneratedMessageLite.java */
public abstract class i$c extends s7.i$b implements s7.r {
    public s7.h i;
    public boolean j;

    public i$c() {
        super();
        s7.h item = s7.h.g();
        this.i = item;
    }

    public static s7.h n(s7.i$c item) {
        return item.o();
    }

    public Object clone() {
        s7.i$c item = this.p();
        return item;
    }

    public s7.a$a g() {
        s7.i$c item = this.p();
        return item;
    }

    public s7.i$b j() {
        s7.i$c item = this.p();
        return item;
    }

    public final s7.h o() {
        s7.h item = this.i;
        item.q();
        this.j = false;
        return this.i;
    }

    public s7.i$c p() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        throw unsupportedOperationException;
    }

    public final void q() {
        boolean flag = this.j;
        if (flag) {
            return;
        }
        s7.h item = this.i;
        s7.h item2 = item.b();
        this.i = item2;
        this.j = true;
    }

    public final void r(s7.i$d item) {
        this.q();
        s7.h item2 = this.i;
        s7.h item3 = s7.i$d.r(item);
        item2.r(item3);
    }
}
