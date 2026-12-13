package p079H8;

import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.g */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0794g {

    /* JADX INFO: renamed from: a */
    public final boolean f3286a;

    /* JADX INFO: renamed from: H8.g$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC0794g {

        /* JADX INFO: renamed from: b */
        public static final a f3287b = new a();

        public a() {
            super(false, null);
        }
    }

    /* JADX INFO: renamed from: H8.g$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC0794g {

        /* JADX INFO: renamed from: b */
        public final String f3288b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String error) {
            super(false, null);
            Intrinsics3.m34267g(error, "error");
            this.f3288b = error;
        }
    }

    /* JADX INFO: renamed from: H8.g$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC0794g {

        /* JADX INFO: renamed from: b */
        public static final c f3289b = new c();

        public c() {
            super(true, null);
        }
    }

    public /* synthetic */ AbstractC0794g(boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4476a() {
        return this.f3286a;
    }

    public AbstractC0794g(boolean z9) {
        this.f3286a = z9;
    }
}
