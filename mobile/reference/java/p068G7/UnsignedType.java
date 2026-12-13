package p068G7;

import p368i8.ClassId;
import p368i8.Name2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UBYTEARRAY' uses external variables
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
/* JADX INFO: renamed from: G7.m, reason: use source file name */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnsignedType[] $VALUES;
    public static final UnsignedType UBYTEARRAY;
    public static final UnsignedType UINTARRAY;
    public static final UnsignedType ULONGARRAY;
    public static final UnsignedType USHORTARRAY;
    private final ClassId classId;
    private final Name2 typeName;

    private static final /* synthetic */ UnsignedType[] $values() {
        return new UnsignedType[]{UBYTEARRAY, USHORTARRAY, UINTARRAY, ULONGARRAY};
    }

    static {
        ClassId classIdM29851e = ClassId.m29851e("kotlin/UByteArray");
        Intrinsics3.m34266f(classIdM29851e, "fromString(...)");
        UBYTEARRAY = new UnsignedType("UBYTEARRAY", 0, classIdM29851e);
        ClassId classIdM29851e2 = ClassId.m29851e("kotlin/UShortArray");
        Intrinsics3.m34266f(classIdM29851e2, "fromString(...)");
        USHORTARRAY = new UnsignedType("USHORTARRAY", 1, classIdM29851e2);
        ClassId classIdM29851e3 = ClassId.m29851e("kotlin/UIntArray");
        Intrinsics3.m34266f(classIdM29851e3, "fromString(...)");
        UINTARRAY = new UnsignedType("UINTARRAY", 2, classIdM29851e3);
        ClassId classIdM29851e4 = ClassId.m29851e("kotlin/ULongArray");
        Intrinsics3.m34266f(classIdM29851e4, "fromString(...)");
        ULONGARRAY = new UnsignedType("ULONGARRAY", 3, classIdM29851e4);
        UnsignedType[] unsignedTypeArr$values = $values();
        $VALUES = unsignedTypeArr$values;
        $ENTRIES = EnumEntries2.m35125a(unsignedTypeArr$values);
    }

    private UnsignedType(String str, int i10, ClassId classId) {
        super(str, i10);
        this.classId = classId;
        Name2 name2M29860j = classId.m29860j();
        Intrinsics3.m34266f(name2M29860j, "getShortClassName(...)");
        this.typeName = name2M29860j;
    }

    public static UnsignedType valueOf(String str) {
        return (UnsignedType) Enum.valueOf(UnsignedType.class, str);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[]) $VALUES.clone();
    }

    public final Name2 getTypeName() {
        return this.typeName;
    }
}
