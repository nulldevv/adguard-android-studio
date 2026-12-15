package androidx.security.crypto;

import androidx.security.crypto.MasterKey$KeyScheme;

/** MasterKey.java */
class MasterKey$1 {
    private MasterKey$1() {}

    static final int[] $SwitchMap$androidx$security$crypto$MasterKey$KeyScheme;

    static {
        int[] caseByOrdinal = new int[MasterKey$KeyScheme.values().length];
        $SwitchMap$androidx$security$crypto$MasterKey$KeyScheme = caseByOrdinal;

        try {
            caseByOrdinal[MasterKey$KeyScheme.AES256_GCM.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }
    }
}
