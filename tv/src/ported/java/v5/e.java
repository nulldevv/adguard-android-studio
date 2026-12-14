package v5;

/** Code39Reader.java */
public final class e extends v5.n {
    public static final int[] e;
    public final boolean a;
    public final boolean b;
    public final StringBuilder c;
    public final int[] d;

    static {
        int[] array = new int[43];
        array[0] = 52;
        array[1] = 289;
        array[2] = 97;
        array[3] = 352;
        array[4] = 49;
        array[5] = 304;
        array[6] = 112;
        array[7] = 37;
        array[8] = 292;
        array[9] = 100;
        array[10] = 265;
        array[11] = 73;
        array[12] = 328;
        array[13] = 25;
        array[14] = 280;
        array[15] = 88;
        array[16] = 13;
        array[17] = 268;
        array[18] = 76;
        array[19] = 28;
        array[20] = 259;
        array[21] = 67;
        array[22] = 322;
        array[23] = 19;
        array[24] = 274;
        array[25] = 82;
        array[26] = 7;
        array[27] = 262;
        array[28] = 70;
        array[29] = 22;
        array[30] = 385;
        array[31] = 193;
        array[32] = 448;
        array[33] = 145;
        array[34] = 400;
        array[35] = 208;
        array[36] = 133;
        array[37] = 388;
        array[38] = 196;
        array[39] = 168;
        array[40] = 162;
        array[41] = 138;
        array[42] = 42;
        e = array;
    }

    public e() {
        this(false);
    }

    public e(boolean flag) {
        this(flag, false);
    }

    public e(boolean flag, boolean flag2) {
        super();
        this.a = flag;
        this.b = flag2;
        StringBuilder stringBuilder = new StringBuilder(20);
        this.c = stringBuilder;
        int[] array = new int[9];
        this.d = array;
    }
}
