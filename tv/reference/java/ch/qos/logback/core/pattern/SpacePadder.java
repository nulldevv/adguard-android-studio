package ch.qos.logback.core.pattern;

/* JADX INFO: loaded from: classes.dex */
public class SpacePadder {
    static final String[] SPACES = {" ", "  ", "    ", "        ", "                ", "                                "};

    public static final void leftPad(StringBuilder sb, String str, int i9) {
        int length = str != null ? str.length() : 0;
        if (length < i9) {
            spacePad(sb, i9 - length);
        }
        if (str != null) {
            sb.append(str);
        }
    }

    public static final void rightPad(StringBuilder sb, String str, int i9) {
        int length = str != null ? str.length() : 0;
        if (str != null) {
            sb.append(str);
        }
        if (length < i9) {
            spacePad(sb, i9 - length);
        }
    }

    public static final void spacePad(StringBuilder sb, int i9) {
        while (i9 >= 32) {
            sb.append(SPACES[5]);
            i9 -= 32;
        }
        for (int i10 = 4; i10 >= 0; i10--) {
            if (((1 << i10) & i9) != 0) {
                sb.append(SPACES[i10]);
            }
        }
    }
}
