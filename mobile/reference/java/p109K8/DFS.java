package p109K8;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: K8.b, reason: use source file name */
/* JADX INFO: compiled from: DFS.java */
/* JADX INFO: loaded from: classes3.dex */
public class DFS {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* JADX INFO: renamed from: K8.b$a */
    /* JADX INFO: compiled from: DFS.java */
    public static class a<N> extends b<N, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f6148a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f6149b;

        public a(Function1 function1, boolean[] zArr) {
            this.f6148a = function1;
            this.f6149b = zArr;
        }

        @Override // p109K8.DFS.b, p109K8.DFS.d
        /* JADX INFO: renamed from: c */
        public boolean mo6457c(N n10) {
            if (((Boolean) this.f6148a.invoke(n10)).booleanValue()) {
                this.f6149b[0] = true;
            }
            return !this.f6149b[0];
        }

        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo6456a() {
            return Boolean.valueOf(this.f6149b[0]);
        }
    }

    /* JADX INFO: renamed from: K8.b$c */
    /* JADX INFO: compiled from: DFS.java */
    public interface c<N> {
        /* JADX INFO: renamed from: a */
        Iterable<? extends N> mo6424a(N n10);
    }

    /* JADX INFO: renamed from: K8.b$d */
    /* JADX INFO: compiled from: DFS.java */
    public interface d<N, R> {
        /* JADX INFO: renamed from: a */
        R mo6456a();

        /* JADX INFO: renamed from: b */
        void mo7241b(N n10);

        /* JADX INFO: renamed from: c */
        boolean mo6457c(N n10);
    }

    /* JADX INFO: renamed from: K8.b$e */
    /* JADX INFO: compiled from: DFS.java */
    public interface e<N> {
        /* JADX INFO: renamed from: a */
        boolean mo7242a(N n10);
    }

    /* JADX INFO: renamed from: K8.b$f */
    /* JADX INFO: compiled from: DFS.java */
    public static class f<N> implements e<N> {

        /* JADX INFO: renamed from: a */
        public final Set<N> f6150a;

        public f() {
            this(new HashSet());
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m7243b(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // p109K8.DFS.e
        /* JADX INFO: renamed from: a */
        public boolean mo7242a(N n10) {
            return this.f6150a.add(n10);
        }

        public f(Set<N> set) {
            if (set == null) {
                m7243b(0);
            }
            this.f6150a = set;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7235a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static <N, R> R m7236b(Collection<N> collection, c<N> cVar, d<N, R> dVar) {
        if (collection == null) {
            m7235a(4);
        }
        if (cVar == null) {
            m7235a(5);
        }
        if (dVar == null) {
            m7235a(6);
        }
        return (R) m7237c(collection, cVar, new f(), dVar);
    }

    /* JADX INFO: renamed from: c */
    public static <N, R> R m7237c(Collection<N> collection, c<N> cVar, e<N> eVar, d<N, R> dVar) {
        if (collection == null) {
            m7235a(0);
        }
        if (cVar == null) {
            m7235a(1);
        }
        if (eVar == null) {
            m7235a(2);
        }
        if (dVar == null) {
            m7235a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            m7238d(it.next(), cVar, eVar, dVar);
        }
        return dVar.mo6456a();
    }

    /* JADX INFO: renamed from: d */
    public static <N> void m7238d(N n10, c<N> cVar, e<N> eVar, d<N, ?> dVar) {
        if (n10 == null) {
            m7235a(22);
        }
        if (cVar == null) {
            m7235a(23);
        }
        if (eVar == null) {
            m7235a(24);
        }
        if (dVar == null) {
            m7235a(25);
        }
        if (eVar.mo7242a(n10) && dVar.mo6457c(n10)) {
            Iterator<? extends N> it = cVar.mo6424a(n10).iterator();
            while (it.hasNext()) {
                m7238d(it.next(), cVar, eVar, dVar);
            }
            dVar.mo7241b(n10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static <N> Boolean m7239e(Collection<N> collection, c<N> cVar, Function1<N, Boolean> function1) {
        if (collection == null) {
            m7235a(7);
        }
        if (cVar == null) {
            m7235a(8);
        }
        if (function1 == null) {
            m7235a(9);
        }
        return (Boolean) m7236b(collection, cVar, new a(function1, new boolean[1]));
    }

    /* JADX INFO: renamed from: K8.b$b */
    /* JADX INFO: compiled from: DFS.java */
    public static abstract class b<N, R> implements d<N, R> {
        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: c */
        public boolean mo6457c(N n10) {
            return true;
        }

        @Override // p109K8.DFS.d
        /* JADX INFO: renamed from: b */
        public void mo7241b(N n10) {
        }
    }
}
