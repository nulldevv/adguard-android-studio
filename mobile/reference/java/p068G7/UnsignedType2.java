package p068G7;

import p368i8.ClassId;
import p368i8.Name2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UBYTE' uses external variables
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
/* JADX INFO: renamed from: G7.n, reason: use source file name */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedType2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnsignedType2[] $VALUES;
    public static final UnsignedType2 UBYTE;
    public static final UnsignedType2 UINT;
    public static final UnsignedType2 ULONG;
    public static final UnsignedType2 USHORT;
    private final ClassId arrayClassId;
    private final ClassId classId;
    private final Name2 typeName;

    private static final /* synthetic */ UnsignedType2[] $values() {
        return new UnsignedType2[]{UBYTE, USHORT, UINT, ULONG};
    }

    static {
        ClassId classIdM29851e = ClassId.m29851e("kotlin/UByte");
        Intrinsics3.m34266f(classIdM29851e, "fromString(...)");
        UBYTE = new UnsignedType2("UBYTE", 0, classIdM29851e);
        ClassId classIdM29851e2 = ClassId.m29851e("kotlin/UShort");
        Intrinsics3.m34266f(classIdM29851e2, "fromString(...)");
        USHORT = new UnsignedType2("USHORT", 1, classIdM29851e2);
        ClassId classIdM29851e3 = ClassId.m29851e("kotlin/UInt");
        Intrinsics3.m34266f(classIdM29851e3, "fromString(...)");
        UINT = new UnsignedType2("UINT", 2, classIdM29851e3);
        ClassId classIdM29851e4 = ClassId.m29851e("kotlin/ULong");
        Intrinsics3.m34266f(classIdM29851e4, "fromString(...)");
        ULONG = new UnsignedType2("ULONG", 3, classIdM29851e4);
        UnsignedType2[] unsignedType2Arr$values = $values();
        $VALUES = unsignedType2Arr$values;
        $ENTRIES = EnumEntries2.m35125a(unsignedType2Arr$values);
    }

    private UnsignedType2(String str, int i10, ClassId classId) {
        super(str, i10);
        this.classId = classId;
        Name2 name2M29860j = classId.m29860j();
        Intrinsics3.m34266f(name2M29860j, "getShortClassName(...)");
        this.typeName = name2M29860j;
        this.arrayClassId = new ClassId(classId.m29858h(), Name2.m29897j(name2M29860j.m29900d() + "Array"));
    }

    public static UnsignedType2 valueOf(String str) {
        return (UnsignedType2) Enum.valueOf(UnsignedType2.class, str);
    }

    public static UnsignedType2[] values() {
        return (UnsignedType2[]) $VALUES.clone();
    }

    public final ClassId getArrayClassId() {
        return this.arrayClassId;
    }

    public final ClassId getClassId() {
        return this.classId;
    }

    public final Name2 getTypeName() {
        return this.typeName;
    }
}
