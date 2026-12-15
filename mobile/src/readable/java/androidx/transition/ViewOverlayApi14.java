package androidx.transition;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.ViewOverlayApi14$OverlayViewGroup;

class ViewOverlayApi14 implements ViewOverlayImpl {
    protected ViewOverlayApi14$OverlayViewGroup mOverlayViewGroup;

    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.mOverlayViewGroup = new ViewOverlayApi14$OverlayViewGroup(context, viewGroup, view, this);
    }

    public static ViewOverlayApi14 createFrom(View view) {
        ViewGroup viewGroup = getContentView(view);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();

            for (int index = 0; index < childCount; index++) {
                View childAt = viewGroup.getChildAt(index);
                if (childAt instanceof ViewOverlayApi14$OverlayViewGroup) {
                    return ((ViewOverlayApi14$OverlayViewGroup)childAt).mViewOverlay;
                }
            }

            return new ViewGroupOverlayApi14(viewGroup.getContext(), viewGroup, view);
        } else {
            return null;
        }
    }

    public static ViewGroup getContentView(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && view instanceof ViewGroup) {
                return (ViewGroup)view;
            }

            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup)view.getParent();
            }
        }

        return null;
    }

    public void add(Drawable drawable) {
        this.mOverlayViewGroup.add(drawable);
    }

    public void remove(Drawable drawable) {
        this.mOverlayViewGroup.remove(drawable);
    }
}
