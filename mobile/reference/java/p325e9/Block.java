package p325e9;

/* JADX INFO: renamed from: e9.a, reason: use source file name */
/* JADX INFO: compiled from: Block.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Block extends Node2 {
    @Override // p325e9.Node2
    /* JADX INFO: renamed from: j */
    public void mo27740j(Node2 node2) {
        if (!(node2 instanceof Block)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        super.mo27740j(node2);
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Block mo27739f() {
        return (Block) super.mo27739f();
    }
}
