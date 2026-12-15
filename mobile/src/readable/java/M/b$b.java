package M;

import L.a;

/** CategorizationAssistant.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$b {
    private b$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[L.a.values().length];

        try {
            caseByOrdinal[L.a.GeneralSettings.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[L.a.LicenseInfo.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[L.a.Dns.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[L.a.AdBlocking.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[L.a.Extensions.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[L.a.Annoyances.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[L.a.AdvancedSettings.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[L.a.BrowsingSecurity.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[L.a.Filters.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[L.a.Firewall.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[L.a.Tracking.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[L.a.VpnIntegration.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[L.a.NetworkSettings.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[L.a.TrafficFiltering.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[L.a.PrivateBrowser.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        a = caseByOrdinal;
    }
}
