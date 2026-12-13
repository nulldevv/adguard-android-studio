package p169S6;

import java.util.Iterator;
import java.util.List;
import p025C6.KMarkers;
import p386n6.Collections5;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S6.g, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface Annotations3 extends Iterable<AnnotationDescriptor>, KMarkers {

    /* JADX INFO: renamed from: b */
    public static final a f5341b = a.f5342a;

    /* JADX INFO: renamed from: S6.g$a */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f5342a = new a();

        /* JADX INFO: renamed from: b */
        public static final Annotations3 f5343b = new C7718a();

        /* JADX INFO: renamed from: S6.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Annotations.kt */
        public static final class C7718a implements Annotations3 {
            @Override // p169S6.Annotations3
            /* JADX INFO: renamed from: T */
            public boolean mo1765T(FqName fqName) {
                return b.m6147b(this, fqName);
            }

            /* JADX INFO: renamed from: a */
            public Void m6145a(FqName fqName) {
                Intrinsics.m19859f(fqName, "fqName");
                return null;
            }

            @Override // p169S6.Annotations3
            /* JADX INFO: renamed from: f */
            public /* bridge */ /* synthetic */ AnnotationDescriptor mo1766f(FqName fqName) {
                return (AnnotationDescriptor) m6145a(fqName);
            }

            @Override // p169S6.Annotations3
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<AnnotationDescriptor> iterator() {
                return Collections5.m22325m().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        }

        /* JADX INFO: renamed from: a */
        public final Annotations3 m6143a(List<? extends AnnotationDescriptor> annotations) {
            Intrinsics.m19859f(annotations, "annotations");
            return annotations.isEmpty() ? f5343b : new AnnotationsImpl(annotations);
        }

        /* JADX INFO: renamed from: b */
        public final Annotations3 m6144b() {
            return f5343b;
        }
    }

    /* JADX INFO: renamed from: S6.g$b */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static AnnotationDescriptor m6146a(Annotations3 annotations3, FqName fqName) {
            AnnotationDescriptor next;
            Intrinsics.m19859f(fqName, "fqName");
            Iterator<AnnotationDescriptor> it = annotations3.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m19854a(next.mo6137d(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m6147b(Annotations3 annotations3, FqName fqName) {
            Intrinsics.m19859f(fqName, "fqName");
            return annotations3.mo1766f(fqName) != null;
        }
    }

    /* JADX INFO: renamed from: T */
    boolean mo1765T(FqName fqName);

    /* JADX INFO: renamed from: f */
    AnnotationDescriptor mo1766f(FqName fqName);

    boolean isEmpty();
}
