package p143P7;

import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.g */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1183g {

    /* JADX INFO: renamed from: a */
    public final boolean f4484a;

    /* JADX INFO: renamed from: P7.g$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC1183g {

        /* JADX INFO: renamed from: b */
        public static final a f4485b = new a();

        public a() {
            super(false, null);
        }
    }

    /* JADX INFO: renamed from: P7.g$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC1183g {

        /* JADX INFO: renamed from: b */
        public final String f4486b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String error) {
            super(false, null);
            Intrinsics.m19859f(error, "error");
            this.f4486b = error;
        }
    }

    /* JADX INFO: renamed from: P7.g$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC1183g {

        /* JADX INFO: renamed from: b */
        public static final c f4487b = new c();

        public c() {
            super(true, null);
        }
    }

    public /* synthetic */ AbstractC1183g(boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5273a() {
        return this.f4484a;
    }

    public AbstractC1183g(boolean z9) {
        this.f4484a = z9;
    }
}
