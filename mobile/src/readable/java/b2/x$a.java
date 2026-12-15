package b2;

import O2.n;

/** RelatedToImportExportSettingsExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class x$a {
    private x$a() {}

    public static final int[] a;
    public static final int[] b;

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
        caseByOrdinal = new int[n.values().length];

        try {
            caseByOrdinal[n.Annoyances.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[n.HttpsFiltering.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[n.SamsungPay.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[n.Firewall.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[n.Watchdog.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        b = caseByOrdinal;
    }
}
