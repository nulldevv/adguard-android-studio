package b2;

/** RelatedToImportExportSettingsExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class x$h$a$a {
    private x$h$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[p0.values().length];

        try {
            caseByOrdinal[p0.Import.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[p0.Export.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
