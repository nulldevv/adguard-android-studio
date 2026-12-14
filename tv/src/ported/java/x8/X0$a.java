package x8;

/** Type.java */
public class X0$a extends x8.Y {
    public java.util.HashMap i;

    public X0$a() {
        super("Type", 2);
        this.i("TYPE");
        java.util.HashMap hashMap = new java.util.HashMap();
        this.i = hashMap;
    }

    public void d(int value) {
        x8.X0.a(value);
    }

    public void k(int value, String text, x8.v0 item) {
        super.a(value, text);
        java.util.HashMap hashMap = this.i;
        Integer integer = x8.Y.j(value);
        hashMap.put((Object) integer, (Object) item);
    }

    public x8.v0 l(int value) {
        this.d(value);
        java.util.HashMap hashMap = this.i;
        Integer integer = x8.Y.j(value);
        Object object = hashMap.get((Object) integer);
        return (x8.v0) object;
    }
}
