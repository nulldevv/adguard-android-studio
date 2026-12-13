package p472w2;

import java.util.Map;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: w2.e, reason: use source file name */
/* JADX INFO: compiled from: SentryApi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw2/e;", "", "Lkotlin/Function1;", "Lw2/f;", "Lm6/E;", "configure", "Lkotlin/Function0;", "Lw2/a;", "beforeSendCallback", "b", "(Lkotlin/jvm/functions/Function1;LB6/a;)V", "close", "()V", "", "isEnabled", "()Z", "", "", "tags", "extras", "a", "(Ljava/util/Map;Ljava/util/Map;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface SentryApi {
    /* JADX INFO: renamed from: a */
    void mo23844a(Map<String, String> tags, Map<String, String> extras);

    /* JADX INFO: renamed from: b */
    void mo23845b(Function1<? super SentryStartOptionsConfig, Unit> configure, InterfaceC0107a<BeforeSendData> beforeSendCallback);

    void close();

    boolean isEnabled();
}
