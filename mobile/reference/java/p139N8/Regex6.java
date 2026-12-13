package p139N8;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'IGNORE_CASE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: N8.m, reason: use source file name */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"LN8/m;", "", "LN8/f;", "", "value", "mask", "<init>", "(Ljava/lang/String;III)V", "I", "getValue", "()I", "getMask", "IGNORE_CASE", "MULTILINE", "LITERAL", "UNIX_LINES", "COMMENTS", "DOT_MATCHES_ALL", "CANON_EQ", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Regex6 implements Regex {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Regex6[] $VALUES;
    public static final Regex6 CANON_EQ;
    public static final Regex6 COMMENTS;
    public static final Regex6 DOT_MATCHES_ALL;
    public static final Regex6 IGNORE_CASE;
    public static final Regex6 LITERAL;
    public static final Regex6 MULTILINE;
    public static final Regex6 UNIX_LINES;
    private final int mask;
    private final int value;

    private static final /* synthetic */ Regex6[] $values() {
        return new Regex6[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    static {
        int i10 = 2;
        IGNORE_CASE = new Regex6("IGNORE_CASE", 0, i10, 0, 2, null);
        int i11 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i12 = 0;
        MULTILINE = new Regex6("MULTILINE", 1, 8, i12, i11, defaultConstructorMarker);
        int i13 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        int i14 = 0;
        LITERAL = new Regex6("LITERAL", i10, 16, i14, i13, defaultConstructorMarker2);
        UNIX_LINES = new Regex6("UNIX_LINES", 3, 1, i12, i11, defaultConstructorMarker);
        COMMENTS = new Regex6("COMMENTS", 4, 4, i14, i13, defaultConstructorMarker2);
        DOT_MATCHES_ALL = new Regex6("DOT_MATCHES_ALL", 5, 32, i12, i11, defaultConstructorMarker);
        CANON_EQ = new Regex6("CANON_EQ", 6, 128, i14, i13, defaultConstructorMarker2);
        Regex6[] regex6Arr$values = $values();
        $VALUES = regex6Arr$values;
        $ENTRIES = EnumEntries2.m35125a(regex6Arr$values);
    }

    private Regex6(String str, int i10, int i11, int i12) {
        super(str, i10);
        this.value = i11;
        this.mask = i12;
    }

    public static EnumEntries<Regex6> getEntries() {
        return $ENTRIES;
    }

    public static Regex6 valueOf(String str) {
        return (Regex6) Enum.valueOf(Regex6.class, str);
    }

    public static Regex6[] values() {
        return (Regex6[]) $VALUES.clone();
    }

    public int getMask() {
        return this.mask;
    }

    @Override // p139N8.Regex
    public int getValue() {
        return this.value;
    }

    public /* synthetic */ Regex6(String str, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i13 & 2) != 0 ? i11 : i12);
    }
}
