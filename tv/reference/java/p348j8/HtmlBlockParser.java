package p348j8;

import java.util.regex.Pattern;
import p378m8.Block;
import p378m8.HtmlBlock;
import p378m8.Paragraph;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.k, reason: use source file name */
/* JADX INFO: compiled from: HtmlBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class HtmlBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: e */
    public static final Pattern[][] f16452e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};

    /* JADX INFO: renamed from: a */
    public final HtmlBlock f16453a;

    /* JADX INFO: renamed from: b */
    public final Pattern f16454b;

    /* JADX INFO: renamed from: c */
    public boolean f16455c;

    /* JADX INFO: renamed from: d */
    public BlockContent f16456d;

    /* JADX INFO: renamed from: j8.k$b */
    /* JADX INFO: compiled from: HtmlBlockParser.java */
    public static class b extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            int iMo19065d = parserState2.mo19065d();
            CharSequence charSequenceMo19064c = parserState2.mo19064c();
            if (parserState2.mo19063b() < 4 && charSequenceMo19064c.charAt(iMo19065d) == '<') {
                for (int i9 = 1; i9 <= 7; i9++) {
                    if (i9 != 7 || !(matchedBlockParser.mo19086a().mo19043g() instanceof Paragraph)) {
                        Pattern pattern = HtmlBlockParser.f16452e[i9][0];
                        Pattern pattern2 = HtmlBlockParser.f16452e[i9][1];
                        if (pattern.matcher(charSequenceMo19064c.subSequence(iMo19065d, charSequenceMo19064c.length())).find()) {
                            return BlockStart.m22896d(new HtmlBlockParser(pattern2)).mo19047b(parserState2.mo19067f());
                        }
                    }
                }
            }
            return BlockStart.m22895c();
        }
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: b */
    public void mo19091b() {
        this.f16453a.m21703n(this.f16456d.m19034b());
        this.f16456d = null;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        if (this.f16455c) {
            return BlockContinue.m22894d();
        }
        return (parserState2.mo19062a() && this.f16454b == null) ? BlockContinue.m22894d() : BlockContinue.m22892b(parserState2.mo19067f());
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16453a;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo19058h(CharSequence charSequence) {
        this.f16456d.m19033a(charSequence);
        Pattern pattern = this.f16454b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.f16455c = true;
    }

    public HtmlBlockParser(Pattern pattern) {
        this.f16453a = new HtmlBlock();
        this.f16455c = false;
        this.f16456d = new BlockContent();
        this.f16454b = pattern;
    }
}
