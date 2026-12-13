package p057F6;

import androidx.annotation.NonNull;
import p325e9.Node2;

/* JADX INFO: renamed from: F6.b, reason: use source file name */
/* JADX INFO: compiled from: BlockHandlerDef.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockHandlerDef implements MarkwonVisitor.a {
    @Override // p057F6.MarkwonVisitor.a
    /* JADX INFO: renamed from: a */
    public void mo3207a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2) {
        markwonVisitor.mo3237t();
    }

    @Override // p057F6.MarkwonVisitor.a
    /* JADX INFO: renamed from: b */
    public void mo3208b(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2) {
        if (markwonVisitor.mo3238x(node2)) {
            markwonVisitor.mo3237t();
            markwonVisitor.mo3235m();
        }
    }
}
