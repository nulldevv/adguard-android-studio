package kotlinx.datetime.internal.format;

import java.util.Set;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.FormatterOperation5;
import kotlinx.datetime.internal.format.parser.Parser7;
import kotlinx.datetime.internal.format.parser.StringSetParserOperation;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FieldFormatDirective.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m19802d2 = {"Lkotlinx/datetime/internal/format/StringFieldFormatDirective;", "Target", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "field", "Lkotlinx/datetime/internal/format/FieldSpec;", "", "acceptedStrings", "", "(Lkotlinx/datetime/internal/format/FieldSpec;Ljava/util/Set;)V", "getField", "()Lkotlinx/datetime/internal/format/FieldSpec;", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public abstract class StringFieldFormatDirective<Target> implements FieldFormatDirective<Target> {
    private final Set<String> acceptedStrings;
    private final FieldSpec<Target, String> field;

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.StringFieldFormatDirective$formatter$1 */
    /* JADX INFO: compiled from: FieldFormatDirective.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C64831 extends FunctionReferenceImpl implements Function1<Target, String> {
        public C64831(Object obj) {
            super(1, obj, FieldSpec3.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final String invoke(Target target) {
            return (String) ((FieldSpec3) this.receiver).getterNotNull(target);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StringFieldFormatDirective(FieldSpec<? super Target, String> field, Set<String> acceptedStrings) {
        Intrinsics.m19859f(field, "field");
        Intrinsics.m19859f(acceptedStrings, "acceptedStrings");
        this.field = field;
        this.acceptedStrings = acceptedStrings;
        if (!(!acceptedStrings.isEmpty())) {
            throw new IllegalArgumentException("The set of accepted strings is empty".toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public Formatter3<Target> formatter() {
        return new FormatterOperation5(new C64831(this.field.getAccessor()));
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final FieldSpec<Target, String> getField() {
        return this.field;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public Parser7<Target> parser() {
        return new Parser7<>(CollectionsJVM.m22317e(new StringSetParserOperation(this.acceptedStrings, this.field.getAccessor(), this.field.getName())), Collections5.m22325m());
    }
}
