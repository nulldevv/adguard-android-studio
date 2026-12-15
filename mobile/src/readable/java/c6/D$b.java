package c6;

import com.google.crypto.tink.shaded.protobuf.S;
import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.p;
import o6.K;
import o6.L;

/** KmsAeadKeyManager.java */
public class D$b extends j6.d$a {
    public final D b;

    public D$b(D value, Class type) {
        super(type);
        this.b = value;
    }

    public S a(S value) {
        return this.f((L)value);
    }

    public S d(h value) {
        return this.g(value);
    }

    public void e(S value) {
        this.h((L)value);
    }

    public K f(L value) {
        return (K)K.a0().y(value).z(this.b.k()).n();
    }

    public L g(h value) {
        return L.Y(value, p.b());
    }

    public void h(L value) {
    }
}
