package p501u9;

/* JADX INFO: renamed from: u9.x0, reason: use source file name */
/* JADX INFO: compiled from: ResolveThread.java */
/* JADX INFO: loaded from: classes3.dex */
public class ResolveThread extends Thread {

    /* JADX INFO: renamed from: e */
    public Message4 f40598e;

    /* JADX INFO: renamed from: i */
    public Object f40599i;

    /* JADX INFO: renamed from: j */
    public ResolverListener f40600j;

    /* JADX INFO: renamed from: k */
    public Resolver2 f40601k;

    public ResolveThread(Resolver2 resolver2, Message4 message4, Object obj, ResolverListener resolverListener) {
        this.f40601k = resolver2;
        this.f40598e = message4;
        this.f40599i = obj;
        this.f40600j = resolverListener;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f40600j.mo38478a(this.f40599i, this.f40601k.mo38534d(this.f40598e));
        } catch (Exception e10) {
            this.f40600j.mo38479b(this.f40599i, e10);
        }
    }
}
