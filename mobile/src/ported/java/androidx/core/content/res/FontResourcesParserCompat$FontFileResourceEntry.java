package androidx.core.content.res;

/** FontResourcesParserCompat.java */
public final class FontResourcesParserCompat$FontFileResourceEntry {
    private final String mFileName;
    private final boolean mItalic;
    private final int mResourceId;
    private final int mTtcIndex;
    private final String mVariationSettings;
    private final int mWeight;

    public FontResourcesParserCompat$FontFileResourceEntry(String text, int value, boolean flag, String text2, int value2, int value3) {
        this.mFileName = text;
        this.mWeight = value;
        this.mItalic = flag;
        this.mVariationSettings = text2;
        this.mTtcIndex = value2;
        this.mResourceId = value3;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public int getResourceId() {
        return this.mResourceId;
    }

    public int getTtcIndex() {
        return this.mTtcIndex;
    }

    public String getVariationSettings() {
        return this.mVariationSettings;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public boolean isItalic() {
        return this.mItalic;
    }
}
