package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.C, reason: use source file name */
/* JADX INFO: compiled from: JavaType.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaType2 {
    private static final /* synthetic */ JavaType2[] $VALUES;
    public static final JavaType2 BOOLEAN;
    public static final JavaType2 BYTE_STRING;
    public static final JavaType2 DOUBLE;
    public static final JavaType2 ENUM;
    public static final JavaType2 FLOAT;
    public static final JavaType2 INT;
    public static final JavaType2 LONG;
    public static final JavaType2 MESSAGE;
    public static final JavaType2 STRING;
    public static final JavaType2 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        JavaType2 javaType2 = new JavaType2("VOID", 0, Void.class, Void.class, null);
        VOID = javaType2;
        Class cls = Integer.TYPE;
        JavaType2 javaType3 = new JavaType2("INT", 1, cls, Integer.class, 0);
        INT = javaType3;
        JavaType2 javaType4 = new JavaType2("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = javaType4;
        JavaType2 javaType5 = new JavaType2("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = javaType5;
        JavaType2 javaType6 = new JavaType2("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = javaType6;
        JavaType2 javaType7 = new JavaType2("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = javaType7;
        JavaType2 javaType8 = new JavaType2("STRING", 6, String.class, String.class, "");
        STRING = javaType8;
        JavaType2 javaType9 = new JavaType2("BYTE_STRING", 7, ByteString3.class, ByteString3.class, ByteString3.f26202i);
        BYTE_STRING = javaType9;
        JavaType2 javaType10 = new JavaType2("ENUM", 8, cls, Integer.class, null);
        ENUM = javaType10;
        JavaType2 javaType11 = new JavaType2("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = javaType11;
        $VALUES = new JavaType2[]{javaType2, javaType3, javaType4, javaType5, javaType6, javaType7, javaType8, javaType9, javaType10, javaType11};
    }

    private JavaType2(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static JavaType2 valueOf(String str) {
        return (JavaType2) Enum.valueOf(JavaType2.class, str);
    }

    public static JavaType2[] values() {
        return (JavaType2[]) $VALUES.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
