package androidx.profileinstaller;

/** ProfileVersion.java */
public class ProfileVersion {
    public static final int MAX_SUPPORTED_SDK = 34;
    static final byte[] METADATA_V001_N;
    static final byte[] METADATA_V002;
    public static final int MIN_SUPPORTED_SDK = 24;
    static final byte[] V001_N;
    static final byte[] V005_O;
    static final byte[] V009_O_MR1;
    static final byte[] V010_P;
    static final byte[] V015_S;

    static {
        byte[] array = new byte[4];
        array[0] = (byte) 48;
        array[1] = (byte) 49;
        array[2] = (byte) 53;
        array[3] = (byte) 0;
        V015_S = array;
        byte[] array2 = new byte[4];
        array2[0] = (byte) 48;
        array2[1] = (byte) 49;
        array2[2] = (byte) 48;
        array2[3] = (byte) 0;
        V010_P = array2;
        byte[] array3 = new byte[4];
        array3[0] = (byte) 48;
        array3[1] = (byte) 48;
        array3[2] = (byte) 57;
        array3[3] = (byte) 0;
        V009_O_MR1 = array3;
        byte[] array4 = new byte[4];
        array4[0] = (byte) 48;
        array4[1] = (byte) 48;
        array4[2] = (byte) 53;
        array4[3] = (byte) 0;
        V005_O = array4;
        byte[] array5 = new byte[4];
        array5[0] = (byte) 48;
        array5[1] = (byte) 48;
        array5[2] = (byte) 49;
        array5[3] = (byte) 0;
        V001_N = array5;
        byte[] array6 = new byte[4];
        array6[0] = (byte) 48;
        array6[1] = (byte) 48;
        array6[2] = (byte) 49;
        array6[3] = (byte) 0;
        METADATA_V001_N = array6;
        byte[] array7 = new byte[4];
        array7[0] = (byte) 48;
        array7[1] = (byte) 48;
        array7[2] = (byte) 50;
        array7[3] = (byte) 0;
        METADATA_V002 = array7;
    }

    private ProfileVersion() {}

    public static String dexKeySeparator(byte[] array) {
        byte[] array2 = androidx.profileinstaller.ProfileVersion.V001_N;
        boolean flag = java.util.Arrays.equals(array, array2);
        if (!flag) {
            byte[] array3 = androidx.profileinstaller.ProfileVersion.V005_O;
            boolean flag2 = java.util.Arrays.equals(array, array3);
            if (!flag2) {
                return "!";
            }
            return ":";
        }
        return ":";
    }
}
