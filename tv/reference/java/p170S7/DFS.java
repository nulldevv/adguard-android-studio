package p170S7;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: S7.b, reason: use source file name */
/* JADX INFO: compiled from: DFS.java */
/* JADX INFO: loaded from: classes3.dex */
public class DFS {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* JADX INFO: renamed from: S7.b$a */
    /* JADX INFO: compiled from: DFS.java */
    public static class a<N> extends b<N, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f5357a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f5358b;

        public a(Function1 function1, boolean[] zArr) {
            this.f5357a = function1;
            this.f5358b = zArr;
        }

        @Override // p170S7.DFS.b, p170S7.DFS.d
        /* JADX INFO: renamed from: c */
        public boolean mo5607c(N n9) {
            if (((Boolean) this.f5357a.invoke(n9)).booleanValue()) {
                this.f5358b[0] = true;
            }
            return !this.f5358b[0];
        }

        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo5606a() {
            return Boolean.valueOf(this.f5358b[0]);
        }
    }

    /* JADX INFO: renamed from: S7.b$c */
    /* JADX INFO: compiled from: DFS.java */
    public interface c<N> {
        /* JADX INFO: renamed from: a */
        Iterable<? extends N> mo5575a(N n9);
    }

    /* JADX INFO: renamed from: S7.b$d */
    /* JADX INFO: compiled from: DFS.java */
    public interface d<N, R> {
        /* JADX INFO: renamed from: a */
        R mo5606a();

        /* JADX INFO: renamed from: b */
        void mo6167b(N n9);

        /* JADX INFO: renamed from: c */
        boolean mo5607c(N n9);
    }

    /* JADX INFO: renamed from: S7.b$e */
    /* JADX INFO: compiled from: DFS.java */
    public interface e<N> {
        /* JADX INFO: renamed from: a */
        boolean mo6168a(N n9);
    }

    /* JADX INFO: renamed from: S7.b$f */
    /* JADX INFO: compiled from: DFS.java */
    public static class f<N> implements e<N> {

        /* JADX INFO: renamed from: a */
        public final Set<N> f5359a;

        public f() {
            this(new HashSet());
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m6169b(int i9) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // p170S7.DFS.e
        /* JADX INFO: renamed from: a */
        public boolean mo6168a(N n9) {
            return this.f5359a.add(n9);
        }

        public f(Set<N> set) {
            if (set == null) {
                m6169b(0);
            }
            this.f5359a = set;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6161a(int i9) {
        Object[] objArr = new Object[3];
        switch (i9) {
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
        switch (i9) {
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
    public static <N, R> R m6162b(Collection<N> collection, c<N> cVar, d<N, R> dVar) {
        if (collection == null) {
            m6161a(4);
        }
        if (cVar == null) {
            m6161a(5);
        }
        if (dVar == null) {
            m6161a(6);
        }
        return (R) m6163c(collection, cVar, new f(), dVar);
    }

    /* JADX INFO: renamed from: c */
    public static <N, R> R m6163c(Collection<N> collection, c<N> cVar, e<N> eVar, d<N, R> dVar) {
        if (collection == null) {
            m6161a(0);
        }
        if (cVar == null) {
            m6161a(1);
        }
        if (eVar == null) {
            m6161a(2);
        }
        if (dVar == null) {
            m6161a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            m6164d(it.next(), cVar, eVar, dVar);
        }
        return dVar.mo5606a();
    }

    /* JADX INFO: renamed from: d */
    public static <N> void m6164d(N n9, c<N> cVar, e<N> eVar, d<N, ?> dVar) {
        if (n9 == null) {
            m6161a(22);
        }
        if (cVar == null) {
            m6161a(23);
        }
        if (eVar == null) {
            m6161a(24);
        }
        if (dVar == null) {
            m6161a(25);
        }
        if (eVar.mo6168a(n9) && dVar.mo5607c(n9)) {
            Iterator<? extends N> it = cVar.mo5575a(n9).iterator();
            while (it.hasNext()) {
                m6164d(it.next(), cVar, eVar, dVar);
            }
            dVar.mo6167b(n9);
        }
    }

    /* JADX INFO: renamed from: e */
    public static <N> Boolean m6165e(Collection<N> collection, c<N> cVar, Function1<N, Boolean> function1) {
        if (collection == null) {
            m6161a(7);
        }
        if (cVar == null) {
            m6161a(8);
        }
        if (function1 == null) {
            m6161a(9);
        }
        return (Boolean) m6162b(collection, cVar, new a(function1, new boolean[1]));
    }

    /* JADX INFO: renamed from: S7.b$b */
    /* JADX INFO: compiled from: DFS.java */
    public static abstract class b<N, R> implements d<N, R> {
        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: c */
        public boolean mo5607c(N n9) {
            return true;
        }

        @Override // p170S7.DFS.d
        /* JADX INFO: renamed from: b */
        public void mo6167b(N n9) {
        }
    }
}
