package p285b9;

import java.util.LinkedList;
import java.util.ListIterator;
import p325e9.Text;
import p358h9.DelimiterProcessor;
import p358h9.DelimiterRun;

/* JADX INFO: renamed from: b9.s, reason: use source file name */
/* JADX INFO: compiled from: StaggeredDelimiterProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public class StaggeredDelimiterProcessor implements DelimiterProcessor {

    /* JADX INFO: renamed from: a */
    public final char f14541a;

    /* JADX INFO: renamed from: b */
    public int f14542b = 0;

    /* JADX INFO: renamed from: c */
    public LinkedList<DelimiterProcessor> f14543c = new LinkedList<>();

    public StaggeredDelimiterProcessor(char c10) {
        this.f14541a = c10;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: a */
    public void mo16004a(Text text, Text text2, int i10) {
        m16010g(i10).mo16004a(text, text2, i10);
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: b */
    public char mo16005b() {
        return this.f14541a;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: c */
    public int mo16006c() {
        return this.f14542b;
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: d */
    public int mo16007d(DelimiterRun delimiterRun, DelimiterRun delimiterRun2) {
        return m16010g(delimiterRun.length()).mo16007d(delimiterRun, delimiterRun2);
    }

    @Override // p358h9.DelimiterProcessor
    /* JADX INFO: renamed from: e */
    public char mo16008e() {
        return this.f14541a;
    }

    /* JADX INFO: renamed from: f */
    public void m16009f(DelimiterProcessor delimiterProcessor) {
        int iMo16006c = delimiterProcessor.mo16006c();
        ListIterator<DelimiterProcessor> listIterator = this.f14543c.listIterator();
        while (listIterator.hasNext()) {
            int iMo16006c2 = listIterator.next().mo16006c();
            if (iMo16006c > iMo16006c2) {
                listIterator.previous();
                listIterator.add(delimiterProcessor);
                return;
            } else if (iMo16006c == iMo16006c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f14541a + "' and minimum length " + iMo16006c);
            }
        }
        this.f14543c.add(delimiterProcessor);
        this.f14542b = iMo16006c;
    }

    /* JADX INFO: renamed from: g */
    public final DelimiterProcessor m16010g(int i10) {
        for (DelimiterProcessor delimiterProcessor : this.f14543c) {
            if (delimiterProcessor.mo16006c() <= i10) {
                return delimiterProcessor;
            }
        }
        return this.f14543c.getFirst();
    }
}
