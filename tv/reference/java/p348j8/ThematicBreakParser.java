package p348j8;

import p378m8.Block;
import p378m8.ThematicBreak;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.t, reason: use source file name */
/* JADX INFO: compiled from: ThematicBreakParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ThematicBreakParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ThematicBreak f16509a = new ThematicBreak();

    /* JADX INFO: renamed from: j8.t$a */
    /* JADX INFO: compiled from: ThematicBreakParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            if (parserState2.mo19063b() >= 4) {
                return BlockStart.m22895c();
            }
            int iMo19065d = parserState2.mo19065d();
            CharSequence charSequenceMo19064c = parserState2.mo19064c();
            return ThematicBreakParser.m19169j(charSequenceMo19064c, iMo19065d) ? BlockStart.m22896d(new ThematicBreakParser()).mo19047b(charSequenceMo19064c.length()) : BlockStart.m22895c();
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m19169j(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i12++;
                } else if (cCharAt == '-') {
                    i10++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i11++;
                }
            }
            i9++;
        }
        return (i10 >= 3 && i11 == 0 && i12 == 0) || (i11 >= 3 && i10 == 0 && i12 == 0) || (i12 >= 3 && i10 == 0 && i11 == 0);
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        return BlockContinue.m22894d();
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16509a;
    }
}
