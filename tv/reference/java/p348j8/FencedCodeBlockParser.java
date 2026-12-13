package p348j8;

import p368l8.Escaping;
import p368l8.Parsing;
import p378m8.Block;
import p378m8.FencedCodeBlock;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.i, reason: use source file name */
/* JADX INFO: compiled from: FencedCodeBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class FencedCodeBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final FencedCodeBlock f16447a;

    /* JADX INFO: renamed from: b */
    public String f16448b;

    /* JADX INFO: renamed from: c */
    public StringBuilder f16449c;

    /* JADX INFO: renamed from: j8.i$a */
    /* JADX INFO: compiled from: FencedCodeBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo19063b = parserState2.mo19063b();
            if (iMo19063b >= Parsing.f18053a) {
                return BlockStart.m22895c();
            }
            int iMo19065d = parserState2.mo19065d();
            FencedCodeBlockParser fencedCodeBlockParserM19090k = FencedCodeBlockParser.m19090k(parserState2.mo19064c(), iMo19065d, iMo19063b);
            return fencedCodeBlockParserM19090k != null ? BlockStart.m22896d(fencedCodeBlockParserM19090k).mo19047b(iMo19065d + fencedCodeBlockParserM19090k.f16447a.m21693p()) : BlockStart.m22895c();
        }
    }

    public FencedCodeBlockParser(char c9, int i9, int i10) {
        FencedCodeBlock fencedCodeBlock = new FencedCodeBlock();
        this.f16447a = fencedCodeBlock;
        this.f16449c = new StringBuilder();
        fencedCodeBlock.m21696s(c9);
        fencedCodeBlock.m21698u(i9);
        fencedCodeBlock.m21697t(i10);
    }

    /* JADX INFO: renamed from: k */
    public static FencedCodeBlockParser m19090k(CharSequence charSequence, int i9, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i9; i13 < length; i13++) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt == '`') {
                i11++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i12++;
            }
        }
        if (i11 >= 3 && i12 == 0) {
            if (Parsing.m21148b('`', charSequence, i9 + i11) != -1) {
                return null;
            }
            return new FencedCodeBlockParser('`', i11, i10);
        }
        if (i12 < 3 || i11 != 0) {
            return null;
        }
        return new FencedCodeBlockParser('~', i12, i10);
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: b */
    public void mo19091b() {
        this.f16447a.m21699v(Escaping.m21138e(this.f16448b.trim()));
        this.f16447a.m21700w(this.f16449c.toString());
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        int iMo19065d = parserState2.mo19065d();
        int iMo19067f = parserState2.mo19067f();
        CharSequence charSequenceMo19064c = parserState2.mo19064c();
        if (parserState2.mo19063b() < Parsing.f18053a && m19092l(charSequenceMo19064c, iMo19065d)) {
            return BlockContinue.m22893c();
        }
        int length = charSequenceMo19064c.length();
        for (int iM21692o = this.f16447a.m21692o(); iM21692o > 0 && iMo19067f < length && charSequenceMo19064c.charAt(iMo19067f) == ' '; iM21692o--) {
            iMo19067f++;
        }
        return BlockContinue.m22892b(iMo19067f);
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16447a;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo19058h(CharSequence charSequence) {
        if (this.f16448b == null) {
            this.f16448b = charSequence.toString();
        } else {
            this.f16449c.append(charSequence);
            this.f16449c.append('\n');
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m19092l(CharSequence charSequence, int i9) {
        char cM21691n = this.f16447a.m21691n();
        int iM21693p = this.f16447a.m21693p();
        int iM21157k = Parsing.m21157k(cM21691n, charSequence, i9, charSequence.length()) - i9;
        return iM21157k >= iM21693p && Parsing.m21159m(charSequence, i9 + iM21157k, charSequence.length()) == charSequence.length();
    }
}
