package androidx.fragment.app;

/** FragmentController.java */
public class FragmentController {
    private final androidx.fragment.app.FragmentHostCallback mHost;

    private FragmentController(androidx.fragment.app.FragmentHostCallback fragmentHostCallback) {
        this.mHost = fragmentHostCallback;
    }

    public static androidx.fragment.app.FragmentController createController(androidx.fragment.app.FragmentHostCallback fragmentHostCallback) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) fragmentHostCallback, (Object) "callbacks == null");
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback2 = (androidx.fragment.app.FragmentHostCallback) object;
        return new androidx.fragment.app.FragmentController(fragmentHostCallback2);
    }

    public void attachHost(androidx.fragment.app.Fragment fragment) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.attachController(fragmentHostCallback, (androidx.fragment.app.FragmentContainer) fragmentHostCallback, fragment);
    }

    public void dispatchActivityCreated() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchActivityCreated();
    }

    public void dispatchConfigurationChanged(android.content.res.Configuration configuration) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchConfigurationChanged(configuration, true);
    }

    public boolean dispatchContextItemSelected(android.view.MenuItem menuItem) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.dispatchContextItemSelected(menuItem);
    }

    public void dispatchCreate() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchCreate();
    }

    public boolean dispatchCreateOptionsMenu(android.view.Menu menu, android.view.MenuInflater menuInflater) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.dispatchCreateOptionsMenu(menu, menuInflater);
    }

    public void dispatchDestroy() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchDestroy();
    }

    public void dispatchDestroyView() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchDestroyView();
    }

    public void dispatchLowMemory() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchLowMemory(true);
    }

    public void dispatchMultiWindowModeChanged(boolean flag) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchMultiWindowModeChanged(flag, true);
    }

    public boolean dispatchOptionsItemSelected(android.view.MenuItem menuItem) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.dispatchOptionsItemSelected(menuItem);
    }

    public void dispatchOptionsMenuClosed(android.view.Menu menu) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchOptionsMenuClosed(menu);
    }

    public void dispatchPause() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchPause();
    }

    public void dispatchPictureInPictureModeChanged(boolean flag) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchPictureInPictureModeChanged(flag, true);
    }

    public boolean dispatchPrepareOptionsMenu(android.view.Menu menu) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.dispatchPrepareOptionsMenu(menu);
    }

    public void dispatchReallyStop() {

    }

    public void dispatchResume() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchResume();
    }

    public void dispatchStart() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchStart();
    }

    public void dispatchStop() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.dispatchStop();
    }

    public void doLoaderDestroy() {

    }

    public void doLoaderRetain() {

    }

    public void doLoaderStart() {

    }

    public void doLoaderStop(boolean flag) {

    }

    public void dumpLoaders(String text, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, String[] array) {

    }

    public boolean execPendingActions() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.execPendingActions(true);
    }

    public androidx.fragment.app.Fragment findFragmentByWho(String text) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.findFragmentByWho(text);
    }

    public java.util.List getActiveFragments(java.util.List list) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.getActiveFragments();
    }

    public int getActiveFragmentsCount() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.getActiveFragmentCount();
    }

    public androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        return fragmentHostCallback.mFragmentManager;
    }

    public androidx.loader.app.LoaderManager getSupportLoaderManager() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
        throw unsupportedOperationException;
    }

    public void noteStateNotSaved() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.noteStateNotSaved();
    }

    public android.view.View onCreateView(android.view.View view, String text, android.content.Context context, android.util.AttributeSet attributeSet) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        android.view.LayoutInflater.Factory2 factory2 = fragmentManager.getLayoutInflaterFactory();
        return factory2.onCreateView(view, text, context, attributeSet);
    }

    public void reportLoaderStart() {

    }

    public void restoreAllState(android.os.Parcelable parcelable, androidx.fragment.app.FragmentManagerNonConfig fragmentManagerNonConfig) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.restoreAllState(parcelable, fragmentManagerNonConfig);
    }

    public void restoreAllState(android.os.Parcelable parcelable, java.util.List list) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        androidx.fragment.app.FragmentManagerNonConfig fragmentManagerNonConfig = new androidx.fragment.app.FragmentManagerNonConfig((java.util.Collection) list, (java.util.Map) null, (java.util.Map) null);
        fragmentManager.restoreAllState(parcelable, fragmentManagerNonConfig);
    }

    public void restoreLoaderNonConfig(androidx.collection.SimpleArrayMap simpleArrayMap) {

    }

    public void restoreSaveState(android.os.Parcelable parcelable) {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        boolean flag = fragmentHostCallback instanceof androidx.lifecycle.ViewModelStoreOwner;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you\'re still using retainNestedNonConfig().");
            throw illegalStateException;
        }
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        fragmentManager.restoreSaveState(parcelable);
    }

    public androidx.collection.SimpleArrayMap retainLoaderNonConfig() {
        return null;
    }

    public androidx.fragment.app.FragmentManagerNonConfig retainNestedNonConfig() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.retainNonConfig();
    }

    public java.util.List retainNonConfig() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        androidx.fragment.app.FragmentManagerNonConfig fragmentManagerNonConfig = fragmentManager.retainNonConfig();
        if (fragmentManagerNonConfig == null) {
            return null;
        }
        java.util.Collection collection = fragmentManagerNonConfig.getFragments();
        if (collection == null) {
            return null;
        }
        java.util.Collection collection2 = fragmentManagerNonConfig.getFragments();
        java.util.ArrayList arrayList = new java.util.ArrayList(collection2);
        return arrayList;
    }

    public android.os.Parcelable saveAllState() {
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = this.mHost;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentHostCallback.mFragmentManager;
        return fragmentManager.saveAllState();
    }
}
