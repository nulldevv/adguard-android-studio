package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers$Reference;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned;
import java.nio.ByteBuffer;

public class FlexBuffers {
    static final boolean $assertionsDisabled = false;
    private static final ReadBuf EMPTY_BB = new ArrayReadWriteBuf(new byte[]{0}, 1);
    public static final int FBT_BLOB = 25;
    public static final int FBT_BOOL = 26;
    public static final int FBT_FLOAT = 3;
    public static final int FBT_INDIRECT_FLOAT = 8;
    public static final int FBT_INDIRECT_INT = 6;
    public static final int FBT_INDIRECT_UINT = 7;
    public static final int FBT_INT = 1;
    public static final int FBT_KEY = 4;
    public static final int FBT_MAP = 9;
    public static final int FBT_NULL = 0;
    public static final int FBT_STRING = 5;
    public static final int FBT_UINT = 2;
    public static final int FBT_VECTOR = 10;
    public static final int FBT_VECTOR_BOOL = 36;
    public static final int FBT_VECTOR_FLOAT = 13;
    public static final int FBT_VECTOR_FLOAT2 = 18;
    public static final int FBT_VECTOR_FLOAT3 = 21;
    public static final int FBT_VECTOR_FLOAT4 = 24;
    public static final int FBT_VECTOR_INT = 11;
    public static final int FBT_VECTOR_INT2 = 16;
    public static final int FBT_VECTOR_INT3 = 19;
    public static final int FBT_VECTOR_INT4 = 22;
    public static final int FBT_VECTOR_KEY = 14;
    public static final int FBT_VECTOR_STRING_DEPRECATED = 15;
    public static final int FBT_VECTOR_UINT = 12;
    public static final int FBT_VECTOR_UINT2 = 17;
    public static final int FBT_VECTOR_UINT3 = 20;
    public static final int FBT_VECTOR_UINT4 = 23;

    public static ReadBuf access$000() {
        return EMPTY_BB;
    }

    public static int access$100(ReadBuf readBuf, int number, int number2) {
        return readInt(readBuf, number, number2);
    }

    public static int access$200(ReadBuf readBuf, int number, int number2) {
        return indirect(readBuf, number, number2);
    }

    public static long access$300(ReadBuf readBuf, int number, int number2) {
        return readUInt(readBuf, number, number2);
    }

    public static double access$400(ReadBuf readBuf, int number, int number2) {
        return readDouble(readBuf, number, number2);
    }

    public static long access$500(ReadBuf readBuf, int number, int number2) {
        return readLong(readBuf, number, number2);
    }

    public static FlexBuffers$Reference getRoot(ReadBuf readBuf) {
        int number = readBuf.limit();
        byte octet = readBuf.get(number - 1);
        number -= 2;
        return new FlexBuffers$Reference(readBuf, number - octet, octet, FlexBuffers$Unsigned.byteToUnsignedInt(readBuf.get(number)));
    }

    public static FlexBuffers$Reference getRoot(ByteBuffer byteBuffer) {
        Object value;
        if (byteBuffer.hasArray()) {
            value = new ArrayReadWriteBuf(byteBuffer.array(), byteBuffer.limit());
        } else {
            value = new ByteBufferReadWriteBuf(byteBuffer);
        }

        return getRoot((ReadBuf)value);
    }

    private static int indirect(ReadBuf readBuf, int number, int number2) {
        return (int)(number - readUInt(readBuf, number, number2));
    }

    public static boolean isTypeInline(int number) {
        boolean flag;
        if (number > 3 && number != 26) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static boolean isTypedVector(int number) {
        boolean flag;
        if ((number < 11 || number > 15) && number != 36) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static boolean isTypedVectorElementType(int number) {
        boolean flag = true;
        if (number >= 1 && number <= 4) {
            return flag;
        } else {
            boolean flag2;
            if (number == 26) {
                flag2 = flag;
            } else {
                flag2 = false;
            }

            return flag2;
        }
    }

    private static double readDouble(ReadBuf readBuf, int number, int number2) {
        if (number2 != 4) {
            return number2 != 8 ? -1.0 : readBuf.getDouble(number);
        } else {
            return readBuf.getFloat(number);
        }
    }

    private static int readInt(ReadBuf readBuf, int number, int number2) {
        return (int)readLong(readBuf, number, number2);
    }

    private static long readLong(ReadBuf readBuf, int number, int number2) {
        if (number2 != 1) {
            if (number2 != 2) {
                if (number2 != 4) {
                    if (number2 != 8) {
                        return -1L;
                    }

                    return readBuf.getLong(number);
                }

                number = readBuf.getInt(number);
            } else {
                number = readBuf.getShort(number);
            }
        } else {
            number = readBuf.get(number);
        }

        return number;
    }

    private static long readUInt(ReadBuf readBuf, int number, int number2) {
        if (number2 != 1) {
            if (number2 != 2) {
                if (number2 != 4) {
                    return number2 != 8 ? -1L : readBuf.getLong(number);
                } else {
                    return FlexBuffers$Unsigned.intToUnsignedLong(readBuf.getInt(number));
                }
            } else {
                return FlexBuffers$Unsigned.shortToUnsignedInt(readBuf.getShort(number));
            }
        } else {
            return FlexBuffers$Unsigned.byteToUnsignedInt(readBuf.get(number));
        }
    }

    public static int toTypedVector(int number, int number2) {
        if (number2 != 0) {
            if (number2 != 2) {
                if (number2 != 3) {
                    return number2 != 4 ? 0 : number + 21;
                } else {
                    return number + 18;
                }
            } else {
                return number + 15;
            }
        } else {
            return number + 10;
        }
    }

    public static int toTypedVectorElementType(int number) {
        return number - 10;
    }
}
