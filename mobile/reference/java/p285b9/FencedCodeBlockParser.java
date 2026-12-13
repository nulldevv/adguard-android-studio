package p285b9;

import p314d9.Escaping;
import p314d9.Parsing;
import p325e9.Block;
import p325e9.FencedCodeBlock;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.i, reason: use source file name */
/* JADX INFO: compiled from: FencedCodeBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class FencedCodeBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final FencedCodeBlock f14482a;

    /* JADX INFO: renamed from: b */
    public String f14483b;

    /* JADX INFO: renamed from: c */
    public StringBuilder f14484c;

    /* JADX INFO: renamed from: b9.i$a */
    /* JADX INFO: compiled from: FencedCodeBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo15906b = parserState2.mo15906b();
            if (iMo15906b >= Parsing.f27264a) {
                return BlockStart.m29351c();
            }
            int iMo15908d = parserState2.mo15908d();
            FencedCodeBlockParser fencedCodeBlockParserM15933k = FencedCodeBlockParser.m15933k(parserState2.mo15907c(), iMo15908d, iMo15906b);
            return fencedCodeBlockParserM15933k != null ? BlockStart.m29352d(fencedCodeBlockParserM15933k).mo15890b(iMo15908d + fencedCodeBlockParserM15933k.f14482a.m27749p()) : BlockStart.m29351c();
        }
    }

    public FencedCodeBlockParser(char c10, int i10, int i11) {
        FencedCodeBlock fencedCodeBlock = new FencedCodeBlock();
        this.f14482a = fencedCodeBlock;
        this.f14484c = new StringBuilder();
        fencedCodeBlock.m27752s(c10);
        fencedCodeBlock.m27754u(i10);
        fencedCodeBlock.m27753t(i11);
    }

    /* JADX INFO: renamed from: k */
    public static FencedCodeBlockParser m15933k(CharSequence charSequence, int i10, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i10; i14 < length; i14++) {
            char cCharAt = charSequence.charAt(i14);
            if (cCharAt == '`') {
                i12++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i13++;
            }
        }
        if (i12 >= 3 && i13 == 0) {
            if (Parsing.m27535b('`', charSequence, i10 + i12) != -1) {
                return null;
            }
            return new FencedCodeBlockParser('`', i12, i11);
        }
        if (i13 < 3 || i12 != 0) {
            return null;
        }
        return new FencedCodeBlockParser('~', i13, i11);
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: d */
    public void mo15934d() {
        this.f14482a.m27755v(Escaping.m27525e(this.f14483b.trim()));
        this.f14482a.m27756w(this.f14484c.toString());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        int iMo15908d = parserState2.mo15908d();
        int iMo15910f = parserState2.mo15910f();
        CharSequence charSequenceMo15907c = parserState2.mo15907c();
        if (parserState2.mo15906b() < Parsing.f27264a && m15935l(charSequenceMo15907c, iMo15908d)) {
            return BlockContinue.m29349c();
        }
        int length = charSequenceMo15907c.length();
        for (int iM27748o = this.f14482a.m27748o(); iM27748o > 0 && iMo15910f < length && charSequenceMo15907c.charAt(iMo15910f) == ' '; iM27748o--) {
            iMo15910f++;
        }
        return BlockContinue.m29348b(iMo15910f);
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14482a;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo15901h(CharSequence charSequence) {
        if (this.f14483b == null) {
            this.f14483b = charSequence.toString();
        } else {
            this.f14484c.append(charSequence);
            this.f14484c.append('\n');
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m15935l(CharSequence charSequence, int i10) {
        char cM27747n = this.f14482a.m27747n();
        int iM27749p = this.f14482a.m27749p();
        int iM27544k = Parsing.m27544k(cM27747n, charSequence, i10, charSequence.length()) - i10;
        return iM27544k >= iM27749p && Parsing.m27546m(charSequence, i10 + iM27544k, charSequence.length()) == charSequence.length();
    }
}
