package h2;

import I3.c;
import e.l;
import kotlin.jvm.internal.p;

/** DnsServerTypeExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G\u00a2\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"},
    d2 = {"LI3/c;", "", "a", "(LI3/c;)I", "nameId", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class J {
    private J() {}

    public static final int a(c value) {
        p.g(value, "<this>");
        int number;
        switch (J$a.a[value.ordinal()]) {
            case 1:
                number = l.iv;
                break;
            case 2:
                number = l.G5;
                break;
            case 3:
                number = l.H5;
                break;
            case 4:
                number = l.R5;
                break;
            case 5:
                number = l.Q5;
                break;
            case 6:
                number = l.hv;
                break;
            default:
                throw new e7.l();
        }

        return number;
    }
}
