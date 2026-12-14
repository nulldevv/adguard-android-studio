package R0;

/** FileDescriptorProtector.kt */
public final class a$c implements R0.a {
    public static final R0.a$c$a c;
    public static final F2.n d;
    public final n1.l a;
    public final long b;

    static {
        R0.a$c$a item = new R0.a$c$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = R0.a$c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public a$c(n1.l socketProtectorHolder, long value) {
        kotlin.jvm.internal.p.f((Object) socketProtectorHolder, "socketProtectorHolder");
        this.a = socketProtectorHolder;
        this.b = value;
    }

    public a$c(n1.l item, long value, int value2, kotlin.jvm.internal.h item2) {
        this(item, ((value2 & 2) != 0 ? 1000L : value));
    }

    public boolean a(int value) {
        F2.n item = R0.a$c.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'protect socket\' received in the Proxy server, descriptor=");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        item.debug(text);
        n1.l item2 = this.a;
        long value2 = this.b;
        n1.k item3 = item2.a(value2);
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
