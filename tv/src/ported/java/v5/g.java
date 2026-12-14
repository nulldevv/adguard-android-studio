package v5;

/** Code93Reader.java */
public final class g extends v5.n {
    public static final char[] c;
    public static final int[] d;
    public static final int e;
    public final StringBuilder a;
    public final int[] b;

    static {
        char[] array = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
        c = array;
        int[] array2 = new int[48];
        array2[0] = 276;
        array2[1] = 328;
        array2[2] = 324;
        array2[3] = 322;
        array2[4] = 296;
        array2[5] = 292;
        array2[6] = 290;
        array2[7] = 336;
        array2[8] = 274;
        array2[9] = 266;
        array2[10] = 424;
        array2[11] = 420;
        array2[12] = 418;
        array2[13] = 404;
        array2[14] = 402;
        array2[15] = 394;
        array2[16] = 360;
        array2[17] = 356;
        array2[18] = 354;
        array2[19] = 308;
        array2[20] = 282;
        array2[21] = 344;
        array2[22] = 332;
        array2[23] = 326;
        array2[24] = 300;
        array2[25] = 278;
        array2[26] = 436;
        array2[27] = 434;
        array2[28] = 428;
        array2[29] = 422;
        array2[30] = 406;
        array2[31] = 410;
        array2[32] = 364;
        array2[33] = 358;
        array2[34] = 310;
        array2[35] = 314;
        array2[36] = 302;
        array2[37] = 468;
        array2[38] = 466;
        array2[39] = 458;
        array2[40] = 366;
        array2[41] = 374;
        array2[42] = 430;
        array2[43] = 294;
        array2[44] = 474;
        array2[45] = 470;
        array2[46] = 306;
        array2[47] = 350;
        d = array2;
        int value = array2[47];
        e = value;
    }

    public g() {
        super();
        StringBuilder stringBuilder = new StringBuilder(20);
        this.a = stringBuilder;
        int[] array = new int[6];
        this.b = array;
    }
}
