package u6;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final u6.q e;
    public final float i;

    public i(u6.q item, float value) {
        this.e = item;
        this.i = value;
    }

    public final void run() {
        u6.q item = this.e;
        float value = this.i;
        u6.q.g(item, value);
    }
}
