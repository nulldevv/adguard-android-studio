package E;

import E.h$i;
import E.h$n;
import com.adguard.corelibs.proxy.CookieModifiedEvent.CookieModifySource;
import com.adguard.filter.NativeFilterRule;
import f3.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lf3/a;", "view", "LE/h$n;", "a", "(Lf3/a;)LE/h$n;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$f extends r implements Function1 {
    public static final h$i$f e = new h$i$f();

    public h$i$f() {
        super(1);
    }

    public final h$n a(a view) {
        p.f(view, "view");
        String text = view.o("packageName");
        if (text == null) {
            text = "";
        }

        String text2 = view.o("source");
        CookieModifySource cookieModifySource;
        if (text2 != null) {
            cookieModifySource = CookieModifySource.valueOf(text2);
        } else {
            cookieModifySource = null;
        }

        String text3 = view.o("originalCookieValue");
        if (text3 == null) {
            text3 = "";
        }

        String text4 = view.o("originalCookieName");
        if (text4 == null) {
            text4 = "";
        }

        String text5 = view.o("modifiedCookieValue");
        if (text5 == null) {
            text5 = "";
        }

        String text6 = view.o("modifiedCookieName");
        if (text6 == null) {
            text6 = "";
        }

        NativeFilterRule[] values = h$i.e(h.e, view, "appliedRules");
        String text7 = view.o("requestUrl");
        String text8 = view.o("referrerUrl");
        String text9 = view.o("domain");
        Long value = view.a("creationTime");
        long number;
        if (value != null) {
            number = value;
        } else {
            number = 0L;
        }

        return new h$n(text, cookieModifySource, text3, text4, text5, text6, values, text7, text8, text9, number);
    }

    public Object invoke(Object value) {
        return this.a((a)value);
    }
}
