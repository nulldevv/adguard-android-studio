package androidx.core.text;

/** PrecomputedTextCompat.java */
public final class PrecomputedTextCompat$Params {
    private final int mBreakStrategy;
    private final int mHyphenationFrequency;
    private final android.text.TextPaint mPaint;
    private final android.text.TextDirectionHeuristic mTextDir;
    final android.text.PrecomputedText.Params mWrapped;

    public PrecomputedTextCompat$Params(android.text.PrecomputedText.Params params) {
        android.text.TextPaint textPaint = params.getTextPaint();
        this.mPaint = textPaint;
        android.text.TextDirectionHeuristic textDirectionHeuristic = params.getTextDirection();
        this.mTextDir = textDirectionHeuristic;
        int value = params.getBreakStrategy();
        this.mBreakStrategy = value;
        int value2 = params.getHyphenationFrequency();
        this.mHyphenationFrequency = value2;
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 29) {
            this.mWrapped = null;
            return;
        }
        this.mWrapped = params;
    }

    public PrecomputedTextCompat$Params(android.text.TextPaint textPaint, android.text.TextDirectionHeuristic textDirectionHeuristic, int value, int value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 29) {
            this.mWrapped = null;
            this.mPaint = textPaint;
            this.mTextDir = textDirectionHeuristic;
            this.mBreakStrategy = value;
            this.mHyphenationFrequency = value2;
            return;
        }
        android.text.PrecomputedText.Params.Builder builder = new android.text.PrecomputedText.Params.Builder(textPaint);
        android.text.PrecomputedText.Params.Builder builder2 = builder.setBreakStrategy(value);
        android.text.PrecomputedText.Params.Builder builder3 = builder2.setHyphenationFrequency(value2);
        android.text.PrecomputedText.Params.Builder builder4 = builder3.setTextDirection(textDirectionHeuristic);
        android.text.PrecomputedText.Params params = builder4.build();
        this.mWrapped = params;
        this.mPaint = textPaint;
        this.mTextDir = textDirectionHeuristic;
        this.mBreakStrategy = value;
        this.mHyphenationFrequency = value2;
    }

    public boolean equals(Object object) {
        if (object != this) {
            boolean flag = object instanceof androidx.core.text.PrecomputedTextCompat$Params;
            if (flag) {
                androidx.core.text.PrecomputedTextCompat$Params params = (androidx.core.text.PrecomputedTextCompat$Params) object;
                boolean flag2 = this.equalsWithoutTextDirection(params);
                if (flag2) {
                    android.text.TextDirectionHeuristic textDirectionHeuristic = this.mTextDir;
                    android.text.TextDirectionHeuristic textDirectionHeuristic2 = params.getTextDirection();
                    if (textDirectionHeuristic != textDirectionHeuristic2) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean equalsWithoutTextDirection(androidx.core.text.PrecomputedTextCompat$Params params) {
        int value = this.mBreakStrategy;
        int value2 = params.getBreakStrategy();
        if (value == value2) {
            int value3 = this.mHyphenationFrequency;
            int value4 = params.getHyphenationFrequency();
            if (value3 == value4) {
                android.text.TextPaint textPaint = this.mPaint;
                float value5 = ((android.graphics.Paint) textPaint).getTextSize();
                android.text.TextPaint textPaint2 = params.getTextPaint();
                float value6 = ((android.graphics.Paint) textPaint2).getTextSize();
                int value7 = (value5 == value6 ? 0 : value5 > value6 ? 1 : -1);
                if (value7 == 0) {
                    android.text.TextPaint textPaint3 = this.mPaint;
                    float value8 = ((android.graphics.Paint) textPaint3).getTextScaleX();
                    android.text.TextPaint textPaint4 = params.getTextPaint();
                    float value9 = ((android.graphics.Paint) textPaint4).getTextScaleX();
                    int value10 = (value8 == value9 ? 0 : value8 > value9 ? 1 : -1);
                    if (value10 == 0) {
                        android.text.TextPaint textPaint5 = this.mPaint;
                        float value11 = ((android.graphics.Paint) textPaint5).getTextSkewX();
                        android.text.TextPaint textPaint6 = params.getTextPaint();
                        float value12 = ((android.graphics.Paint) textPaint6).getTextSkewX();
                        int value13 = (value11 == value12 ? 0 : value11 > value12 ? 1 : -1);
                        if (value13 == 0) {
                            android.text.TextPaint textPaint7 = this.mPaint;
                            float value14 = ((android.graphics.Paint) textPaint7).getLetterSpacing();
                            android.text.TextPaint textPaint8 = params.getTextPaint();
                            float value15 = ((android.graphics.Paint) textPaint8).getLetterSpacing();
                            int value16 = (value14 == value15 ? 0 : value14 > value15 ? 1 : -1);
                            if (value16 == 0) {
                                android.text.TextPaint textPaint9 = this.mPaint;
                                String text = ((android.graphics.Paint) textPaint9).getFontFeatureSettings();
                                android.text.TextPaint textPaint10 = params.getTextPaint();
                                String text2 = ((android.graphics.Paint) textPaint10).getFontFeatureSettings();
                                boolean flag = android.text.TextUtils.equals((CharSequence) text, (CharSequence) text2);
                                if (flag) {
                                    android.text.TextPaint textPaint11 = this.mPaint;
                                    int value17 = ((android.graphics.Paint) textPaint11).getFlags();
                                    android.text.TextPaint textPaint12 = params.getTextPaint();
                                    int value18 = ((android.graphics.Paint) textPaint12).getFlags();
                                    if (value17 == value18) {
                                        android.text.TextPaint textPaint13 = this.mPaint;
                                        android.os.LocaleList localeList = ((android.graphics.Paint) textPaint13).getTextLocales();
                                        android.text.TextPaint textPaint14 = params.getTextPaint();
                                        android.os.LocaleList localeList2 = ((android.graphics.Paint) textPaint14).getTextLocales();
                                        boolean flag2 = localeList.equals((Object) localeList2);
                                        if (flag2) {
                                            android.text.TextPaint textPaint15 = this.mPaint;
                                            android.graphics.Typeface typeface = ((android.graphics.Paint) textPaint15).getTypeface();
                                            if (typeface != null) {
                                                android.text.TextPaint textPaint16 = this.mPaint;
                                                android.graphics.Typeface typeface2 = ((android.graphics.Paint) textPaint16).getTypeface();
                                                android.text.TextPaint textPaint17 = params.getTextPaint();
                                                android.graphics.Typeface typeface3 = ((android.graphics.Paint) textPaint17).getTypeface();
                                                boolean flag3 = typeface2.equals((Object) typeface3);
                                                if (flag3) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            android.text.TextPaint textPaint18 = params.getTextPaint();
                                            android.graphics.Typeface typeface4 = ((android.graphics.Paint) textPaint18).getTypeface();
                                            if (typeface4 == null) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int getBreakStrategy() {
        return this.mBreakStrategy;
    }

    public int getHyphenationFrequency() {
        return this.mHyphenationFrequency;
    }

    public android.text.TextDirectionHeuristic getTextDirection() {
        return this.mTextDir;
    }

    public android.text.TextPaint getTextPaint() {
        return this.mPaint;
    }

    public int hashCode() {
        android.text.TextPaint textPaint = this.mPaint;
        float value = ((android.graphics.Paint) textPaint).getTextSize();
        Float item = Float.valueOf(value);
        android.text.TextPaint textPaint2 = this.mPaint;
        float value2 = ((android.graphics.Paint) textPaint2).getTextScaleX();
        Float item2 = Float.valueOf(value2);
        android.text.TextPaint textPaint3 = this.mPaint;
        float value3 = ((android.graphics.Paint) textPaint3).getTextSkewX();
        Float item3 = Float.valueOf(value3);
        android.text.TextPaint textPaint4 = this.mPaint;
        float value4 = ((android.graphics.Paint) textPaint4).getLetterSpacing();
        Float item4 = Float.valueOf(value4);
        android.text.TextPaint textPaint5 = this.mPaint;
        int value5 = ((android.graphics.Paint) textPaint5).getFlags();
        Integer integer = Integer.valueOf(value5);
        android.text.TextPaint textPaint6 = this.mPaint;
        android.os.LocaleList localeList = ((android.graphics.Paint) textPaint6).getTextLocales();
        android.text.TextPaint textPaint7 = this.mPaint;
        android.graphics.Typeface typeface = ((android.graphics.Paint) textPaint7).getTypeface();
        android.text.TextPaint textPaint8 = this.mPaint;
        boolean flag = ((android.graphics.Paint) textPaint8).isElegantTextHeight();
        Boolean item5 = Boolean.valueOf(flag);
        android.text.TextDirectionHeuristic textDirectionHeuristic = this.mTextDir;
        int value6 = this.mBreakStrategy;
        Integer integer2 = Integer.valueOf(value6);
        int value7 = this.mHyphenationFrequency;
        Integer integer3 = Integer.valueOf(value7);
        Object[] array = new Object[] {item, item2, item3, item4, integer, localeList, typeface, item5, textDirectionHeuristic, integer2, integer3};
        return androidx.core.util.ObjectsCompat.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("textSize=");
        android.text.TextPaint textPaint = this.mPaint;
        float value = ((android.graphics.Paint) textPaint).getTextSize();
        stringBuilder2.append(value);
        String text = stringBuilder2.toString();
        stringBuilder.append(text);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(", textScaleX=");
        android.text.TextPaint textPaint2 = this.mPaint;
        float value2 = ((android.graphics.Paint) textPaint2).getTextScaleX();
        stringBuilder3.append(value2);
        String text2 = stringBuilder3.toString();
        stringBuilder.append(text2);
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(", textSkewX=");
        android.text.TextPaint textPaint3 = this.mPaint;
        float value3 = ((android.graphics.Paint) textPaint3).getTextSkewX();
        stringBuilder4.append(value3);
        String text3 = stringBuilder4.toString();
        stringBuilder.append(text3);
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(", letterSpacing=");
        android.text.TextPaint textPaint4 = this.mPaint;
        float value4 = ((android.graphics.Paint) textPaint4).getLetterSpacing();
        stringBuilder5.append(value4);
        String text4 = stringBuilder5.toString();
        stringBuilder.append(text4);
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(", elegantTextHeight=");
        android.text.TextPaint textPaint5 = this.mPaint;
        boolean flag = ((android.graphics.Paint) textPaint5).isElegantTextHeight();
        stringBuilder6.append(flag);
        String text5 = stringBuilder6.toString();
        stringBuilder.append(text5);
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(", textLocale=");
        android.text.TextPaint textPaint6 = this.mPaint;
        android.os.LocaleList localeList = ((android.graphics.Paint) textPaint6).getTextLocales();
        stringBuilder7.append((Object) localeList);
        String text6 = stringBuilder7.toString();
        stringBuilder.append(text6);
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append(", typeface=");
        android.text.TextPaint textPaint7 = this.mPaint;
        android.graphics.Typeface typeface = ((android.graphics.Paint) textPaint7).getTypeface();
        stringBuilder8.append((Object) typeface);
        String text7 = stringBuilder8.toString();
        stringBuilder.append(text7);
        StringBuilder stringBuilder9 = new StringBuilder();
        stringBuilder9.append(", variationSettings=");
        android.text.TextPaint textPaint8 = this.mPaint;
        String text8 = ((android.graphics.Paint) textPaint8).getFontVariationSettings();
        stringBuilder9.append(text8);
        String text9 = stringBuilder9.toString();
        stringBuilder.append(text9);
        StringBuilder stringBuilder10 = new StringBuilder();
        stringBuilder10.append(", textDir=");
        android.text.TextDirectionHeuristic textDirectionHeuristic = this.mTextDir;
        stringBuilder10.append((Object) textDirectionHeuristic);
        String text10 = stringBuilder10.toString();
        stringBuilder.append(text10);
        StringBuilder stringBuilder11 = new StringBuilder();
        stringBuilder11.append(", breakStrategy=");
        int value5 = this.mBreakStrategy;
        stringBuilder11.append(value5);
        String text11 = stringBuilder11.toString();
        stringBuilder.append(text11);
        StringBuilder stringBuilder12 = new StringBuilder();
        stringBuilder12.append(", hyphenationFrequency=");
        int value6 = this.mHyphenationFrequency;
        stringBuilder12.append(value6);
        String text12 = stringBuilder12.toString();
        stringBuilder.append(text12);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
