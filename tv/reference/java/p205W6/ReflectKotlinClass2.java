package p205W6;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p197V7.StringsJVM;
import p214X6.reflectClassUtil;
import p347j7.KotlinJvmBinaryClass;
import p357k7.KotlinClassHeader;
import p357k7.ReadKotlinClassHeaderAnnotationVisitor;
import p417q7.ClassId;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.f, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClass2 implements KotlinJvmBinaryClass {

    /* JADX INFO: renamed from: c */
    public static final a f6135c = new a(null);

    /* JADX INFO: renamed from: a */
    public final Class<?> f6136a;

    /* JADX INFO: renamed from: b */
    public final KotlinClassHeader f6137b;

    /* JADX INFO: renamed from: W6.f$a */
    /* JADX INFO: compiled from: ReflectKotlinClass.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectKotlinClass2 m7379a(Class<?> klass) {
            Intrinsics.m19859f(klass, "klass");
            ReadKotlinClassHeaderAnnotationVisitor readKotlinClassHeaderAnnotationVisitor = new ReadKotlinClassHeaderAnnotationVisitor();
            ReflectKotlinClass.f6133a.m7362b(klass, readKotlinClassHeaderAnnotationVisitor);
            KotlinClassHeader kotlinClassHeaderM19783n = readKotlinClassHeaderAnnotationVisitor.m19783n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (kotlinClassHeaderM19783n == null) {
                return null;
            }
            return new ReflectKotlinClass2(klass, kotlinClassHeaderM19783n, defaultConstructorMarker);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ReflectKotlinClass2(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    @Override // p347j7.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: a */
    public void mo7374a(KotlinJvmBinaryClass.d visitor, byte[] bArr) {
        Intrinsics.m19859f(visitor, "visitor");
        ReflectKotlinClass.f6133a.m7369i(this.f6136a, visitor);
    }

    @Override // p347j7.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: b */
    public KotlinClassHeader mo7375b() {
        return this.f6137b;
    }

    @Override // p347j7.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: c */
    public void mo7376c(KotlinJvmBinaryClass.c visitor, byte[] bArr) {
        Intrinsics.m19859f(visitor, "visitor");
        ReflectKotlinClass.f6133a.m7362b(this.f6136a, visitor);
    }

    /* JADX INFO: renamed from: d */
    public final Class<?> m7377d() {
        return this.f6136a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectKotlinClass2) && Intrinsics.m19854a(this.f6136a, ((ReflectKotlinClass2) obj).f6136a);
    }

    @Override // p347j7.KotlinJvmBinaryClass
    public String getLocation() {
        StringBuilder sb = new StringBuilder();
        String name = this.f6136a.getName();
        Intrinsics.m19858e(name, "getName(...)");
        sb.append(StringsJVM.m7127D(name, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append(".class");
        return sb.toString();
    }

    public int hashCode() {
        return this.f6136a.hashCode();
    }

    @Override // p347j7.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: j */
    public ClassId mo7378j() {
        return reflectClassUtil.m7719a(this.f6136a);
    }

    public String toString() {
        return ReflectKotlinClass2.class.getName() + ": " + this.f6136a;
    }

    public ReflectKotlinClass2(Class<?> cls, KotlinClassHeader kotlinClassHeader) {
        this.f6136a = cls;
        this.f6137b = kotlinClassHeader;
    }
}
