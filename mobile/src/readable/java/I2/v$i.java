package I2;

import I2.v$e;

/** ExtensionEditorViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class v$i {
    private v$i() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[v$e.values().length];

        try {
            caseByOrdinal[v$e.Userscript.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[v$e.Userstyle.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
