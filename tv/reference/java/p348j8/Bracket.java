package p348j8;

import p378m8.Text;

/* JADX INFO: renamed from: j8.e, reason: use source file name */
/* JADX INFO: compiled from: Bracket.java */
/* JADX INFO: loaded from: classes3.dex */
public class Bracket {

    /* JADX INFO: renamed from: a */
    public final Text f16413a;

    /* JADX INFO: renamed from: b */
    public final int f16414b;

    /* JADX INFO: renamed from: c */
    public final boolean f16415c;

    /* JADX INFO: renamed from: d */
    public final Bracket f16416d;

    /* JADX INFO: renamed from: e */
    public final Delimiter f16417e;

    /* JADX INFO: renamed from: f */
    public boolean f16418f = true;

    /* JADX INFO: renamed from: g */
    public boolean f16419g = false;

    public Bracket(Text text, int i9, Bracket bracket, Delimiter delimiter, boolean z9) {
        this.f16413a = text;
        this.f16414b = i9;
        this.f16415c = z9;
        this.f16416d = bracket;
        this.f16417e = delimiter;
    }

    /* JADX INFO: renamed from: a */
    public static Bracket m19053a(Text text, int i9, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i9, bracket, delimiter, true);
    }

    /* JADX INFO: renamed from: b */
    public static Bracket m19054b(Text text, int i9, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i9, bracket, delimiter, false);
    }
}
