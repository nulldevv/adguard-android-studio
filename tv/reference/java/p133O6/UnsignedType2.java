package p133O6;

import p417q7.ClassId;
import p417q7.Name2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.Intrinsics;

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
/* JADX INFO: renamed from: O6.n, reason: use source file name */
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
        ClassId classIdM23548e = ClassId.m23548e("kotlin/UByte");
        Intrinsics.m19858e(classIdM23548e, "fromString(...)");
        UBYTE = new UnsignedType2("UBYTE", 0, classIdM23548e);
        ClassId classIdM23548e2 = ClassId.m23548e("kotlin/UShort");
        Intrinsics.m19858e(classIdM23548e2, "fromString(...)");
        USHORT = new UnsignedType2("USHORT", 1, classIdM23548e2);
        ClassId classIdM23548e3 = ClassId.m23548e("kotlin/UInt");
        Intrinsics.m19858e(classIdM23548e3, "fromString(...)");
        UINT = new UnsignedType2("UINT", 2, classIdM23548e3);
        ClassId classIdM23548e4 = ClassId.m23548e("kotlin/ULong");
        Intrinsics.m19858e(classIdM23548e4, "fromString(...)");
        ULONG = new UnsignedType2("ULONG", 3, classIdM23548e4);
        UnsignedType2[] unsignedType2Arr$values = $values();
        $VALUES = unsignedType2Arr$values;
        $ENTRIES = EnumEntries2.m25252a(unsignedType2Arr$values);
    }

    private UnsignedType2(String str, int i9, ClassId classId) {
        super(str, i9);
        this.classId = classId;
        Name2 name2M23557j = classId.m23557j();
        Intrinsics.m19858e(name2M23557j, "getShortClassName(...)");
        this.typeName = name2M23557j;
        this.arrayClassId = new ClassId(classId.m23555h(), Name2.m23594j(name2M23557j.m23597e() + "Array"));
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
