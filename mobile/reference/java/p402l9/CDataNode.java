package p402l9;

import java.io.IOException;
import p369i9.UncheckedIOException;

/* JADX INFO: renamed from: l9.c, reason: use source file name */
/* JADX INFO: compiled from: CDataNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class CDataNode extends TextNode2 {
    public CDataNode(String str) {
        super(str);
    }

    @Override // p402l9.TextNode2, p402l9.Node3
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public CDataNode mo34721d0() {
        return (CDataNode) super.mo34721d0();
    }

    @Override // p402l9.TextNode2, p402l9.Node3
    /* JADX INFO: renamed from: u */
    public String mo34693u() {
        return "#cdata";
    }

    @Override // p402l9.TextNode2, p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        appendable.append("<![CDATA[").append(m34829V());
    }

    @Override // p402l9.TextNode2, p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
        try {
            appendable.append("]]>");
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }
}
