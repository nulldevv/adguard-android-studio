package U4;

/** Utils.java */
public class h$d extends ThreadLocal {
    public h$d() {
        super();
    }

    public float[] a() {
        return new float[4];
    }

    public Object initialValue() {
        float[] array = this.a();
        return array;
    }
}
