package androidx.core.content.res;

/** ResourcesCompat.java */
class ResourcesCompat$ColorStateListCacheEntry {
    final android.content.res.Configuration mConfiguration;
    final int mThemeHash;
    final android.content.res.ColorStateList mValue;

    public ResourcesCompat$ColorStateListCacheEntry(android.content.res.ColorStateList colorStateList, android.content.res.Configuration configuration, android.content.res.Resources.Theme theme) {
        this.mValue = colorStateList;
        this.mConfiguration = configuration;
        if (theme != null) {
            int value = theme.hashCode();
            this.mThemeHash = value;
            return;
        }
        this.mThemeHash = 0;
    }
}
