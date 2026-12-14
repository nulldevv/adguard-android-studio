package androidx.lifecycle;

/** LiveData.kt */
public final class LiveDataKt {
    private LiveDataKt() {}

    public static final androidx.lifecycle.Observer observe(androidx.lifecycle.LiveData liveData, androidx.lifecycle.LifecycleOwner owner, kotlin.jvm.functions.Function1 onChanged) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        kotlin.jvm.internal.p.g((Object) onChanged, "onChanged");
        androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1 item = new androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1(onChanged);
        liveData.observe(owner, (androidx.lifecycle.Observer) item);
        return item;
    }
}
