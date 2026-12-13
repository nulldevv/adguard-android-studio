package p215X7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.s */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LX7/s;", "LX7/p0;", "LX7/r;", "LX7/t;", "childJob", "<init>", "(LX7/t;)V", "", "cause", "Lm6/E;", "t", "(Ljava/lang/Throwable;)V", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Z", "l", "LX7/t;", "LX7/n0;", "getParent", "()LX7/n0;", "parent", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1847s extends AbstractC1842p0 implements Job4 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Job6 childJob;

    public C1847s(Job6 job6) {
        this.childJob = job6;
    }

    @Override // p215X7.Job4
    /* JADX INFO: renamed from: d */
    public boolean mo8003d(Throwable cause) {
        return m8017u().mo7825D(cause);
    }

    @Override // p215X7.Job4
    public Job3 getParent() {
        return m8017u();
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo7821t(th);
        return Unit.f18551a;
    }

    @Override // p215X7.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo7821t(Throwable cause) {
        this.childJob.mo8016o(m8017u());
    }
}
