package p455u5;

/* JADX INFO: renamed from: u5.o, reason: use source file name */
/* JADX INFO: compiled from: X12Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class X12Encoder extends C40Encoder {
    @Override // p455u5.C40Encoder, p455u5.Encoder4
    /* JADX INFO: renamed from: a */
    public void mo25128a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.m25163i()) {
            char cM25157c = encoderContext.m25157c();
            encoderContext.f20975f++;
            mo25135c(cM25157c, sb);
            if (sb.length() % 3 == 0) {
                C40Encoder.m25133h(encoderContext, sb);
                if (HighLevelEncoder2.m25189n(encoderContext.m25158d(), encoderContext.f20975f, mo25137f()) != mo25137f()) {
                    encoderContext.m25169o(0);
                    break;
                }
            }
        }
        mo25138g(encoderContext, sb);
    }

    @Override // p455u5.C40Encoder
    /* JADX INFO: renamed from: c */
    public int mo25135c(char c9, StringBuilder sb) {
        if (c9 == '\r') {
            sb.append((char) 0);
        } else if (c9 == ' ') {
            sb.append((char) 3);
        } else if (c9 == '*') {
            sb.append((char) 1);
        } else if (c9 == '>') {
            sb.append((char) 2);
        } else if (c9 >= '0' && c9 <= '9') {
            sb.append((char) (c9 - ','));
        } else if (c9 < 'A' || c9 > 'Z') {
            HighLevelEncoder2.m25180e(c9);
        } else {
            sb.append((char) (c9 - '3'));
        }
        return 1;
    }

    @Override // p455u5.C40Encoder
    /* JADX INFO: renamed from: f */
    public int mo25137f() {
        return 3;
    }

    @Override // p455u5.C40Encoder
    /* JADX INFO: renamed from: g */
    public void mo25138g(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.m25170p();
        int iM25243a = encoderContext.m25161g().m25243a() - encoderContext.m25155a();
        encoderContext.f20975f -= sb.length();
        if (encoderContext.m25160f() > 1 || iM25243a > 1 || encoderContext.m25160f() != iM25243a) {
            encoderContext.m25172r((char) 254);
        }
        if (encoderContext.m25159e() < 0) {
            encoderContext.m25169o(0);
        }
    }
}
