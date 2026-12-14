package X0;

/** FileDescriptorProtector.kt */
public final class a$c implements X0.a {
    public static final X0.a$c$a c;
    public static final C3.n d;
    public final y1.l a;
    public final long b;

    static {
        X0.a$c$a item = new X0.a$c$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = X0.a$c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public a$c(y1.l socketProtectorHolder, long value) {
        kotlin.jvm.internal.p.g((Object) socketProtectorHolder, "socketProtectorHolder");
        this.a = socketProtectorHolder;
        this.b = value;
    }

    public a$c(y1.l item, long value, int value2, kotlin.jvm.internal.h item2) {
        this(item, ((value2 & 2) != 0 ? 1000L : value));
    }

    public boolean a(int value) {
        C3.n item = X0.a$c.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'protect socket\' received in the Proxy server, descriptor=");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        item.debug(text);
        y1.l item2 = this.a;
        long value2 = this.b;
        y1.k item3 = item2.a(value2);
        if (item3 != null) {
            boolean flag = item3.a(value);
            if (flag) {
                return true;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("The socket ");
            stringBuilder2.append(value);
            stringBuilder2.append(" hasn\'t been protected: the VPN service couldn\'t protect it");
            String text2 = stringBuilder2.toString();
            item.error(text2);
            return false;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("The socket ");
        stringBuilder3.append(value);
        stringBuilder3.append(" hasn\'t been protected: the VPN service is not available");
        String text3 = stringBuilder3.toString();
        item.error(text3);
        return false;
    }

    public boolean b(int value) {
        return true;
    }
}
