package p188S7;

import ch.qos.logback.core.CoreConstants;
import p008A7.KDeclarationContainer;
import p368i8.FqName;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S7.x, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeEnhancementState {

    /* JADX INFO: renamed from: d */
    public static final b f9533d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final JavaTypeEnhancementState f9534e = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettings3.m11006b(null, 1, null), a.f9538e);

    /* JADX INFO: renamed from: a */
    public final Jsr305Settings f9535a;

    /* JADX INFO: renamed from: b */
    public final Function1<FqName, ReportLevel> f9536b;

    /* JADX INFO: renamed from: c */
    public final boolean f9537c;

    /* JADX INFO: renamed from: S7.x$a */
    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<FqName, ReportLevel> {

        /* JADX INFO: renamed from: e */
        public static final a f9538e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ReportLevel invoke(FqName p10) {
            Intrinsics3.m34267g(p10, "p0");
            return JavaNullabilityAnnotationSettings3.m11008d(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34218d(JavaNullabilityAnnotationSettings3.class, "compiler.common.jvm");
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }
    }

    /* JADX INFO: renamed from: S7.x$b */
    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeEnhancementState m11023a() {
            return JavaTypeEnhancementState.f9534e;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeEnhancementState(Jsr305Settings jsr305, Function1<? super FqName, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics3.m34267g(jsr305, "jsr305");
        Intrinsics3.m34267g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f9535a = jsr305;
        this.f9536b = getReportLevelForAnnotation;
        this.f9537c = jsr305.m11029d() || getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettings3.m11009e()) == ReportLevel.IGNORE;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11019b() {
        return this.f9537c;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<FqName, ReportLevel> m11020c() {
        return this.f9536b;
    }

    /* JADX INFO: renamed from: d */
    public final Jsr305Settings m11021d() {
        return this.f9535a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f9535a + ", getReportLevelForAnnotation=" + this.f9536b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
