package p285b9;

import p314d9.Parsing;
import p325e9.Block;
import p325e9.BlockQuote;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.c, reason: use source file name */
/* JADX INFO: compiled from: BlockQuoteParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockQuoteParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final BlockQuote f14443a = new BlockQuote();

    /* JADX INFO: renamed from: b9.c$a */
    /* JADX INFO: compiled from: BlockQuoteParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo15908d = parserState2.mo15908d();
            if (!BlockQuoteParser.m15882k(parserState2, iMo15908d)) {
                return BlockStart.m29351c();
            }
            int iMo15911g = parserState2.mo15911g() + parserState2.mo15906b();
            int i10 = iMo15911g + 1;
            if (Parsing.m27542i(parserState2.mo15907c(), iMo15908d + 1)) {
                i10 = iMo15911g + 2;
            }
            return BlockStart.m29352d(new BlockQuoteParser()).mo15889a(i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m15882k(ParserState2 parserState2, int i10) {
        CharSequence charSequenceMo15907c = parserState2.mo15907c();
        return parserState2.mo15906b() < Parsing.f27264a && i10 < charSequenceMo15907c.length() && charSequenceMo15907c.charAt(i10) == '>';
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: b */
    public boolean mo15883b(Block block) {
        return true;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: c */
    public boolean mo15884c() {
        return true;
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        int iMo15908d = parserState2.mo15908d();
        if (!m15882k(parserState2, iMo15908d)) {
            return BlockContinue.m29350d();
        }
        int iMo15911g = parserState2.mo15911g() + parserState2.mo15906b();
        int i10 = iMo15911g + 1;
        if (Parsing.m27542i(parserState2.mo15907c(), iMo15908d + 1)) {
            i10 = iMo15911g + 2;
        }
        return BlockContinue.m29347a(i10);
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public BlockQuote mo15886g() {
        return this.f14443a;
    }
}
