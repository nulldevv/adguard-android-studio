package com.adguard.mobile.multikit.common.p274ui.extension;

import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.b, reason: use source file name */
/* JADX INFO: compiled from: Commons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"LF2/a;", "a", "Lm6/g;", "()LF2/a;", "ExtLog", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Commons3 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f10936a = LazyJVM.m21605a(a.f10937e);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.b$a */
    /* JADX INFO: compiled from: Commons.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF2/a;", "a", "()LF2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f10937e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f1319a.m1581a("kit-ui.extension"));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator m12037a() {
        return (AsyncLoggerDecorator) f10936a.getValue();
    }
}
