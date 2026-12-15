package R1;

import o1.p;

/** LocaleSwitchAssistant.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$d {
    private b$d() {}

    public static final int[] a;

    static {
        int[] indices = new int[p.values().length];

        try {
            indices[p.LanguageCode.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
