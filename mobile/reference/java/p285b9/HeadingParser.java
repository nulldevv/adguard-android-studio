package p285b9;

import ch.qos.logback.core.CoreConstants;
import p314d9.Parsing;
import p325e9.Block;
import p325e9.Heading;
import p336f9.InlineParser;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.j, reason: use source file name */
/* JADX INFO: compiled from: HeadingParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class HeadingParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Heading f14485a;

    /* JADX INFO: renamed from: b */
    public final String f14486b;

    /* JADX INFO: renamed from: b9.j$a */
    /* JADX INFO: compiled from: HeadingParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            CharSequence charSequenceMo15930b;
            if (parserState2.mo15906b() >= Parsing.f27264a) {
                return BlockStart.m29351c();
            }
            CharSequence charSequenceMo15907c = parserState2.mo15907c();
            int iMo15908d = parserState2.mo15908d();
            HeadingParser headingParserM15938k = HeadingParser.m15938k(charSequenceMo15907c, iMo15908d);
            if (headingParserM15938k != null) {
                return BlockStart.m29352d(headingParserM15938k).mo15890b(charSequenceMo15907c.length());
            }
            int iM15939l = HeadingParser.m15939l(charSequenceMo15907c, iMo15908d);
            return (iM15939l <= 0 || (charSequenceMo15930b = matchedBlockParser.mo15930b()) == null) ? BlockStart.m29351c() : BlockStart.m29352d(new HeadingParser(iM15939l, charSequenceMo15930b.toString())).mo15890b(charSequenceMo15907c.length()).mo15891e();
        }
    }

    public HeadingParser(int i10, String str) {
        Heading heading = new Heading();
        this.f14485a = heading;
        heading.m27758o(i10);
        this.f14486b = str;
    }

    /* JADX INFO: renamed from: k */
    public static HeadingParser m15938k(CharSequence charSequence, int i10) {
        int iM27544k = Parsing.m27544k('#', charSequence, i10, charSequence.length()) - i10;
        if (iM27544k == 0 || iM27544k > 6) {
            return null;
        }
        int i11 = i10 + iM27544k;
        if (i11 >= charSequence.length()) {
            return new HeadingParser(iM27544k, "");
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iM27547n = Parsing.m27547n(charSequence, charSequence.length() - 1, i11);
        int iM27545l = Parsing.m27545l('#', charSequence, iM27547n, i11);
        int iM27547n2 = Parsing.m27547n(charSequence, iM27545l, i11);
        return iM27547n2 != iM27545l ? new HeadingParser(iM27544k, charSequence.subSequence(i11, iM27547n2 + 1).toString()) : new HeadingParser(iM27544k, charSequence.subSequence(i11, iM27547n + 1).toString());
    }

    /* JADX INFO: renamed from: l */
    public static int m15939l(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (m15940m(charSequence, i10 + 1, '=')) {
                return 1;
            }
        }
        return m15940m(charSequence, i10 + 1, CoreConstants.DASH_CHAR) ? 2 : 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m15940m(CharSequence charSequence, int i10, char c10) {
        return Parsing.m27546m(charSequence, Parsing.m27544k(c10, charSequence, i10, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: a */
    public void mo15941a(InlineParser inlineParser) {
        inlineParser.mo15963a(this.f14486b, this.f14485a);
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        return BlockContinue.m29350d();
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14485a;
    }
}
