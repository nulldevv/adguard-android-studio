package p347g9;

import p285b9.BlockStartImpl;

/* JADX INFO: renamed from: g9.f, reason: use source file name */
/* JADX INFO: compiled from: BlockStart.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BlockStart {
    /* JADX INFO: renamed from: c */
    public static BlockStart m29351c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static BlockStart m29352d(BlockParser... blockParserArr) {
        return new BlockStartImpl(blockParserArr);
    }

    /* JADX INFO: renamed from: a */
    public abstract BlockStart mo15889a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract BlockStart mo15890b(int i10);

    /* JADX INFO: renamed from: e */
    public abstract BlockStart mo15891e();
}
