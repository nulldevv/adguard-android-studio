package androidx.window.layout;

/** ExtensionInterfaceCompat.kt */
public interface ExtensionInterfaceCompat {
    void onWindowLayoutChangeListenerAdded(android.app.Activity activity);

    void onWindowLayoutChangeListenerRemoved(android.app.Activity activity);

    void setExtensionCallback(androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface extensionCallbackInterface);

    boolean validateExtensionInterface();
}
