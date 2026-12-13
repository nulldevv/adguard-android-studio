package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p016B6.InterfaceC0107a;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a@\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a]\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u000f\u001a]\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0001\"\u0004\b\u0000\u0010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\u0010\u0014\u001aI\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018*\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u00072\u0006\u0010\u0019\u001a\u0002H\u00172\u0006\u0010\u001a\u001a\u0002H\u00182\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, m19802d2 = {"ReducedIntParser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "Output", "digits", "", "base", "setter", "Lkotlinx/datetime/internal/format/parser/AssignableField;", Action.NAME_ATTRIBUTE, "", "SignedIntParser", "minDigits", "maxDigits", "spacePadding", "plusOnExceedsWidth", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "spaceAndZeroPaddedUnsignedInt", "Target", "withMinus", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)Lkotlinx/datetime/internal/format/parser/ParserStructure;", "setWithoutReassigning", "Lkotlinx/datetime/internal/format/parser/ParseResult;", "Object", "Type", "receiver", "value", "position", "nextIndex", "(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;II)Ljava/lang/Object;", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class ParserOperationKt {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1 */
    /* JADX INFO: compiled from: ParserOperation.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "Object", "Type", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C64851 extends Lambda implements InterfaceC0107a<String> {
        final /* synthetic */ Type $conflictingValue;
        final /* synthetic */ AssignableField<Object, Type> $this_setWithoutReassigning;
        final /* synthetic */ Type $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C64851(Type type, Type type2, AssignableField<? super Object, Type> assignableField) {
            super(0);
            this.$conflictingValue = type;
            this.$value = type2;
            this.$this_setWithoutReassigning = assignableField;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Attempting to assign conflicting values '" + this.$conflictingValue + "' and '" + this.$value + "' to field '" + this.$this_setWithoutReassigning.getName() + CoreConstants.SINGLE_QUOTE_CHAR;
        }
    }

    public static final <Output> Parser7<Output> ReducedIntParser(int i9, int i10, AssignableField<? super Output, Integer> setter, String name) {
        Intrinsics.m19859f(setter, "setter");
        Intrinsics.m19859f(name, "name");
        return new Parser7<>(Collections5.m22325m(), Collections5.m22328p(new Parser7(CollectionsJVM.m22317e(new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer6(i9, setter, name, i10)))), Collections5.m22325m()), new Parser7(Collections5.m22328p(new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer7(null, null, setter, name, false)))), Collections5.m22325m()), new Parser7(Collections5.m22328p(new PlainStringParserOperation("-"), new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer7(null, null, setter, name, true)))), Collections5.m22325m())));
    }

    public static final <Output> Parser7<Output> SignedIntParser(Integer num, Integer num2, Integer num3, AssignableField<? super Output, Integer> setter, String name, Integer num4) {
        Intrinsics.m19859f(setter, "setter");
        Intrinsics.m19859f(name, "name");
        List listM22331s = Collections5.m22331s(spaceAndZeroPaddedUnsignedInt(num, num2, num3, setter, name, true));
        if (num4 != null) {
            listM22331s.add(spaceAndZeroPaddedUnsignedInt$default(num, num4, num3, setter, name, false, 32, null));
            listM22331s.add(new Parser7(Collections5.m22328p(new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer7(Integer.valueOf(num4.intValue() + 1), num2, setter, name, false)))), Collections5.m22325m()));
        } else {
            listM22331s.add(spaceAndZeroPaddedUnsignedInt$default(num, num2, num3, setter, name, false, 32, null));
        }
        return new Parser7<>(Collections5.m22325m(), listM22331s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <Object, Type> Object setWithoutReassigning(AssignableField<? super Object, Type> assignableField, Object object, Type type, int i9, int i10) {
        Type typeTrySetWithoutReassigning = assignableField.trySetWithoutReassigning(object, type);
        return typeTrySetWithoutReassigning == null ? ParseResult.INSTANCE.m26572OkQi1bsqg(i10) : ParseResult.INSTANCE.m26571ErrorRg3Co2E(i9, new C64851(typeTrySetWithoutReassigning, type, assignableField));
    }

    public static final <Target> Parser7<Target> spaceAndZeroPaddedUnsignedInt(Integer num, Integer num2, Integer num3, AssignableField<? super Target, Integer> setter, String name, boolean z9) {
        int iIntValue;
        Intrinsics.m19859f(setter, "setter");
        Intrinsics.m19859f(name, "name");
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
        Parser7<Target> parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths = spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue2, iIntValue2);
        while (iIntValue2 < iMin) {
            iIntValue2++;
            parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths = new Parser7<>(Collections5.m22325m(), Collections5.m22328p(spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue2, iIntValue2), Parser6.concat(Collections5.m22328p(new Parser7(CollectionsJVM.m22317e(new PlainStringParserOperation(" ")), Collections5.m22325m()), parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths))));
        }
        if (iIntValue3 > iIntValue) {
            return Parser6.concat(Collections5.m22328p(new Parser7(CollectionsJVM.m22317e(new PlainStringParserOperation(StringsJVM.m7124A(" ", iIntValue3 - iIntValue))), Collections5.m22325m()), parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths));
        }
        return iIntValue3 == iIntValue ? parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths : new Parser7<>(Collections5.m22325m(), Collections5.m22328p(spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(z9, setter, name, iIntValue3 + 1, iIntValue), parser7SpaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths));
    }

    public static /* synthetic */ Parser7 spaceAndZeroPaddedUnsignedInt$default(Integer num, Integer num2, Integer num3, AssignableField assignableField, String str, boolean z9, int i9, Object obj) {
        if ((i9 & 32) != 0) {
            z9 = false;
        }
        return spaceAndZeroPaddedUnsignedInt(num, num2, num3, assignableField, str, z9);
    }

    private static final <Target> Parser7<Target> spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(boolean z9, AssignableField<? super Target, Integer> assignableField, String str, int i9, int i10) {
        if (i10 < (z9 ? 1 : 0) + 1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        List listM22315c = CollectionsJVM.m22315c();
        if (z9) {
            listM22315c.add(new PlainStringParserOperation("-"));
        }
        listM22315c.add(new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer7(Integer.valueOf(i9 - (z9 ? 1 : 0)), Integer.valueOf(i10 - (z9 ? 1 : 0)), assignableField, str, z9))));
        return new Parser7<>(CollectionsJVM.m22313a(listM22315c), Collections5.m22325m());
    }
}
