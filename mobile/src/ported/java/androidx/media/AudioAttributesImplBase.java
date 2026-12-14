package androidx.media;

/** AudioAttributesImplBase.java */
public class AudioAttributesImplBase implements androidx.media.AudioAttributesImpl {
    public int mContentType;
    public int mFlags;
    public int mLegacyStream;
    public int mUsage;

    public AudioAttributesImplBase() {
        this.mUsage = 0;
        this.mContentType = 0;
        this.mFlags = 0;
        this.mLegacyStream = -1;
    }

    public AudioAttributesImplBase(int value, int value2, int value3, int value4) {
        this.mContentType = value;
        this.mFlags = value2;
        this.mUsage = value3;
        this.mLegacyStream = value4;
    }

    public static int usageForStreamType(int value) {
        switch (value) {
            case 0:
            {
                return 2;
            }
            case 1:
            case 7:
            {
                return 13;
            }
            case 2:
            {
                return 6;
            }
            case 3:
            {
                return 1;
            }
            case 4:
            {
                return 4;
            }
            case 5:
            {
                return 5;
            }
            case 6:
            {
                return 2;
            }
            case 8:
            {
                return 3;
            }
            case 9:
            {
                return 0;
            }
            case 10:
            {
                return 11;
            }
        }
        return 0;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.media.AudioAttributesImplBase;
        if (flag) {
            androidx.media.AudioAttributesImplBase audioAttributesImplBase = (androidx.media.AudioAttributesImplBase) object;
            int value = this.mContentType;
            int value2 = audioAttributesImplBase.getContentType();
            if (value != value2) {
                return false;
            }
            int value3 = this.mFlags;
            int value4 = audioAttributesImplBase.getFlags();
            if (value3 != value4) {
                return false;
            }
            int value5 = this.mUsage;
            int value6 = audioAttributesImplBase.getUsage();
            if (value5 != value6) {
                return false;
            }
            int value7 = this.mLegacyStream;
            int value8 = audioAttributesImplBase.mLegacyStream;
            if (value7 != value8) {
                return false;
            }
            return true;
        }
        return false;
    }

    public Object getAudioAttributes() {
        return null;
    }

    public int getContentType() {
        return this.mContentType;
    }

    public int getFlags() {
        int value = this.mFlags;
        int value2 = this.getLegacyStreamType();
        if (value2 != 6) {
            if (value2 != 7) {
                return (value & 273);
            }
            int value3 = (value | 1);
            return (value3 & 273);
        }
        int value4 = (value | 4);
        return (value4 & 273);
    }

    public int getLegacyStreamType() {
        int value = this.mLegacyStream;
        if (value == -1) {
            int value2 = this.mFlags;
            int value3 = this.mUsage;
            return androidx.media.AudioAttributesCompat.toVolumeStreamType(false, value2, value3);
        }
        return value;
    }

    public int getRawLegacyStreamType() {
        return this.mLegacyStream;
    }

    public int getUsage() {
        return this.mUsage;
    }

    public int getVolumeControlStream() {
        int value = this.mFlags;
        int value2 = this.mUsage;
        return androidx.media.AudioAttributesCompat.toVolumeStreamType(true, value, value2);
    }

    public int hashCode() {
        int value = this.mContentType;
        Integer integer = Integer.valueOf(value);
        int value2 = this.mFlags;
        Integer integer2 = Integer.valueOf(value2);
        int value3 = this.mUsage;
        Integer integer3 = Integer.valueOf(value3);
        int value4 = this.mLegacyStream;
        Integer integer4 = Integer.valueOf(value4);
        Object[] array = new Object[] {integer, integer2, integer3, integer4};
        return java.util.Arrays.hashCode(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("AudioAttributesCompat:");
        int value = this.mLegacyStream;
        if (value == -1) {
            stringBuilder.append(" usage=");
            int value2 = this.mUsage;
            String text = androidx.media.AudioAttributesCompat.usageToString(value2);
            stringBuilder.append(text);
            stringBuilder.append(" content=");
            int value3 = this.mContentType;
            stringBuilder.append(value3);
            stringBuilder.append(" flags=0x");
            int value4 = this.mFlags;
            String text2 = Integer.toHexString(value4);
            String text3 = text2.toUpperCase();
            stringBuilder.append(text3);
            return stringBuilder.toString();
        }
        stringBuilder.append(" stream=");
        int value5 = this.mLegacyStream;
        stringBuilder.append(value5);
        stringBuilder.append(" derived");
        stringBuilder.append(" usage=");
        int value6 = this.mUsage;
        String text4 = androidx.media.AudioAttributesCompat.usageToString(value6);
        stringBuilder.append(text4);
        stringBuilder.append(" content=");
        int value7 = this.mContentType;
        stringBuilder.append(value7);
        stringBuilder.append(" flags=0x");
        int value8 = this.mFlags;
        String text5 = Integer.toHexString(value8);
        String text6 = text5.toUpperCase();
        stringBuilder.append(text6);
        return stringBuilder.toString();
    }
}
