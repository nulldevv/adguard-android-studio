package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a@\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a]\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u000f\u001a]\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0001\"\u0004\b\u0000\u0010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\u0010\u0014\u001aI\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018*\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u00072\u0006\u0010\u0019\u001a\u0002H\u00172\u0006\u0010\u001a\u001a\u0002H\u00182\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"ReducedIntParser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "Output", "digits", "", "base", "setter", "Lkotlinx/datetime/internal/format/parser/AssignableField;", Action.NAME_ATTRIBUTE, "", "SignedIntParser", "minDigits", "maxDigits", "spacePadding", "plusOnExceedsWidth", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "spaceAndZeroPaddedUnsignedInt", "Target", "withMinus", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "setWithoutReassigning", "Lkotlinx/datetime/internal/format/parser/ParseResult;", "Object", "Type", "receiver", "value", "position", "nextIndex", "(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;II)Ljava/lang/Object;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class ParserOperationKt {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1 */
    /* JADX INFO: compiled from: ParserOperation.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "Object", "Type", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C93841 extends Lambda implements InterfaceC10177a<String> {
        final /* synthetic */ Type $conflictingValue;
        final /* synthetic */ AssignableField<Object, Type> $this_setWithoutReassigning;
        final /* synthetic */ Type $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C93841(Type type, Type type2, AssignableField<? super Object, Type> assignableField) {
            super(0);
            this.$conflictingValue = type;
            this.$value = type2;
            this.$this_setWithoutReassigning = assignableField;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Attempting to assign conflicting values '" + this.$conflictingValue + "' and '" + this.$value + "' to field '" + this.$this_setWithoutReassigning.getName() + CoreConstants.SINGLE_QUOTE_CHAR;
        }
    }

    public static final <Output> ParserStructure<Output> ReducedIntParser(int i10, int i11, AssignableField<? super Output, Integer> setter, String name) {
        Intrinsics3.m34267g(setter, "setter");
        Intrinsics3.m34267g(name, "name");
        return new ParserStructure<>(Collections4.m28624m(), Collections4.m28627p(new ParserStructure(CollectionsJVM.m28616e(new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer6(i10, setter, name, i11)))), Collections4.m28624m()), new ParserStructure(Collections4.m28627p(new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer7(null, null, setter, name, false)))), Collections4.m28624m()), new ParserStructure(Collections4.m28627p(new PlainStringParserOperation("-"), new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer7(null, null, setter, name, true)))), Collections4.m28624m())));
    }

    public static final <Output> ParserStructure<Output> SignedIntParser(Integer num, Integer num2, Integer num3, AssignableField<? super Output, Integer> setter, String name, Integer num4) {
        Intrinsics3.m34267g(setter, "setter");
        Intrinsics3.m34267g(name, "name");
        List listM28630s = Collections4.m28630s(spaceAndZeroPaddedUnsignedInt(num, num2, num3, setter, name, true));
        if (num4 != null) {
            listM28630s.add(spaceAndZeroPaddedUnsignedInt$default(num, num4, num3, setter, name, false, 32, null));
            listM28630s.add(new ParserStructure(Collections4.m28627p(new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer7(Integer.valueOf(num4.intValue() + 1), num2, setter, name, false)))), Collections4.m28624m()));
        } else {
            listM28630s.add(spaceAndZeroPaddedUnsignedInt$default(num, num2, num3, setter, name, false, 32, null));
        }
        return new ParserStructure<>(Collections4.m28624m(), listM28630s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <Object, Type> Object setWithoutReassigning(AssignableField<? super Object, Type> assignableField, Object object, Type type, int i10, int i11) {
        Type typeTrySetWithoutReassigning = assignableField.trySetWithoutReassigning(object, type);
        return typeTrySetWithoutReassigning == null ? ParseResult.INSTANCE.m41047OkQi1bsqg(i11) : ParseResult.INSTANCE.m41046ErrorRg3Co2E(i10, new C93841(typeTrySetWithoutReassigning, type, assignableField));
    }

    public static final <Target> ParserStructure<Target> spaceAndZeroPaddedUnsignedInt(Integer num, Integer num2, Integer num3, AssignableField<? super Target, Integer> setter, String name, boolean z9) {
        int iIntValue;
        Intrinsics3.m34267g(setter, "setter");
        Intrinsics3.m34267g(name, "name");
        int iIntValue2 = (num != null ? num.intValue() : 1) + (z9 ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z9) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue2, iIntValue);
        }
        ParserStructure<Target> parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths = spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue2, iIntValue2);
        while (iIntValue2 < iMin) {
            iIntValue2++;
            parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths = new ParserStructure<>(Collections4.m28624m(), Collections4.m28627p(spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue2, iIntValue2), ParserKt.concat(Collections4.m28627p(new ParserStructure(CollectionsJVM.m28616e(new PlainStringParserOperation(" ")), Collections4.m28624m()), parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths))));
        }
        if (iIntValue3 > iIntValue) {
            return ParserKt.concat(Collections4.m28627p(new ParserStructure(CollectionsJVM.m28616e(new PlainStringParserOperation(StringsJVM.m8978A(" ", iIntValue3 - iIntValue))), Collections4.m28624m()), parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths));
        }
        return iIntValue3 == iIntValue ? parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths : new ParserStructure<>(Collections4.m28624m(), Collections4.m28627p(spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue3 + 1, iIntValue), parserStructureSpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths));
    }

    public static /* synthetic */ ParserStructure spaceAndZeroPaddedUnsignedInt$default(Integer num, Integer num2, Integer num3, AssignableField assignableField, String str, boolean z9, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z9 = false;
        }
        return spaceAndZeroPaddedUnsignedInt(num, num2, num3, assignableField, str, z9);
    }

    private static final <Target> ParserStructure<Target> spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(boolean z9, AssignableField<? super Target, Integer> assignableField, String str, int i10, int i11) {
        if (i11 < (z9 ? 1 : 0) + 1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        List listM28614c = CollectionsJVM.m28614c();
        if (z9) {
            listM28614c.add(new PlainStringParserOperation("-"));
        }
        listM28614c.add(new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer7(Integer.valueOf(i10 - (z9 ? 1 : 0)), Integer.valueOf(i11 - (z9 ? 1 : 0)), assignableField, str, z9))));
        return new ParserStructure<>(CollectionsJVM.m28612a(listM28614c), Collections4.m28624m());
    }
}
