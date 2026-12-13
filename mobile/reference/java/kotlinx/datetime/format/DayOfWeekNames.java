package kotlinx.datetime.format;

import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B?\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nB\u0013\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, m34209d2 = {"Lkotlinx/datetime/format/DayOfWeekNames;", "", "monday", "", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "names", "", "(Ljava/util/List;)V", "getNames", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "toString", "Companion", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class DayOfWeekNames {
    private final List<String> names;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DayOfWeekNames ENGLISH_FULL = new DayOfWeekNames(Collections4.m28627p("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
    private static final DayOfWeekNames ENGLISH_ABBREVIATED = new DayOfWeekNames(Collections4.m28627p("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));

    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/format/DayOfWeekNames$Companion;", "", "()V", "ENGLISH_ABBREVIATED", "Lkotlinx/datetime/format/DayOfWeekNames;", "getENGLISH_ABBREVIATED", "()Lkotlinx/datetime/format/DayOfWeekNames;", "ENGLISH_FULL", "getENGLISH_FULL", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final DayOfWeekNames getENGLISH_ABBREVIATED() {
            return DayOfWeekNames.ENGLISH_ABBREVIATED;
        }

        public final DayOfWeekNames getENGLISH_FULL() {
            return DayOfWeekNames.ENGLISH_FULL;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DayOfWeekNames$toString$1 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93581 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C93581 INSTANCE = new C93581();

        public C93581() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            return p10.toString();
        }
    }

    public DayOfWeekNames(List<String> names) {
        Intrinsics3.m34267g(names, "names");
        this.names = names;
        if (names.size() != 7) {
            throw new IllegalArgumentException("Day of week names must contain exactly 7 elements".toString());
        }
        Iterator<Integer> it = Collections4.m28625n(names).iterator();
        while (it.hasNext()) {
            int iNextInt = ((PrimitiveIterators) it).nextInt();
            if (this.names.get(iNextInt).length() <= 0) {
                throw new IllegalArgumentException("A day-of-week name can not be empty".toString());
            }
            for (int i10 = 0; i10 < iNextInt; i10++) {
                if (!(!Intrinsics3.m34262b(this.names.get(iNextInt), this.names.get(i10)))) {
                    throw new IllegalArgumentException(("Day-of-week names must be unique, but '" + this.names.get(iNextInt) + "' was repeated").toString());
                }
            }
        }
    }

    public boolean equals(Object other) {
        return (other instanceof DayOfWeekNames) && Intrinsics3.m34262b(this.names, ((DayOfWeekNames) other).names);
    }

    public final List<String> getNames() {
        return this.names;
    }

    public int hashCode() {
        return this.names.hashCode();
    }

    public String toString() {
        return _Collections.m28223u0(this.names, ", ", "DayOfWeekNames(", ")", 0, null, C93581.INSTANCE, 24, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DayOfWeekNames(String monday, String tuesday, String wednesday, String thursday, String friday, String saturday, String sunday) {
        this(Collections4.m28627p(monday, tuesday, wednesday, thursday, friday, saturday, sunday));
        Intrinsics3.m34267g(monday, "monday");
        Intrinsics3.m34267g(tuesday, "tuesday");
        Intrinsics3.m34267g(wednesday, "wednesday");
        Intrinsics3.m34267g(thursday, "thursday");
        Intrinsics3.m34267g(friday, "friday");
        Intrinsics3.m34267g(saturday, "saturday");
        Intrinsics3.m34267g(sunday, "sunday");
    }
}
