package p348j8;

import java.util.List;
import p378m8.Block;
import p378m8.LinkReferenceDefinition;
import p378m8.Paragraph;
import p388n8.InlineParser;
import p398o8.AbstractBlockParser;
import p398o8.BlockContinue;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.r, reason: use source file name */
/* JADX INFO: compiled from: ParagraphParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ParagraphParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Paragraph f16504a = new Paragraph();

    /* JADX INFO: renamed from: b */
    public LinkReferenceDefinitionParser f16505b = new LinkReferenceDefinitionParser();

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: b */
    public void mo19091b() {
        if (this.f16505b.m19144d().length() == 0) {
            this.f16504a.m21722l();
        }
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: c */
    public void mo19098c(InlineParser inlineParser) {
        CharSequence charSequenceM19144d = this.f16505b.m19144d();
        if (charSequenceM19144d.length() > 0) {
            inlineParser.mo19120a(charSequenceM19144d.toString(), this.f16504a);
        }
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        return !parserState2.mo19062a() ? BlockContinue.m22892b(parserState2.mo19067f()) : BlockContinue.m22894d();
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: e */
    public boolean mo19158e() {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16504a;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo19058h(CharSequence charSequence) {
        this.f16505b.m19146f(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m19159i() {
        return this.f16505b.m19144d();
    }

    /* JADX INFO: renamed from: j */
    public List<LinkReferenceDefinition> m19160j() {
        return this.f16505b.m19143c();
    }
}
