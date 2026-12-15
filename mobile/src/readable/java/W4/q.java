package W4;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.p;

/** ViewGroupExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0005\u00a8\u0006\u0007"},
    d2 = {"Landroid/view/ViewGroup;", "", "enabled", "Le7/E;", "a", "(Landroid/view/ViewGroup;Z)V", "b", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class q {
    private q() {}

    public static final void a(ViewGroup viewGroup, boolean flag) {
        p.g(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();

        for (int index = 0; index < childCount; index++) {
            View childAt = viewGroup.getChildAt(index);
            childAt.setEnabled(flag);
            if (childAt instanceof ViewGroup) {
                b((ViewGroup)childAt, flag);
            }
        }
    }

    public static final void b(ViewGroup viewGroup, boolean flag) {
        viewGroup.setEnabled(flag);
        a(viewGroup, flag);
    }
}
