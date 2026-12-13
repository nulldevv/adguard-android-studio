package p348j8;

import p378m8.Text;
import p408p8.DelimiterRun;

/* JADX INFO: renamed from: j8.f, reason: use source file name */
/* JADX INFO: compiled from: Delimiter.java */
/* JADX INFO: loaded from: classes3.dex */
public class Delimiter implements DelimiterRun {

    /* JADX INFO: renamed from: a */
    public final Text f16420a;

    /* JADX INFO: renamed from: b */
    public final char f16421b;

    /* JADX INFO: renamed from: c */
    public final boolean f16422c;

    /* JADX INFO: renamed from: d */
    public final boolean f16423d;

    /* JADX INFO: renamed from: e */
    public Delimiter f16424e;

    /* JADX INFO: renamed from: f */
    public Delimiter f16425f;

    /* JADX INFO: renamed from: g */
    public int f16426g = 1;

    /* JADX INFO: renamed from: h */
    public int f16427h = 1;

    public Delimiter(Text text, char c9, boolean z9, boolean z10, Delimiter delimiter) {
        this.f16420a = text;
        this.f16421b = c9;
        this.f16422c = z9;
        this.f16423d = z10;
        this.f16424e = delimiter;
    }

    @Override // p408p8.DelimiterRun
    /* JADX INFO: renamed from: a */
    public int mo19055a() {
        return this.f16427h;
    }

    @Override // p408p8.DelimiterRun
    /* JADX INFO: renamed from: b */
    public boolean mo19056b() {
        return this.f16422c;
    }

    @Override // p408p8.DelimiterRun
    /* JADX INFO: renamed from: c */
    public boolean mo19057c() {
        return this.f16423d;
    }

    @Override // p408p8.DelimiterRun
    public int length() {
        return this.f16426g;
    }
}
