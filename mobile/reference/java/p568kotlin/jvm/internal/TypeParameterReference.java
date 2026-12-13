package p568kotlin.jvm.internal;

import p008A7.KTypeParameter;
import p008A7.KVariance;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.jvm.internal.N, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterReference.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m34209d2 = {"Lkotlin/jvm/internal/N;", "LA7/o;", "e", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TypeParameterReference implements KTypeParameter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: kotlin.jvm.internal.N$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TypeParameterReference.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lkotlin/jvm/internal/N$a;", "", "<init>", "()V", "LA7/o;", "typeParameter", "", "a", "(LA7/o;)Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: kotlin.jvm.internal.N$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeParameterReference.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11607a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f36713a;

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
                f36713a = iArr;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m34248a(KTypeParameter typeParameter) {
            Intrinsics3.m34267g(typeParameter, "typeParameter");
            StringBuilder sb = new StringBuilder();
            int i10 = C11607a.f36713a[typeParameter.mo230n().ordinal()];
            if (i10 == 2) {
                sb.append("in ");
            } else if (i10 == 3) {
                sb.append("out ");
            }
            sb.append(typeParameter.getName());
            String string = sb.toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
