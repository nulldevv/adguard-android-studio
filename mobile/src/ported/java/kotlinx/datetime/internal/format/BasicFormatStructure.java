package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
public final class BasicFormatStructure implements kotlinx.datetime.internal.format.NonConcatenatedFormatStructure {
    private final kotlinx.datetime.internal.format.FieldFormatDirective directive;

    public BasicFormatStructure(kotlinx.datetime.internal.format.FieldFormatDirective directive) {
        kotlin.jvm.internal.p.g((Object) directive, "directive");
        this.directive = directive;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof kotlinx.datetime.internal.format.BasicFormatStructure;
        if (!flag) {
            return false;
        }
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective = this.directive;
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = (kotlinx.datetime.internal.format.BasicFormatStructure) object;
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective2 = basicFormatStructure.directive;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) fieldFormatDirective, (Object) fieldFormatDirective2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective = this.directive;
        return fieldFormatDirective.formatter();
    }

    public final kotlinx.datetime.internal.format.FieldFormatDirective getDirective() {
        return this.directive;
    }

    public int hashCode() {
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective = this.directive;
        return fieldFormatDirective.hashCode();
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective = this.directive;
        return fieldFormatDirective.parser();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BasicFormatStructure(");
        kotlinx.datetime.internal.format.FieldFormatDirective fieldFormatDirective = this.directive;
        stringBuilder.append((Object) fieldFormatDirective);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
