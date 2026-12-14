package s1;

/** OtherBrowsers.kt */
public enum c {
    Chrome("com.android.chrome"),
    Firefox("org.mozilla.firefox"),
    Brave("com.brave.browser"),
    Opera("com.opera.browser");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String packageName;

    c(String packageName) {
        this.packageName = packageName;
    }

    public static m7.a getEntries() {
        return s1.c.$ENTRIES;
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
