package p285b9;

import p325e9.Block;
import p325e9.Document;
import p347g9.AbstractBlockParser;
import p347g9.BlockContinue;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.g, reason: use source file name */
/* JADX INFO: compiled from: DocumentBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class DocumentBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Document f14463a = new Document();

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
        return BlockContinue.m29348b(parserState2.mo15910f());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Document mo15886g() {
        return this.f14463a;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo15901h(CharSequence charSequence) {
    }
}
