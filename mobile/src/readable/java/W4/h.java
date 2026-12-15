package W4;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.p;

/** NavigationExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"},
    d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Landroid/view/ViewGroup;", "a", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)Landroid/view/ViewGroup;", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class h {
    private h() {}

    public static final ViewGroup a(BottomNavigationView bottomNavigationView) {
        p.g(bottomNavigationView, "<this>");
        int childCount = bottomNavigationView.getChildCount();

        for (int index = 0; index < childCount; index++) {
            View view = ViewGroupKt.get(bottomNavigationView, index);
            if (view instanceof BottomNavigationMenuView) {
                return (ViewGroup)view;
            }
        }

        Object value = bottomNavigationView;
        if (bottomNavigationView.getChildCount() > 0) {
            View childAt = bottomNavigationView.getChildAt(0);
            if (childAt instanceof ViewGroup) {
                value = (ViewGroup)childAt;
            } else {
                value = null;
            }

            if (value == null) {
                value = bottomNavigationView;
            }
        }

        return (ViewGroup)value;
    }
}
