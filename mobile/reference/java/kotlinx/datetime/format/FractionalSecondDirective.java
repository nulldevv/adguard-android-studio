package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/FractionalSecondDirective;", "Lkotlinx/datetime/internal/format/DecimalFractionFieldFormatDirective;", "Lkotlinx/datetime/format/TimeFieldContainer;", "minDigits", "", "maxDigits", "zerosToAdd", "", "(IILjava/util/List;)V", "builderRepresentation", "", "getBuilderRepresentation", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "Companion", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class FractionalSecondDirective extends DecimalFractionFieldFormatDirective<TimeFieldContainer> {
    private final int maxDigits;
    private final int minDigits;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Integer> NO_EXTRA_ZEROS = Collections4.m28627p(0, 0, 0, 0, 0, 0, 0, 0, 0);
    private static final List<Integer> GROUP_BY_THREE = Collections4.m28627p(2, 1, 0, 2, 1, 0, 2, 1, 0);

    /* JADX INFO: compiled from: LocalTimeFormat.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m34209d2 = {"Lkotlinx/datetime/format/FractionalSecondDirective$Companion;", "", "()V", "GROUP_BY_THREE", "", "", "getGROUP_BY_THREE", "()Ljava/util/List;", "NO_EXTRA_ZEROS", "getNO_EXTRA_ZEROS", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final List<Integer> getGROUP_BY_THREE() {
            return FractionalSecondDirective.GROUP_BY_THREE;
        }

        public final List<Integer> getNO_EXTRA_ZEROS() {
            return FractionalSecondDirective.NO_EXTRA_ZEROS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FractionalSecondDirective(int i10, int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? NO_EXTRA_ZEROS : list);
    }

    public boolean equals(Object other) {
        if (other instanceof FractionalSecondDirective) {
            FractionalSecondDirective fractionalSecondDirective = (FractionalSecondDirective) other;
            if (this.minDigits == fractionalSecondDirective.minDigits && this.maxDigits == fractionalSecondDirective.maxDigits) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public String getBuilderRepresentation() {
        int i10 = this.minDigits;
        if (i10 == 1 && this.maxDigits == 9) {
            return "secondFraction()";
        }
        if (i10 == 1) {
            return "secondFraction(maxLength = " + this.maxDigits + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        int i11 = this.maxDigits;
        if (i11 == 1) {
            return "secondFraction(minLength = " + this.minDigits + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (i11 == i10) {
            return "secondFraction" + CoreConstants.LEFT_PARENTHESIS_CHAR + this.minDigits + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        return "secondFraction" + CoreConstants.LEFT_PARENTHESIS_CHAR + this.minDigits + ", " + this.maxDigits + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public int hashCode() {
        return (this.minDigits * 31) + this.maxDigits;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FractionalSecondDirective(int i10, int i11, List<Integer> zerosToAdd) {
        super(TimeFields.INSTANCE.getFractionOfSecond(), i10, i11, zerosToAdd);
        Intrinsics3.m34267g(zerosToAdd, "zerosToAdd");
        this.minDigits = i10;
        this.maxDigits = i11;
    }
}
