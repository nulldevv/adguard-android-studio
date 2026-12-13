package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.s */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LP8/s;", "LP8/p0;", "LP8/r;", "LP8/t;", "childJob", "<init>", "(LP8/t;)V", "", "cause", "Le7/E;", "t", "(Ljava/lang/Throwable;)V", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Z", "l", "LP8/t;", "LP8/n0;", "getParent", "()LP8/n0;", "parent", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1772s extends AbstractC1767p0 implements Job4 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Job6 childJob;

    public C1772s(Job6 job6) {
        this.childJob = job6;
    }

    @Override // p159P8.Job4
    /* JADX INFO: renamed from: d */
    public boolean mo10014d(Throwable cause) {
        return m10028u().mo9836C(cause);
    }

    @Override // p159P8.Job4
    public Job3 getParent() {
        return m10028u();
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo9832t(th);
        return Unit.f31232a;
    }

    @Override // p159P8.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo9832t(Throwable cause) {
        this.childJob.mo10027n(m10028u());
    }
}
