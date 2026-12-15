package x8;

/** ResolveThread.java */
public class x0 extends Thread {
    public X e;
    public Object i;
    public A0 j;
    public y0 k;

    public x0(y0 value, X value2, Object value3, A0 value4) {
        this.k = value;
        this.e = value2;
        this.i = value3;
        this.j = value4;
    }

    public void run() {
        try {
            X value = this.k.b(this.e);
            this.j.b(this.i, value);
        } catch (Exception error) {
            this.j.a(this.i, error);
        }
    }
}
