package p133O6;

import java.util.Set;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p386n6.Sets2;
import p417q7.FqName;
import p417q7.Name2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 O6.i, still in use, count: 1, list:
  (r4v0 O6.i) from 0x0074: FILLED_NEW_ARRAY (r4v0 O6.i), (r5v0 O6.i), (r6v0 O6.i), (r7v0 O6.i), (r8v0 O6.i), (r9v0 O6.i), (r10v0 O6.i) A[WRAPPED] (LINE:117) elemType: O6.i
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
/* JADX INFO: renamed from: O6.i, reason: use source file name */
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
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    public static final a Companion = new a(null);
    public static final Set<PrimitiveType> NUMBER_TYPES = Sets2.m22034i(new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double"));

    /* JADX INFO: renamed from: O6.i$a */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: O6.i$b */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class b extends Lambda implements InterfaceC0107a<FqName> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            FqName fqNameM23563c = StandardNames.f4086y.m23563c(PrimitiveType.this.getArrayTypeName());
            Intrinsics.m19858e(fqNameM23563c, "child(...)");
            return fqNameM23563c;
        }
    }

    /* JADX INFO: renamed from: O6.i$c */
    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class c extends Lambda implements InterfaceC0107a<FqName> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            FqName fqNameM23563c = StandardNames.f4086y.m23563c(PrimitiveType.this.getTypeName());
            Intrinsics.m19858e(fqNameM23563c, "child(...)");
            return fqNameM23563c;
        }
    }

    static {
    }

    private PrimitiveType(String str) {
        super(str, i);
        Name2 name2M23594j = Name2.m23594j(str);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        this.typeName = name2M23594j;
        Name2 name2M23594j2 = Name2.m23594j(str + "Array");
        Intrinsics.m19858e(name2M23594j2, "identifier(...)");
        this.arrayTypeName = name2M23594j2;
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this.typeFqName$delegate = LazyJVM.m21606b(lazy7, new c());
        this.arrayTypeFqName$delegate = LazyJVM.m21606b(lazy7, new b());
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
