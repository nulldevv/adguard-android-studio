package v2;

import com.adguard.android.model.private_browser.SearchEngine;

/** DefaultSuggestionProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class i$b {
    private i$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[SearchEngine.values().length];

        try {
            caseByOrdinal[SearchEngine.Baidu.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[SearchEngine.Bing.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[SearchEngine.DuckDuckGo.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[SearchEngine.Google.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[SearchEngine.Yandex.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[SearchEngine.Yahoo.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
    }
}
