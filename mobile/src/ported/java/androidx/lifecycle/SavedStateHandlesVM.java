package androidx.lifecycle;

/** SavedStateHandleSupport.kt */
public final class SavedStateHandlesVM extends androidx.lifecycle.ViewModel {
    private final java.util.Map handles;

    public SavedStateHandlesVM() {
        super();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.handles = linkedHashMap;
    }

    public final java.util.Map getHandles() {
        return this.handles;
    }
}
