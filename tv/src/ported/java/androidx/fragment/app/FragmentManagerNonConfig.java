package androidx.fragment.app;

/** FragmentManagerNonConfig.java */
public class FragmentManagerNonConfig {
    private final java.util.Map mChildNonConfigs;
    private final java.util.Collection mFragments;
    private final java.util.Map mViewModelStores;

    public FragmentManagerNonConfig(java.util.Collection collection, java.util.Map map, java.util.Map map2) {
        this.mFragments = collection;
        this.mChildNonConfigs = map;
        this.mViewModelStores = map2;
    }

    public java.util.Map getChildNonConfigs() {
        return this.mChildNonConfigs;
    }

    public java.util.Collection getFragments() {
        return this.mFragments;
    }

    public java.util.Map getViewModelStores() {
        return this.mViewModelStores;
    }

    public boolean isRetaining(androidx.fragment.app.Fragment fragment) {
        java.util.Collection collection = this.mFragments;
        if (collection != null) {
            return collection.contains((Object) fragment);
        }
        return false;
    }
}
