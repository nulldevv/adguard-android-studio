package p378m8;

/* JADX INFO: renamed from: m8.a, reason: use source file name */
/* JADX INFO: compiled from: Block.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Block extends Node2 {
    @Override // p378m8.Node2
    /* JADX INFO: renamed from: j */
    public void mo21684j(Node2 node2) {
        if (!(node2 instanceof Block)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        super.mo21684j(node2);
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Block mo21683f() {
        return (Block) super.mo21683f();
    }
}
