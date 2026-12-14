package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$Api33Impl {
    private Toolbar$Api33Impl() {}

    public static android.window.OnBackInvokedDispatcher findOnBackInvokedDispatcher(android.view.View view) {
        return view.findOnBackInvokedDispatcher();
    }

    public static android.window.OnBackInvokedCallback newOnBackInvokedCallback(Runnable runnable) {
        java.util.Objects.requireNonNull((Object) runnable);
        androidx.appcompat.widget.x item = new androidx.appcompat.widget.x(runnable);
        return item;
    }

    public static void tryRegisterOnBackInvokedCallback(Object object, Object object2) {
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = (android.window.OnBackInvokedDispatcher) object;
        android.window.OnBackInvokedCallback onBackInvokedCallback = (android.window.OnBackInvokedCallback) object2;
        onBackInvokedDispatcher.registerOnBackInvokedCallback(0xf4240, onBackInvokedCallback);
    }

    public static void tryUnregisterOnBackInvokedCallback(Object object, Object object2) {
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = (android.window.OnBackInvokedDispatcher) object;
        android.window.OnBackInvokedCallback onBackInvokedCallback = (android.window.OnBackInvokedCallback) object2;
        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
    }
}
