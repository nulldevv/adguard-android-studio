package E;

import V7.o;
import f3.a;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lf3/a;", "addressView", "Ljava/net/InetSocketAddress;", "a", "(Lf3/a;)Ljava/net/InetSocketAddress;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$w extends r implements Function1 {
    public static final h$i$w e = new h$i$w();

    public h$i$w() {
        super(1);
    }

    public final InetSocketAddress a(a addressView) {
        p.f(addressView, "addressView");
        String text = addressView.o("host");
        String text2 = addressView.o("address");
        Integer integer = addressView.b("port");
        Object value = null;
        InetSocketAddress inetSocketAddress = (InetSocketAddress)value;
        if (integer != null) {
            int number = integer;
            if (text != null && !o.y(text)) {
                inetSocketAddress = new InetSocketAddress(text, number);
            } else {
                inetSocketAddress = (InetSocketAddress)value;
                if (text2 != null) {
                    if (o.y(text2)) {
                        inetSocketAddress = (InetSocketAddress)value;
                    } else {
                        try {
                            inetSocketAddress = new InetSocketAddress(InetAddress.getByName(text2), number);
                        } catch (Exception error) {
                            inetSocketAddress = (InetSocketAddress)value;
                        }
                    }
                }
            }
        }

        return inetSocketAddress;
    }

    public Object invoke(Object value) {
        return this.a((a)value);
    }
}
