package com.adguard.mobile.multikit.common.p300ui.extension;

import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.b, reason: use source file name */
/* JADX INFO: compiled from: Commons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m34209d2 = {"LC3/a;", "a", "Le7/g;", "()LC3/a;", "ExtLog", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Commons {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f25255a = LazyJVM.m27662b(a.f25256e);

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.b$a */
    /* JADX INFO: compiled from: Commons.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/a;", "a", "()LC3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f25256e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("kit-ui.extension"));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator m23975a() {
        return (AsyncLoggerDecorator) f25255a.getValue();
    }
}
