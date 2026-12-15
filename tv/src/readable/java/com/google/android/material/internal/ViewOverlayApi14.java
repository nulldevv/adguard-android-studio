package com.google.android.material.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup;

class ViewOverlayApi14 implements ViewOverlayImpl {
    protected ViewOverlayApi14$OverlayViewGroup overlayViewGroup;

    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.overlayViewGroup = new ViewOverlayApi14$OverlayViewGroup(context, viewGroup, view, this);
    }

    public static ViewOverlayApi14 createFrom(View view) {
        ViewGroup contentView = ViewUtils.getContentView(view);
        if (contentView != null) {
            int childCount = contentView.getChildCount();

            for (int index = 0; index < childCount; index++) {
                View childAt = contentView.getChildAt(index);
                if (childAt instanceof ViewOverlayApi14$OverlayViewGroup) {
                    return ((ViewOverlayApi14$OverlayViewGroup)childAt).viewOverlay;
                }
            }

            return new ViewGroupOverlayApi14(contentView.getContext(), contentView, view);
        } else {
            return null;
        }
    }

    public void add(Drawable drawable) {
        this.overlayViewGroup.add(drawable);
    }

    public void remove(Drawable drawable) {
        this.overlayViewGroup.remove(drawable);
    }
}
