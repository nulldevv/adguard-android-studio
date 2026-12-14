package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$Api33Impl {
    private AppCompatDelegateImpl$Api33Impl() {}

    public static android.window.OnBackInvokedDispatcher getOnBackInvokedDispatcher(android.app.Activity activity) {
        return androidx.appcompat.app.g.a(activity);
    }

    public static android.window.OnBackInvokedCallback registerOnBackPressedCallback(Object object, androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        java.util.Objects.requireNonNull((Object) appCompatDelegateImpl);
        androidx.appcompat.app.i item = new androidx.appcompat.app.i(appCompatDelegateImpl);
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = androidx.appcompat.app.e.a(object);
        androidx.appcompat.app.h.a(onBackInvokedDispatcher, 0xf4240, (android.window.OnBackInvokedCallback) item);
        return item;
    }

    public static void unregisterOnBackInvokedCallback(Object object, Object object2) {
        android.window.OnBackInvokedCallback onBackInvokedCallback = androidx.appcompat.app.d.a(object2);
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = androidx.appcompat.app.e.a(object);
        androidx.appcompat.app.f.a(onBackInvokedDispatcher, onBackInvokedCallback);
    }
}
