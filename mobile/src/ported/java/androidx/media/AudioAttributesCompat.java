package androidx.media;

/** AudioAttributesCompat.java */
public class AudioAttributesCompat implements androidx.versionedparcelable.VersionedParcelable {
    public static final int CONTENT_TYPE_MOVIE = 3;
    public static final int CONTENT_TYPE_MUSIC = 2;
    public static final int CONTENT_TYPE_SONIFICATION = 4;
    public static final int CONTENT_TYPE_SPEECH = 1;
    public static final int CONTENT_TYPE_UNKNOWN = 0;
    static final int FLAG_ALL = 1023;
    static final int FLAG_ALL_PUBLIC = 273;
    public static final int FLAG_AUDIBILITY_ENFORCED = 1;
    static final int FLAG_BEACON = 8;
    static final int FLAG_BYPASS_INTERRUPTION_POLICY = 64;
    static final int FLAG_BYPASS_MUTE = 128;
    static final int FLAG_DEEP_BUFFER = 512;
    public static final int FLAG_HW_AV_SYNC = 16;
    static final int FLAG_HW_HOTWORD = 32;
    static final int FLAG_LOW_LATENCY = 256;
    static final int FLAG_SCO = 4;
    static final int FLAG_SECURE = 2;
    static final int INVALID_STREAM_TYPE = -1;
    private static final int[] SDK_USAGES;
    private static final int SUPPRESSIBLE_CALL = 2;
    private static final int SUPPRESSIBLE_NOTIFICATION = 1;
    private static final android.util.SparseIntArray SUPPRESSIBLE_USAGES;
    static final String TAG = "AudioAttributesCompat";
    public static final int USAGE_ALARM = 4;
    public static final int USAGE_ASSISTANCE_ACCESSIBILITY = 11;
    public static final int USAGE_ASSISTANCE_NAVIGATION_GUIDANCE = 12;
    public static final int USAGE_ASSISTANCE_SONIFICATION = 13;
    public static final int USAGE_ASSISTANT = 16;
    public static final int USAGE_GAME = 14;
    public static final int USAGE_MEDIA = 1;
    public static final int USAGE_NOTIFICATION = 5;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_DELAYED = 9;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_INSTANT = 8;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_REQUEST = 7;
    public static final int USAGE_NOTIFICATION_EVENT = 10;
    public static final int USAGE_NOTIFICATION_RINGTONE = 6;
    public static final int USAGE_UNKNOWN = 0;
    static final int USAGE_VIRTUAL_SOURCE = 15;
    public static final int USAGE_VOICE_COMMUNICATION = 2;
    public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING = 3;
    static boolean sForceLegacyBehavior;
    public androidx.media.AudioAttributesImpl mImpl;

    static {
        android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
        SUPPRESSIBLE_USAGES = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        int[] array = new int[16];
        array[0] = 0;
        array[1] = 1;
        array[2] = 2;
        array[3] = 3;
        array[4] = 4;
        array[5] = 5;
        array[6] = 6;
        array[7] = 7;
        array[8] = 8;
        array[9] = 9;
        array[10] = 10;
        array[11] = 11;
        array[12] = 12;
        array[13] = 13;
        array[14] = 14;
        array[15] = 16;
        SDK_USAGES = array;
    }

    public AudioAttributesCompat() {}

    public AudioAttributesCompat(androidx.media.AudioAttributesImpl audioAttributesImpl) {
        this.mImpl = audioAttributesImpl;
    }

    public static void setForceLegacyBehavior(boolean flag) {
        androidx.media.AudioAttributesCompat.sForceLegacyBehavior = flag;
    }

    public static int toVolumeStreamType(boolean flag, int value, int value2) {
        int value3 = (value & 1);
        if (value3 != 1) {
            int value4 = (value & 4);
            if (value4 != 4) {
                switch (value2) {
                    case 0:
                    case 1:
                    case 12:
                    case 14:
                    case 16:
                    {
                        return 3;
                    }
                    case 2:
                    {
                        return 0;
                    }
                    case 3:
                    {
                        if (!flag) {
                            return 8;
                        }
                        return 0;
                    }
                    case 4:
                    {
                        return 4;
                    }
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    {
                        return 5;
                    }
                    case 6:
                    {
                        return 2;
                    }
                    case 11:
                    {
                        return 10;
                    }
                    case 13:
                    {
                        return 1;
                    }
                    case 15:
                    {
                        if (flag) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown usage value ");
                            stringBuilder.append(value2);
                            stringBuilder.append(" in audio attributes");
                            String text = stringBuilder.toString();
                            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                            throw illegalArgumentException;
                        }
                        return 3;
                    }
                }
                if (flag) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unknown usage value ");
                    stringBuilder2.append(value2);
                    stringBuilder2.append(" in audio attributes");
                    String text2 = stringBuilder2.toString();
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                    throw illegalArgumentException2;
                }
                return 3;
            }
            if (!flag) {
                return 6;
            }
            return 0;
        }
        if (!flag) {
            return 7;
        }
        return 1;
    }

    public static String usageToString(int value) {
        switch (value) {
            case 0:
            {
                return "USAGE_UNKNOWN";
            }
            case 1:
            {
                return "USAGE_MEDIA";
            }
            case 2:
            {
                return "USAGE_VOICE_COMMUNICATION";
            }
            case 3:
            {
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            }
            case 4:
            {
                return "USAGE_ALARM";
            }
            case 5:
            {
                return "USAGE_NOTIFICATION";
            }
            case 6:
            {
                return "USAGE_NOTIFICATION_RINGTONE";
            }
            case 7:
            {
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            }
            case 8:
            {
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            }
            case 9:
            {
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            }
            case 10:
            {
                return "USAGE_NOTIFICATION_EVENT";
            }
            case 11:
            {
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            }
            case 12:
            {
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            }
            case 13:
            {
                return "USAGE_ASSISTANCE_SONIFICATION";
            }
            case 14:
            {
                return "USAGE_GAME";
            }
            case 15:
            {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unknown usage ");
                stringBuilder.append(value);
                return stringBuilder.toString();
            }
            case 16:
            {
                return "USAGE_ASSISTANT";
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("unknown usage ");
        stringBuilder2.append(value);
        return stringBuilder2.toString();
    }

    public static androidx.media.AudioAttributesCompat wrap(Object object) {
        boolean flag = androidx.media.AudioAttributesCompat.sForceLegacyBehavior;
        if (!flag) {
            android.media.AudioAttributes audioAttributes = (android.media.AudioAttributes) object;
            androidx.media.AudioAttributesImplApi26 audioAttributesImplApi26 = new androidx.media.AudioAttributesImplApi26(audioAttributes);
            return new androidx.media.AudioAttributesCompat((androidx.media.AudioAttributesImpl) audioAttributesImplApi26);
        }
        return null;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.media.AudioAttributesCompat;
        if (flag) {
            androidx.media.AudioAttributesCompat audioAttributesCompat = (androidx.media.AudioAttributesCompat) object;
            androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
            if (audioAttributesImpl != null) {
                androidx.media.AudioAttributesImpl audioAttributesImpl2 = audioAttributesCompat.mImpl;
                return audioAttributesImpl.equals((Object) audioAttributesImpl2);
            }
            androidx.media.AudioAttributesImpl audioAttributesImpl3 = audioAttributesCompat.mImpl;
            if (audioAttributesImpl3 != null) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int getContentType() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getContentType();
    }

    public int getFlags() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getFlags();
    }

    public int getLegacyStreamType() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getLegacyStreamType();
    }

    public int getRawLegacyStreamType() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getRawLegacyStreamType();
    }

    public int getUsage() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getUsage();
    }

    public int getVolumeControlStream() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getVolumeControlStream();
    }

    public int hashCode() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.hashCode();
    }

    public String toString() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.toString();
    }

    public Object unwrap() {
        androidx.media.AudioAttributesImpl audioAttributesImpl = this.mImpl;
        return audioAttributesImpl.getAudioAttributes();
    }
}
