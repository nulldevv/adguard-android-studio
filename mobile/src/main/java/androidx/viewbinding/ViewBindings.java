package androidx.viewbinding;

import android.view.View;
import android.view.ViewGroup;

public class ViewBindings {
    private ViewBindings() {
    }

    public static View findChildViewById(View childAt, int number) {
        if (!(childAt instanceof ViewGroup)) {
            return null;
        } else {
            ViewGroup viewGroup = (ViewGroup)childAt;
            int childCount = viewGroup.getChildCount();

            for (int index = 0; index < childCount; index++) {
                childAt = viewGroup.getChildAt(index).findViewById(number);
                if (childAt != null) {
                    return childAt;
                }
            }

            return null;
        }
    }
}
