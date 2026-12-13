package p242a7;

import ch.qos.logback.core.CoreConstants;
import p079I6.KDeclarationContainer;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: a7.x, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeEnhancementState {

    /* JADX INFO: renamed from: d */
    public static final b f7097d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final JavaTypeEnhancementState f7098e = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettings3.m8877b(null, 1, null), a.f7102e);

    /* JADX INFO: renamed from: a */
    public final Jsr305Settings f7099a;

    /* JADX INFO: renamed from: b */
    public final Function1<FqName, ReportLevel> f7100b;

    /* JADX INFO: renamed from: c */
    public final boolean f7101c;

    /* JADX INFO: renamed from: a7.x$a */
    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<FqName, ReportLevel> {

        /* JADX INFO: renamed from: e */
        public static final a f7102e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19811d(JavaNullabilityAnnotationSettings3.class, "compiler.common.jvm");
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ReportLevel invoke(FqName p9) {
            Intrinsics.m19859f(p9, "p0");
            return JavaNullabilityAnnotationSettings3.m8879d(p9);
        }
    }

    /* JADX INFO: renamed from: a7.x$b */
    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeEnhancementState m8894a() {
            return JavaTypeEnhancementState.f7098e;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeEnhancementState(Jsr305Settings jsr305, Function1<? super FqName, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics.m19859f(jsr305, "jsr305");
        Intrinsics.m19859f(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f7099a = jsr305;
        this.f7100b = getReportLevelForAnnotation;
        this.f7101c = jsr305.m8900d() || getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettings3.m8880e()) == ReportLevel.IGNORE;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8890b() {
        return this.f7101c;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<FqName, ReportLevel> m8891c() {
        return this.f7100b;
    }

    /* JADX INFO: renamed from: d */
    public final Jsr305Settings m8892d() {
        return this.f7099a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f7099a + ", getReportLevelForAnnotation=" + this.f7100b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
