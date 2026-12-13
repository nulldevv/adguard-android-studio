package p348j8;

import p368l8.Parsing;
import p378m8.Block;
import p378m8.BlockQuote;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.c, reason: use source file name */
/* JADX INFO: compiled from: BlockQuoteParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockQuoteParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final BlockQuote f16408a = new BlockQuote();

    /* JADX INFO: renamed from: j8.c$a */
    /* JADX INFO: compiled from: BlockQuoteParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo19065d = parserState2.mo19065d();
            if (!BlockQuoteParser.m19039k(parserState2, iMo19065d)) {
                return BlockStart.m22895c();
            }
            int iMo19068g = parserState2.mo19068g() + parserState2.mo19063b();
            int i9 = iMo19068g + 1;
            if (Parsing.m21155i(parserState2.mo19064c(), iMo19065d + 1)) {
                i9 = iMo19068g + 2;
            }
            return BlockStart.m22896d(new BlockQuoteParser()).mo19046a(i9);
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m19039k(ParserState2 parserState2, int i9) {
        CharSequence charSequenceMo19064c = parserState2.mo19064c();
        return parserState2.mo19063b() < Parsing.f18053a && i9 < charSequenceMo19064c.length() && charSequenceMo19064c.charAt(i9) == '>';
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: a */
    public boolean mo19040a() {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        int iMo19065d = parserState2.mo19065d();
        if (!m19039k(parserState2, iMo19065d)) {
            return BlockContinue.m22894d();
        }
        int iMo19068g = parserState2.mo19068g() + parserState2.mo19063b();
        int i9 = iMo19068g + 1;
        if (Parsing.m21155i(parserState2.mo19064c(), iMo19065d + 1)) {
            i9 = iMo19068g + 2;
        }
        return BlockContinue.m22891a(i9);
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: f */
    public boolean mo19042f(Block block) {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public BlockQuote mo19043g() {
        return this.f16408a;
    }
}
