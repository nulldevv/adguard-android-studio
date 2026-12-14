package com.google.android.material.transition.platform;

/** MaterialContainerTransformSharedElementCallback.java */
public class MaterialContainerTransformSharedElementCallback extends android.app.SharedElementCallback {
    private static java.lang.ref.WeakReference capturedSharedElement;
    private boolean entering;
    private android.graphics.Rect returnEndBounds;
    private com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider shapeProvider;
    private boolean sharedElementReenterTransitionEnabled;
    private boolean transparentWindowBackgroundEnabled;

    public MaterialContainerTransformSharedElementCallback() {
        super();
        this.entering = true;
        this.transparentWindowBackgroundEnabled = true;
        this.sharedElementReenterTransitionEnabled = false;
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeableViewShapeProvider shapeableViewShapeProvider = new com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeableViewShapeProvider();
        this.shapeProvider = shapeableViewShapeProvider;
    }

    public static void access$000(android.view.Window window) {
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.removeWindowBackground(window);
    }

    public static void access$100(android.view.Window window) {
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.restoreWindowBackground(window);
    }

    public static java.lang.ref.WeakReference access$200() {
        return com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.capturedSharedElement;
    }

    public static java.lang.ref.WeakReference access$202(java.lang.ref.WeakReference weakReference) {
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.capturedSharedElement = weakReference;
        return weakReference;
    }

    private static android.graphics.drawable.Drawable getWindowBackground(android.view.Window window) {
        android.view.View view = window.getDecorView();
        return view.getBackground();
    }

    private static void removeWindowBackground(android.view.Window window) {
        android.graphics.drawable.Drawable drawable = com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.getWindowBackground(window);
        if (drawable != null) {
            android.graphics.drawable.Drawable drawable2 = drawable.mutate();
            androidx.core.graphics.BlendModeCompat blendModeCompat = androidx.core.graphics.BlendModeCompat.CLEAR;
            android.graphics.ColorFilter colorFilter = androidx.core.graphics.BlendModeColorFilterCompat.createBlendModeColorFilterCompat(0, blendModeCompat);
            drawable2.setColorFilter(colorFilter);
            return;
        }
    }

    private static void restoreWindowBackground(android.view.Window window) {
        android.graphics.drawable.Drawable drawable = com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.getWindowBackground(window);
        if (drawable != null) {
            android.graphics.drawable.Drawable drawable2 = drawable.mutate();
            drawable2.clearColorFilter();
            return;
        }
    }

    private void setUpEnterTransform(android.view.Window window) {
        android.transition.Transition transition = window.getSharedElementEnterTransition();
        boolean flag = transition instanceof com.google.android.material.transition.platform.MaterialContainerTransform;
        if (!flag) {
            return;
        }
        com.google.android.material.transition.platform.MaterialContainerTransform materialContainerTransform = (com.google.android.material.transition.platform.MaterialContainerTransform) transition;
        boolean flag2 = this.sharedElementReenterTransitionEnabled;
        if (flag2) {
            boolean flag3 = this.transparentWindowBackgroundEnabled;
            if (!flag3) {
                return;
            }
            com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.updateBackgroundFadeDuration(window, materialContainerTransform);
            com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1 item = new com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1(this, window);
            ((android.transition.Transition) materialContainerTransform).addListener((android.transition.Transition.TransitionListener) item);
            return;
        }
        window.setSharedElementReenterTransition((android.transition.Transition) null);
        boolean flag4 = this.transparentWindowBackgroundEnabled;
        if (!flag4) {
            return;
        }
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.updateBackgroundFadeDuration(window, materialContainerTransform);
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1 item2 = new com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1(this, window);
        ((android.transition.Transition) materialContainerTransform).addListener((android.transition.Transition.TransitionListener) item2);
    }

    private void setUpReturnTransform(android.app.Activity activity, android.view.Window window) {
        android.transition.Transition transition = window.getSharedElementReturnTransition();
        boolean flag = transition instanceof com.google.android.material.transition.platform.MaterialContainerTransform;
        if (!flag) {
            return;
        }
        com.google.android.material.transition.platform.MaterialContainerTransform materialContainerTransform = (com.google.android.material.transition.platform.MaterialContainerTransform) transition;
        materialContainerTransform.setHoldAtEndEnabled(true);
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2 item = new com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2(this, activity);
        ((android.transition.Transition) materialContainerTransform).addListener((android.transition.Transition.TransitionListener) item);
        boolean flag2 = this.transparentWindowBackgroundEnabled;
        if (!flag2) {
            return;
        }
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.updateBackgroundFadeDuration(window, materialContainerTransform);
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$3 item2 = new com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$3(this, window);
        ((android.transition.Transition) materialContainerTransform).addListener((android.transition.Transition.TransitionListener) item2);
    }

    private static void updateBackgroundFadeDuration(android.view.Window window, com.google.android.material.transition.platform.MaterialContainerTransform materialContainerTransform) {
        long value = ((android.transition.Transition) materialContainerTransform).getDuration();
        int value2 = Long.compare(value, 0L);
        if (value2 < 0) {
            return;
        }
        long value3 = ((android.transition.Transition) materialContainerTransform).getDuration();
        window.setTransitionBackgroundFadeDuration(value3);
    }

    public com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider getShapeProvider() {
        return this.shapeProvider;
    }

    public boolean isSharedElementReenterTransitionEnabled() {
        return this.sharedElementReenterTransitionEnabled;
    }

    public boolean isTransparentWindowBackgroundEnabled() {
        return this.transparentWindowBackgroundEnabled;
    }

    public android.os.Parcelable onCaptureSharedElementSnapshot(android.view.View view, android.graphics.Matrix matrix, android.graphics.RectF rectF) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view);
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.capturedSharedElement = weakReference;
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    public android.view.View onCreateSnapshotView(android.content.Context context, android.os.Parcelable parcelable) {
        android.view.View view = super.onCreateSnapshotView(context, parcelable);
        if (view == null) {
            return view;
        }
        java.lang.ref.WeakReference weakReference = com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.capturedSharedElement;
        if (weakReference == null) {
            return view;
        }
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider shapeProvider2 = this.shapeProvider;
        if (shapeProvider2 == null) {
            return view;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view2 = (android.view.View) object;
        if (view2 == null) {
            return view;
        }
        com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider shapeProvider3 = this.shapeProvider;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = shapeProvider3.provideShape(view2);
        if (shapeAppearanceModel == null) {
            return view;
        }
        int value = com.google.android.material.R.id.mtrl_motion_snapshot_view;
        view.setTag(value, (Object) shapeAppearanceModel);
        return view;
    }

    public void onMapSharedElements(java.util.List list, java.util.Map map) {
        boolean flag = list.isEmpty();
        if (flag) {
            return;
        }
        boolean flag2 = map.isEmpty();
        if (flag2) {
            return;
        }
        Object object = list.get(0);
        Object object2 = map.get(object);
        android.view.View view = (android.view.View) object2;
        if (view == null) {
            return;
        }
        android.content.Context context = view.getContext();
        android.app.Activity activity = com.google.android.material.internal.ContextUtils.getActivity(context);
        if (activity == null) {
            return;
        }
        android.view.Window window = activity.getWindow();
        boolean flag3 = this.entering;
        if (!flag3) {
            this.setUpReturnTransform(activity, window);
            return;
        }
        this.setUpEnterTransform(window);
    }

    public void onSharedElementEnd(java.util.List list, java.util.List list2, java.util.List list3) {
        boolean flag = list2.isEmpty();
        if (flag) {
            boolean flag2 = this.entering;
            if (flag2) {
                this.entering = false;
                return;
            }
            boolean flag3 = list2.isEmpty();
            if (flag3) {
                this.entering = false;
                return;
            }
            Object object = list2.get(0);
            android.view.View view = (android.view.View) object;
            android.graphics.Rect rect = com.google.android.material.transition.platform.TransitionUtils.getRelativeBoundsRect(view);
            this.returnEndBounds = rect;
            this.entering = false;
            return;
        }
        Object object2 = list2.get(0);
        android.view.View view2 = (android.view.View) object2;
        int value = com.google.android.material.R.id.mtrl_motion_snapshot_view;
        Object object3 = view2.getTag(value);
        boolean flag4 = object3 instanceof android.view.View;
        if (!flag4) {
            boolean flag5 = this.entering;
            if (flag5) {
                this.entering = false;
                return;
            }
            boolean flag6 = list2.isEmpty();
            if (flag6) {
                this.entering = false;
                return;
            }
            Object object4 = list2.get(0);
            android.view.View view3 = (android.view.View) object4;
            android.graphics.Rect rect2 = com.google.android.material.transition.platform.TransitionUtils.getRelativeBoundsRect(view3);
            this.returnEndBounds = rect2;
            this.entering = false;
            return;
        }
        Object object5 = list2.get(0);
        android.view.View view4 = (android.view.View) object5;
        int value2 = com.google.android.material.R.id.mtrl_motion_snapshot_view;
        view4.setTag(value2, (Object) null);
        boolean flag7 = this.entering;
        if (flag7) {
            this.entering = false;
            return;
        }
        boolean flag8 = list2.isEmpty();
        if (flag8) {
            this.entering = false;
            return;
        }
        Object object6 = list2.get(0);
        android.view.View view5 = (android.view.View) object6;
        android.graphics.Rect rect3 = com.google.android.material.transition.platform.TransitionUtils.getRelativeBoundsRect(view5);
        this.returnEndBounds = rect3;
        this.entering = false;
    }

    public void onSharedElementStart(java.util.List list, java.util.List list2, java.util.List list3) {
        boolean flag = list2.isEmpty();
        if (flag) {
            boolean flag2 = this.entering;
            if (flag2) {
                return;
            }
            boolean flag3 = list2.isEmpty();
            if (flag3) {
                return;
            }
            android.graphics.Rect rect = this.returnEndBounds;
            if (rect == null) {
                return;
            }
            Object object = list2.get(0);
            android.view.View view = (android.view.View) object;
            android.graphics.Rect rect2 = this.returnEndBounds;
            int value = rect2.width();
            int value2 = android.view.View.MeasureSpec.makeMeasureSpec(value, 0x40000000);
            android.graphics.Rect rect3 = this.returnEndBounds;
            int value3 = rect3.height();
            int value4 = android.view.View.MeasureSpec.makeMeasureSpec(value3, 0x40000000);
            view.measure(value2, value4);
            android.graphics.Rect rect4 = this.returnEndBounds;
            int value5 = rect4.left;
            int value6 = rect4.top;
            int value7 = rect4.right;
            int value8 = rect4.bottom;
            view.layout(value5, value6, value7, value8);
            return;
        }
        boolean flag4 = list3.isEmpty();
        if (flag4) {
            boolean flag5 = this.entering;
            if (flag5) {
                return;
            }
            boolean flag6 = list2.isEmpty();
            if (flag6) {
                return;
            }
            android.graphics.Rect rect5 = this.returnEndBounds;
            if (rect5 == null) {
                return;
            }
            Object object2 = list2.get(0);
            android.view.View view2 = (android.view.View) object2;
            android.graphics.Rect rect6 = this.returnEndBounds;
            int value9 = rect6.width();
            int value10 = android.view.View.MeasureSpec.makeMeasureSpec(value9, 0x40000000);
            android.graphics.Rect rect7 = this.returnEndBounds;
            int value11 = rect7.height();
            int value12 = android.view.View.MeasureSpec.makeMeasureSpec(value11, 0x40000000);
            view2.measure(value10, value12);
            android.graphics.Rect rect8 = this.returnEndBounds;
            int value13 = rect8.left;
            int value14 = rect8.top;
            int value15 = rect8.right;
            int value16 = rect8.bottom;
            view2.layout(value13, value14, value15, value16);
            return;
        }
        Object object3 = list2.get(0);
        android.view.View view3 = (android.view.View) object3;
        int value17 = com.google.android.material.R.id.mtrl_motion_snapshot_view;
        Object object4 = list3.get(0);
        view3.setTag(value17, object4);
        boolean flag7 = this.entering;
        if (flag7) {
            return;
        }
        boolean flag8 = list2.isEmpty();
        if (flag8) {
            return;
        }
        android.graphics.Rect rect9 = this.returnEndBounds;
        if (rect9 == null) {
            return;
        }
        Object object5 = list2.get(0);
        android.view.View view4 = (android.view.View) object5;
        android.graphics.Rect rect10 = this.returnEndBounds;
        int value18 = rect10.width();
        int value19 = android.view.View.MeasureSpec.makeMeasureSpec(value18, 0x40000000);
        android.graphics.Rect rect11 = this.returnEndBounds;
        int value20 = rect11.height();
        int value21 = android.view.View.MeasureSpec.makeMeasureSpec(value20, 0x40000000);
        view4.measure(value19, value21);
        android.graphics.Rect rect12 = this.returnEndBounds;
        int value22 = rect12.left;
        int value23 = rect12.top;
        int value24 = rect12.right;
        int value25 = rect12.bottom;
        view4.layout(value22, value23, value24, value25);
    }

    public void setShapeProvider(com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$ShapeProvider shapeProvider) {
        this.shapeProvider = shapeProvider;
    }

    public void setSharedElementReenterTransitionEnabled(boolean flag) {
        this.sharedElementReenterTransitionEnabled = flag;
    }

    public void setTransparentWindowBackgroundEnabled(boolean flag) {
        this.transparentWindowBackgroundEnabled = flag;
    }
}
