package androidx.viewbinding;

import android.view.View;
import android.view.ViewGroup;

public class ViewBindings {
    private ViewBindings() {
    }

    public static View findChildViewById(View view, int number) {
        if (!(view instanceof ViewGroup)) {
            return null;
        } else {
            ViewGroup viewGroup = (ViewGroup)view;
            int childCount = viewGroup.getChildCount();

            for (int index = 0; index < childCount; index++) {
                View childAt = viewGroup.getChildAt(index).findViewById(number);
                if (childAt != null) {
                    return childAt;
                }
            }

            return null;
        }
    }
}
