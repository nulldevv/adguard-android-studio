package androidx.security.crypto;

/** EncryptedSharedPreferences.java */
enum EncryptedSharedPreferences$EncryptedType {
    STRING(0),
    STRING_SET(1),
    INT(2),
    LONG(3),
    FLOAT(4),
    BOOLEAN(5);

    private final int mId;

    EncryptedSharedPreferences$EncryptedType(int mId) {
        this.mId = mId;
    }

    public static androidx.security.crypto.EncryptedSharedPreferences$EncryptedType fromId(int value) {
        if (value == 0) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.STRING;
        }
        if (value == 1) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.STRING_SET;
        }
        if (value == 2) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.INT;
        }
        if (value == 3) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.LONG;
        }
        if (value == 4) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.FLOAT;
        }
        if (value == 5) {
            return androidx.security.crypto.EncryptedSharedPreferences$EncryptedType.BOOLEAN;
        }
        return null;
    }

    public int getId() {
        return this.mId;
    }
}
