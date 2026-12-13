package p348j8;

import java.util.ArrayList;
import java.util.List;
import p368l8.Parsing;
import p378m8.Block;
import p378m8.IndentedCodeBlock;
import p378m8.Paragraph;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.l, reason: use source file name */
/* JADX INFO: compiled from: IndentedCodeBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class IndentedCodeBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final IndentedCodeBlock f16457a = new IndentedCodeBlock();

    /* JADX INFO: renamed from: b */
    public final List<CharSequence> f16458b = new ArrayList();

    /* JADX INFO: renamed from: j8.l$a */
    /* JADX INFO: compiled from: IndentedCodeBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            return (parserState2.mo19063b() < Parsing.f18053a || parserState2.mo19062a() || (parserState2.mo19066e().mo19043g() instanceof Paragraph)) ? BlockStart.m22895c() : BlockStart.m22896d(new IndentedCodeBlockParser()).mo19046a(parserState2.mo19068g() + Parsing.f18053a);
        }
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: b */
    public void mo19091b() {
        int size = this.f16458b.size() - 1;
        while (size >= 0 && Parsing.m21152f(this.f16458b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < size + 1; i9++) {
            sb.append(this.f16458b.get(i9));
            sb.append('\n');
        }
        this.f16457a.m21708o(sb.toString());
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        if (parserState2.mo19063b() >= Parsing.f18053a) {
            return BlockContinue.m22891a(parserState2.mo19068g() + Parsing.f18053a);
        }
        return parserState2.mo19062a() ? BlockContinue.m22892b(parserState2.mo19065d()) : BlockContinue.m22894d();
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16457a;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo19058h(CharSequence charSequence) {
        this.f16458b.add(charSequence);
    }
}
