package E;

import E.h$i;
import com.adguard.filter.NativeFilterRule;
import f3.a;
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
    d2 = {"Lf3/a;", "view", "LE/h$r;", "a", "(Lf3/a;)LE/h$r;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$e extends r implements Function1 {
    public static final h$i$e e = new h$i$e();

    public h$i$e() {
        super(1);
    }

    public final E.h$r a(a view) {
        p.f(view, "view");
        String text = view.o("packageName");
        if (text == null) {
            text = "";
        }

        String text2 = view.o("htmlElementName");
        if (text2 == null) {
            text2 = "";
        }

        String text3 = view.o("htmlElement");
        if (text3 == null) {
            text3 = "";
        }

        NativeFilterRule nativeFilterRule = h$i.d(h.e, view, "appliedRule");
        String text4 = view.o("blockedUrl");
        String text5 = view.o("requestUrl");
        String text6 = view.o("referrerUrl");
        String text7 = view.o("domain");
        Long value = view.a("creationTime");
        long number;
        if (value != null) {
            number = value;
        } else {
            number = 0L;
        }

        List list = view.m("resourceTypes", E.i.e);
        if (list != null) {
            List list2 = q.j0(list);
            if (list2 != null && !list2.isEmpty()) {
                EnumSet enumSet = EnumSet.noneOf(i2.a.class);
                p.e(enumSet, "noneOf(...)");
                Iterator iterator = list2.iterator();

                while (iterator.hasNext()) {
                    enumSet.add(Enum.valueOf(i2.a.class, (String)iterator.next()));
                }

                if (!enumSet.isEmpty()) {
                    return new E.h$r(text, text2, text3, nativeFilterRule, text4, text5, text6, text7, number, enumSet);
                }
            }
        }

        Object value2 = null;
        return new E.h$r(text, text2, text3, nativeFilterRule, text4, text5, text6, text7, number, (EnumSet)value2);
    }

    public Object invoke(Object value) {
        return this.a((a)value);
    }
}
