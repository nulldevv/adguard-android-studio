package androidx.lifecycle;

/** ReflectiveGenericLifecycleObserver.java */
class ReflectiveGenericLifecycleObserver implements androidx.lifecycle.LifecycleEventObserver {
    private final androidx.lifecycle.ClassesInfoCache$CallbackInfo mInfo;
    private final Object mWrapped;

    public ReflectiveGenericLifecycleObserver(Object object) {
        this.mWrapped = object;
        androidx.lifecycle.ClassesInfoCache classesInfoCache = androidx.lifecycle.ClassesInfoCache.sInstance;
        Class type = object.getClass();
        androidx.lifecycle.ClassesInfoCache$CallbackInfo callbackInfo = classesInfoCache.getInfo(type);
        this.mInfo = callbackInfo;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.ClassesInfoCache$CallbackInfo callbackInfo = this.mInfo;
        Object object = this.mWrapped;
        callbackInfo.invokeCallbacks(lifecycleOwner, event, object);
    }
}
