package p522kotlin.jvm.internal;

import p079I6.KTypeParameter;
import p079I6.KVariance;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.jvm.internal.M, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterReference.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m19802d2 = {"Lkotlin/jvm/internal/M;", "LI6/o;", "e", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TypeParameterReference implements KTypeParameter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: kotlin.jvm.internal.M$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TypeParameterReference.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lkotlin/jvm/internal/M$a;", "", "<init>", "()V", "LI6/o;", "typeParameter", "", "a", "(LI6/o;)Ljava/lang/String;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: kotlin.jvm.internal.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeParameterReference.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7817a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16751a;

            static {
                int[] iArr = new int[KVariance.values().length];
                try {
                    iArr[KVariance.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[KVariance.IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[KVariance.OUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16751a = iArr;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m19841a(KTypeParameter typeParameter) {
            Intrinsics.m19859f(typeParameter, "typeParameter");
            StringBuilder sb = new StringBuilder();
            int i9 = C7817a.f16751a[typeParameter.mo2462m().ordinal()];
            if (i9 == 2) {
                sb.append("in ");
            } else if (i9 == 3) {
                sb.append("out ");
            }
            sb.append(typeParameter.getName());
            String string = sb.toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
