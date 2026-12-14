package androidx.core.content.res;

/** FontResourcesParserCompat.java */
public final class FontResourcesParserCompat$ProviderResourceEntry implements androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry {
    private final androidx.core.provider.FontRequest mRequest;
    private final int mStrategy;
    private final String mSystemFontFamilyName;
    private final int mTimeoutMs;

    public FontResourcesParserCompat$ProviderResourceEntry(androidx.core.provider.FontRequest fontRequest, int value, int value2) {
        this(fontRequest, value, value2, (String) null);
    }

    public FontResourcesParserCompat$ProviderResourceEntry(androidx.core.provider.FontRequest fontRequest, int value, int value2, String text) {
        this.mRequest = fontRequest;
        this.mStrategy = value;
        this.mTimeoutMs = value2;
        this.mSystemFontFamilyName = text;
    }

    public int getFetchStrategy() {
        return this.mStrategy;
    }

    public androidx.core.provider.FontRequest getRequest() {
        return this.mRequest;
    }

    public String getSystemFontFamilyName() {
        return this.mSystemFontFamilyName;
    }

    public int getTimeout() {
        return this.mTimeoutMs;
    }
}
