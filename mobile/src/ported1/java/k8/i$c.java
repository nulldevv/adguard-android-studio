package k8;

/** GeneratedMessageLite.java */
public abstract class i$c extends k8.i$b implements k8.r {
    public k8.h i;
    public boolean j;

    public i$c() {
        super();
        k8.h item = k8.h.g();
        this.i = item;
    }

    public static k8.h n(k8.i$c item) {
        return item.o();
    }

    public Object clone() {
        k8.i$c item = this.p();
        return item;
    }

    public k8.a$a g() {
        k8.i$c item = this.p();
        return item;
    }

    public k8.i$b j() {
        k8.i$c item = this.p();
        return item;
    }

    public final k8.h o() {
        k8.h item = this.i;
        item.q();
        this.j = false;
        return this.i;
    }

    public k8.i$c p() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        throw unsupportedOperationException;
    }

    public final void q() {
        boolean flag = this.j;
        if (flag) {
            return;
        }
        k8.h item = this.i;
        k8.h item2 = item.b();
        this.i = item2;
        this.j = true;
    }

    public final void r(k8.i$d item) {
        this.q();
        k8.h item2 = this.i;
        k8.h item3 = k8.i$d.q(item);
        item2.r(item3);
    }
}
