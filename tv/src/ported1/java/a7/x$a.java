package a7;

/** JavaTypeEnhancementState.kt */
public final class x$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final a7.x$a e;

    static {
        a7.x$a item = new a7.x$a();
        e = item;
    }

    public x$a() {
        super(1);
    }

    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    public final I6.e getOwner() {
        Class type = a7.v.class;
        return kotlin.jvm.internal.G.d(type, "compiler.common.jvm");
    }

    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        a7.G item2 = this.t(item);
        return item2;
    }

    public final a7.G t(q7.c p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return a7.v.d(p0);
    }
}
