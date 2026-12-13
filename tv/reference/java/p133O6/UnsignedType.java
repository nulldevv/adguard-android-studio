package p133O6;

import p417q7.ClassId;
import p417q7.Name2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.Intrinsics;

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
/* JADX INFO: renamed from: O6.m, reason: use source file name */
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
        ClassId classIdM23548e = ClassId.m23548e("kotlin/UByteArray");
        Intrinsics.m19858e(classIdM23548e, "fromString(...)");
        UBYTEARRAY = new UnsignedType("UBYTEARRAY", 0, classIdM23548e);
        ClassId classIdM23548e2 = ClassId.m23548e("kotlin/UShortArray");
        Intrinsics.m19858e(classIdM23548e2, "fromString(...)");
        USHORTARRAY = new UnsignedType("USHORTARRAY", 1, classIdM23548e2);
        ClassId classIdM23548e3 = ClassId.m23548e("kotlin/UIntArray");
        Intrinsics.m19858e(classIdM23548e3, "fromString(...)");
        UINTARRAY = new UnsignedType("UINTARRAY", 2, classIdM23548e3);
        ClassId classIdM23548e4 = ClassId.m23548e("kotlin/ULongArray");
        Intrinsics.m19858e(classIdM23548e4, "fromString(...)");
        ULONGARRAY = new UnsignedType("ULONGARRAY", 3, classIdM23548e4);
        UnsignedType[] unsignedTypeArr$values = $values();
        $VALUES = unsignedTypeArr$values;
        $ENTRIES = EnumEntries2.m25252a(unsignedTypeArr$values);
    }

    private UnsignedType(String str, int i9, ClassId classId) {
        super(str, i9);
        this.classId = classId;
        Name2 name2M23557j = classId.m23557j();
        Intrinsics.m19858e(name2M23557j, "getShortClassName(...)");
        this.typeName = name2M23557j;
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
