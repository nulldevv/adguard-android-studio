package D5;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final D5.q e;
    public final float i;

    public i(D5.q item, float value) {
        this.e = item;
        this.i = value;
    }

    public final void run() {
        D5.q item = this.e;
        float value = this.i;
        D5.q.g(item, value);
    }
}
