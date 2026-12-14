package u9;

/** Type.java */
public class X0$a extends u9.Y {
    public java.util.HashMap i;

    public X0$a() {
        super("Type", 2);
        this.i("TYPE");
        java.util.HashMap hashMap = new java.util.HashMap();
        this.i = hashMap;
    }

    public void d(int value) {
        u9.X0.a(value);
    }

    public void k(int value, String text, u9.v0 item) {
        super.a(value, text);
        java.util.HashMap hashMap = this.i;
        Integer integer = u9.Y.j(value);
        hashMap.put((Object) integer, (Object) item);
    }

    public u9.v0 l(int value) {
        this.d(value);
        java.util.HashMap hashMap = this.i;
        Integer integer = u9.Y.j(value);
        Object object = hashMap.get((Object) integer);
        return (u9.v0) object;
    }
}
