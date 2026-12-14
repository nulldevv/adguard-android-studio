package androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VClipPath extends androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath {
    public VectorDrawableCompat$VClipPath() {
        super();
    }

    public VectorDrawableCompat$VClipPath(androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath vClipPath) {
        super((androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) vClipPath);
    }

    private void updateStateFromTypedArray(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        String text = typedArray.getString(0);
        if (text == null) {
            String text2 = typedArray.getString(1);
            if (text2 == null) {
                int value = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 2, 0);
                this.mFillRule = value;
                return;
            }
            androidx.core.graphics.PathParser$PathDataNode[] array = androidx.core.graphics.PathParser.createNodesFromPathData(text2);
            this.mNodes = array;
            int value2 = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 2, 0);
            this.mFillRule = value2;
            return;
        }
        this.mPathName = text;
        String text3 = typedArray.getString(1);
        if (text3 == null) {
            int value3 = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 2, 0);
            this.mFillRule = value3;
            return;
        }
        androidx.core.graphics.PathParser$PathDataNode[] array2 = androidx.core.graphics.PathParser.createNodesFromPathData(text3);
        this.mNodes = array2;
        int value4 = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 2, 0);
        this.mFillRule = value4;
    }

    public void inflate(android.content.res.Resources resources, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, "pathData");
        if (flag) {
            int[] array = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH;
            android.content.res.TypedArray typedArray = androidx.core.content.res.TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, array);
            this.updateStateFromTypedArray(typedArray, xmlPullParser);
            typedArray.recycle();
            return;
        }
    }

    public boolean isClipPath() {
        return true;
    }
}
