package u6;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final u6.q e;
    public final u6.c i;

    public o(u6.q item, u6.c item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        u6.q item = this.e;
        u6.c item2 = this.i;
        u6.q.e(item, item2);
    }
}
