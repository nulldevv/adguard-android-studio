package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$Anchor implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnGlobalLayoutListener {
    private final java.lang.ref.WeakReference anchorView;
    private final java.lang.ref.WeakReference transientBottomBar;

    private BaseTransientBottomBar$Anchor(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar, android.view.View view) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) baseTransientBottomBar);
        this.transientBottomBar = weakReference;
        java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) view);
        this.anchorView = weakReference2;
    }

    public static com.google.android.material.snackbar.BaseTransientBottomBar$Anchor anchor(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar, android.view.View view) {
        com.google.android.material.snackbar.BaseTransientBottomBar$Anchor anchor = new com.google.android.material.snackbar.BaseTransientBottomBar$Anchor(baseTransientBottomBar, view);
        boolean flag = androidx.core.view.ViewCompat.isAttachedToWindow(view);
        if (!flag) {
            view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) anchor);
            return anchor;
        }
        com.google.android.material.internal.ViewUtils.addOnGlobalLayoutListener(view, (android.view.ViewTreeObserver.OnGlobalLayoutListener) anchor);
        view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) anchor);
        return anchor;
    }

    private boolean unanchorIfNoTransientBottomBar() {
        java.lang.ref.WeakReference weakReference = this.transientBottomBar;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        if (object != null) {
            return false;
        }
        this.unanchor();
        return true;
    }

    public android.view.View getAnchorView() {
        java.lang.ref.WeakReference weakReference = this.anchorView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        return (android.view.View) object;
    }

    public void onGlobalLayout() {
        boolean flag = this.unanchorIfNoTransientBottomBar();
        if (flag) {
            return;
        }
        java.lang.ref.WeakReference weakReference = this.transientBottomBar;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = (com.google.android.material.snackbar.BaseTransientBottomBar) object;
        boolean flag2 = com.google.android.material.snackbar.BaseTransientBottomBar.access$2100(baseTransientBottomBar);
        if (flag2) {
            java.lang.ref.WeakReference weakReference2 = this.transientBottomBar;
            Object object2 = ((java.lang.ref.Reference) weakReference2).get();
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = (com.google.android.material.snackbar.BaseTransientBottomBar) object2;
            com.google.android.material.snackbar.BaseTransientBottomBar.access$2200(baseTransientBottomBar2);
            return;
        }
    }

    public void onViewAttachedToWindow(android.view.View view) {
        boolean flag = this.unanchorIfNoTransientBottomBar();
        if (!flag) {
            com.google.android.material.internal.ViewUtils.addOnGlobalLayoutListener(view, (android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
            return;
        }
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        boolean flag = this.unanchorIfNoTransientBottomBar();
        if (!flag) {
            com.google.android.material.internal.ViewUtils.removeOnGlobalLayoutListener(view, (android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
            return;
        }
    }

    public void unanchor() {
        java.lang.ref.WeakReference weakReference = this.anchorView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        if (object == null) {
            java.lang.ref.WeakReference weakReference2 = this.anchorView;
            ((java.lang.ref.Reference) weakReference2).clear();
            java.lang.ref.WeakReference weakReference3 = this.transientBottomBar;
            ((java.lang.ref.Reference) weakReference3).clear();
            return;
        }
        java.lang.ref.WeakReference weakReference4 = this.anchorView;
        Object object2 = ((java.lang.ref.Reference) weakReference4).get();
        android.view.View view = (android.view.View) object2;
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        java.lang.ref.WeakReference weakReference5 = this.anchorView;
        Object object3 = ((java.lang.ref.Reference) weakReference5).get();
        android.view.View view2 = (android.view.View) object3;
        com.google.android.material.internal.ViewUtils.removeOnGlobalLayoutListener(view2, (android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
        java.lang.ref.WeakReference weakReference6 = this.anchorView;
        ((java.lang.ref.Reference) weakReference6).clear();
        java.lang.ref.WeakReference weakReference7 = this.transientBottomBar;
        ((java.lang.ref.Reference) weakReference7).clear();
    }
}
