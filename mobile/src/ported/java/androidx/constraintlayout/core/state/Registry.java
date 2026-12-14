package androidx.constraintlayout.core.state;

/** Registry.java */
public class Registry {
    private static final androidx.constraintlayout.core.state.Registry sRegistry;
    private java.util.HashMap mCallbacks;

    static {
        androidx.constraintlayout.core.state.Registry registry = new androidx.constraintlayout.core.state.Registry();
        sRegistry = registry;
    }

    public Registry() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.mCallbacks = hashMap;
    }

    public static androidx.constraintlayout.core.state.Registry getInstance() {
        return androidx.constraintlayout.core.state.Registry.sRegistry;
    }

    public String currentContent(String text) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return null;
        }
        return registryCallback.currentMotionScene();
    }

    public String currentLayoutInformation(String text) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return null;
        }
        return registryCallback.currentLayoutInformation();
    }

    public long getLastModified(String text) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return 9223372036854775807L;
        }
        return registryCallback.getLastModified();
    }

    public java.util.Set getLayoutList() {
        java.util.HashMap hashMap = this.mCallbacks;
        return hashMap.keySet();
    }

    public void register(String text, androidx.constraintlayout.core.state.RegistryCallback registryCallback) {
        java.util.HashMap hashMap = this.mCallbacks;
        hashMap.put((Object) text, (Object) registryCallback);
    }

    public void setDrawDebug(String text, int value) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return;
        }
        registryCallback.setDrawDebug(value);
    }

    public void setLayoutInformationMode(String text, int value) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return;
        }
        registryCallback.setLayoutInformationMode(value);
    }

    public void unregister(String text, androidx.constraintlayout.core.state.RegistryCallback registryCallback) {
        java.util.HashMap hashMap = this.mCallbacks;
        hashMap.remove((Object) text);
    }

    public void updateContent(String text, String text2) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return;
        }
        registryCallback.onNewMotionScene(text2);
    }

    public void updateDimensions(String text, int value, int value2) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return;
        }
        registryCallback.onDimensions(value, value2);
    }

    public void updateProgress(String text, float value) {
        java.util.HashMap hashMap = this.mCallbacks;
        Object object = hashMap.get((Object) text);
        androidx.constraintlayout.core.state.RegistryCallback registryCallback = (androidx.constraintlayout.core.state.RegistryCallback) object;
        if (registryCallback == null) {
            return;
        }
        registryCallback.onProgress(value);
    }
}
