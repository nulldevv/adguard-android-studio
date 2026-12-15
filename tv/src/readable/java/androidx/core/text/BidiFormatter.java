package androidx.core.text;

import android.text.SpannableStringBuilder;
import androidx.core.text.BidiFormatter$Builder;
import androidx.core.text.BidiFormatter$DirectionalityEstimator;
import java.util.Locale;

public final class BidiFormatter {
    private static final int DEFAULT_FLAGS = 2;
    static final BidiFormatter DEFAULT_LTR_INSTANCE;
    static final BidiFormatter DEFAULT_RTL_INSTANCE;
    static final TextDirectionHeuristicCompat DEFAULT_TEXT_DIRECTION_HEURISTIC;
    private static final int DIR_LTR = -1;
    private static final int DIR_RTL = 1;
    private static final int DIR_UNKNOWN = 0;
    private static final String EMPTY_STRING = "";
    private static final int FLAG_STEREO_RESET = 2;
    private static final char LRE = '\u202a';
    private static final char LRM = '\u200e';
    private static final String LRM_STRING = Character.toString('\u200e');
    private static final char PDF = '\u202c';
    private static final char RLE = '\u202b';
    private static final char RLM = '\u200f';
    private static final String RLM_STRING = Character.toString('\u200f');
    private final TextDirectionHeuristicCompat mDefaultTextDirectionHeuristicCompat;
    private final int mFlags;
    private final boolean mIsRtlContext;

    static {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        DEFAULT_TEXT_DIRECTION_HEURISTIC = textDirectionHeuristicCompat;
        DEFAULT_LTR_INSTANCE = new BidiFormatter(false, 2, textDirectionHeuristicCompat);
        DEFAULT_RTL_INSTANCE = new BidiFormatter(true, 2, textDirectionHeuristicCompat);
    }

    public BidiFormatter(boolean mIsRtlContext, int mFlags, TextDirectionHeuristicCompat mDefaultTextDirectionHeuristicCompat) {
        this.mIsRtlContext = mIsRtlContext;
        this.mFlags = mFlags;
        this.mDefaultTextDirectionHeuristicCompat = mDefaultTextDirectionHeuristicCompat;
    }

    private static int getEntryDir(CharSequence charSequence) {
        return new BidiFormatter$DirectionalityEstimator(charSequence, false).getEntryDir();
    }

    private static int getExitDir(CharSequence charSequence) {
        return new BidiFormatter$DirectionalityEstimator(charSequence, false).getExitDir();
    }

    public static BidiFormatter getInstance() {
        return new BidiFormatter$Builder().build();
    }

    public static BidiFormatter getInstance(Locale locale) {
        return new BidiFormatter$Builder(locale).build();
    }

    public static BidiFormatter getInstance(boolean flag) {
        return new BidiFormatter$Builder(flag).build();
    }

    public static boolean isRtlLocale(Locale locale) {
        int layoutDirectionFromLocale = TextUtilsCompat.getLayoutDirectionFromLocale(locale);
        boolean flag = true;
        if (layoutDirectionFromLocale != 1) {
            flag = false;
        }

        return flag;
    }

    private String markAfter(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean flag = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (this.mIsRtlContext || !flag && getExitDir(charSequence) != 1) {
            return !this.mIsRtlContext || flag && getExitDir(charSequence) != -1 ? "" : RLM_STRING;
        } else {
            return LRM_STRING;
        }
    }

    private String markBefore(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean flag = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (this.mIsRtlContext || !flag && getEntryDir(charSequence) != 1) {
            return !this.mIsRtlContext || flag && getEntryDir(charSequence) != -1 ? "" : RLM_STRING;
        } else {
            return LRM_STRING;
        }
    }

    public boolean getStereoReset() {
        boolean flag = (this.mFlags & 2) != 0;

        return flag;
    }

    public boolean isRtl(CharSequence charSequence) {
        return this.mDefaultTextDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
    }

    public boolean isRtl(String text) {
        return this.isRtl((CharSequence)text);
    }

    public boolean isRtlContext() {
        return this.mIsRtlContext;
    }

    public CharSequence unicodeWrap(CharSequence charSequence) {
        return this.unicodeWrap(charSequence, this.mDefaultTextDirectionHeuristicCompat, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        return this.unicodeWrap(charSequence, textDirectionHeuristicCompat, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean flag) {
        if (charSequence == null) {
            return null;
        } else {
            boolean flag2 = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.getStereoReset() && flag) {
                if (flag2) {
                    textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.RTL;
                } else {
                    textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.LTR;
                }

                spannableStringBuilder.append(this.markBefore(charSequence, textDirectionHeuristicCompat));
            }

            if (flag2 != this.mIsRtlContext) {
                char character;
                if (flag2) {
                    character = 8235;
                } else {
                    character = 8234;
                }

                spannableStringBuilder.append(character);
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append('\u202c');
            } else {
                spannableStringBuilder.append(charSequence);
            }

            if (flag) {
                if (flag2) {
                    textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.RTL;
                } else {
                    textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.LTR;
                }

                spannableStringBuilder.append(this.markAfter(charSequence, textDirectionHeuristicCompat));
            }

            return spannableStringBuilder;
        }
    }

    public CharSequence unicodeWrap(CharSequence charSequence, boolean flag) {
        return this.unicodeWrap(charSequence, this.mDefaultTextDirectionHeuristicCompat, flag);
    }

    public String unicodeWrap(String text) {
        return this.unicodeWrap(text, this.mDefaultTextDirectionHeuristicCompat, true);
    }

    public String unicodeWrap(String text, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        return this.unicodeWrap(text, textDirectionHeuristicCompat, true);
    }

    public String unicodeWrap(String text, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean flag) {
        return text == null ? null : this.unicodeWrap((CharSequence)text, textDirectionHeuristicCompat, flag).toString();
    }

    public String unicodeWrap(String text, boolean flag) {
        return this.unicodeWrap(text, this.mDefaultTextDirectionHeuristicCompat, flag);
    }
}
