package E;

import E.h$i;
import E.h$s;
import com.adguard.filter.NativeFilterRule;
import f3.a;
import java.net.InetSocketAddress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lf3/a;", "view", "LE/h$s;", "a", "(Lf3/a;)LE/h$s;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$o extends r implements Function1 {
    public static final h$i$o e = new h$i$o();

    public h$i$o() {
        super(1);
    }

    public final h$s a(a view) {
        p.f(view, "view");
        String text = view.o("packageName");
        String text2 = text;
        if (text == null) {
            text2 = "";
        }

        h$i value = h.e;
        InetSocketAddress inetSocketAddress = h$i.f(value, view, "destinationAddress");
        String text3 = view.o("domain");
        String text4 = view.o("requestUrl");
        Long value2 = view.a("creationTime");
        long number;
        if (value2 != null) {
            number = value2;
        } else {
            number = 0L;
        }

        value2 = view.a("elapsedTime");
        long number2;
        if (value2 != null) {
            number2 = value2;
        } else {
            number2 = 0L;
        }

        NativeFilterRule nativeFilterRule = h$i.d(value, view, "appliedRule");
        value2 = view.a("sent");
        long number3;
        if (value2 != null) {
            number3 = value2;
        } else {
            number3 = 0L;
        }

        Long value3 = view.a("received");
        long number4;
        if (value3 != null) {
            number4 = value3;
        } else {
            number4 = 0L;
        }

        return new h$s(text2, inetSocketAddress, text3, text4, number, number2, nativeFilterRule, number3, number4);
    }

    public Object invoke(Object value) {
        return this.a((a)value);
    }
}
