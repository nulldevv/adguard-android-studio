package p285b9;

import p347g9.BlockParser;
import p347g9.BlockStart;

/* JADX INFO: renamed from: b9.d, reason: use source file name */
/* JADX INFO: compiled from: BlockStartImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockStartImpl extends BlockStart {

    /* JADX INFO: renamed from: a */
    public final BlockParser[] f14444a;

    /* JADX INFO: renamed from: b */
    public int f14445b = -1;

    /* JADX INFO: renamed from: c */
    public int f14446c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f14447d = false;

    public BlockStartImpl(BlockParser... blockParserArr) {
        this.f14444a = blockParserArr;
    }

    @Override // p347g9.BlockStart
    /* JADX INFO: renamed from: a */
    public BlockStart mo15889a(int i10) {
        this.f14446c = i10;
        return this;
    }

    @Override // p347g9.BlockStart
    /* JADX INFO: renamed from: b */
    public BlockStart mo15890b(int i10) {
        this.f14445b = i10;
        return this;
    }

    @Override // p347g9.BlockStart
    /* JADX INFO: renamed from: e */
    public BlockStart mo15891e() {
        this.f14447d = true;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public BlockParser[] m15892f() {
        return this.f14444a;
    }

    /* JADX INFO: renamed from: g */
    public int m15893g() {
        return this.f14446c;
    }

    /* JADX INFO: renamed from: h */
    public int m15894h() {
        return this.f14445b;
    }

    /* JADX INFO: renamed from: i */
    public boolean m15895i() {
        return this.f14447d;
    }
}
