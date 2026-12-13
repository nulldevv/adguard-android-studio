package p455u5;

import java.nio.charset.StandardCharsets;
import p395o5.Dimension2;

/* JADX INFO: renamed from: u5.h, reason: use source file name */
/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EncoderContext {

    /* JADX INFO: renamed from: a */
    public final String f20970a;

    /* JADX INFO: renamed from: b */
    public SymbolShapeHint f20971b;

    /* JADX INFO: renamed from: c */
    public Dimension2 f20972c;

    /* JADX INFO: renamed from: d */
    public Dimension2 f20973d;

    /* JADX INFO: renamed from: e */
    public final StringBuilder f20974e;

    /* JADX INFO: renamed from: f */
    public int f20975f;

    /* JADX INFO: renamed from: g */
    public int f20976g;

    /* JADX INFO: renamed from: h */
    public SymbolInfo f20977h;

    /* JADX INFO: renamed from: i */
    public int f20978i;

    public EncoderContext(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i9 = 0; i9 < length; i9++) {
            char c9 = (char) (bytes[i9] & 255);
            if (c9 == '?' && str.charAt(i9) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c9);
        }
        this.f20970a = sb.toString();
        this.f20971b = SymbolShapeHint.FORCE_NONE;
        this.f20974e = new StringBuilder(str.length());
        this.f20976g = -1;
    }

    /* JADX INFO: renamed from: a */
    public int m25155a() {
        return this.f20974e.length();
    }

    /* JADX INFO: renamed from: b */
    public StringBuilder m25156b() {
        return this.f20974e;
    }

    /* JADX INFO: renamed from: c */
    public char m25157c() {
        return this.f20970a.charAt(this.f20975f);
    }

    /* JADX INFO: renamed from: d */
    public String m25158d() {
        return this.f20970a;
    }

    /* JADX INFO: renamed from: e */
    public int m25159e() {
        return this.f20976g;
    }

    /* JADX INFO: renamed from: f */
    public int m25160f() {
        return m25162h() - this.f20975f;
    }

    /* JADX INFO: renamed from: g */
    public SymbolInfo m25161g() {
        return this.f20977h;
    }

    /* JADX INFO: renamed from: h */
    public final int m25162h() {
        return this.f20970a.length() - this.f20978i;
    }

    /* JADX INFO: renamed from: i */
    public boolean m25163i() {
        return this.f20975f < m25162h();
    }

    /* JADX INFO: renamed from: j */
    public void m25164j() {
        this.f20976g = -1;
    }

    /* JADX INFO: renamed from: k */
    public void m25165k() {
        this.f20977h = null;
    }

    /* JADX INFO: renamed from: l */
    public void m25166l(Dimension2 dimension2, Dimension2 dimension3) {
        this.f20972c = dimension2;
        this.f20973d = dimension3;
    }

    /* JADX INFO: renamed from: m */
    public void m25167m(int i9) {
        this.f20978i = i9;
    }

    /* JADX INFO: renamed from: n */
    public void m25168n(SymbolShapeHint symbolShapeHint) {
        this.f20971b = symbolShapeHint;
    }

    /* JADX INFO: renamed from: o */
    public void m25169o(int i9) {
        this.f20976g = i9;
    }

    /* JADX INFO: renamed from: p */
    public void m25170p() {
        m25171q(m25155a());
    }

    /* JADX INFO: renamed from: q */
    public void m25171q(int i9) {
        SymbolInfo symbolInfo = this.f20977h;
        if (symbolInfo == null || i9 > symbolInfo.m25243a()) {
            this.f20977h = SymbolInfo.m25242l(i9, this.f20971b, this.f20972c, this.f20973d, true);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m25172r(char c9) {
        this.f20974e.append(c9);
    }

    /* JADX INFO: renamed from: s */
    public void m25173s(String str) {
        this.f20974e.append(str);
    }
}
