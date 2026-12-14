package androidx.loader.app;

/** LoaderManagerImpl.java */
class LoaderManagerImpl$LoaderObserver implements androidx.lifecycle.Observer {
    private final androidx.loader.app.LoaderManager$LoaderCallbacks mCallback;
    private boolean mDeliveredData;
    private final androidx.loader.content.Loader mLoader;

    public LoaderManagerImpl$LoaderObserver(androidx.loader.content.Loader loader, androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks) {
        this.mDeliveredData = false;
        this.mLoader = loader;
        this.mCallback = loaderCallbacks;
    }

    public void dump(String text, java.io.PrintWriter printWriter) {
        printWriter.print(text);
        printWriter.print("mDeliveredData=");
        boolean flag = this.mDeliveredData;
        printWriter.println(flag);
    }

    public boolean hasDeliveredData() {
        return this.mDeliveredData;
    }

    public void onChanged(Object object) {
        boolean flag = androidx.loader.app.LoaderManagerImpl.DEBUG;
        if (!flag) {
            androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks = this.mCallback;
            androidx.loader.content.Loader loader = this.mLoader;
            loaderCallbacks.onLoadFinished(loader, object);
            this.mDeliveredData = true;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  onLoadFinished in ");
        androidx.loader.content.Loader loader2 = this.mLoader;
        stringBuilder.append((Object) loader2);
        stringBuilder.append(": ");
        androidx.loader.content.Loader loader3 = this.mLoader;
        String text = loader3.dataToString(object);
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        android.util.Log.v("LoaderManager", text2);
        androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks2 = this.mCallback;
        androidx.loader.content.Loader loader4 = this.mLoader;
        loaderCallbacks2.onLoadFinished(loader4, object);
        this.mDeliveredData = true;
    }

    public void reset() {
        boolean flag = this.mDeliveredData;
        if (!flag) {
            return;
        }
        boolean flag2 = androidx.loader.app.LoaderManagerImpl.DEBUG;
        if (!flag2) {
            androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks = this.mCallback;
            androidx.loader.content.Loader loader = this.mLoader;
            loaderCallbacks.onLoaderReset(loader);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  Resetting: ");
        androidx.loader.content.Loader loader2 = this.mLoader;
        stringBuilder.append((Object) loader2);
        String text = stringBuilder.toString();
        android.util.Log.v("LoaderManager", text);
        androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks2 = this.mCallback;
        androidx.loader.content.Loader loader3 = this.mLoader;
        loaderCallbacks2.onLoaderReset(loader3);
    }

    public String toString() {
        androidx.loader.app.LoaderManager$LoaderCallbacks loaderCallbacks = this.mCallback;
        return loaderCallbacks.toString();
    }
}
