package p124N6;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p160R6.SourceElement;
import p242a7.JvmAbi;
import p242a7.JvmAnnotationNames;
import p347j7.KotlinJvmBinaryClass;
import p386n6.Collections5;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: N6.a, reason: use source file name */
/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialJvmAnnotations {

    /* JADX INFO: renamed from: a */
    public static final SpecialJvmAnnotations f3882a = new SpecialJvmAnnotations();

    /* JADX INFO: renamed from: b */
    public static final Set<ClassId> f3883b;

    /* JADX INFO: renamed from: c */
    public static final ClassId f3884c;

    static {
        List listM22328p = Collections5.m22328p(JvmAnnotationNames.f6970a, JvmAnnotationNames.f6981l, JvmAnnotationNames.f6982m, JvmAnnotationNames.f6973d, JvmAnnotationNames.f6975f, JvmAnnotationNames.f6978i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM22328p.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(ClassId.m23550m((FqName) it.next()));
        }
        f3883b = linkedHashSet;
        ClassId classIdM23550m = ClassId.m23550m(JvmAnnotationNames.f6979j);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        f3884c = classIdM23550m;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m4660a() {
        return f3884c;
    }

    /* JADX INFO: renamed from: b */
    public final Set<ClassId> m4661b() {
        return f3883b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4662c(KotlinJvmBinaryClass klass) {
        Intrinsics.m19859f(klass, "klass");
        Ref ref = new Ref();
        klass.mo7376c(new a(ref), null);
        return ref.f16743e;
    }

    /* JADX INFO: renamed from: N6.a$a */
    /* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
    public static final class a implements KotlinJvmBinaryClass.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f3885a;

        public a(Ref ref) {
            this.f3885a = ref;
        }

        @Override // p347j7.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo4664c(ClassId classId, SourceElement source) {
            Intrinsics.m19859f(classId, "classId");
            Intrinsics.m19859f(source, "source");
            if (!Intrinsics.m19854a(classId, JvmAbi.f6965a.m8718a())) {
                return null;
            }
            this.f3885a.f16743e = true;
            return null;
        }

        @Override // p347j7.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: a */
        public void mo4663a() {
        }
    }
}
