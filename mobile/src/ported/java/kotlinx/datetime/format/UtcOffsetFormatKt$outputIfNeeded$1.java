package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$outputIfNeeded$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlin.jvm.functions.Function1 $format;

    public UtcOffsetFormatKt$outputIfNeeded$1(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.$format = function1;
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder dateTimeFormatBuilder = (kotlinx.datetime.format.DateTimeFormatBuilder) object;
        this.invoke(dateTimeFormatBuilder);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder dateTimeFormatBuilder) {
        kotlin.jvm.internal.p.g((Object) dateTimeFormatBuilder, "$this$optional");
        kotlin.jvm.functions.Function1 function1 = this.$format;
        function1.invoke((Object) dateTimeFormatBuilder);
    }
}
