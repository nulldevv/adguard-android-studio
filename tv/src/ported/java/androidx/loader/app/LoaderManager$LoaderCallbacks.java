package androidx.loader.app;

/** LoaderManager.java */
public interface LoaderManager$LoaderCallbacks {
    androidx.loader.content.Loader onCreateLoader(int value, android.os.Bundle bundle);

    void onLoadFinished(androidx.loader.content.Loader loader, Object object);

    void onLoaderReset(androidx.loader.content.Loader loader);
}
