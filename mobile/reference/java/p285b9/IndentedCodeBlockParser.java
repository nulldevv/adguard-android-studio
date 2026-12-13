package p285b9;

import java.util.ArrayList;
import java.util.List;
import p314d9.Parsing;
import p325e9.Block;
import p325e9.IndentedCodeBlock;
import p325e9.Paragraph;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.l, reason: use source file name */
/* JADX INFO: compiled from: IndentedCodeBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class IndentedCodeBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final IndentedCodeBlock f14492a = new IndentedCodeBlock();

    /* JADX INFO: renamed from: b */
    public final List<CharSequence> f14493b = new ArrayList();

    /* JADX INFO: renamed from: b9.l$a */
    /* JADX INFO: compiled from: IndentedCodeBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            return (parserState2.mo15906b() < Parsing.f27264a || parserState2.mo15905a() || (parserState2.mo15909e().mo15886g() instanceof Paragraph)) ? BlockStart.m29351c() : BlockStart.m29352d(new IndentedCodeBlockParser()).mo15889a(parserState2.mo15911g() + Parsing.f27264a);
        }
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: d */
    public void mo15934d() {
        int size = this.f14493b.size() - 1;
        while (size >= 0 && Parsing.m27539f(this.f14493b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < size + 1; i10++) {
            sb.append(this.f14493b.get(i10));
            sb.append('\n');
        }
        this.f14492a.m27764o(sb.toString());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        if (parserState2.mo15906b() >= Parsing.f27264a) {
            return BlockContinue.m29347a(parserState2.mo15911g() + Parsing.f27264a);
        }
        return parserState2.mo15905a() ? BlockContinue.m29348b(parserState2.mo15908d()) : BlockContinue.m29350d();
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14492a;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: h */
    public void mo15901h(CharSequence charSequence) {
        this.f14493b.add(charSequence);
    }
}
