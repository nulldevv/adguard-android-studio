package f2;

import E4.e;
import android.view.View;
import android.widget.ImageView;
import e.f;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import s1.d;
import y4.p;

/** TabFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class L$z$a$a extends r implements Function1 {
    public final L e;
    public final d i;

    public L$z$a$a(L value, d value2) {
        super(1);
        this.e = value;
        this.i = value2;
    }

    public static void a(L value, d value2, View view, p value3) {
        c(value, value2, view, value3);
    }

    public static final void c(L value, d value2, View view, p value3) {
        kotlin.jvm.internal.p.g(value, "this$0");
        kotlin.jvm.internal.p.g(value2, "$tab");
        kotlin.jvm.internal.p.g(view, "view");
        kotlin.jvm.internal.p.g(value3, "<anonymous parameter 1>");
        ImageView imageView = (ImageView)view.findViewById(f.V5);
        if (imageView != null) {
            imageView.setImageDrawable(L.t0(value, value2));
        }
    }

    public final void b(e value) {
        kotlin.jvm.internal.p.g(value, "$this$preview");
        value.a(new i0(this.e, this.i));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}
