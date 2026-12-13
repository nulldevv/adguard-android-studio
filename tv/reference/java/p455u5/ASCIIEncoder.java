package p455u5;

/* JADX INFO: renamed from: u5.a, reason: use source file name */
/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ASCIIEncoder implements Encoder4 {
    /* JADX INFO: renamed from: b */
    public static char m25127b(char c9, char c10) {
        if (HighLevelEncoder2.m25181f(c9) && HighLevelEncoder2.m25181f(c10)) {
            return (char) (((c9 - '0') * 10) + (c10 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c9 + c10);
    }

    @Override // p455u5.Encoder4
    /* JADX INFO: renamed from: a */
    public void mo25128a(EncoderContext encoderContext) {
        if (HighLevelEncoder2.m25176a(encoderContext.m25158d(), encoderContext.f20975f) >= 2) {
            encoderContext.m25172r(m25127b(encoderContext.m25158d().charAt(encoderContext.f20975f), encoderContext.m25158d().charAt(encoderContext.f20975f + 1)));
            encoderContext.f20975f += 2;
            return;
        }
        char cM25157c = encoderContext.m25157c();
        int iM25189n = HighLevelEncoder2.m25189n(encoderContext.m25158d(), encoderContext.f20975f, m25129c());
        if (iM25189n == m25129c()) {
            if (!HighLevelEncoder2.m25182g(cM25157c)) {
                encoderContext.m25172r((char) (cM25157c + 1));
                encoderContext.f20975f++;
                return;
            } else {
                encoderContext.m25172r((char) 235);
                encoderContext.m25172r((char) (cM25157c - 127));
                encoderContext.f20975f++;
                return;
            }
        }
        if (iM25189n == 1) {
            encoderContext.m25172r((char) 230);
            encoderContext.m25169o(1);
            return;
        }
        if (iM25189n == 2) {
            encoderContext.m25172r((char) 239);
            encoderContext.m25169o(2);
            return;
        }
        if (iM25189n == 3) {
            encoderContext.m25172r((char) 238);
            encoderContext.m25169o(3);
            return;
        }
        if (iM25189n == 4) {
            encoderContext.m25172r((char) 240);
            encoderContext.m25169o(4);
        } else if (iM25189n == 5) {
            encoderContext.m25172r((char) 231);
            encoderContext.m25169o(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iM25189n);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m25129c() {
        return 0;
    }
}
