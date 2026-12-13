package p285b9;

import java.util.List;
import p325e9.Block;
import p325e9.LinkReferenceDefinition;
import p325e9.Paragraph;
import p336f9.InlineParser;
import p347g9.AbstractBlockParser;
import p347g9.BlockContinue;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.r, reason: use source file name */
/* JADX INFO: compiled from: ParagraphParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ParagraphParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Paragraph f14539a = new Paragraph();

    /* JADX INFO: renamed from: b */
    public LinkReferenceDefinitionParser f14540b = new LinkReferenceDefinitionParser();

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: a */
    public void mo15941a(InlineParser inlineParser) {
        CharSequence charSequenceM15987d = this.f14540b.m15987d();
        if (charSequenceM15987d.length() > 0) {
            inlineParser.mo15963a(charSequenceM15987d.toString(), this.f14539a);
        }
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: d */
    public void mo15934d() {
        if (this.f14540b.m15987d().length() == 0) {
            this.f14539a.m27778l();
        }
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        return !parserState2.mo15905a() ? BlockContinue.m29348b(parserState2.mo15910f()) : BlockContinue.m29350d();
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: f */
    public boolean mo16001f() {
        return true;
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14539a;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo15901h(CharSequence charSequence) {
        this.f14540b.m15989f(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m16002i() {
        return this.f14540b.m15987d();
    }

    /* JADX INFO: renamed from: j */
    public List<LinkReferenceDefinition> m16003j() {
        return this.f14540b.m15986c();
    }
}
