package p357k7;

import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p160R6.SourceElement;
import p242a7.JvmAnnotationNames;
import p347j7.KotlinJvmBinaryClass;
import p407p7.BitEncoding;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.ClassLiteralValue;

/* JADX INFO: renamed from: k7.b, reason: use source file name */
/* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.c {

    /* JADX INFO: renamed from: j */
    public static boolean f16722j;

    /* JADX INFO: renamed from: k */
    public static final Map<ClassId, KotlinClassHeader.a> f16723k;

    /* JADX INFO: renamed from: a */
    public int[] f16724a = null;

    /* JADX INFO: renamed from: b */
    public String f16725b = null;

    /* JADX INFO: renamed from: c */
    public int f16726c = 0;

    /* JADX INFO: renamed from: d */
    public String f16727d = null;

    /* JADX INFO: renamed from: e */
    public String[] f16728e = null;

    /* JADX INFO: renamed from: f */
    public String[] f16729f = null;

    /* JADX INFO: renamed from: g */
    public String[] f16730g = null;

    /* JADX INFO: renamed from: h */
    public KotlinClassHeader.a f16731h = null;

    /* JADX INFO: renamed from: i */
    public String[] f16732i = null;

    /* JADX INFO: renamed from: k7.b$b */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public static abstract class b implements KotlinJvmBinaryClass.b {

        /* JADX INFO: renamed from: a */
        public final List<String> f16733a = new ArrayList();

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m19785f(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i9 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i9 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i9 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i9 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p347j7.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: a */
        public void mo18942a() {
            mo19786g((String[]) this.f16733a.toArray(new String[0]));
        }

        @Override // p347j7.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: b */
        public void mo18943b(Object obj) {
            if (obj instanceof String) {
                this.f16733a.add((String) obj);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: c */
        public void mo18944c(ClassId classId, Name2 name2) {
            if (classId == null) {
                m19785f(0);
            }
            if (name2 == null) {
                m19785f(1);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo18945d(ClassId classId) {
            if (classId != null) {
                return null;
            }
            m19785f(3);
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: e */
        public void mo18946e(ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m19785f(2);
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo19786g(String[] strArr);
    }

    static {
        try {
            f16722j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f16722j = false;
        }
        HashMap map = new HashMap();
        f16723k = map;
        map.put(ClassId.m23550m(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.a.CLASS);
        map.put(ClassId.m23550m(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.a.FILE_FACADE);
        map.put(ClassId.m23550m(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.a.MULTIFILE_CLASS);
        map.put(ClassId.m23550m(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.a.MULTIFILE_CLASS_PART);
        map.put(ClassId.m23550m(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.a.SYNTHETIC_CLASS);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m19773d(int i9) {
        Object[] objArr = new Object[3];
        if (i9 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p347j7.KotlinJvmBinaryClass.c
    /* JADX INFO: renamed from: c */
    public KotlinJvmBinaryClass.a mo4664c(ClassId classId, SourceElement sourceElement) {
        KotlinClassHeader.a aVar;
        if (classId == null) {
            m19773d(0);
        }
        if (sourceElement == null) {
            m19773d(1);
        }
        FqName fqNameM23551b = classId.m23551b();
        if (fqNameM23551b.equals(JvmAnnotationNames.f6970a)) {
            return new c();
        }
        if (fqNameM23551b.equals(JvmAnnotationNames.f6989t)) {
            return new d();
        }
        if (f16722j || this.f16731h != null || (aVar = f16723k.get(classId)) == null) {
            return null;
        }
        this.f16731h = aVar;
        return new e();
    }

    /* JADX INFO: renamed from: m */
    public KotlinClassHeader m19782m(JvmMetadataVersion jvmMetadataVersion) {
        if (this.f16731h == null || this.f16724a == null) {
            return null;
        }
        JvmMetadataVersion jvmMetadataVersion2 = new JvmMetadataVersion(this.f16724a, (this.f16726c & 8) != 0);
        if (!jvmMetadataVersion2.m23214h(jvmMetadataVersion)) {
            this.f16730g = this.f16728e;
            this.f16728e = null;
        } else if (m19784o() && this.f16728e == null) {
            return null;
        }
        String[] strArr = this.f16732i;
        return new KotlinClassHeader(this.f16731h, jvmMetadataVersion2, this.f16728e, this.f16730g, this.f16729f, this.f16725b, this.f16726c, this.f16727d, strArr != null ? BitEncoding.m23202e(strArr) : null);
    }

    /* JADX INFO: renamed from: n */
    public KotlinClassHeader m19783n() {
        return m19782m(JvmMetadataVersion.f19513i);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m19784o() {
        KotlinClassHeader.a aVar = this.f16731h;
        return aVar == KotlinClassHeader.a.CLASS || aVar == KotlinClassHeader.a.FILE_FACADE || aVar == KotlinClassHeader.a.MULTIFILE_CLASS_PART;
    }

    /* JADX INFO: renamed from: k7.b$c */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class c implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: k7.b$c$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            public static /* synthetic */ void m19790f(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // p357k7.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo19786g(String[] strArr) {
                if (strArr == null) {
                    m19790f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16728e = strArr;
            }
        }

        /* JADX INFO: renamed from: k7.b$c$b */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class b extends b {
            public b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m19791f(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // p357k7.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo19786g(String[] strArr) {
                if (strArr == null) {
                    m19791f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16729f = strArr;
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m19787g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "enumClassId";
            } else if (i9 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i9 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i9 == 1 || i9 == 2) {
                objArr[2] = "visitEnum";
            } else if (i9 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
            String strM23597e = name2 != null ? name2.m23597e() : null;
            if ("d1".equals(strM23597e)) {
                return m19788h();
            }
            if ("d2".equals(strM23597e)) {
                return m19789i();
            }
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public void mo18934c(Name2 name2, Object obj) {
            if (name2 == null) {
                return;
            }
            String strM23597e = name2.m23597e();
            if ("k".equals(strM23597e)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f16731h = KotlinClassHeader.a.getById(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM23597e)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f16724a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM23597e)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f16725b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM23597e)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f16726c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM23597e) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16727d = str2;
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m19787g(3);
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public void mo18936e(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m19787g(1);
            }
            if (name3 == null) {
                m19787g(2);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo18937f(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m19787g(0);
            }
        }

        /* JADX INFO: renamed from: h */
        public final KotlinJvmBinaryClass.b m19788h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        public final KotlinJvmBinaryClass.b m19789i() {
            return new b();
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo18940a() {
        }
    }

    /* JADX INFO: renamed from: k7.b$d */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class d implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: k7.b$d$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m19794f(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // p357k7.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo19786g(String[] strArr) {
                if (strArr == null) {
                    m19794f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16732i = strArr;
            }
        }

        public d() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m19792g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "enumClassId";
            } else if (i9 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i9 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i9 == 1 || i9 == 2) {
                objArr[2] = "visitEnum";
            } else if (i9 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
            if ("b".equals(name2 != null ? name2.m23597e() : null)) {
                return m19793h();
            }
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m19792g(3);
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public void mo18936e(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m19792g(1);
            }
            if (name3 == null) {
                m19792g(2);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo18937f(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m19792g(0);
            }
        }

        /* JADX INFO: renamed from: h */
        public final KotlinJvmBinaryClass.b m19793h() {
            return new a();
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo18940a() {
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public void mo18934c(Name2 name2, Object obj) {
        }
    }

    /* JADX INFO: renamed from: k7.b$e */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class e implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: k7.b$e$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m19798f(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // p357k7.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo19786g(String[] strArr) {
                if (strArr == null) {
                    m19798f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16728e = strArr;
            }
        }

        /* JADX INFO: renamed from: k7.b$e$b */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class b extends b {
            public b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m19799f(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // p357k7.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo19786g(String[] strArr) {
                if (strArr == null) {
                    m19799f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f16729f = strArr;
            }
        }

        public e() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m19795g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "enumClassId";
            } else if (i9 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i9 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i9 == 1 || i9 == 2) {
                objArr[2] = "visitEnum";
            } else if (i9 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private KotlinJvmBinaryClass.b m19796h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        private KotlinJvmBinaryClass.b m19797i() {
            return new b();
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
            String strM23597e = name2 != null ? name2.m23597e() : null;
            if ("data".equals(strM23597e) || "filePartClassNames".equals(strM23597e)) {
                return m19796h();
            }
            if ("strings".equals(strM23597e)) {
                return m19797i();
            }
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public void mo18934c(Name2 name2, Object obj) {
            if (name2 == null) {
                return;
            }
            String strM23597e = name2.m23597e();
            if ("version".equals(strM23597e)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f16724a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM23597e)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.f16725b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m19795g(3);
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public void mo18936e(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m19795g(1);
            }
            if (name3 == null) {
                m19795g(2);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo18937f(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m19795g(0);
            }
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo18940a() {
        }
    }

    @Override // p347j7.KotlinJvmBinaryClass.c
    /* JADX INFO: renamed from: a */
    public void mo4663a() {
    }
}
