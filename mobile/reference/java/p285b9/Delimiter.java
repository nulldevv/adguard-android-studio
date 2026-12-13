package p285b9;

import p325e9.Text;
import p358h9.DelimiterRun;

/* JADX INFO: renamed from: b9.f, reason: use source file name */
/* JADX INFO: compiled from: Delimiter.java */
/* JADX INFO: loaded from: classes3.dex */
public class Delimiter implements DelimiterRun {

    /* JADX INFO: renamed from: a */
    public final Text f14455a;

    /* JADX INFO: renamed from: b */
    public final char f14456b;

    /* JADX INFO: renamed from: c */
    public final boolean f14457c;

    /* JADX INFO: renamed from: d */
    public final boolean f14458d;

    /* JADX INFO: renamed from: e */
    public Delimiter f14459e;

    /* JADX INFO: renamed from: f */
    public Delimiter f14460f;

    /* JADX INFO: renamed from: g */
    public int f14461g = 1;

    /* JADX INFO: renamed from: h */
    public int f14462h = 1;

    public Delimiter(Text text, char c10, boolean z9, boolean z10, Delimiter delimiter) {
        this.f14455a = text;
        this.f14456b = c10;
        this.f14457c = z9;
        this.f14458d = z10;
        this.f14459e = delimiter;
    }

    @Override // p358h9.DelimiterRun
    /* JADX INFO: renamed from: a */
    public int mo15898a() {
        return this.f14462h;
    }

    @Override // p358h9.DelimiterRun
    /* JADX INFO: renamed from: b */
    public boolean mo15899b() {
        return this.f14457c;
    }

    @Override // p358h9.DelimiterRun
    /* JADX INFO: renamed from: c */
    public boolean mo15900c() {
        return this.f14458d;
    }

    @Override // p358h9.DelimiterRun
    public int length() {
        return this.f14461g;
    }
}
