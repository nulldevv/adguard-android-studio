package e9;

/** Block.java */
public abstract class a extends e9.r {
    public a() {
        super();
    }

    public e9.r f() {
        e9.a item = this.m();
        return item;
    }

    public void j(e9.r item) {
        boolean flag = item instanceof e9.a;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Parent of block must also be block (can not be inline)");
            throw illegalArgumentException;
        }
        super.j(item);
    }

    public e9.a m() {
        e9.r item = super.f();
        return (e9.a) item;
    }
}
