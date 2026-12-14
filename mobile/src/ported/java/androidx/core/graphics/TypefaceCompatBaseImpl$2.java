package androidx.core.graphics;

/** TypefaceCompatBaseImpl.java */
class TypefaceCompatBaseImpl$2 implements androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor {
    final androidx.core.graphics.TypefaceCompatBaseImpl this$0;

    public TypefaceCompatBaseImpl$2(androidx.core.graphics.TypefaceCompatBaseImpl typefaceCompatBaseImpl) {
        this.this$0 = typefaceCompatBaseImpl;
    }

    public int getWeight(androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry fontFileResourceEntry) {
        return fontFileResourceEntry.getWeight();
    }

    public int getWeight(Object object) {
        androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry fontFileResourceEntry = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) object;
        return this.getWeight(fontFileResourceEntry);
    }

    public boolean isItalic(androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry fontFileResourceEntry) {
        return fontFileResourceEntry.isItalic();
    }

    public boolean isItalic(Object object) {
        androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry fontFileResourceEntry = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) object;
        return this.isItalic(fontFileResourceEntry);
    }
}
