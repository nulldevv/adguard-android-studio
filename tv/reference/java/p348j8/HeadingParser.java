package p348j8;

import ch.qos.logback.core.CoreConstants;
import p368l8.Parsing;
import p378m8.Block;
import p378m8.Heading;
import p388n8.InlineParser;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.j, reason: use source file name */
/* JADX INFO: compiled from: HeadingParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class HeadingParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Heading f16450a;

    /* JADX INFO: renamed from: b */
    public final String f16451b;

    /* JADX INFO: renamed from: j8.j$a */
    /* JADX INFO: compiled from: HeadingParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            CharSequence charSequenceMo19087b;
            if (parserState2.mo19063b() >= Parsing.f18053a) {
                return BlockStart.m22895c();
            }
            CharSequence charSequenceMo19064c = parserState2.mo19064c();
            int iMo19065d = parserState2.mo19065d();
            HeadingParser headingParserM19095k = HeadingParser.m19095k(charSequenceMo19064c, iMo19065d);
            if (headingParserM19095k != null) {
                return BlockStart.m22896d(headingParserM19095k).mo19047b(charSequenceMo19064c.length());
            }
            int iM19096l = HeadingParser.m19096l(charSequenceMo19064c, iMo19065d);
            return (iM19096l <= 0 || (charSequenceMo19087b = matchedBlockParser.mo19087b()) == null) ? BlockStart.m22895c() : BlockStart.m22896d(new HeadingParser(iM19096l, charSequenceMo19087b.toString())).mo19047b(charSequenceMo19064c.length()).mo19048e();
        }
    }

    public HeadingParser(int i9, String str) {
        Heading heading = new Heading();
        this.f16450a = heading;
        heading.m21702o(i9);
        this.f16451b = str;
    }

    /* JADX INFO: renamed from: k */
    public static HeadingParser m19095k(CharSequence charSequence, int i9) {
        int iM21157k = Parsing.m21157k('#', charSequence, i9, charSequence.length()) - i9;
        if (iM21157k == 0 || iM21157k > 6) {
            return null;
        }
        int i10 = i9 + iM21157k;
        if (i10 >= charSequence.length()) {
            return new HeadingParser(iM21157k, "");
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iM21160n = Parsing.m21160n(charSequence, charSequence.length() - 1, i10);
        int iM21158l = Parsing.m21158l('#', charSequence, iM21160n, i10);
        int iM21160n2 = Parsing.m21160n(charSequence, iM21158l, i10);
        return iM21160n2 != iM21158l ? new HeadingParser(iM21157k, charSequence.subSequence(i10, iM21160n2 + 1).toString()) : new HeadingParser(iM21157k, charSequence.subSequence(i10, iM21160n + 1).toString());
    }

    /* JADX INFO: renamed from: l */
    public static int m19096l(CharSequence charSequence, int i9) {
        char cCharAt = charSequence.charAt(i9);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (m19097m(charSequence, i9 + 1, '=')) {
                return 1;
            }
        }
        return m19097m(charSequence, i9 + 1, CoreConstants.DASH_CHAR) ? 2 : 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m19097m(CharSequence charSequence, int i9, char c9) {
        return Parsing.m21159m(charSequence, Parsing.m21157k(c9, charSequence, i9, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: c */
    public void mo19098c(InlineParser inlineParser) {
        inlineParser.mo19120a(this.f16451b, this.f16450a);
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        return BlockContinue.m22894d();
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16450a;
    }
}
