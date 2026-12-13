package p285b9;

import java.util.regex.Pattern;
import p325e9.Block;
import p325e9.HtmlBlock;
import p325e9.Paragraph;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.k, reason: use source file name */
/* JADX INFO: compiled from: HtmlBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class HtmlBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: e */
    public static final Pattern[][] f14487e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};

    /* JADX INFO: renamed from: a */
    public final HtmlBlock f14488a;

    /* JADX INFO: renamed from: b */
    public final Pattern f14489b;

    /* JADX INFO: renamed from: c */
    public boolean f14490c;

    /* JADX INFO: renamed from: d */
    public BlockContent f14491d;

    /* JADX INFO: renamed from: b9.k$b */
    /* JADX INFO: compiled from: HtmlBlockParser.java */
    public static class b extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo15908d = parserState2.mo15908d();
            CharSequence charSequenceMo15907c = parserState2.mo15907c();
            if (parserState2.mo15906b() < 4 && charSequenceMo15907c.charAt(iMo15908d) == '<') {
                for (int i10 = 1; i10 <= 7; i10++) {
                    if (i10 != 7 || !(matchedBlockParser.mo15929a().mo15886g() instanceof Paragraph)) {
                        Pattern pattern = HtmlBlockParser.f14487e[i10][0];
                        Pattern pattern2 = HtmlBlockParser.f14487e[i10][1];
                        if (pattern.matcher(charSequenceMo15907c.subSequence(iMo15908d, charSequenceMo15907c.length())).find()) {
                            return BlockStart.m29352d(new HtmlBlockParser(pattern2)).mo15890b(parserState2.mo15910f());
                        }
                    }
                }
            }
            return BlockStart.m29351c();
        }
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: d */
    public void mo15934d() {
        this.f14488a.m27759n(this.f14491d.m15877b());
        this.f14491d = null;
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        if (this.f14490c) {
            return BlockContinue.m29350d();
        }
        return (parserState2.mo15905a() && this.f14489b == null) ? BlockContinue.m29350d() : BlockContinue.m29348b(parserState2.mo15910f());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14488a;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo15901h(CharSequence charSequence) {
        this.f14491d.m15876a(charSequence);
        Pattern pattern = this.f14489b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.f14490c = true;
    }

    public HtmlBlockParser(Pattern pattern) {
        this.f14488a = new HtmlBlock();
        this.f14490c = false;
        this.f14491d = new BlockContent();
        this.f14489b = pattern;
    }
}
