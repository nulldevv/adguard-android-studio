package p455u5;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: u5.c, reason: use source file name */
/* JADX INFO: compiled from: C40Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class C40Encoder implements Encoder4 {
    /* JADX INFO: renamed from: e */
    public static String m25132e(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * CoreConstants.LEFT_PARENTHESIS_CHAR) + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    /* JADX INFO: renamed from: h */
    public static void m25133h(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.m25173s(m25132e(sb));
        sb.delete(0, 3);
    }

    @Override // p455u5.Encoder4
    /* JADX INFO: renamed from: a */
    public void mo25128a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.m25163i()) {
            char cM25157c = encoderContext.m25157c();
            encoderContext.f20975f++;
            int iMo25135c = mo25135c(cM25157c, sb);
            int iM25155a = encoderContext.m25155a() + ((sb.length() / 3) * 2);
            encoderContext.m25171q(iM25155a);
            int iM25243a = encoderContext.m25161g().m25243a() - iM25155a;
            if (!encoderContext.m25163i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && iM25243a != 2) {
                    iMo25135c = m25134b(encoderContext, sb, sb2, iMo25135c);
                }
                while (sb.length() % 3 == 1 && (iMo25135c > 3 || iM25243a != 1)) {
                    iMo25135c = m25134b(encoderContext, sb, sb2, iMo25135c);
                }
                break;
            }
            if (sb.length() % 3 == 0 && HighLevelEncoder2.m25189n(encoderContext.m25158d(), encoderContext.f20975f, mo25137f()) != mo25137f()) {
                encoderContext.m25169o(0);
                break;
            }
        }
        mo25138g(encoderContext, sb);
    }

    /* JADX INFO: renamed from: b */
    public final int m25134b(EncoderContext encoderContext, StringBuilder sb, StringBuilder sb2, int i9) {
        int length = sb.length();
        sb.delete(length - i9, length);
        encoderContext.f20975f--;
        int iMo25135c = mo25135c(encoderContext.m25157c(), sb2);
        encoderContext.m25165k();
        return iMo25135c;
    }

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
        if (c9 >= 'A' && c9 <= 'Z') {
            sb.append((char) (c9 - '3'));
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
        if (c9 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c9 - 'E'));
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

    /* JADX INFO: renamed from: d */
    public void m25136d(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        int i9 = encoderContext.f20975f;
        int length = 0;
        int iMo25135c = 0;
        while (encoderContext.m25163i()) {
            char cM25157c = encoderContext.m25157c();
            encoderContext.f20975f++;
            iMo25135c = mo25135c(cM25157c, sb);
            if (sb.length() % 3 == 0) {
                i9 = encoderContext.f20975f;
                length = sb.length();
            }
        }
        if (length != sb.length()) {
            int iM25155a = encoderContext.m25155a() + ((sb.length() / 3) * 2) + 1;
            encoderContext.m25171q(iM25155a);
            int iM25243a = encoderContext.m25161g().m25243a() - iM25155a;
            int length2 = sb.length() % 3;
            if ((length2 == 2 && iM25243a != 2) || (length2 == 1 && (iMo25135c > 3 || iM25243a != 1))) {
                sb.setLength(length);
                encoderContext.f20975f = i9;
            }
        }
        if (sb.length() > 0) {
            encoderContext.m25172r((char) 230);
        }
        mo25138g(encoderContext, sb);
    }

    /* JADX INFO: renamed from: f */
    public int mo25137f() {
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public void mo25138g(EncoderContext encoderContext, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int iM25155a = encoderContext.m25155a() + length;
        encoderContext.m25171q(iM25155a);
        int iM25243a = encoderContext.m25161g().m25243a() - iM25155a;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m25133h(encoderContext, sb);
            }
            if (encoderContext.m25163i()) {
                encoderContext.m25172r((char) 254);
            }
        } else if (iM25243a == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                m25133h(encoderContext, sb);
            }
            if (encoderContext.m25163i()) {
                encoderContext.m25172r((char) 254);
            }
            encoderContext.f20975f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                m25133h(encoderContext, sb);
            }
            if (iM25243a > 0 || encoderContext.m25163i()) {
                encoderContext.m25172r((char) 254);
            }
        }
        encoderContext.m25169o(0);
    }
}
