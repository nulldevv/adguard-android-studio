package p358k8;

import p378m8.Emphasis;
import p378m8.Node2;
import p378m8.StrongEmphasis;
import p378m8.Text;
import p408p8.DelimiterProcessor;
import p408p8.DelimiterRun;

/* JADX INFO: renamed from: k8.b, reason: use source file name */
/* JADX INFO: compiled from: EmphasisDelimiterProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EmphasisDelimiterProcessor implements DelimiterProcessor {

    /* JADX INFO: renamed from: a */
    public final char f16742a;

    public EmphasisDelimiterProcessor(char c9) {
        this.f16742a = c9;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: a */
    public void mo19161a(Text text, Text text2, int i9) {
        Node2 strongEmphasis;
        String strValueOf = String.valueOf(mo19165e());
        if (i9 == 1) {
            strongEmphasis = new Emphasis(strValueOf);
        } else {
            strongEmphasis = new StrongEmphasis(strValueOf + strValueOf);
        }
        Node2 node2M21718e = text.m21718e();
        while (node2M21718e != null && node2M21718e != text2) {
            Node2 node2M21718e2 = node2M21718e.m21718e();
            strongEmphasis.m21715b(node2M21718e);
            node2M21718e = node2M21718e2;
        }
        text.m21720h(strongEmphasis);
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: b */
    public char mo19162b() {
        return this.f16742a;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: c */
    public int mo19163c() {
        return 1;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: d */
    public int mo19164d(DelimiterRun delimiterRun, DelimiterRun delimiterRun2) {
        if ((delimiterRun.mo19057c() || delimiterRun2.mo19056b()) && delimiterRun2.mo19055a() % 3 != 0 && (delimiterRun.mo19055a() + delimiterRun2.mo19055a()) % 3 == 0) {
            return 0;
        }
        return (delimiterRun.length() < 2 || delimiterRun2.length() < 2) ? 1 : 2;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: e */
    public char mo19165e() {
        return this.f16742a;
    }
}
