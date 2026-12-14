package androidx.window.layout;

/** WindowBackend.kt */
public interface WindowBackend {
    void registerLayoutChangeCallback(android.app.Activity activity, java.util.concurrent.Executor executor, androidx.core.util.Consumer consumer);

    void unregisterLayoutChangeCallback(androidx.core.util.Consumer consumer);
}
