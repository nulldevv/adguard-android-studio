package androidx.core.graphics;

/** TypefaceCompatBaseImpl.java */
class TypefaceCompatBaseImpl$1 implements androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor {
    final androidx.core.graphics.TypefaceCompatBaseImpl this$0;

    public TypefaceCompatBaseImpl$1(androidx.core.graphics.TypefaceCompatBaseImpl typefaceCompatBaseImpl) {
        this.this$0 = typefaceCompatBaseImpl;
    }

    public int getWeight(androidx.core.provider.FontsContractCompat$FontInfo fontInfo) {
        return fontInfo.getWeight();
    }

    public int getWeight(Object object) {
        androidx.core.provider.FontsContractCompat$FontInfo fontInfo = (androidx.core.provider.FontsContractCompat$FontInfo) object;
        return this.getWeight(fontInfo);
    }

    public boolean isItalic(androidx.core.provider.FontsContractCompat$FontInfo fontInfo) {
        return fontInfo.isItalic();
    }

    public boolean isItalic(Object object) {
        androidx.core.provider.FontsContractCompat$FontInfo fontInfo = (androidx.core.provider.FontsContractCompat$FontInfo) object;
        return this.isItalic(fontInfo);
    }
}
