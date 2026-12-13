package p455u5;

/* JADX INFO: renamed from: u5.n, reason: use source file name */
/* JADX INFO: compiled from: TextEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TextEncoder extends C40Encoder {
    @Override // p455u5.C40Encoder
    /* JADX INFO: renamed from: c */
    public int mo25135c(char c9, StringBuilder sb) {
        if (c9 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c9 >= '0' && c9 <= '9') {
            sb.append((char) (c9 - ','));
            return 1;
        }
        if (c9 >= 'a' && c9 <= 'z') {
            sb.append((char) (c9 - 'S'));
            return 1;
        }
        if (c9 < ' ') {
            sb.append((char) 0);
            sb.append(c9);
            return 2;
        }
        if (c9 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c9 - '!'));
            return 2;
        }
        if (c9 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c9 - '+'));
            return 2;
        }
        if (c9 >= '[' && c9 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c9 - 'E'));
            return 2;
        }
        if (c9 == '`') {
            sb.append((char) 2);
            sb.append((char) 0);
            return 2;
        }
        if (c9 <= 'Z') {
            sb.append((char) 2);
            sb.append((char) (c9 - '@'));
            return 2;
        }
        if (c9 > 127) {
            sb.append("\u0001\u001e");
            return mo25135c((char) (c9 - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c9 - '`'));
        return 2;
    }

    @Override // p455u5.C40Encoder
    /* JADX INFO: renamed from: f */
    public int mo25137f() {
        return 2;
    }
}
