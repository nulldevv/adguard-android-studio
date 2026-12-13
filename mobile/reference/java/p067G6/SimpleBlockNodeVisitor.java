package p067G6;

import androidx.annotation.NonNull;
import p057F6.MarkwonVisitor;
import p325e9.Node2;

/* JADX INFO: renamed from: G6.d, reason: use source file name */
/* JADX INFO: compiled from: SimpleBlockNodeVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public class SimpleBlockNodeVisitor implements MarkwonVisitor.c<Node2> {
    @Override // p057F6.MarkwonVisitor.c
    /* JADX INFO: renamed from: a */
    public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2) {
        markwonVisitor.mo3233g(node2);
        int length = markwonVisitor.length();
        markwonVisitor.mo3231E(node2);
        markwonVisitor.mo3239z(node2, length);
        markwonVisitor.mo3236s(node2);
    }
}
