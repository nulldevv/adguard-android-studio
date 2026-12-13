package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective;
import p376m6.Tuples3;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m19802d2 = {"Lkotlinx/datetime/format/AmPmMarkerDirective;", "Lkotlinx/datetime/internal/format/NamedEnumIntFieldFormatDirective;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/format/AmPmMarker;", "amString", "", "pmString", "(Ljava/lang/String;Ljava/lang/String;)V", "builderRepresentation", "getBuilderRepresentation", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
final class AmPmMarkerDirective extends NamedEnumIntFieldFormatDirective<TimeFieldContainer, AmPmMarker> {
    private final String amString;
    private final String pmString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmPmMarkerDirective(String amString, String pmString) {
        super(TimeFields.INSTANCE.getAmPm(), Maps2.m21989k(Tuples3.m21624a(AmPmMarker.AM, amString), Tuples3.m21624a(AmPmMarker.PM, pmString)), "AM/PM marker");
        Intrinsics.m19859f(amString, "amString");
        Intrinsics.m19859f(pmString, "pmString");
        this.amString = amString;
        this.pmString = pmString;
    }

    public boolean equals(Object other) {
        if (other instanceof AmPmMarkerDirective) {
            AmPmMarkerDirective amPmMarkerDirective = (AmPmMarkerDirective) other;
            if (Intrinsics.m19854a(this.amString, amPmMarkerDirective.amString) && Intrinsics.m19854a(this.pmString, amPmMarkerDirective.pmString)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public String getBuilderRepresentation() {
        return "amPmMarker(" + this.amString + ", " + this.pmString + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public int hashCode() {
        return (this.amString.hashCode() * 31) + this.pmString.hashCode();
    }
}
