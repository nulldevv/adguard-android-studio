package E;

import E.h$d;
import E.h$i;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.filter.NativeFilterRule;
import f3.a;
import java.net.InetSocketAddress;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import n6.q;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lf3/a;", "view", "LE/h$d;", "a", "(Lf3/a;)LE/h$d;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$l extends r implements Function1 {
    public static final h$i$l e = new h$i$l();

    public h$i$l() {
        super(1);
    }

    public final h$d a(a view) {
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
        long number = 0L;
        long number2;
        if (value2 != null) {
            number2 = value2;
        } else {
            number2 = 0L;
        }

        value2 = view.a("elapsedTime");
        if (value2 != null) {
            number = value2;
        }

        NativeFilterRule nativeFilterRule = h$i.d(value, view, "appliedRule");
        List list = view.m("requestBlockedReason", E.i.e);
        if (list != null) {
            List list2 = q.j0(list);
            if (list2 != null && !list2.isEmpty()) {
                EnumSet enumSet = EnumSet.noneOf(RequestBlockedReason.class);
                p.e(enumSet, "noneOf(...)");
                Iterator iterator = list2.iterator();

                while (iterator.hasNext()) {
                    enumSet.add(Enum.valueOf(RequestBlockedReason.class, (String)iterator.next()));
                }

                if (!enumSet.isEmpty()) {
                    return new h$d(text2, inetSocketAddress, text3, text4, number2, number, nativeFilterRule, enumSet);
                }
            }
        }

        Object value3 = null;
        return new h$d(text2, inetSocketAddress, text3, text4, number2, number, nativeFilterRule, (EnumSet)value3);
    }

    public Object invoke(Object value) {
        return this.a((a)value);
    }
}
