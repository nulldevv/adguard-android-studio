package p120N2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: N2.e, reason: use source file name */
/* JADX INFO: compiled from: ExperimentStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LN2/e;", "", "", "a", "()I", "version", "Lm6/E;", "b", "(I)V", "slot", "LN2/a;", DateTokenConverter.CONVERTER_KEY, "(I)LN2/a;", "assignment", "c", "(LN2/a;)V", "e", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ExperimentStorage {
    /* JADX INFO: renamed from: a */
    int mo4522a();

    /* JADX INFO: renamed from: b */
    void mo4523b(int version);

    /* JADX INFO: renamed from: c */
    void mo4524c(ExperimentAssignment assignment);

    /* JADX INFO: renamed from: d */
    ExperimentAssignment mo4525d(int slot);

    /* JADX INFO: renamed from: e */
    void mo4526e();
}
