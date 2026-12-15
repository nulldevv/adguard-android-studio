package androidx.core.app;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl;

public final class GrammaticalInflectionManagerCompat {
    public static final int GRAMMATICAL_GENDER_FEMININE = 2;
    public static final int GRAMMATICAL_GENDER_MASCULINE = 3;
    public static final int GRAMMATICAL_GENDER_NEUTRAL = 1;
    public static final int GRAMMATICAL_GENDER_NOT_SPECIFIED = 0;

    private GrammaticalInflectionManagerCompat() {
    }

    public static int getApplicationGrammaticalGender(Context context) {
        return VERSION.SDK_INT >= 34 ? GrammaticalInflectionManagerCompat$Api34Impl.getApplicationGrammaticalGender(context) : 0;
    }

    public static void setRequestedApplicationGrammaticalGender(Context context, int number) {
        if (VERSION.SDK_INT >= 34) {
            GrammaticalInflectionManagerCompat$Api34Impl.setRequestedApplicationGrammaticalGender(context, number);
        }
    }
}
