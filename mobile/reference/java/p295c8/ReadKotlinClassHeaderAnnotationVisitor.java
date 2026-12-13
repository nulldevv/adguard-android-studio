package p295c8;

import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p098J7.SourceElement;
import p188S7.JvmAnnotationNames;
import p284b8.KotlinJvmBinaryClass;
import p357h8.BitEncoding;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.ClassLiteralValue;

/* JADX INFO: renamed from: c8.b, reason: use source file name */
/* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.c {

    /* JADX INFO: renamed from: j */
    public static boolean f14912j;

    /* JADX INFO: renamed from: k */
    public static final Map<ClassId, KotlinClassHeader.a> f14913k;

    /* JADX INFO: renamed from: a */
    public int[] f14914a = null;

    /* JADX INFO: renamed from: b */
    public String f14915b = null;

    /* JADX INFO: renamed from: c */
    public int f14916c = 0;

    /* JADX INFO: renamed from: d */
    public String f14917d = null;

    /* JADX INFO: renamed from: e */
    public String[] f14918e = null;

    /* JADX INFO: renamed from: f */
    public String[] f14919f = null;

    /* JADX INFO: renamed from: g */
    public String[] f14920g = null;

    /* JADX INFO: renamed from: h */
    public KotlinClassHeader.a f14921h = null;

    /* JADX INFO: renamed from: i */
    public String[] f14922i = null;

    /* JADX INFO: renamed from: c8.b$b */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public static abstract class b implements KotlinJvmBinaryClass.b {

        /* JADX INFO: renamed from: a */
        public final List<String> f14923a = new ArrayList();

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m16415f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p284b8.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: a */
        public void mo15782a() {
            mo16416g((String[]) this.f14923a.toArray(new String[0]));
        }

        @Override // p284b8.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: b */
        public void mo15783b(Object obj) {
            if (obj instanceof String) {
                this.f14923a.add((String) obj);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: c */
        public void mo15784c(ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m16415f(2);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo15785d(ClassId classId) {
            if (classId != null) {
                return null;
            }
            m16415f(3);
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.b
        /* JADX INFO: renamed from: e */
        public void mo15786e(ClassId classId, Name2 name2) {
            if (classId == null) {
                m16415f(0);
            }
            if (name2 == null) {
                m16415f(1);
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo16416g(String[] strArr);
    }

    static {
        try {
            f14912j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f14912j = false;
        }
        HashMap map = new HashMap();
        f14913k = map;
        map.put(ClassId.m29853m(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.a.CLASS);
        map.put(ClassId.m29853m(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.a.FILE_FACADE);
        map.put(ClassId.m29853m(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.a.MULTIFILE_CLASS);
        map.put(ClassId.m29853m(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.a.MULTIFILE_CLASS_PART);
        map.put(ClassId.m29853m(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.a.SYNTHETIC_CLASS);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m16403d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p284b8.KotlinJvmBinaryClass.c
    /* JADX INFO: renamed from: c */
    public KotlinJvmBinaryClass.a mo3293c(ClassId classId, SourceElement sourceElement) {
        KotlinClassHeader.a aVar;
        if (classId == null) {
            m16403d(0);
        }
        if (sourceElement == null) {
            m16403d(1);
        }
        FqName fqNameM29854b = classId.m29854b();
        if (fqNameM29854b.equals(JvmAnnotationNames.f9406a)) {
            return new c();
        }
        if (fqNameM29854b.equals(JvmAnnotationNames.f9425t)) {
            return new d();
        }
        if (f14912j || this.f14921h != null || (aVar = f14913k.get(classId)) == null) {
            return null;
        }
        this.f14921h = aVar;
        return new e();
    }

    /* JADX INFO: renamed from: m */
    public KotlinClassHeader m16412m(JvmMetadataVersion jvmMetadataVersion) {
        if (this.f14921h == null || this.f14914a == null) {
            return null;
        }
        JvmMetadataVersion jvmMetadataVersion2 = new JvmMetadataVersion(this.f14914a, (this.f14916c & 8) != 0);
        if (!jvmMetadataVersion2.m29614h(jvmMetadataVersion)) {
            this.f14920g = this.f14918e;
            this.f14918e = null;
        } else if (m16414o() && this.f14918e == null) {
            return null;
        }
        String[] strArr = this.f14922i;
        return new KotlinClassHeader(this.f14921h, jvmMetadataVersion2, this.f14918e, this.f14920g, this.f14919f, this.f14915b, this.f14916c, this.f14917d, strArr != null ? BitEncoding.m29602e(strArr) : null);
    }

    /* JADX INFO: renamed from: n */
    public KotlinClassHeader m16413n() {
        return m16412m(JvmMetadataVersion.f32842i);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m16414o() {
        KotlinClassHeader.a aVar = this.f14921h;
        return aVar == KotlinClassHeader.a.CLASS || aVar == KotlinClassHeader.a.FILE_FACADE || aVar == KotlinClassHeader.a.MULTIFILE_CLASS_PART;
    }

    /* JADX INFO: renamed from: c8.b$c */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class c implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: c8.b$c$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            public static /* synthetic */ void m16420f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // p295c8.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo16416g(String[] strArr) {
                if (strArr == null) {
                    m16420f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14918e = strArr;
            }
        }

        /* JADX INFO: renamed from: c8.b$c$b */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class b extends b {
            public b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m16421f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // p295c8.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo16416g(String[] strArr) {
                if (strArr == null) {
                    m16421f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14919f = strArr;
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m16417g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public void mo15773b(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m16417g(1);
            }
            if (name3 == null) {
                m16417g(2);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m16417g(3);
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public void mo15775d(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m16417g(0);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
            String strM29900d = name2 != null ? name2.m29900d() : null;
            if ("d1".equals(strM29900d)) {
                return m16418h();
            }
            if ("d2".equals(strM29900d)) {
                return m16419i();
            }
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo15777f(Name2 name2, Object obj) {
            if (name2 == null) {
                return;
            }
            String strM29900d = name2.m29900d();
            if ("k".equals(strM29900d)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f14921h = KotlinClassHeader.a.getById(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM29900d)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f14914a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM29900d)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f14915b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM29900d)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f14916c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM29900d) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14917d = str2;
            }
        }

        /* JADX INFO: renamed from: h */
        public final KotlinJvmBinaryClass.b m16418h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        public final KotlinJvmBinaryClass.b m16419i() {
            return new b();
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo15780a() {
        }
    }

    /* JADX INFO: renamed from: c8.b$d */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class d implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: c8.b$d$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m16424f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // p295c8.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo16416g(String[] strArr) {
                if (strArr == null) {
                    m16424f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14922i = strArr;
            }
        }

        public d() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m16422g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public void mo15773b(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m16422g(1);
            }
            if (name3 == null) {
                m16422g(2);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m16422g(3);
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public void mo15775d(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m16422g(0);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
            if ("b".equals(name2 != null ? name2.m29900d() : null)) {
                return m16423h();
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        public final KotlinJvmBinaryClass.b m16423h() {
            return new a();
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo15780a() {
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo15777f(Name2 name2, Object obj) {
        }
    }

    /* JADX INFO: renamed from: c8.b$e */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class e implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: c8.b$e$a */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class a extends b {
            public a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m16428f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // p295c8.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo16416g(String[] strArr) {
                if (strArr == null) {
                    m16428f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14918e = strArr;
            }
        }

        /* JADX INFO: renamed from: c8.b$e$b */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        public class b extends b {
            public b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m16429f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // p295c8.ReadKotlinClassHeaderAnnotationVisitor.b
            /* JADX INFO: renamed from: g */
            public void mo16416g(String[] strArr) {
                if (strArr == null) {
                    m16429f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f14919f = strArr;
            }
        }

        public e() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m16425g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private KotlinJvmBinaryClass.b m16426h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        private KotlinJvmBinaryClass.b m16427i() {
            return new b();
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public void mo15773b(Name2 name2, ClassId classId, Name2 name3) {
            if (classId == null) {
                m16425g(1);
            }
            if (name3 == null) {
                m16425g(2);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m16425g(3);
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public void mo15775d(Name2 name2, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m16425g(0);
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
            String strM29900d = name2 != null ? name2.m29900d() : null;
            if ("data".equals(strM29900d) || "filePartClassNames".equals(strM29900d)) {
                return m16426h();
            }
            if ("strings".equals(strM29900d)) {
                return m16427i();
            }
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo15777f(Name2 name2, Object obj) {
            if (name2 == null) {
                return;
            }
            String strM29900d = name2.m29900d();
            if ("version".equals(strM29900d)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f14914a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM29900d)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.f14915b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo15780a() {
        }
    }

    @Override // p284b8.KotlinJvmBinaryClass.c
    /* JADX INFO: renamed from: a */
    public void mo3292a() {
    }
}
