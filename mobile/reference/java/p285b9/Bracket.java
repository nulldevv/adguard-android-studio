package p285b9;

import p325e9.Text;

/* JADX INFO: renamed from: b9.e, reason: use source file name */
/* JADX INFO: compiled from: Bracket.java */
/* JADX INFO: loaded from: classes3.dex */
public class Bracket {

    /* JADX INFO: renamed from: a */
    public final Text f14448a;

    /* JADX INFO: renamed from: b */
    public final int f14449b;

    /* JADX INFO: renamed from: c */
    public final boolean f14450c;

    /* JADX INFO: renamed from: d */
    public final Bracket f14451d;

    /* JADX INFO: renamed from: e */
    public final Delimiter f14452e;

    /* JADX INFO: renamed from: f */
    public boolean f14453f = true;

    /* JADX INFO: renamed from: g */
    public boolean f14454g = false;

    public Bracket(Text text, int i10, Bracket bracket, Delimiter delimiter, boolean z9) {
        this.f14448a = text;
        this.f14449b = i10;
        this.f14450c = z9;
        this.f14451d = bracket;
        this.f14452e = delimiter;
    }

    /* JADX INFO: renamed from: a */
    public static Bracket m15896a(Text text, int i10, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i10, bracket, delimiter, true);
    }

    /* JADX INFO: renamed from: b */
    public static Bracket m15897b(Text text, int i10, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i10, bracket, delimiter, false);
    }
}
