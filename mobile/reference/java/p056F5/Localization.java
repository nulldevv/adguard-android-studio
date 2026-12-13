package p056F5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F5.f, reason: use source file name */
/* JADX INFO: compiled from: Localization.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"LF5/f;", "", "LF5/d;", "connector", "<init>", "(LF5/d;)V", "LF5/e;", "a", "()LF5/e;", "b", "LF5/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Localization {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocaleConnector connector;

    public Localization(LocaleConnector connector) {
        Intrinsics3.m34267g(connector, "connector");
        this.connector = connector;
    }

    /* JADX INFO: renamed from: a */
    public final LocaleInfo m3187a() {
        return this.connector.mo3179a();
    }

    /* JADX INFO: renamed from: b */
    public final LocaleInfo m3188b() {
        return this.connector.mo3180b();
    }
}
