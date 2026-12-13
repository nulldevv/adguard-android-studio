package p094J3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: J3.s, reason: use source file name */
/* JADX INFO: compiled from: EventsDataSource.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LJ3/s;", "", "", "c", "()Ljava/lang/String;", "syntheticId", "g", "appType", "getVersion", "version", "a", "appLocale", "b", "systemLocale", "LJ3/n;", "e", "()LJ3/n;", "theme", "", "f", "()Z", "sendInteractionsAvailable", "LJ3/o;", DateTokenConverter.CONVERTER_KEY, "()LJ3/o;", "userAgent", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface EventsDataSource {
    /* JADX INFO: renamed from: a */
    String mo6785a();

    /* JADX INFO: renamed from: b */
    String mo6786b();

    /* JADX INFO: renamed from: c */
    String mo6787c();

    /* JADX INFO: renamed from: d */
    EventUserAgent2 mo6788d();

    /* JADX INFO: renamed from: e */
    EventTheme mo6789e();

    /* JADX INFO: renamed from: f */
    boolean mo6790f();

    /* JADX INFO: renamed from: g */
    String mo6791g();

    String getVersion();
}
