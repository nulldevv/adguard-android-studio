package p348j8;

import p398o8.BlockParser;
import p398o8.BlockStart;

/* JADX INFO: renamed from: j8.d, reason: use source file name */
/* JADX INFO: compiled from: BlockStartImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockStartImpl extends BlockStart {

    /* JADX INFO: renamed from: a */
    public final BlockParser[] f16409a;

    /* JADX INFO: renamed from: b */
    public int f16410b = -1;

    /* JADX INFO: renamed from: c */
    public int f16411c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f16412d = false;

    public BlockStartImpl(BlockParser... blockParserArr) {
        this.f16409a = blockParserArr;
    }

    @Override // p398o8.BlockStart
    /* JADX INFO: renamed from: a */
    public BlockStart mo19046a(int i9) {
        this.f16411c = i9;
        return this;
    }

    @Override // p398o8.BlockStart
    /* JADX INFO: renamed from: b */
    public BlockStart mo19047b(int i9) {
        this.f16410b = i9;
        return this;
    }

    @Override // p398o8.BlockStart
    /* JADX INFO: renamed from: e */
    public BlockStart mo19048e() {
        this.f16412d = true;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public BlockParser[] m19049f() {
        return this.f16409a;
    }

    /* JADX INFO: renamed from: g */
    public int m19050g() {
        return this.f16411c;
    }

    /* JADX INFO: renamed from: h */
    public int m19051h() {
        return this.f16410b;
    }

    /* JADX INFO: renamed from: i */
    public boolean m19052i() {
        return this.f16412d;
    }
}
