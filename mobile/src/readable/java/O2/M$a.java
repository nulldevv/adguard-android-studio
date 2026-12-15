package o2;

import J.c;
import J.p;

/** HttpsFilteringSettingsCatalog.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class M$a {
    private M$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[p.values().length];

        try {
            caseByOrdinal[p.Legacy.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[p.Modern.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[p.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[c.values().length];

        try {
            caseByOrdinal[c.PersonalNotInstalledIntermediateNotInstalled.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[c.PersonalInUserStorageIntermediateNotInstalled.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemStorageIntermediateNotInstalled.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemAndUserStorageIntermediateNotInstalled.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[c.PersonalNotInstalledIntermediateInUserStorage.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[c.PersonalInUserStorageIntermediateInUserStorage.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemAndUserStorageIntermediateInUserStorage.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemStorageIntermediateInUserStorage.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[c.PersonalNotInstalledIntermediateInSystemStorage.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[c.PersonalNotInstalledIntermediateInSystemAndUserStorage.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[c.PersonalInUserStorageIntermediateInSystemStorage.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[c.PersonalInUserStorageIntermediateInSystemAndUserStorage.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemStorageIntermediateInSystemStorage.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemAndUserStorageIntermediateInSystemStorage.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemStorageIntermediateInSystemAndUserStorage.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        try {
            caseByOrdinal[c.PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage.ordinal()] = 16;
        } catch (NoSuchFieldError noSuchFieldError19) {
        }

        b = caseByOrdinal;
    }
}
