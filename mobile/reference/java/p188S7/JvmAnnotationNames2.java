package p188S7;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p068G7.StandardNames;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.Sets2;
import p334f7._Sets;
import p368i8.FqName;

/* JADX INFO: renamed from: S7.C, reason: use source file name */
/* JADX INFO: compiled from: JvmAnnotationNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmAnnotationNames2 {

    /* JADX INFO: renamed from: a */
    public static final FqName f9429a;

    /* JADX INFO: renamed from: b */
    public static final FqName f9430b;

    /* JADX INFO: renamed from: c */
    public static final FqName f9431c;

    /* JADX INFO: renamed from: d */
    public static final FqName f9432d;

    /* JADX INFO: renamed from: e */
    public static final FqName f9433e;

    /* JADX INFO: renamed from: f */
    public static final FqName f9434f;

    /* JADX INFO: renamed from: g */
    public static final List<FqName> f9435g;

    /* JADX INFO: renamed from: h */
    public static final FqName f9436h;

    /* JADX INFO: renamed from: i */
    public static final FqName f9437i;

    /* JADX INFO: renamed from: j */
    public static final List<FqName> f9438j;

    /* JADX INFO: renamed from: k */
    public static final FqName f9439k;

    /* JADX INFO: renamed from: l */
    public static final FqName f9440l;

    /* JADX INFO: renamed from: m */
    public static final FqName f9441m;

    /* JADX INFO: renamed from: n */
    public static final FqName f9442n;

    /* JADX INFO: renamed from: o */
    public static final Set<FqName> f9443o;

    /* JADX INFO: renamed from: p */
    public static final Set<FqName> f9444p;

    /* JADX INFO: renamed from: q */
    public static final Set<FqName> f9445q;

    /* JADX INFO: renamed from: r */
    public static final Map<FqName, FqName> f9446r;

    static {
        FqName fqName = new FqName("org.jspecify.nullness.Nullable");
        f9429a = fqName;
        f9430b = new FqName("org.jspecify.nullness.NullnessUnspecified");
        FqName fqName2 = new FqName("org.jspecify.nullness.NullMarked");
        f9431c = fqName2;
        FqName fqName3 = new FqName("org.jspecify.annotations.Nullable");
        f9432d = fqName3;
        f9433e = new FqName("org.jspecify.annotations.NullnessUnspecified");
        FqName fqName4 = new FqName("org.jspecify.annotations.NullMarked");
        f9434f = fqName4;
        List<FqName> listM28627p = Collections4.m28627p(JvmAnnotationNames.f9418m, new FqName("androidx.annotation.Nullable"), new FqName("androidx.annotation.Nullable"), new FqName("android.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("javax.annotation.Nullable"), new FqName("javax.annotation.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("io.reactivex.rxjava3.annotations.Nullable"));
        f9435g = listM28627p;
        FqName fqName5 = new FqName("javax.annotation.Nonnull");
        f9436h = fqName5;
        f9437i = new FqName("javax.annotation.CheckForNull");
        List<FqName> listM28627p2 = Collections4.m28627p(JvmAnnotationNames.f9417l, new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("android.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("lombok.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("io.reactivex.rxjava3.annotations.NonNull"));
        f9438j = listM28627p2;
        FqName fqName6 = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        f9439k = fqName6;
        FqName fqName7 = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        f9440l = fqName7;
        FqName fqName8 = new FqName("androidx.annotation.RecentlyNullable");
        f9441m = fqName8;
        FqName fqName9 = new FqName("androidx.annotation.RecentlyNonNull");
        f9442n = fqName9;
        f9443o = _Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28330m(_Sets.m28329l(_Sets.m28330m(_Sets.m28329l(new LinkedHashSet(), listM28627p), fqName5), listM28627p2), fqName6), fqName7), fqName8), fqName9), fqName), fqName2), fqName3), fqName4);
        f9444p = Sets2.m28326i(JvmAnnotationNames.f9420o, JvmAnnotationNames.f9421p);
        f9445q = Sets2.m28326i(JvmAnnotationNames.f9419n, JvmAnnotationNames.f9422q);
        f9446r = Maps2.m28281k(Tuples3.m27680a(JvmAnnotationNames.f9409d, StandardNames.a.f2768H), Tuples3.m27680a(JvmAnnotationNames.f9411f, StandardNames.a.f2776L), Tuples3.m27680a(JvmAnnotationNames.f9413h, StandardNames.a.f2840y), Tuples3.m27680a(JvmAnnotationNames.f9414i, StandardNames.a.f2781P));
    }

    /* JADX INFO: renamed from: a */
    public static final FqName m10848a() {
        return f9442n;
    }

    /* JADX INFO: renamed from: b */
    public static final FqName m10849b() {
        return f9441m;
    }

    /* JADX INFO: renamed from: c */
    public static final FqName m10850c() {
        return f9440l;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m10851d() {
        return f9439k;
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m10852e() {
        return f9437i;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m10853f() {
        return f9436h;
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m10854g() {
        return f9432d;
    }

    /* JADX INFO: renamed from: h */
    public static final FqName m10855h() {
        return f9433e;
    }

    /* JADX INFO: renamed from: i */
    public static final FqName m10856i() {
        return f9434f;
    }

    /* JADX INFO: renamed from: j */
    public static final FqName m10857j() {
        return f9429a;
    }

    /* JADX INFO: renamed from: k */
    public static final FqName m10858k() {
        return f9430b;
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m10859l() {
        return f9431c;
    }

    /* JADX INFO: renamed from: m */
    public static final Set<FqName> m10860m() {
        return f9445q;
    }

    /* JADX INFO: renamed from: n */
    public static final List<FqName> m10861n() {
        return f9438j;
    }

    /* JADX INFO: renamed from: o */
    public static final List<FqName> m10862o() {
        return f9435g;
    }

    /* JADX INFO: renamed from: p */
    public static final Set<FqName> m10863p() {
        return f9444p;
    }
}
