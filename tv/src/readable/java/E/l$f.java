package E;

import B6.a;
import E.l;
import E.l$f$a;
import java.util.ArrayDeque;
import kotlin.jvm.internal.r;

/** FilteringLogManager.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"Ljava/util/ArrayDeque;", "Lm6/n;", "", "LE/h;", "a", "()Ljava/util/ArrayDeque;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class l$f extends r implements a {
    public final l e;

    public l$f(l l2) {
        super(0);
        this.e = l2;
    }

    public final ArrayDeque a() {
        ArrayDeque arrayDeque = new ArrayDeque();
        l l2 = this.e;
        try {
            l$f$a l$f$a = new l$f$a(arrayDeque, l2);
            l.Y1(l2, null, l$f$a);
        }
        catch (Throwable throwable) {
            l.U1().error("Can't init events, when get filtering log data, return empty list", throwable);
        }
        return arrayDeque;
    }

    public Object invoke() {
        return this.a();
    }
}
