package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Arrays;
import p380j9.Validate;
import p402l9.Entities;

/* JADX INFO: renamed from: org.jsoup.parser.k, reason: use source file name */
/* JADX INFO: compiled from: Tokeniser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Tokeniser {

    /* JADX INFO: renamed from: r */
    public static final char[] f38993r;

    /* JADX INFO: renamed from: s */
    public static final int[] f38994s = {8364, 129, 8218, TypedValues.Cycle.TYPE_VISIBILITY, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, SyslogConstants.LOG_LOCAL2, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* JADX INFO: renamed from: a */
    public final CharacterReader f38995a;

    /* JADX INFO: renamed from: b */
    public final ParseErrorList f38996b;

    /* JADX INFO: renamed from: d */
    public Token2 f38998d;

    /* JADX INFO: renamed from: i */
    public Token2.i f39003i;

    /* JADX INFO: renamed from: o */
    public String f39009o;

    /* JADX INFO: renamed from: c */
    public TokeniserState f38997c = TokeniserState.Data;

    /* JADX INFO: renamed from: e */
    public boolean f38999e = false;

    /* JADX INFO: renamed from: f */
    public String f39000f = null;

    /* JADX INFO: renamed from: g */
    public StringBuilder f39001g = new StringBuilder(1024);

    /* JADX INFO: renamed from: h */
    public StringBuilder f39002h = new StringBuilder(1024);

    /* JADX INFO: renamed from: j */
    public Token2.h f39004j = new Token2.h();

    /* JADX INFO: renamed from: k */
    public Token2.g f39005k = new Token2.g();

    /* JADX INFO: renamed from: l */
    public Token2.c f39006l = new Token2.c();

    /* JADX INFO: renamed from: m */
    public Token2.e f39007m = new Token2.e();

    /* JADX INFO: renamed from: n */
    public Token2.d f39008n = new Token2.d();

    /* JADX INFO: renamed from: p */
    public final int[] f39010p = new int[1];

    /* JADX INFO: renamed from: q */
    public final int[] f39011q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f38993r = cArr;
        Arrays.sort(cArr);
    }

    public Tokeniser(CharacterReader characterReader, ParseErrorList parseErrorList) {
        this.f38995a = characterReader;
        this.f38996b = parseErrorList;
    }

    /* JADX INFO: renamed from: a */
    public void m37072a(TokeniserState tokeniserState) {
        this.f38995a.m36881a();
        this.f38997c = tokeniserState;
    }

    /* JADX INFO: renamed from: b */
    public String m37073b() {
        return this.f39009o;
    }

    /* JADX INFO: renamed from: c */
    public final void m37074c(String str) {
        if (this.f38996b.m36982a()) {
            this.f38996b.add(new ParseError2(this.f38995a.m36877H(), "Invalid character reference: %s", str));
        }
    }

    /* JADX INFO: renamed from: d */
    public int[] m37075d(Character ch2, boolean z9) {
        int iIntValue;
        if (this.f38995a.m36899t()) {
            return null;
        }
        if ((ch2 != null && ch2.charValue() == this.f38995a.m36898s()) || this.f38995a.m36871B(f38993r)) {
            return null;
        }
        int[] iArr = this.f39010p;
        this.f38995a.m36901v();
        if (this.f38995a.m36902w("#")) {
            boolean zM36903x = this.f38995a.m36903x("X");
            CharacterReader characterReader = this.f38995a;
            String strM36887h = zM36903x ? characterReader.m36887h() : characterReader.m36886g();
            if (strM36887h.length() == 0) {
                m37074c("numeric reference with no numerals");
                this.f38995a.m36878J();
                return null;
            }
            this.f38995a.m36880L();
            if (!this.f38995a.m36902w(";")) {
                m37074c("missing semicolon");
            }
            try {
                iIntValue = Integer.valueOf(strM36887h, zM36903x ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                m37074c("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (iIntValue >= 128) {
                int[] iArr2 = f38994s;
                if (iIntValue < iArr2.length + 128) {
                    m37074c("character is not a valid unicode code point");
                    iIntValue = iArr2[iIntValue - 128];
                }
            }
            iArr[0] = iIntValue;
            return iArr;
        }
        String strM36889j = this.f38995a.m36889j();
        boolean zM36904y = this.f38995a.m36904y(';');
        if (!Entities.m34796f(strM36889j) && (!Entities.m34797g(strM36889j) || !zM36904y)) {
            this.f38995a.m36878J();
            if (zM36904y) {
                m37074c("invalid named reference");
            }
            return null;
        }
        if (z9 && (this.f38995a.m36874E() || this.f38995a.m36872C() || this.f38995a.m36870A('=', CoreConstants.DASH_CHAR, '_'))) {
            this.f38995a.m36878J();
            return null;
        }
        this.f38995a.m36880L();
        if (!this.f38995a.m36902w(";")) {
            m37074c("missing semicolon");
        }
        int iM34794d = Entities.m34794d(strM36889j, this.f39011q);
        if (iM34794d == 1) {
            iArr[0] = this.f39011q[0];
            return iArr;
        }
        if (iM34794d == 2) {
            return this.f39011q;
        }
        Validate.m33211a("Unexpected characters returned for " + strM36889j);
        return this.f39011q;
    }

    /* JADX INFO: renamed from: e */
    public void m37076e() {
        this.f39008n.mo37022m();
        this.f39008n.f38976d = true;
    }

    /* JADX INFO: renamed from: f */
    public void m37077f() {
        this.f39008n.mo37022m();
    }

    /* JADX INFO: renamed from: g */
    public void m37078g() {
        this.f39007m.mo37022m();
    }

    /* JADX INFO: renamed from: h */
    public Token2.i m37079h(boolean z9) {
        Token2.i iVarMo37022m = z9 ? this.f39004j.mo37022m() : this.f39005k.mo37022m();
        this.f39003i = iVarMo37022m;
        return iVarMo37022m;
    }

    /* JADX INFO: renamed from: i */
    public void m37080i() {
        Token2.m37009n(this.f39002h);
    }

    /* JADX INFO: renamed from: j */
    public void m37081j(char c10) {
        m37082k(String.valueOf(c10));
    }

    /* JADX INFO: renamed from: k */
    public void m37082k(String str) {
        if (this.f39000f == null) {
            this.f39000f = str;
            return;
        }
        if (this.f39001g.length() == 0) {
            this.f39001g.append(this.f39000f);
        }
        this.f39001g.append(str);
    }

    /* JADX INFO: renamed from: l */
    public void m37083l(Token2 token2) {
        Validate.m33212b(this.f38999e);
        this.f38998d = token2;
        this.f38999e = true;
        Token2.j jVar = token2.f38972a;
        if (jVar == Token2.j.StartTag) {
            this.f39009o = ((Token2.h) token2).f38982b;
        } else {
            if (jVar != Token2.j.EndTag || ((Token2.g) token2).f38990j == null) {
                return;
            }
            m37089r("Attributes incorrectly present on end tag");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m37084m(int[] iArr) {
        m37082k(new String(iArr, 0, iArr.length));
    }

    /* JADX INFO: renamed from: n */
    public void m37085n() {
        m37083l(this.f39008n);
    }

    /* JADX INFO: renamed from: o */
    public void m37086o() {
        m37083l(this.f39007m);
    }

    /* JADX INFO: renamed from: p */
    public void m37087p() {
        this.f39003i.m37050x();
        m37083l(this.f39003i);
    }

    /* JADX INFO: renamed from: q */
    public void m37088q(TokeniserState tokeniserState) {
        if (this.f38996b.m36982a()) {
            this.f38996b.add(new ParseError2(this.f38995a.m36877H(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* JADX INFO: renamed from: r */
    public void m37089r(String str) {
        if (this.f38996b.m36982a()) {
            this.f38996b.add(new ParseError2(this.f38995a.m36877H(), str));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m37090s(TokeniserState tokeniserState) {
        if (this.f38996b.m36982a()) {
            this.f38996b.add(new ParseError2(this.f38995a.m36877H(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f38995a.m36898s()), tokeniserState));
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m37091t() {
        return this.f39009o != null && this.f39003i.m37037A().equalsIgnoreCase(this.f39009o);
    }

    /* JADX INFO: renamed from: u */
    public Token2 m37092u() {
        while (!this.f38999e) {
            this.f38997c.read(this, this.f38995a);
        }
        StringBuilder sb = this.f39001g;
        if (sb.length() != 0) {
            String string = sb.toString();
            sb.delete(0, sb.length());
            this.f39000f = null;
            return this.f39006l.m37024p(string);
        }
        String str = this.f39000f;
        if (str == null) {
            this.f38999e = false;
            return this.f38998d;
        }
        Token2.c cVarM37024p = this.f39006l.m37024p(str);
        this.f39000f = null;
        return cVarM37024p;
    }

    /* JADX INFO: renamed from: v */
    public void m37093v(TokeniserState tokeniserState) {
        this.f38997c = tokeniserState;
    }
}
