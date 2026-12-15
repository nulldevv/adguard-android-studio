package S1;

import com.adguard.android.storage.TVTheme;

/** TvThemeResolver.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$a {
    private h$a() {}

    public static final int[] a;

    static {
        int[] indices = new int[TVTheme.values().length];

        try {
            indices[TVTheme.Dark.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
