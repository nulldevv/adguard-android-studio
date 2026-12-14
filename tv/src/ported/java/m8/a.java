package m8;

/** Block.java */
public abstract class a extends m8.r {
    public a() {
        super();
    }

    public m8.r f() {
        m8.a item = this.m();
        return item;
    }

    public void j(m8.r item) {
        boolean flag = item instanceof m8.a;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Parent of block must also be block (can not be inline)");
            throw illegalArgumentException;
        }
        super.j(item);
    }

    public m8.a m() {
        m8.r item = super.f();
        return (m8.a) item;
    }
}
