package androidx.sqlite.db.framework;

import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;

/** FrameworkSQLiteOpenHelper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 7, 1},
    xi = 48
)
public final class FrameworkSQLiteOpenHelper$OpenHelper$WhenMappings {
    private FrameworkSQLiteOpenHelper$OpenHelper$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.values().length];

        try {
            caseByOrdinal[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CONFIGURE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CREATE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_UPGRADE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_DOWNGRADE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_OPEN.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
