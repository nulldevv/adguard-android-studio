package q6;

/** Random.java */
public class t$a extends ThreadLocal {
    public t$a() {
        super();
    }

    public java.security.SecureRandom a() {
        return q6.t.a();
    }

    public Object initialValue() {
        java.security.SecureRandom secureRandom = this.a();
        return secureRandom;
    }
}
