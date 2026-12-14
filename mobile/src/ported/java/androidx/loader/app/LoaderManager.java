package androidx.loader.app;

/** LoaderManager.java */
public abstract class LoaderManager {
    public LoaderManager() {}

    public static void enableDebugLogging(boolean flag) {
        androidx.loader.app.LoaderManagerImpl.DEBUG = flag;
    }

    public static androidx.loader.app.LoaderManager getInstance(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = (androidx.lifecycle.ViewModelStoreOwner) lifecycleOwner;
        androidx.lifecycle.ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        androidx.loader.app.LoaderManagerImpl loaderManagerImpl = new androidx.loader.app.LoaderManagerImpl(lifecycleOwner, viewModelStore);
        return loaderManagerImpl;
    }

    public abstract void destroyLoader(int value);

    public abstract void dump(String text, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, String[] array);

    public abstract androidx.loader.content.Loader getLoader(int value);

    public boolean hasRunningLoaders() {
        return false;
    }

    public abstract androidx.loader.content.Loader initLoader(int value, android.os.Bundle bundle, androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks);

    public abstract void markForRedelivery();

    public abstract androidx.loader.content.Loader restartLoader(int value, android.os.Bundle bundle, androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks);
}
