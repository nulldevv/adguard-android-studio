package androidx.lifecycle;

/** SavedStateHandle.kt */
public final class SavedStateHandle$SavingStateLiveData extends androidx.lifecycle.MutableLiveData {
    private androidx.lifecycle.SavedStateHandle handle;
    private String key;

    public SavedStateHandle$SavingStateLiveData(androidx.lifecycle.SavedStateHandle savedStateHandle, String key) {
        super();
        kotlin.jvm.internal.p.g((Object) key, "key");
        this.key = key;
        this.handle = savedStateHandle;
    }

    public SavedStateHandle$SavingStateLiveData(androidx.lifecycle.SavedStateHandle savedStateHandle, String key, Object object) {
        super(object);
        kotlin.jvm.internal.p.g((Object) key, "key");
        this.key = key;
        this.handle = savedStateHandle;
    }

    public final void detach() {
        this.handle = null;
    }

    public void setValue(Object object) {
        androidx.lifecycle.SavedStateHandle savedStateHandle = this.handle;
        if (savedStateHandle == null) {
            super.setValue(object);
            return;
        }
        java.util.Map map = androidx.lifecycle.SavedStateHandle.access$getRegular$p(savedStateHandle);
        String text = this.key;
        map.put((Object) text, object);
        java.util.Map map2 = androidx.lifecycle.SavedStateHandle.access$getFlows$p(savedStateHandle);
        String text2 = this.key;
        Object object2 = map2.get((Object) text2);
        S8.o item = (S8.o) object2;
        if (item != null) {
            item.setValue(object);
            super.setValue(object);
            return;
        }
        super.setValue(object);
    }
}
