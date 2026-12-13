package p348j8;

import p378m8.Block;
import p378m8.Document;
import p398o8.AbstractBlockParser;
import p398o8.BlockContinue;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.g, reason: use source file name */
/* JADX INFO: compiled from: DocumentBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class DocumentBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final Document f16428a = new Document();

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: a */
    public boolean mo19040a() {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        return BlockContinue.m22892b(parserState2.mo19067f());
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: f */
    public boolean mo19042f(Block block) {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Document mo19043g() {
        return this.f16428a;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo19058h(CharSequence charSequence) {
    }
}
