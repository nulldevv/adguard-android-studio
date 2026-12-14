package S7;

/** JavaTypeEnhancementState.kt */
public final class x$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final S7.x$a e;

    static {
        S7.x$a item = new S7.x$a();
        e = item;
    }

    public x$a() {
        super(1);
    }

    public final S7.G b(i8.c p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return S7.v.d(p0);
    }

    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    public final A7.e getOwner() {
        Class type = S7.v.class;
        return kotlin.jvm.internal.H.d(type, "compiler.common.jvm");
    }

    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        S7.G item2 = this.b(item);
        return item2;
    }
}
