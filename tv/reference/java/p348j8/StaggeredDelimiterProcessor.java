package p348j8;

import java.util.LinkedList;
import java.util.ListIterator;
import p378m8.Text;
import p408p8.DelimiterProcessor;
import p408p8.DelimiterRun;

/* JADX INFO: renamed from: j8.s, reason: use source file name */
/* JADX INFO: compiled from: StaggeredDelimiterProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public class StaggeredDelimiterProcessor implements DelimiterProcessor {

    /* JADX INFO: renamed from: a */
    public final char f16506a;

    /* JADX INFO: renamed from: b */
    public int f16507b = 0;

    /* JADX INFO: renamed from: c */
    public LinkedList<DelimiterProcessor> f16508c = new LinkedList<>();

    public StaggeredDelimiterProcessor(char c9) {
        this.f16506a = c9;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: a */
    public void mo19161a(Text text, Text text2, int i9) {
        m19167g(i9).mo19161a(text, text2, i9);
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: b */
    public char mo19162b() {
        return this.f16506a;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: c */
    public int mo19163c() {
        return this.f16507b;
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: d */
    public int mo19164d(DelimiterRun delimiterRun, DelimiterRun delimiterRun2) {
        return m19167g(delimiterRun.length()).mo19164d(delimiterRun, delimiterRun2);
    }

    @Override // p408p8.DelimiterProcessor
    /* JADX INFO: renamed from: e */
    public char mo19165e() {
        return this.f16506a;
    }

    /* JADX INFO: renamed from: f */
    public void m19166f(DelimiterProcessor delimiterProcessor) {
        int iMo19163c = delimiterProcessor.mo19163c();
        ListIterator<DelimiterProcessor> listIterator = this.f16508c.listIterator();
        while (listIterator.hasNext()) {
            int iMo19163c2 = listIterator.next().mo19163c();
            if (iMo19163c > iMo19163c2) {
                listIterator.previous();
                listIterator.add(delimiterProcessor);
                return;
            } else if (iMo19163c == iMo19163c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f16506a + "' and minimum length " + iMo19163c);
            }
        }
        this.f16508c.add(delimiterProcessor);
        this.f16507b = iMo19163c;
    }

    /* JADX INFO: renamed from: g */
    public final DelimiterProcessor m19167g(int i9) {
        for (DelimiterProcessor delimiterProcessor : this.f16508c) {
            if (delimiterProcessor.mo19163c() <= i9) {
                return delimiterProcessor;
            }
        }
        return this.f16508c.getFirst();
    }
}
