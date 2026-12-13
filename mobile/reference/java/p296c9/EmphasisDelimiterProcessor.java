package p296c9;

import p325e9.Emphasis;
import p325e9.Node2;
import p325e9.StrongEmphasis;
import p325e9.Text;
import p358h9.DelimiterProcessor;
import p358h9.DelimiterRun;

/* JADX INFO: renamed from: c9.b, reason: use source file name */
/* JADX INFO: compiled from: EmphasisDelimiterProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EmphasisDelimiterProcessor implements DelimiterProcessor {

    /* JADX INFO: renamed from: a */
    public final char f14932a;

    public EmphasisDelimiterProcessor(char c10) {
        this.f14932a = c10;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: a */
    public void mo16004a(Text text, Text text2, int i10) {
        Node2 strongEmphasis;
        String strValueOf = String.valueOf(mo16008e());
        if (i10 == 1) {
            strongEmphasis = new Emphasis(strValueOf);
        } else {
            strongEmphasis = new StrongEmphasis(strValueOf + strValueOf);
        }
        Node2 node2M27774e = text.m27774e();
        while (node2M27774e != null && node2M27774e != text2) {
            Node2 node2M27774e2 = node2M27774e.m27774e();
            strongEmphasis.m27771b(node2M27774e);
            node2M27774e = node2M27774e2;
        }
        text.m27776h(strongEmphasis);
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: b */
    public char mo16005b() {
        return this.f14932a;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: c */
    public int mo16006c() {
        return 1;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: d */
    public int mo16007d(DelimiterRun delimiterRun, DelimiterRun delimiterRun2) {
        if ((delimiterRun.mo15900c() || delimiterRun2.mo15899b()) && delimiterRun2.mo15898a() % 3 != 0 && (delimiterRun.mo15898a() + delimiterRun2.mo15898a()) % 3 == 0) {
            return 0;
        }
        return (delimiterRun.length() < 2 || delimiterRun2.length() < 2) ? 1 : 2;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: e */
    public char mo16008e() {
        return this.f14932a;
    }
}
