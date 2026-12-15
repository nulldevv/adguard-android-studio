package g;

import B6.a;
import android.view.View;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.p;

/** ViewExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"Landroid/view/View;", "", "clickLimit", "Lkotlin/Function0;", "Lm6/E;", "payload", "b", "(Landroid/view/View;ILB6/a;)V", "base_tvRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class l {
    private l() {}

    public static void a(E value, int number, a value2, View view) {
        d(value, number, value2, view);
    }

    public static final void b(View view, int number, a payload) {
        p.f(view, "<this>");
        p.f(payload, "payload");
        view.setOnClickListener(new k(new E(), number, payload));
    }

    public static void c(View view, int number, a value, int number2, Object value2) {
        if ((number2 & 1) != 0) {
            number = 7;
        }

        b(view, number, value);
    }

    public static final void d(E value, int number, a value2, View view) {
        p.f(value, "$counter");
        p.f(value2, "$payload");
        int number2 = value.e + 1;
        value.e = number2;
        if (number2 >= number) {
            value2.invoke();
            value.e = 0;
        }
    }
}
