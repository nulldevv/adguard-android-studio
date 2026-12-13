package p148O7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p139N8.StringsJVM;
import p158P7.reflectClassUtil;
import p284b8.KotlinJvmBinaryClass;
import p295c8.KotlinClassHeader;
import p295c8.ReadKotlinClassHeaderAnnotationVisitor;
import p368i8.ClassId;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.f, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass2 implements KotlinJvmBinaryClass {

    /* JADX INFO: renamed from: c */
    public static final a f7965c = new a(null);

    /* JADX INFO: renamed from: a */
    public final Class<?> f7966a;

    /* JADX INFO: renamed from: b */
    public final KotlinClassHeader f7967b;

    /* JADX INFO: renamed from: O7.f$a */
    /* JADX INFO: compiled from: ReflectKotlinClass.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectKotlinClass2 m9310a(Class<?> klass) {
            Intrinsics3.m34267g(klass, "klass");
            ReadKotlinClassHeaderAnnotationVisitor readKotlinClassHeaderAnnotationVisitor = new ReadKotlinClassHeaderAnnotationVisitor();
            ReflectKotlinClass.f7963a.m9293b(klass, readKotlinClassHeaderAnnotationVisitor);
            KotlinClassHeader kotlinClassHeaderM16413n = readKotlinClassHeaderAnnotationVisitor.m16413n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (kotlinClassHeaderM16413n == null) {
                return null;
            }
            return new ReflectKotlinClass2(klass, kotlinClassHeaderM16413n, defaultConstructorMarker);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ReflectKotlinClass2(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    @Override // p284b8.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: a */
    public void mo9305a(KotlinJvmBinaryClass.d visitor, byte[] bArr) {
        Intrinsics3.m34267g(visitor, "visitor");
        ReflectKotlinClass.f7963a.m9300i(this.f7966a, visitor);
    }

    @Override // p284b8.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: b */
    public KotlinClassHeader mo9306b() {
        return this.f7967b;
    }

    @Override // p284b8.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: c */
    public void mo9307c(KotlinJvmBinaryClass.c visitor, byte[] bArr) {
        Intrinsics3.m34267g(visitor, "visitor");
        ReflectKotlinClass.f7963a.m9293b(this.f7966a, visitor);
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m9308d() {
        return this.f7966a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectKotlinClass2) && Intrinsics3.m34262b(this.f7966a, ((ReflectKotlinClass2) obj).f7966a);
    }

    @Override // p284b8.KotlinJvmBinaryClass
    public String getLocation() {
        StringBuilder sb = new StringBuilder();
        String name = this.f7966a.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        sb.append(StringsJVM.m8981D(name, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append(".class");
        return sb.toString();
    }

    public int hashCode() {
        return this.f7966a.hashCode();
    }

    @Override // p284b8.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: j */
    public ClassId mo9309j() {
        return reflectClassUtil.m9730a(this.f7966a);
    }

    public String toString() {
        return ReflectKotlinClass2.class.getName() + ": " + this.f7966a;
    }

    public ReflectKotlinClass2(Class<?> cls, KotlinClassHeader kotlinClassHeader) {
        this.f7966a = cls;
        this.f7967b = kotlinClassHeader;
    }
}
