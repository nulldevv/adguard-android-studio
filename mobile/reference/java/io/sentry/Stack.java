package io.sentry;

import io.sentry.util.Objects;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: renamed from: io.sentry.R2, reason: use source file name */
/* JADX INFO: compiled from: Stack.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Stack {

    /* JADX INFO: renamed from: a */
    public final Deque<a> f34081a;

    /* JADX INFO: renamed from: b */
    public final ILogger f34082b;

    public Stack(ILogger iLogger, a aVar) {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        this.f34081a = linkedBlockingDeque;
        this.f34082b = (ILogger) Objects.m32754c(iLogger, "logger is required");
        linkedBlockingDeque.push((a) Objects.m32754c(aVar, "rootStackItem is required"));
    }

    /* JADX INFO: renamed from: a */
    public a m30347a() {
        return this.f34081a.peek();
    }

    /* JADX INFO: renamed from: b */
    public void m30348b(a aVar) {
        this.f34081a.push(aVar);
    }

    /* JADX INFO: renamed from: io.sentry.R2$a */
    /* JADX INFO: compiled from: Stack.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final SentryOptions f34083a;

        /* JADX INFO: renamed from: b */
        public volatile ISentryClient f34084b;

        /* JADX INFO: renamed from: c */
        public volatile IScope f34085c;

        public a(SentryOptions sentryOptions, ISentryClient iSentryClient, IScope iScope) {
            this.f34084b = (ISentryClient) Objects.m32754c(iSentryClient, "ISentryClient is required.");
            this.f34085c = (IScope) Objects.m32754c(iScope, "Scope is required.");
            this.f34083a = (SentryOptions) Objects.m32754c(sentryOptions, "Options is required");
        }

        /* JADX INFO: renamed from: a */
        public ISentryClient m30349a() {
            return this.f34084b;
        }

        /* JADX INFO: renamed from: b */
        public SentryOptions m30350b() {
            return this.f34083a;
        }

        /* JADX INFO: renamed from: c */
        public IScope m30351c() {
            return this.f34085c;
        }

        public a(a aVar) {
            this.f34083a = aVar.f34083a;
            this.f34084b = aVar.f34084b;
            this.f34085c = aVar.f34085c.clone();
        }
    }

    public Stack(Stack stack) {
        this(stack.f34082b, new a(stack.f34081a.getLast()));
        Iterator<a> itDescendingIterator = stack.f34081a.descendingIterator();
        if (itDescendingIterator.hasNext()) {
            itDescendingIterator.next();
        }
        while (itDescendingIterator.hasNext()) {
            m30348b(new a(itDescendingIterator.next()));
        }
    }
}
