package p019B8;

import p412m8.OverridingUtil;

/* JADX INFO: renamed from: B8.l, reason: use source file name */
/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface NewKotlinTypeChecker extends KotlinTypeChecker {

    /* JADX INFO: renamed from: b */
    public static final a f580b = a.f581a;

    /* JADX INFO: renamed from: B8.l$a */
    /* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f581a = new a();

        /* JADX INFO: renamed from: b */
        public static final NewKotlinTypeChecker2 f582b = new NewKotlinTypeChecker2(KotlinTypeRefiner.a.f562a, null, 2, 0 == true ? 1 : 0);

        /* JADX INFO: renamed from: a */
        public final NewKotlinTypeChecker2 m891a() {
            return f582b;
        }
    }

    /* JADX INFO: renamed from: a */
    OverridingUtil mo889a();

    /* JADX INFO: renamed from: d */
    KotlinTypeRefiner mo890d();
}
