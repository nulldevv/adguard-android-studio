package androidx.room.util;

/** UUIDUtil.kt */
public final class UUIDUtil {
    private UUIDUtil() {}

    public static final java.util.UUID convertByteToUUID(byte[] bytes) {
        kotlin.jvm.internal.p.f((Object) bytes, "bytes");
        java.nio.ByteBuffer byteBuffer = java.nio.ByteBuffer.wrap(bytes);
        long value = byteBuffer.getLong();
        long value2 = byteBuffer.getLong();
        return new java.util.UUID(value, value2);
    }

    public static final byte[] convertUUIDToByte(java.util.UUID uuid) {
        kotlin.jvm.internal.p.f((Object) uuid, "uuid");
        byte[] array = new byte[16];
        java.nio.ByteBuffer byteBuffer = java.nio.ByteBuffer.wrap(array);
        long value = uuid.getMostSignificantBits();
        byteBuffer.putLong(value);
        long value2 = uuid.getLeastSignificantBits();
        byteBuffer.putLong(value2);
        byte[] array2 = byteBuffer.array();
        kotlin.jvm.internal.p.e((Object) array2, "buffer.array()");
        return array2;
    }
}
