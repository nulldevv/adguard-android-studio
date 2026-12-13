package p108K7;

import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p368i8.FqName;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K7.g, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface Annotations3 extends Iterable<AnnotationDescriptor>, KMarkers {

    /* JADX INFO: renamed from: a */
    public static final a f6132a = a.f6133a;

    /* JADX INFO: renamed from: K7.g$a */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f6133a = new a();

        /* JADX INFO: renamed from: b */
        public static final Annotations3 f6134b = new C10944a();

        /* JADX INFO: renamed from: K7.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Annotations.kt */
        public static final class C10944a implements Annotations3 {
            @Override // p108K7.Annotations3
            /* JADX INFO: renamed from: E0 */
            public boolean mo7215E0(FqName fqName) {
                return b.m7221b(this, fqName);
            }

            /* JADX INFO: renamed from: a */
            public Void m7219a(FqName fqName) {
                Intrinsics3.m34267g(fqName, "fqName");
                return null;
            }

            @Override // p108K7.Annotations3
            /* JADX INFO: renamed from: f */
            public /* bridge */ /* synthetic */ AnnotationDescriptor mo7216f(FqName fqName) {
                return (AnnotationDescriptor) m7219a(fqName);
            }

            @Override // p108K7.Annotations3
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<AnnotationDescriptor> iterator() {
                return Collections4.m28624m().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        }

        /* JADX INFO: renamed from: a */
        public final Annotations3 m7217a(List<? extends AnnotationDescriptor> annotations) {
            Intrinsics3.m34267g(annotations, "annotations");
            return annotations.isEmpty() ? f6134b : new AnnotationsImpl(annotations);
        }

        /* JADX INFO: renamed from: b */
        public final Annotations3 m7218b() {
            return f6134b;
        }
    }

    /* JADX INFO: renamed from: K7.g$b */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static AnnotationDescriptor m7220a(Annotations3 annotations3, FqName fqName) {
            AnnotationDescriptor next;
            Intrinsics3.m34267g(fqName, "fqName");
            Iterator<AnnotationDescriptor> it = annotations3.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics3.m34262b(next.mo7209d(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m7221b(Annotations3 annotations3, FqName fqName) {
            Intrinsics3.m34267g(fqName, "fqName");
            return annotations3.mo7216f(fqName) != null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    boolean mo7215E0(FqName fqName);

    /* JADX INFO: renamed from: f */
    AnnotationDescriptor mo7216f(FqName fqName);

    boolean isEmpty();
}
