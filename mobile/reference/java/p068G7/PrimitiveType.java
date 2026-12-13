package p068G7;

import java.util.Set;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p334f7.Sets2;
import p368i8.FqName;
import p368i8.Name2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 G7.i, still in use, count: 1, list:
  (r4v0 G7.i) from 0x0074: FILLED_NEW_ARRAY (r4v0 G7.i), (r5v0 G7.i), (r6v0 G7.i), (r7v0 G7.i), (r8v0 G7.i), (r9v0 G7.i), (r10v0 G7.i) A[WRAPPED] (LINE:117) elemType: G7.i
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: G7.i, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PrimitiveType {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    private final Lazy5 arrayTypeFqName$delegate;
    private final Name2 arrayTypeName;
    private final Lazy5 typeFqName$delegate;
    private final Name2 typeName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    public static final a Companion = new a(null);
    public static final Set<PrimitiveType> NUMBER_TYPES = Sets2.m28326i(new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double"));

    /* JADX INFO: renamed from: G7.i$a */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G7.i$b */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class b extends Lambda implements InterfaceC10177a<FqName> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            FqName fqNameM29866c = StandardNames.f2752y.m29866c(PrimitiveType.this.getArrayTypeName());
            Intrinsics3.m34266f(fqNameM29866c, "child(...)");
            return fqNameM29866c;
        }
    }

    /* JADX INFO: renamed from: G7.i$c */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class c extends Lambda implements InterfaceC10177a<FqName> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            FqName fqNameM29866c = StandardNames.f2752y.m29866c(PrimitiveType.this.getTypeName());
            Intrinsics3.m34266f(fqNameM29866c, "child(...)");
            return fqNameM29866c;
        }
    }

    static {
    }

    private PrimitiveType(String str) {
        super(str, i);
        Name2 name2M29897j = Name2.m29897j(str);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        this.typeName = name2M29897j;
        Name2 name2M29897j2 = Name2.m29897j(str + "Array");
        Intrinsics3.m34266f(name2M29897j2, "identifier(...)");
        this.arrayTypeName = name2M29897j2;
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this.typeFqName$delegate = LazyJVM.m27661a(lazy7, new c());
        this.arrayTypeFqName$delegate = LazyJVM.m27661a(lazy7, new b());
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) $VALUES.clone();
    }

    public final FqName getArrayTypeFqName() {
        return (FqName) this.arrayTypeFqName$delegate.getValue();
    }

    public final Name2 getArrayTypeName() {
        return this.arrayTypeName;
    }

    public final FqName getTypeFqName() {
        return (FqName) this.typeFqName$delegate.getValue();
    }

    public final Name2 getTypeName() {
        return this.typeName;
    }
}
