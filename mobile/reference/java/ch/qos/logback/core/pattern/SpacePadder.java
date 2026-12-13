package ch.qos.logback.core.pattern;

/* JADX INFO: loaded from: classes.dex */
public class SpacePadder {
    static final String[] SPACES = {" ", "  ", "    ", "        ", "                ", "                                "};

    public static final void leftPad(StringBuilder sb, String str, int i10) {
        int length = str != null ? str.length() : 0;
        if (length < i10) {
            spacePad(sb, i10 - length);
        }
        if (str != null) {
            sb.append(str);
        }
    }

    public static final void rightPad(StringBuilder sb, String str, int i10) {
        int length = str != null ? str.length() : 0;
        if (str != null) {
            sb.append(str);
        }
        if (length < i10) {
            spacePad(sb, i10 - length);
        }
    }

    public static final void spacePad(StringBuilder sb, int i10) {
        while (i10 >= 32) {
            sb.append(SPACES[5]);
            i10 -= 32;
        }
        for (int i11 = 4; i11 >= 0; i11--) {
            if (((1 << i11) & i10) != 0) {
                sb.append(SPACES[i11]);
            }
        }
    }
}
