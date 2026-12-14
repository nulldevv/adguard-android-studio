package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api28Impl {
    private ViewCompat$Api28Impl() {}

    public static void addOnUnhandledKeyEventListener(android.view.View view, androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
        int value = androidx.core.R.id.tag_unhandled_key_listeners;
        Object object = view.getTag(value);
        androidx.collection.SimpleArrayMap simpleArrayMap = (androidx.collection.SimpleArrayMap) object;
        if (simpleArrayMap != null) {
            java.util.Objects.requireNonNull((Object) onUnhandledKeyEventListenerCompat);
            androidx.core.view.E item = new androidx.core.view.E(onUnhandledKeyEventListenerCompat);
            simpleArrayMap.put((Object) onUnhandledKeyEventListenerCompat, (Object) item);
            view.addOnUnhandledKeyEventListener((android.view.View.OnUnhandledKeyEventListener) item);
            return;
        }
        androidx.collection.SimpleArrayMap simpleArrayMap2 = new androidx.collection.SimpleArrayMap();
        int value2 = androidx.core.R.id.tag_unhandled_key_listeners;
        view.setTag(value2, (Object) simpleArrayMap2);
        java.util.Objects.requireNonNull((Object) onUnhandledKeyEventListenerCompat);
        androidx.core.view.E item2 = new androidx.core.view.E(onUnhandledKeyEventListenerCompat);
        simpleArrayMap2.put((Object) onUnhandledKeyEventListenerCompat, (Object) item2);
        view.addOnUnhandledKeyEventListener((android.view.View.OnUnhandledKeyEventListener) item2);
    }

    public static CharSequence getAccessibilityPaneTitle(android.view.View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean isAccessibilityHeading(android.view.View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean isScreenReaderFocusable(android.view.View view) {
        return view.isScreenReaderFocusable();
    }

    public static void removeOnUnhandledKeyEventListener(android.view.View view, androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
        int value = androidx.core.R.id.tag_unhandled_key_listeners;
        Object object = view.getTag(value);
        androidx.collection.SimpleArrayMap simpleArrayMap = (androidx.collection.SimpleArrayMap) object;
        if (simpleArrayMap != null) {
            Object object2 = simpleArrayMap.get((Object) onUnhandledKeyEventListenerCompat);
            android.view.View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = (android.view.View.OnUnhandledKeyEventListener) object2;
            if (onUnhandledKeyEventListener == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            return;
        }
    }

    public static Object requireViewById(android.view.View view, int value) {
        android.view.View view2 = view.requireViewById(value);
        return view2;
    }

    public static void setAccessibilityHeading(android.view.View view, boolean flag) {
        view.setAccessibilityHeading(flag);
    }

    public static void setAccessibilityPaneTitle(android.view.View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void setAutofillId(android.view.View view, androidx.core.view.autofill.AutofillIdCompat autofillIdCompat) {
        if (autofillIdCompat != null) {
            android.view.autofill.AutofillId autofillId = autofillIdCompat.toAutofillId();
            view.setAutofillId(autofillId);
            return;
        }
        view.setAutofillId((android.view.autofill.AutofillId) null);
    }

    public static void setScreenReaderFocusable(android.view.View view, boolean flag) {
        view.setScreenReaderFocusable(flag);
    }
}
