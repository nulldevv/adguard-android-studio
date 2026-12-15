package androidx.security.crypto;

import androidx.security.crypto.EncryptedSharedPreferences$EncryptedType;

/** EncryptedSharedPreferences.java */
class EncryptedSharedPreferences$1 {
    private EncryptedSharedPreferences$1() {}

    static final int[] $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType;

    static {
        int[] caseByOrdinal = new int[EncryptedSharedPreferences$EncryptedType.values().length];
        $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType = caseByOrdinal;

        try {
            caseByOrdinal[EncryptedSharedPreferences$EncryptedType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType[EncryptedSharedPreferences$EncryptedType.INT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType[EncryptedSharedPreferences$EncryptedType.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType[EncryptedSharedPreferences$EncryptedType.FLOAT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType[EncryptedSharedPreferences$EncryptedType.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$androidx$security$crypto$EncryptedSharedPreferences$EncryptedType[EncryptedSharedPreferences$EncryptedType.STRING_SET.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
