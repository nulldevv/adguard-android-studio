package F6;

/** PlatformRandom.kt */
public final class b$a extends ThreadLocal {
    public b$a() {
        super();
    }

    public java.util.Random a() {
        return new java.util.Random();
    }

    public Object initialValue() {
        java.util.Random random = this.a();
        return random;
    }
}
