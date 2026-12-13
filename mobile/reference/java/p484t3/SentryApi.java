package p484t3;

import java.util.Map;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: t3.e, reason: use source file name */
/* JADX INFO: compiled from: SentryApi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lt3/e;", "", "Lkotlin/Function1;", "Lt3/f;", "Le7/E;", "configure", "Lkotlin/Function0;", "Lt3/a;", "beforeSendCallback", "b", "(Lkotlin/jvm/functions/Function1;Lt7/a;)V", "close", "()V", "", "isEnabled", "()Z", "", "", "tags", "extras", "a", "(Ljava/util/Map;Ljava/util/Map;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SentryApi {
    /* JADX INFO: renamed from: a */
    void mo38084a(Map<String, String> tags, Map<String, String> extras);

    /* JADX INFO: renamed from: b */
    void mo38085b(Function1<? super SentryStartOptionsConfig, Unit> configure, InterfaceC10177a<BeforeSendData> beforeSendCallback);

    void close();

    boolean isEnabled();
}
