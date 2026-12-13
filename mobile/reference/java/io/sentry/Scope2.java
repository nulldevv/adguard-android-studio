package io.sentry;

import io.sentry.protocol.App;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.e1, reason: use source file name */
/* JADX INFO: compiled from: Scope.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Scope2 implements IScope {

    /* JADX INFO: renamed from: a */
    public SentryLevel f35252a;

    /* JADX INFO: renamed from: b */
    public ITransaction f35253b;

    /* JADX INFO: renamed from: c */
    public String f35254c;

    /* JADX INFO: renamed from: d */
    public User f35255d;

    /* JADX INFO: renamed from: e */
    public String f35256e;

    /* JADX INFO: renamed from: f */
    public Request f35257f;

    /* JADX INFO: renamed from: g */
    public List<String> f35258g;

    /* JADX INFO: renamed from: h */
    public final Queue<Breadcrumb> f35259h;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f35260i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35261j;

    /* JADX INFO: renamed from: k */
    public List<EventProcessor> f35262k;

    /* JADX INFO: renamed from: l */
    public final SentryOptions f35263l;

    /* JADX INFO: renamed from: m */
    public volatile Session f35264m;

    /* JADX INFO: renamed from: n */
    public final Object f35265n;

    /* JADX INFO: renamed from: o */
    public final Object f35266o;

    /* JADX INFO: renamed from: p */
    public final Object f35267p;

    /* JADX INFO: renamed from: q */
    public Contexts f35268q;

    /* JADX INFO: renamed from: r */
    public List<Attachment> f35269r;

    /* JADX INFO: renamed from: s */
    public PropagationContext f35270s;

    /* JADX INFO: renamed from: t */
    public SentryId f35271t;

    /* JADX INFO: renamed from: io.sentry.e1$a */
    /* JADX INFO: compiled from: Scope.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31711a(PropagationContext propagationContext);
    }

    /* JADX INFO: renamed from: io.sentry.e1$b */
    /* JADX INFO: compiled from: Scope.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo31712a(Session session);
    }

    /* JADX INFO: renamed from: io.sentry.e1$c */
    /* JADX INFO: compiled from: Scope.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo30075a(ITransaction iTransaction);
    }

    /* JADX INFO: renamed from: io.sentry.e1$d */
    /* JADX INFO: compiled from: Scope.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Session f35272a;

        /* JADX INFO: renamed from: b */
        public final Session f35273b;

        public d(Session session, Session session2) {
            this.f35273b = session;
            this.f35272a = session2;
        }

        /* JADX INFO: renamed from: a */
        public Session m31713a() {
            return this.f35273b;
        }

        /* JADX INFO: renamed from: b */
        public Session m31714b() {
            return this.f35272a;
        }
    }

    public Scope2(SentryOptions sentryOptions) {
        this.f35258g = new ArrayList();
        this.f35260i = new ConcurrentHashMap();
        this.f35261j = new ConcurrentHashMap();
        this.f35262k = new CopyOnWriteArrayList();
        this.f35265n = new Object();
        this.f35266o = new Object();
        this.f35267p = new Object();
        this.f35268q = new Contexts();
        this.f35269r = new CopyOnWriteArrayList();
        this.f35271t = SentryId.f35597i;
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required.");
        this.f35263l = sentryOptions2;
        this.f35259h = m31709F(sentryOptions2.getMaxBreadcrumbs());
        this.f35270s = new PropagationContext();
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: A */
    public Request mo30383A() {
        return this.f35257f;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: B */
    public List<EventProcessor> mo30384B() {
        return this.f35262k;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: C */
    public String mo30385C() {
        ITransaction iTransaction = this.f35253b;
        return iTransaction != null ? iTransaction.getName() : this.f35254c;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: D */
    public void mo30386D(PropagationContext propagationContext) {
        this.f35270s = propagationContext;
        SpanContext spanContextM30498h = propagationContext.m30498h();
        Iterator<IScopeObserver> it = this.f35263l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30461g(spanContextM30498h, this);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m31708E() {
        this.f35259h.clear();
        Iterator<IScopeObserver> it = this.f35263l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30459e(this.f35259h);
        }
    }

    /* JADX INFO: renamed from: F */
    public final Queue<Breadcrumb> m31709F(int i10) {
        return i10 > 0 ? SynchronizedQueue.m30375c(new CircularFifoQueue(i10)) : SynchronizedQueue.m30375c(new DisabledQueue());
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: a */
    public void mo30387a(String str, String str2) {
        this.f35261j.put(str, str2);
        for (IScopeObserver iScopeObserver : this.f35263l.getScopeObservers()) {
            iScopeObserver.mo30455a(str, str2);
            iScopeObserver.mo30460f(this.f35261j);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: b */
    public void mo30388b(String str, String str2) {
        this.f35260i.put(str, str2);
        for (IScopeObserver iScopeObserver : this.f35263l.getScopeObservers()) {
            iScopeObserver.mo30456b(str, str2);
            iScopeObserver.mo30457c(this.f35260i);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m31710c() {
        this.f35269r.clear();
    }

    @Override // io.sentry.IScope
    public void clear() {
        this.f35252a = null;
        this.f35255d = null;
        this.f35257f = null;
        this.f35256e = null;
        this.f35258g.clear();
        m31708E();
        this.f35260i.clear();
        this.f35261j.clear();
        this.f35262k.clear();
        mo30390e();
        m31710c();
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: d */
    public void mo30389d(SentryId sentryId) {
        this.f35271t = sentryId;
        Iterator<IScopeObserver> it = this.f35263l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30458d(sentryId);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: e */
    public void mo30390e() {
        synchronized (this.f35266o) {
            this.f35253b = null;
        }
        this.f35254c = null;
        for (IScopeObserver iScopeObserver : this.f35263l.getScopeObservers()) {
            iScopeObserver.mo30463i(null);
            iScopeObserver.mo30461g(null, this);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: f */
    public Session mo30391f() {
        return this.f35264m;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: g */
    public Queue<Breadcrumb> mo30392g() {
        return this.f35259h;
    }

    @Override // io.sentry.IScope
    public Map<String, Object> getExtras() {
        return this.f35261j;
    }

    @Override // io.sentry.IScope
    public SentryLevel getLevel() {
        return this.f35252a;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: h */
    public void mo30393h(Breadcrumb breadcrumb, Hint hint) {
        if (breadcrumb == null) {
            return;
        }
        if (hint == null) {
            new Hint();
        }
        this.f35263l.getBeforeBreadcrumb();
        this.f35259h.add(breadcrumb);
        for (IScopeObserver iScopeObserver : this.f35263l.getScopeObservers()) {
            iScopeObserver.mo30464l(breadcrumb);
            iScopeObserver.mo30459e(this.f35259h);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: i */
    public ISpan mo30394i() {
        Span2 span2Mo30125l;
        ITransaction iTransaction = this.f35253b;
        return (iTransaction == null || (span2Mo30125l = iTransaction.mo30125l()) == null) ? iTransaction : span2Mo30125l;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public IScope clone() {
        return new Scope2(this);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: k */
    public ITransaction mo30396k() {
        return this.f35253b;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: l */
    public SentryId mo30397l() {
        return this.f35271t;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: m */
    public PropagationContext mo30398m() {
        return this.f35270s;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: n */
    public Session mo30399n() {
        Session session;
        synchronized (this.f35265n) {
            try {
                session = null;
                if (this.f35264m != null) {
                    this.f35264m.m30161c();
                    Session sessionClone = this.f35264m.clone();
                    this.f35264m = null;
                    session = sessionClone;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return session;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: o */
    public Session mo30400o(b bVar) {
        Session sessionClone;
        synchronized (this.f35265n) {
            try {
                bVar.mo31712a(this.f35264m);
                sessionClone = this.f35264m != null ? this.f35264m.clone() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sessionClone;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: p */
    public d mo30401p() {
        d dVar;
        synchronized (this.f35265n) {
            try {
                if (this.f35264m != null) {
                    this.f35264m.m30161c();
                }
                Session session = this.f35264m;
                dVar = null;
                if (this.f35263l.getRelease() != null) {
                    this.f35264m = new Session(this.f35263l.getDistinctId(), this.f35255d, this.f35263l.getEnvironment(), this.f35263l.getRelease());
                    dVar = new d(this.f35264m.clone(), session != null ? session.clone() : null);
                } else {
                    this.f35263l.getLogger().mo30037c(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: q */
    public void mo30402q(String str) {
        this.f35256e = str;
        Contexts contextsMo30405t = mo30405t();
        App appM31980a = contextsMo30405t.m31980a();
        if (appM31980a == null) {
            appM31980a = new App();
            contextsMo30405t.m31985f(appM31980a);
        }
        if (str == null) {
            appM31980a.m31974u(null);
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            appM31980a.m31974u(arrayList);
        }
        Iterator<IScopeObserver> it = this.f35263l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30462h(contextsMo30405t);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: r */
    public Map<String, String> mo30403r() {
        return CollectionUtils.m32706d(this.f35260i);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: s */
    public List<Attachment> mo30404s() {
        return new CopyOnWriteArrayList(this.f35269r);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: t */
    public Contexts mo30405t() {
        return this.f35268q;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: u */
    public PropagationContext mo30406u(a aVar) {
        PropagationContext propagationContext;
        synchronized (this.f35267p) {
            aVar.mo31711a(this.f35270s);
            propagationContext = new PropagationContext(this.f35270s);
        }
        return propagationContext;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: v */
    public String mo30407v() {
        return this.f35256e;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: w */
    public void mo30408w(c cVar) {
        synchronized (this.f35266o) {
            cVar.mo30075a(this.f35253b);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: x */
    public void mo30409x(ITransaction iTransaction) {
        synchronized (this.f35266o) {
            try {
                this.f35253b = iTransaction;
                for (IScopeObserver iScopeObserver : this.f35263l.getScopeObservers()) {
                    if (iTransaction != null) {
                        iScopeObserver.mo30463i(iTransaction.getName());
                        iScopeObserver.mo30461g(iTransaction.mo30130q(), this);
                    } else {
                        iScopeObserver.mo30463i(null);
                        iScopeObserver.mo30461g(null, this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: y */
    public List<String> mo30410y() {
        return this.f35258g;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: z */
    public User mo30411z() {
        return this.f35255d;
    }

    public Scope2(Scope2 scope2) {
        this.f35258g = new ArrayList();
        this.f35260i = new ConcurrentHashMap();
        this.f35261j = new ConcurrentHashMap();
        this.f35262k = new CopyOnWriteArrayList();
        this.f35265n = new Object();
        this.f35266o = new Object();
        this.f35267p = new Object();
        this.f35268q = new Contexts();
        this.f35269r = new CopyOnWriteArrayList();
        this.f35271t = SentryId.f35597i;
        this.f35253b = scope2.f35253b;
        this.f35254c = scope2.f35254c;
        this.f35264m = scope2.f35264m;
        this.f35263l = scope2.f35263l;
        this.f35252a = scope2.f35252a;
        User user = scope2.f35255d;
        this.f35255d = user != null ? new User(user) : null;
        this.f35256e = scope2.f35256e;
        this.f35271t = scope2.f35271t;
        Request request = scope2.f35257f;
        this.f35257f = request != null ? new Request(request) : null;
        this.f35258g = new ArrayList(scope2.f35258g);
        this.f35262k = new CopyOnWriteArrayList(scope2.f35262k);
        Breadcrumb[] breadcrumbArr = (Breadcrumb[]) scope2.f35259h.toArray(new Breadcrumb[0]);
        Queue<Breadcrumb> queueM31709F = m31709F(scope2.f35263l.getMaxBreadcrumbs());
        for (Breadcrumb breadcrumb : breadcrumbArr) {
            queueM31709F.add(new Breadcrumb(breadcrumb));
        }
        this.f35259h = queueM31709F;
        Map<String, String> map = scope2.f35260i;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f35260i = concurrentHashMap;
        Map<String, Object> map2 = scope2.f35261j;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.f35261j = concurrentHashMap2;
        this.f35268q = new Contexts(scope2.f35268q);
        this.f35269r = new CopyOnWriteArrayList(scope2.f35269r);
        this.f35270s = new PropagationContext(scope2.f35270s);
    }
}
