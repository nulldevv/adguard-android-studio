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
/* JADX INFO: loaded from: classes2.dex */
public final class Scope2 implements IScope {

    /* JADX INFO: renamed from: a */
    public SentryLevel f15400a;

    /* JADX INFO: renamed from: b */
    public ITransaction f15401b;

    /* JADX INFO: renamed from: c */
    public String f15402c;

    /* JADX INFO: renamed from: d */
    public User f15403d;

    /* JADX INFO: renamed from: e */
    public String f15404e;

    /* JADX INFO: renamed from: f */
    public Request f15405f;

    /* JADX INFO: renamed from: g */
    public List<String> f15406g;

    /* JADX INFO: renamed from: h */
    public final Queue<Breadcrumb> f15407h;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f15408i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15409j;

    /* JADX INFO: renamed from: k */
    public List<EventProcessor> f15410k;

    /* JADX INFO: renamed from: l */
    public final SentryOptions f15411l;

    /* JADX INFO: renamed from: m */
    public volatile Session f15412m;

    /* JADX INFO: renamed from: n */
    public final Object f15413n;

    /* JADX INFO: renamed from: o */
    public final Object f15414o;

    /* JADX INFO: renamed from: p */
    public final Object f15415p;

    /* JADX INFO: renamed from: q */
    public Contexts f15416q;

    /* JADX INFO: renamed from: r */
    public List<Attachment> f15417r;

    /* JADX INFO: renamed from: s */
    public PropagationContext f15418s;

    /* JADX INFO: renamed from: t */
    public SentryId f15419t;

    /* JADX INFO: renamed from: io.sentry.e1$a */
    /* JADX INFO: compiled from: Scope.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo17531a(PropagationContext propagationContext);
    }

    /* JADX INFO: renamed from: io.sentry.e1$b */
    /* JADX INFO: compiled from: Scope.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo17532a(Session session);
    }

    /* JADX INFO: renamed from: io.sentry.e1$c */
    /* JADX INFO: compiled from: Scope.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo15895a(ITransaction iTransaction);
    }

    /* JADX INFO: renamed from: io.sentry.e1$d */
    /* JADX INFO: compiled from: Scope.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Session f15420a;

        /* JADX INFO: renamed from: b */
        public final Session f15421b;

        public d(Session session, Session session2) {
            this.f15421b = session;
            this.f15420a = session2;
        }

        /* JADX INFO: renamed from: a */
        public Session m17533a() {
            return this.f15421b;
        }

        /* JADX INFO: renamed from: b */
        public Session m17534b() {
            return this.f15420a;
        }
    }

    public Scope2(SentryOptions sentryOptions) {
        this.f15406g = new ArrayList();
        this.f15408i = new ConcurrentHashMap();
        this.f15409j = new ConcurrentHashMap();
        this.f15410k = new CopyOnWriteArrayList();
        this.f15413n = new Object();
        this.f15414o = new Object();
        this.f15415p = new Object();
        this.f15416q = new Contexts();
        this.f15417r = new CopyOnWriteArrayList();
        this.f15419t = SentryId.f15745i;
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required.");
        this.f15411l = sentryOptions2;
        this.f15407h = m17529F(sentryOptions2.getMaxBreadcrumbs());
        this.f15418s = new PropagationContext();
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: A */
    public Request mo16203A() {
        return this.f15405f;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: B */
    public List<EventProcessor> mo16204B() {
        return this.f15410k;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: C */
    public String mo16205C() {
        ITransaction iTransaction = this.f15401b;
        return iTransaction != null ? iTransaction.getName() : this.f15402c;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: D */
    public void mo16206D(PropagationContext propagationContext) {
        this.f15418s = propagationContext;
        SpanContext spanContextM16318h = propagationContext.m16318h();
        Iterator<IScopeObserver> it = this.f15411l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo16281g(spanContextM16318h, this);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m17528E() {
        this.f15407h.clear();
        Iterator<IScopeObserver> it = this.f15411l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo16279e(this.f15407h);
        }
    }

    /* JADX INFO: renamed from: F */
    public final Queue<Breadcrumb> m17529F(int i9) {
        return i9 > 0 ? SynchronizedQueue.m16195c(new CircularFifoQueue(i9)) : SynchronizedQueue.m16195c(new DisabledQueue());
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: a */
    public void mo16207a(String str, String str2) {
        this.f15409j.put(str, str2);
        for (IScopeObserver iScopeObserver : this.f15411l.getScopeObservers()) {
            iScopeObserver.mo16275a(str, str2);
            iScopeObserver.mo16280f(this.f15409j);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: b */
    public void mo16208b(String str, String str2) {
        this.f15408i.put(str, str2);
        for (IScopeObserver iScopeObserver : this.f15411l.getScopeObservers()) {
            iScopeObserver.mo16276b(str, str2);
            iScopeObserver.mo16277c(this.f15408i);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17530c() {
        this.f15417r.clear();
    }

    @Override // io.sentry.IScope
    public void clear() {
        this.f15400a = null;
        this.f15403d = null;
        this.f15405f = null;
        this.f15404e = null;
        this.f15406g.clear();
        m17528E();
        this.f15408i.clear();
        this.f15409j.clear();
        this.f15410k.clear();
        mo16210e();
        m17530c();
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: d */
    public void mo16209d(SentryId sentryId) {
        this.f15419t = sentryId;
        Iterator<IScopeObserver> it = this.f15411l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo16278d(sentryId);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: e */
    public void mo16210e() {
        synchronized (this.f15414o) {
            this.f15401b = null;
        }
        this.f15402c = null;
        for (IScopeObserver iScopeObserver : this.f15411l.getScopeObservers()) {
            iScopeObserver.mo16283i(null);
            iScopeObserver.mo16281g(null, this);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: f */
    public Session mo16211f() {
        return this.f15412m;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: g */
    public Queue<Breadcrumb> mo16212g() {
        return this.f15407h;
    }

    @Override // io.sentry.IScope
    public Map<String, Object> getExtras() {
        return this.f15409j;
    }

    @Override // io.sentry.IScope
    public SentryLevel getLevel() {
        return this.f15400a;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: h */
    public void mo16213h(Breadcrumb breadcrumb, Hint hint) {
        if (breadcrumb == null) {
            return;
        }
        if (hint == null) {
            new Hint();
        }
        this.f15411l.getBeforeBreadcrumb();
        this.f15407h.add(breadcrumb);
        for (IScopeObserver iScopeObserver : this.f15411l.getScopeObservers()) {
            iScopeObserver.mo16284l(breadcrumb);
            iScopeObserver.mo16279e(this.f15407h);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: i */
    public ISpan mo16214i() {
        Span2 span2Mo15945l;
        ITransaction iTransaction = this.f15401b;
        return (iTransaction == null || (span2Mo15945l = iTransaction.mo15945l()) == null) ? iTransaction : span2Mo15945l;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public IScope clone() {
        return new Scope2(this);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: k */
    public ITransaction mo16216k() {
        return this.f15401b;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: l */
    public SentryId mo16217l() {
        return this.f15419t;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: m */
    public PropagationContext mo16218m() {
        return this.f15418s;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: n */
    public Session mo16219n() {
        Session session;
        synchronized (this.f15413n) {
            try {
                session = null;
                if (this.f15412m != null) {
                    this.f15412m.m15981c();
                    Session sessionClone = this.f15412m.clone();
                    this.f15412m = null;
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
    public Session mo16220o(b bVar) {
        Session sessionClone;
        synchronized (this.f15413n) {
            try {
                bVar.mo17532a(this.f15412m);
                sessionClone = this.f15412m != null ? this.f15412m.clone() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sessionClone;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: p */
    public d mo16221p() {
        d dVar;
        synchronized (this.f15413n) {
            try {
                if (this.f15412m != null) {
                    this.f15412m.m15981c();
                }
                Session session = this.f15412m;
                dVar = null;
                if (this.f15411l.getRelease() != null) {
                    this.f15412m = new Session(this.f15411l.getDistinctId(), this.f15403d, this.f15411l.getEnvironment(), this.f15411l.getRelease());
                    dVar = new d(this.f15412m.clone(), session != null ? session.clone() : null);
                } else {
                    this.f15411l.getLogger().mo15857c(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: q */
    public void mo16222q(String str) {
        this.f15404e = str;
        Contexts contextsMo16225t = mo16225t();
        App appM17800a = contextsMo16225t.m17800a();
        if (appM17800a == null) {
            appM17800a = new App();
            contextsMo16225t.m17805f(appM17800a);
        }
        if (str == null) {
            appM17800a.m17794u(null);
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            appM17800a.m17794u(arrayList);
        }
        Iterator<IScopeObserver> it = this.f15411l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo16282h(contextsMo16225t);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: r */
    public Map<String, String> mo16223r() {
        return CollectionUtils.m18526d(this.f15408i);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: s */
    public List<Attachment> mo16224s() {
        return new CopyOnWriteArrayList(this.f15417r);
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: t */
    public Contexts mo16225t() {
        return this.f15416q;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: u */
    public PropagationContext mo16226u(a aVar) {
        PropagationContext propagationContext;
        synchronized (this.f15415p) {
            aVar.mo17531a(this.f15418s);
            propagationContext = new PropagationContext(this.f15418s);
        }
        return propagationContext;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: v */
    public String mo16227v() {
        return this.f15404e;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: w */
    public void mo16228w(c cVar) {
        synchronized (this.f15414o) {
            cVar.mo15895a(this.f15401b);
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: x */
    public void mo16229x(ITransaction iTransaction) {
        synchronized (this.f15414o) {
            try {
                this.f15401b = iTransaction;
                for (IScopeObserver iScopeObserver : this.f15411l.getScopeObservers()) {
                    if (iTransaction != null) {
                        iScopeObserver.mo16283i(iTransaction.getName());
                        iScopeObserver.mo16281g(iTransaction.mo15950q(), this);
                    } else {
                        iScopeObserver.mo16283i(null);
                        iScopeObserver.mo16281g(null, this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: y */
    public List<String> mo16230y() {
        return this.f15406g;
    }

    @Override // io.sentry.IScope
    /* JADX INFO: renamed from: z */
    public User mo16231z() {
        return this.f15403d;
    }

    public Scope2(Scope2 scope2) {
        this.f15406g = new ArrayList();
        this.f15408i = new ConcurrentHashMap();
        this.f15409j = new ConcurrentHashMap();
        this.f15410k = new CopyOnWriteArrayList();
        this.f15413n = new Object();
        this.f15414o = new Object();
        this.f15415p = new Object();
        this.f15416q = new Contexts();
        this.f15417r = new CopyOnWriteArrayList();
        this.f15419t = SentryId.f15745i;
        this.f15401b = scope2.f15401b;
        this.f15402c = scope2.f15402c;
        this.f15412m = scope2.f15412m;
        this.f15411l = scope2.f15411l;
        this.f15400a = scope2.f15400a;
        User user = scope2.f15403d;
        this.f15403d = user != null ? new User(user) : null;
        this.f15404e = scope2.f15404e;
        this.f15419t = scope2.f15419t;
        Request request = scope2.f15405f;
        this.f15405f = request != null ? new Request(request) : null;
        this.f15406g = new ArrayList(scope2.f15406g);
        this.f15410k = new CopyOnWriteArrayList(scope2.f15410k);
        Breadcrumb[] breadcrumbArr = (Breadcrumb[]) scope2.f15407h.toArray(new Breadcrumb[0]);
        Queue<Breadcrumb> queueM17529F = m17529F(scope2.f15411l.getMaxBreadcrumbs());
        for (Breadcrumb breadcrumb : breadcrumbArr) {
            queueM17529F.add(new Breadcrumb(breadcrumb));
        }
        this.f15407h = queueM17529F;
        Map<String, String> map = scope2.f15408i;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f15408i = concurrentHashMap;
        Map<String, Object> map2 = scope2.f15409j;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.f15409j = concurrentHashMap2;
        this.f15416q = new Contexts(scope2.f15416q);
        this.f15417r = new CopyOnWriteArrayList(scope2.f15417r);
        this.f15418s = new PropagationContext(scope2.f15418s);
    }
}
