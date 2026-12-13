package p285b9;

import p325e9.Block;
import p325e9.ThematicBreak;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.t, reason: use source file name */
/* JADX INFO: compiled from: ThematicBreakParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ThematicBreakParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ThematicBreak f14544a = new ThematicBreak();

    /* JADX INFO: renamed from: b9.t$a */
    /* JADX INFO: compiled from: ThematicBreakParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            if (parserState2.mo15906b() >= 4) {
                return BlockStart.m29351c();
            }
            int iMo15908d = parserState2.mo15908d();
            CharSequence charSequenceMo15907c = parserState2.mo15907c();
            return ThematicBreakParser.m16012j(charSequenceMo15907c, iMo15908d) ? BlockStart.m29352d(new ThematicBreakParser()).mo15890b(charSequenceMo15907c.length()) : BlockStart.m29351c();
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m16012j(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i13++;
                } else if (cCharAt == '-') {
                    i11++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i12++;
                }
            }
            i10++;
        }
        return (i11 >= 3 && i12 == 0 && i13 == 0) || (i12 >= 3 && i11 == 0 && i13 == 0) || (i13 >= 3 && i11 == 0 && i12 == 0);
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        return BlockContinue.m29350d();
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14544a;
    }
}
