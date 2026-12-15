package A;

import c4.b;
import e7.E;
import java.util.Map.Entry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** SessionStartRequestDto.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lc4/b;", "testsView", "Le7/E;", "a", "(Lc4/b;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$a extends r implements Function1 {
    public final h e;

    public h$a(h value) {
        super(1);
        this.e = value;
    }

    public final void a(b testsView) {
        p.g(testsView, "testsView");

        for (Object elementOfvar3 : this.e.a().entrySet()) {
            Entry entry = (Entry) elementOfvar3;
            testsView.e((String)entry.getKey(), (String)entry.getValue());
        }
    }

    public Object invoke(Object value) {
        this.a((b)value);
        return E.a;
    }
}
