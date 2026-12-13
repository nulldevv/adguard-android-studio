package kotlinx.datetime.format;

import java.util.Iterator;
import java.util.List;
import p386n6.Collections5;
import p386n6.PrimitiveIterators;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bBg\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fB\u0013\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, m19802d2 = {"Lkotlinx/datetime/format/MonthNames;", "", "january", "", "february", "march", "april", "may", "june", "july", "august", "september", "october", "november", "december", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "names", "", "(Ljava/util/List;)V", "getNames", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "toString", "Companion", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class MonthNames {
    private final List<String> names;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MonthNames ENGLISH_FULL = new MonthNames(Collections5.m22328p("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"));
    private static final MonthNames ENGLISH_ABBREVIATED = new MonthNames(Collections5.m22328p("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));

    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m19802d2 = {"Lkotlinx/datetime/format/MonthNames$Companion;", "", "()V", "ENGLISH_ABBREVIATED", "Lkotlinx/datetime/format/MonthNames;", "getENGLISH_ABBREVIATED", "()Lkotlinx/datetime/format/MonthNames;", "ENGLISH_FULL", "getENGLISH_FULL", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final MonthNames getENGLISH_ABBREVIATED() {
            return MonthNames.ENGLISH_ABBREVIATED;
        }

        public final MonthNames getENGLISH_FULL() {
            return MonthNames.ENGLISH_FULL;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.MonthNames$toString$1 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C64661 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C64661 INSTANCE = new C64661();

        public C64661() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final String invoke(String p9) {
            Intrinsics.m19859f(p9, "p0");
            return p9.toString();
        }
    }

    public MonthNames(List<String> names) {
        Intrinsics.m19859f(names, "names");
        this.names = names;
        if (names.size() != 12) {
            throw new IllegalArgumentException("Month names must contain exactly 12 elements".toString());
        }
        Iterator<Integer> it = Collections5.m22326n(names).iterator();
        while (it.hasNext()) {
            int iNextInt = ((PrimitiveIterators) it).nextInt();
            if (this.names.get(iNextInt).length() <= 0) {
                throw new IllegalArgumentException("A month name can not be empty".toString());
            }
            for (int i9 = 0; i9 < iNextInt; i9++) {
                if (!(!Intrinsics.m19854a(this.names.get(iNextInt), this.names.get(i9)))) {
                    throw new IllegalArgumentException(("Month names must be unique, but '" + this.names.get(iNextInt) + "' was repeated").toString());
                }
            }
        }
    }

    public boolean equals(Object other) {
        return (other instanceof MonthNames) && Intrinsics.m19854a(this.names, ((MonthNames) other).names);
    }

    public final List<String> getNames() {
        return this.names;
    }

    public int hashCode() {
        return this.names.hashCode();
    }

    public String toString() {
        return _Collections.m21932v0(this.names, ", ", "MonthNames(", ")", 0, null, C64661.INSTANCE, 24, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonthNames(String january, String february, String march, String april, String may, String june, String july, String august, String september, String october, String november, String december) {
        this(Collections5.m22328p(january, february, march, april, may, june, july, august, september, october, november, december));
        Intrinsics.m19859f(january, "january");
        Intrinsics.m19859f(february, "february");
        Intrinsics.m19859f(march, "march");
        Intrinsics.m19859f(april, "april");
        Intrinsics.m19859f(may, "may");
        Intrinsics.m19859f(june, "june");
        Intrinsics.m19859f(july, "july");
        Intrinsics.m19859f(august, "august");
        Intrinsics.m19859f(september, "september");
        Intrinsics.m19859f(october, "october");
        Intrinsics.m19859f(november, "november");
        Intrinsics.m19859f(december, "december");
    }
}
