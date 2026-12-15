package g;

import a5.h;
import android.view.View;
import g.s;
import g.t$a;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.p;
import t7.a;

/** ViewExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"},
    d2 = {"Landroid/view/View;", "", "messageId", "actionId", "errorId", "Le7/E;", "e", "(Landroid/view/View;III)V", "clickLimit", "Lkotlin/Function0;", "payload", "b", "(Landroid/view/View;ILt7/a;)V", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class t {
    private t() {}

    public static void a(E e2, int n2, a a4, View view) {
        t.d(e2, n2, a4, view);
    }

    public static final void b(View view, int n2, a a4) {
        p.g(view, "<this>");
        p.g(a4, "payload");
        view.setOnClickListener((View.OnClickListener)new s(new E(), n2, a4));
    }

    public static void c(View view, int n2, a a4, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n2 = 7;
        }
        t.b(view, n2, a4);
    }

    public static final void d(E e2, int n2, a a4, View view) {
        int n3;
        p.g(e2, "$counter");
        p.g(a4, "$payload");
        e2.e = n3 = e2.e + 1;
        if (n3 >= n2) {
            a4.invoke();
            e2.e = 0;
        }
    }

    public static final void e(View view, int n2, int n3, int n4) {
        p.g(view, "<this>");
        ((h)((h)new h(view).r(n2)).D(n3, new t$a(view, n4))).y();
    }
}
