package u6;

/** R8$$SyntheticClass */
public final class n implements Runnable {
    public final u6.q e;
    public final float i;

    public n(u6.q item, float value) {
        this.e = item;
        this.i = value;
    }

    public final void run() {
        u6.q item = this.e;
        float value = this.i;
        u6.q.f(item, value);
    }
}
