package m5;

import java.util.Comparator;
import kotlin.jvm.internal.p;

/** ChartAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\u0012\u0012\u0004\u0012\u00028\u00030\u0003j\b\u0012\u0004\u0012\u00028\u0003`\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u0003H\u0016\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"Lm5/d$a;", "", "T", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "<init>", "()V", "n1", "n2", "", "a", "(Ljava/lang/Number;Ljava/lang/Number;)I", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$a implements Comparator {
    public int a(Number n1, Number n2) {
        p.g(n1, "n1");
        p.g(n2, "n2");
        int number;
        if (n1 instanceof Short && n2 instanceof Short) {
            number = p.i(n1.intValue(), n2.intValue());
        } else if (n1 instanceof Byte && n2 instanceof Byte) {
            number = p.i(n1.intValue(), n2.intValue());
        } else if (n1 instanceof Float && n2 instanceof Float) {
            number = Float.compare(n1.floatValue(), n2.floatValue());
        } else if (n1 instanceof Double && n2 instanceof Double) {
            number = Double.compare(n1.doubleValue(), n2.doubleValue());
        } else if (n1 instanceof Long && n2 instanceof Long) {
            number = p.j(n1.longValue(), n2.longValue());
        } else if (n1 instanceof Integer && n2 instanceof Integer) {
            number = p.i(n1.intValue(), n2.intValue());
        } else {
            number = p.j(n1.longValue(), n2.longValue());
        }

        return number;
    }

    public int compare(Object value, Object value2) {
        return this.a((Number)value, (Number)value2);
    }
}
