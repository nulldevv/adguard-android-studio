package m4;

import T3.a;
import android.view.View;
import kotlin.jvm.internal.p;

/** Extensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00012\b\b\u0003\u0010\u0005\u001a\u00020\u00012\b\b\u0003\u0010\u0006\u001a\u00020\u00012\b\b\u0003\u0010\u0007\u001a\u00020\u00012\b\b\u0003\u0010\b\u001a\u00020\u00012\b\b\u0003\u0010\t\u001a\u00020\u00012\b\b\u0003\u0010\n\u001a\u00020\u0001\u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"Landroid/view/View;", "", "verticalGravity", "marginStartId", "marginEndId", "marginTopId", "marginBottomId", "paddingStartId", "paddingTopId", "paddingEndId", "paddingBottomId", "Lm6/E;", "a", "(Landroid/view/View;IIIIIIIII)V", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class c {
    private c() {}

    public static final void a(View view, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        p.f(view, "<this>");
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 == 2) {
                    a.b(view, 0, 0, 0, 0, 0, 0, 0, 0, 1.0f, 255, null);
                }
            } else {
                a.b(view, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 255, null);
            }
        } else {
            a.b(view, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 255, null);
        }
        a.d(view, n4, n6, n5, n7, n8, n9, n10, n11);
    }

    public static void b(View view, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13 = 0;
        if ((n12 & 2) != 0) {
            n4 = 0;
        }
        if ((n12 & 4) != 0) {
            n5 = 0;
        }
        if ((n12 & 8) != 0) {
            n6 = 0;
        }
        if ((n12 & 0x10) != 0) {
            n7 = 0;
        }
        if ((n12 & 0x20) != 0) {
            n8 = 0;
        }
        if ((n12 & 0x40) != 0) {
            n9 = 0;
        }
        if ((n12 & 0x80) != 0) {
            n10 = 0;
        }
        if ((n12 & 0x100) != 0) {
            n11 = n13;
        }
        c.a(view, n3, n4, n5, n6, n7, n8, n9, n10, n11);
    }
}
