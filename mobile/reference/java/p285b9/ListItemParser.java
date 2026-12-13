package p285b9;

import p325e9.Block;
import p325e9.ListBlock;
import p325e9.ListItem;
import p325e9.Paragraph;
import p347g9.AbstractBlockParser;
import p347g9.BlockContinue;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.q, reason: use source file name */
/* JADX INFO: compiled from: ListItemParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ListItemParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ListItem f14536a = new ListItem();

    /* JADX INFO: renamed from: b */
    public int f14537b;

    /* JADX INFO: renamed from: c */
    public boolean f14538c;

    public ListItemParser(int i10) {
        this.f14537b = i10;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: b */
    public boolean mo15883b(Block block) {
        if (!this.f14538c) {
            return true;
        }
        Block blockMo27739f = this.f14536a.mo27739f();
        if (!(blockMo27739f instanceof ListBlock)) {
            return true;
        }
        ((ListBlock) blockMo27739f).m27770o(false);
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
        if (!parserState2.mo15905a()) {
            return parserState2.mo15906b() >= this.f14537b ? BlockContinue.m29347a(parserState2.mo15911g() + this.f14537b) : BlockContinue.m29350d();
        }
        if (this.f14536a.m27772c() == null) {
            return BlockContinue.m29350d();
        }
        Block blockMo15886g = parserState2.mo15909e().mo15886g();
        this.f14538c = (blockMo15886g instanceof Paragraph) || (blockMo15886g instanceof ListItem);
        return BlockContinue.m29348b(parserState2.mo15908d());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14536a;
    }
}
