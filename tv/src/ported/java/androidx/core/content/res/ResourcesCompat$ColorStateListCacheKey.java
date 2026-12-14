package androidx.core.content.res;

/** ResourcesCompat.java */
final class ResourcesCompat$ColorStateListCacheKey {
    final android.content.res.Resources mResources;
    final android.content.res.Resources.Theme mTheme;

    public ResourcesCompat$ColorStateListCacheKey(android.content.res.Resources resources, android.content.res.Resources.Theme theme) {
        this.mResources = resources;
        this.mTheme = theme;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey.class;
            if (type2 == type) {
                androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey colorStateListCacheKey = (androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) object;
                android.content.res.Resources resources = this.mResources;
                android.content.res.Resources resources2 = colorStateListCacheKey.mResources;
                boolean flag = resources.equals((Object) resources2);
                if (!flag) {
                    return false;
                }
                android.content.res.Resources.Theme theme = this.mTheme;
                android.content.res.Resources.Theme theme2 = colorStateListCacheKey.mTheme;
                boolean flag2 = androidx.core.util.ObjectsCompat.equals((Object) theme, (Object) theme2);
                if (!flag2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.content.res.Resources resources = this.mResources;
        android.content.res.Resources.Theme theme = this.mTheme;
        Object[] array = new Object[] {resources, theme};
        return androidx.core.util.ObjectsCompat.hash(array);
    }
}
