package io.sentry;

import io.sentry.util.Objects;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: renamed from: io.sentry.R2, reason: use source file name */
/* JADX INFO: compiled from: Stack.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Stack {

    /* JADX INFO: renamed from: a */
    public final Deque<a> f14229a;

    /* JADX INFO: renamed from: b */
    public final ILogger f14230b;

    public Stack(ILogger iLogger, a aVar) {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        this.f14229a = linkedBlockingDeque;
        this.f14230b = (ILogger) Objects.m18574c(iLogger, "logger is required");
        linkedBlockingDeque.push((a) Objects.m18574c(aVar, "rootStackItem is required"));
    }

    /* JADX INFO: renamed from: a */
    public a m16167a() {
        return this.f14229a.peek();
    }

    /* JADX INFO: renamed from: b */
    public void m16168b(a aVar) {
        this.f14229a.push(aVar);
    }

    /* JADX INFO: renamed from: io.sentry.R2$a */
    /* JADX INFO: compiled from: Stack.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final SentryOptions f14231a;

        /* JADX INFO: renamed from: b */
        public volatile ISentryClient f14232b;

        /* JADX INFO: renamed from: c */
        public volatile IScope f14233c;

        public a(SentryOptions sentryOptions, ISentryClient iSentryClient, IScope iScope) {
            this.f14232b = (ISentryClient) Objects.m18574c(iSentryClient, "ISentryClient is required.");
            this.f14233c = (IScope) Objects.m18574c(iScope, "Scope is required.");
            this.f14231a = (SentryOptions) Objects.m18574c(sentryOptions, "Options is required");
        }

        /* JADX INFO: renamed from: a */
        public ISentryClient m16169a() {
            return this.f14232b;
        }

        /* JADX INFO: renamed from: b */
        public SentryOptions m16170b() {
            return this.f14231a;
        }

        /* JADX INFO: renamed from: c */
        public IScope m16171c() {
            return this.f14233c;
        }

        public a(a aVar) {
            this.f14231a = aVar.f14231a;
            this.f14232b = aVar.f14232b;
            this.f14233c = aVar.f14233c.clone();
        }
    }

    public Stack(Stack stack) {
        this(stack.f14230b, new a(stack.f14229a.getLast()));
        Iterator<a> itDescendingIterator = stack.f14229a.descendingIterator();
        if (itDescendingIterator.hasNext()) {
            itDescendingIterator.next();
        }
        while (itDescendingIterator.hasNext()) {
            m16168b(new a(itDescendingIterator.next()));
        }
    }
}
