package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$AccessibilityPaneVisibilityManager implements android.view.ViewTreeObserver.OnGlobalLayoutListener, android.view.View.OnAttachStateChangeListener {
    private final java.util.WeakHashMap mPanesToVisible;

    public ViewCompat$AccessibilityPaneVisibilityManager() {
        java.util.WeakHashMap weakHashMap = new java.util.WeakHashMap();
        this.mPanesToVisible = weakHashMap;
    }

    private void checkPaneVisibility(java.util.Map.Entry entry) {
        Object object = entry.getKey();
        android.view.View view = (android.view.View) object;
        Object object2 = entry.getValue();
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        boolean flag2 = view.isShown();
        if (!flag2) {
            if (flag == false) {
                return;
            }
            if (0 == 0) {
                androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 32);
                Boolean item2 = Boolean.valueOf(false);
                entry.setValue((Object) item2);
                return;
            }
            androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 16);
            Boolean item3 = Boolean.valueOf(false);
            entry.setValue((Object) item3);
            return;
        }
        int value = view.getWindowVisibility();
        if (value != 0) {
            if (flag == false) {
                return;
            }
            if (0 == 0) {
                androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 32);
                Boolean item4 = Boolean.valueOf(false);
                entry.setValue((Object) item4);
                return;
            }
            androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 16);
            Boolean item5 = Boolean.valueOf(false);
            entry.setValue((Object) item5);
            return;
        }
        if (flag == true) {
            return;
        }
        if (1 == 0) {
            androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 32);
            Boolean item6 = Boolean.valueOf(true);
            entry.setValue((Object) item6);
            return;
        }
        androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 16);
        Boolean item7 = Boolean.valueOf(true);
        entry.setValue((Object) item7);
    }

    private void registerForLayoutCallback(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
    }

    private void unregisterForLayoutCallback(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
    }

    public void addAccessibilityPane(android.view.View view) {
        java.util.WeakHashMap weakHashMap = this.mPanesToVisible;
        boolean flag = view.isShown();
        if (!flag) {
            Boolean item = Boolean.valueOf(false);
            weakHashMap.put((Object) view, (Object) item);
            view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            boolean flag2 = view.isAttachedToWindow();
            if (!flag2) {
                return;
            }
            this.registerForLayoutCallback(view);
            return;
        }
        int value = view.getWindowVisibility();
        if (value != 0) {
            Boolean item2 = Boolean.valueOf(false);
            weakHashMap.put((Object) view, (Object) item2);
            view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            boolean flag3 = view.isAttachedToWindow();
            if (!flag3) {
                return;
            }
            this.registerForLayoutCallback(view);
            return;
        }
        Boolean item3 = Boolean.valueOf(true);
        weakHashMap.put((Object) view, (Object) item3);
        view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        boolean flag4 = view.isAttachedToWindow();
        if (!flag4) {
            return;
        }
        this.registerForLayoutCallback(view);
    }

    public void onGlobalLayout() {

    }

    public void onViewAttachedToWindow(android.view.View view) {
        this.registerForLayoutCallback(view);
    }

    public void onViewDetachedFromWindow(android.view.View view) {

    }

    public void removeAccessibilityPane(android.view.View view) {
        java.util.WeakHashMap weakHashMap = this.mPanesToVisible;
        weakHashMap.remove((Object) view);
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        this.unregisterForLayoutCallback(view);
    }
}
