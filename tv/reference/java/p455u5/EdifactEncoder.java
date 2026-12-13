package p455u5;

/* JADX INFO: renamed from: u5.f, reason: use source file name */
/* JADX INFO: compiled from: EdifactEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EdifactEncoder implements Encoder4 {
    /* JADX INFO: renamed from: b */
    public static void m25151b(char c9, StringBuilder sb) {
        if (c9 >= ' ' && c9 <= '?') {
            sb.append(c9);
        } else if (c9 < '@' || c9 > '^') {
            HighLevelEncoder2.m25180e(c9);
        } else {
            sb.append((char) (c9 - '@'));
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m25152c(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c9 = (char) ((iCharAt >> 16) & 255);
        char c10 = (char) ((iCharAt >> 8) & 255);
        char c11 = (char) (iCharAt & 255);
        StringBuilder sb = new StringBuilder(3);
        sb.append(c9);
        if (length >= 2) {
            sb.append(c10);
        }
        if (length >= 3) {
            sb.append(c11);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:3:0x0001, B:9:0x000f, B:11:0x0025, B:22:0x0049, B:28:0x005a, B:30:0x0072, B:33:0x008a, B:32:0x0081, B:36:0x0091, B:37:0x0098), top: B:40:0x0001 }] */
    /* JADX INFO: renamed from: e */
    public static void m25153e(EncoderContext encoderContext, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                encoderContext.m25169o(0);
                return;
            }
            boolean z9 = true;
            if (length == 1) {
                encoderContext.m25170p();
                int iM25243a = encoderContext.m25161g().m25243a() - encoderContext.m25155a();
                int iM25160f = encoderContext.m25160f();
                if (iM25160f > iM25243a) {
                    encoderContext.m25171q(encoderContext.m25155a() + 1);
                    iM25243a = encoderContext.m25161g().m25243a() - encoderContext.m25155a();
                }
                if (iM25160f <= iM25243a && iM25243a <= 2) {
                    encoderContext.m25169o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i9 = length - 1;
            String strM25152c = m25152c(charSequence);
            if (!(!encoderContext.m25163i()) || i9 > 2) {
                z9 = false;
            }
            if (i9 <= 2) {
                encoderContext.m25171q(encoderContext.m25155a() + i9);
                if (encoderContext.m25161g().m25243a() - encoderContext.m25155a() >= 3) {
                    encoderContext.m25171q(encoderContext.m25155a() + strM25152c.length());
                } else if (z9) {
                    encoderContext.m25165k();
                    encoderContext.f20975f -= i9;
                }
                encoderContext.m25173s(strM25152c);
            } else if (z9) {
                encoderContext.m25165k();
                encoderContext.f20975f -= i9;
            } else {
                encoderContext.m25173s(strM25152c);
            }
            encoderContext.m25169o(0);
        } catch (Throwable th) {
            encoderContext.m25169o(0);
            throw th;
        }
    }

    @Override // p455u5.Encoder4
    /* JADX INFO: renamed from: a */
    public void mo25128a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.m25163i()) {
            m25151b(encoderContext.m25157c(), sb);
            encoderContext.f20975f++;
            if (sb.length() >= 4) {
                encoderContext.m25173s(m25152c(sb));
                sb.delete(0, 4);
                if (HighLevelEncoder2.m25189n(encoderContext.m25158d(), encoderContext.f20975f, m25154d()) != m25154d()) {
                    encoderContext.m25169o(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m25153e(encoderContext, sb);
    }

    /* JADX INFO: renamed from: d */
    public int m25154d() {
        return 4;
    }
}
