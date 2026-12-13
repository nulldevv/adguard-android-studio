package p348j8;

import p378m8.Block;
import p378m8.ListBlock;
import p378m8.ListItem;
import p378m8.Paragraph;
import p398o8.AbstractBlockParser;
import p398o8.BlockContinue;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.q, reason: use source file name */
/* JADX INFO: compiled from: ListItemParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ListItemParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ListItem f16501a = new ListItem();

    /* JADX INFO: renamed from: b */
    public int f16502b;

    /* JADX INFO: renamed from: c */
    public boolean f16503c;

    public ListItemParser(int i9) {
        this.f16502b = i9;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: a */
    public boolean mo19040a() {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        if (!parserState2.mo19062a()) {
            return parserState2.mo19063b() >= this.f16502b ? BlockContinue.m22891a(parserState2.mo19068g() + this.f16502b) : BlockContinue.m22894d();
        }
        if (this.f16501a.m21716c() == null) {
            return BlockContinue.m22894d();
        }
        Block blockMo19043g = parserState2.mo19066e().mo19043g();
        this.f16503c = (blockMo19043g instanceof Paragraph) || (blockMo19043g instanceof ListItem);
        return BlockContinue.m22892b(parserState2.mo19065d());
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: f */
    public boolean mo19042f(Block block) {
        if (!this.f16503c) {
            return true;
        }
        Block blockMo21683f = this.f16501a.mo21683f();
        if (!(blockMo21683f instanceof ListBlock)) {
            return true;
        }
        ((ListBlock) blockMo21683f).m21714o(false);
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16501a;
    }
}
