package q6;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import q6.k;
import q6.r;

/** PrfHmacJce.java */
public class r$a extends ThreadLocal {
    public final r a;

    public r$a(r r3) {
        this.a = r3;
    }

    public Mac a() {
        try {
            Mac mac = (Mac)k.c.a(r.b(this.a));
            mac.init(r.c(this.a));
            return mac;
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new IllegalStateException(generalSecurityException);
        }
    }

    public Object initialValue() {
        return this.a();
    }
}
