package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/format/UtcOffsetSecondOfMinuteDirective;", "Lkotlinx/datetime/internal/format/UnsignedIntFieldFormatDirective;", "Lkotlinx/datetime/format/UtcOffsetFieldContainer;", "padding", "Lkotlinx/datetime/format/Padding;", "(Lkotlinx/datetime/format/Padding;)V", "builderRepresentation", "", "getBuilderRepresentation", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class UtcOffsetSecondOfMinuteDirective extends UnsignedIntFieldFormatDirective<UtcOffsetFieldContainer> {
    private final DateTimeFormat5 padding;

    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DateTimeFormat5.values().length];
            try {
                iArr[DateTimeFormat5.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtcOffsetSecondOfMinuteDirective(DateTimeFormat5 padding) {
        super(OffsetFields.INSTANCE.getSecondsOfMinute(), padding == DateTimeFormat5.ZERO ? 2 : 1, padding == DateTimeFormat5.SPACE ? 2 : null);
        Intrinsics3.m34267g(padding, "padding");
        this.padding = padding;
    }

    public boolean equals(Object other) {
        return (other instanceof UtcOffsetSecondOfMinuteDirective) && this.padding == ((UtcOffsetSecondOfMinuteDirective) other).padding;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public String getBuilderRepresentation() {
        if (WhenMappings.$EnumSwitchMapping$0[this.padding.ordinal()] == 1) {
            return "offsetSecondsOfMinute()";
        }
        return "offsetSecondsOfMinute(" + DateTimeFormat3.toKotlinCode(this.padding) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public int hashCode() {
        return this.padding.hashCode();
    }
}
