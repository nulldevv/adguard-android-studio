package G;

import G.n;
import G.n$j$a;
import java.util.ArrayDeque;
import kotlin.jvm.internal.r;
import t7.a;

/** FilteringLogManager.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"Ljava/util/ArrayDeque;", "Le7/n;", "", "LG/h;", "a", "()Ljava/util/ArrayDeque;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class n$j extends r implements a {
    public final n e;

    public n$j(n n2) {
        super(0);
        this.e = n2;
    }

    public final ArrayDeque a() {
        ArrayDeque arrayDeque = new ArrayDeque();
        n n2 = this.e;
        try {
            n$j$a n$j$a = new n$j$a(arrayDeque, n2);
            n.Hb(n2, null, n$j$a);
        }
        catch (Throwable throwable) {
            n.Db().error("Can't init events, when get filtering log data, return empty list", throwable);
        }
        return arrayDeque;
    }

    public Object invoke() {
        return this.a();
    }
}
