package f2;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** TabFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class L$x$a$a extends r implements Function1 {
    public final L e;
    public final int i;
    public final int j;

    public L$x$a$a(L value, int number, int number2) {
        super(1);
        this.e = value;
        this.i = number;
        this.j = number2;
    }

    public final Integer a(View it) {
        p.g(it, "it");
        int number;
        if (this.e.I().Q()) {
            number = this.i;
        } else {
            number = this.j;
        }

        return number;
    }

    public Object invoke(Object value) {
        return this.a((View)value);
    }
}
