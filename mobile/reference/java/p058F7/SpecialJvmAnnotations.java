package p058F7;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p098J7.SourceElement;
import p188S7.JvmAbi;
import p188S7.JvmAnnotationNames;
import p284b8.KotlinJvmBinaryClass;
import p334f7.Collections4;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: F7.a, reason: use source file name */
/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialJvmAnnotations {

    /* JADX INFO: renamed from: a */
    public static final SpecialJvmAnnotations f2142a = new SpecialJvmAnnotations();

    /* JADX INFO: renamed from: b */
    public static final Set<ClassId> f2143b;

    /* JADX INFO: renamed from: c */
    public static final ClassId f2144c;

    static {
        List listM28627p = Collections4.m28627p(JvmAnnotationNames.f9406a, JvmAnnotationNames.f9417l, JvmAnnotationNames.f9418m, JvmAnnotationNames.f9409d, JvmAnnotationNames.f9411f, JvmAnnotationNames.f9414i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM28627p.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(ClassId.m29853m((FqName) it.next()));
        }
        f2143b = linkedHashSet;
        ClassId classIdM29853m = ClassId.m29853m(JvmAnnotationNames.f9415j);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        f2144c = classIdM29853m;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m3289a() {
        return f2144c;
    }

    /* JADX INFO: renamed from: b */
    public final Set<ClassId> m3290b() {
        return f2143b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3291c(KotlinJvmBinaryClass klass) {
        Intrinsics3.m34267g(klass, "klass");
        Ref ref = new Ref();
        klass.mo9307c(new a(ref), null);
        return ref.f36704e;
    }

    /* JADX INFO: renamed from: F7.a$a */
    /* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
    public static final class a implements KotlinJvmBinaryClass.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f2145a;

        public a(Ref ref) {
            this.f2145a = ref;
        }

        @Override // p284b8.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo3293c(ClassId classId, SourceElement source) {
            Intrinsics3.m34267g(classId, "classId");
            Intrinsics3.m34267g(source, "source");
            if (!Intrinsics3.m34262b(classId, JvmAbi.f9401a.m10847a())) {
                return null;
            }
            this.f2145a.f36704e = true;
            return null;
        }

        @Override // p284b8.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: a */
        public void mo3292a() {
        }
    }
}
