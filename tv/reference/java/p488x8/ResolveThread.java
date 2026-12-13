package p488x8;

/* JADX INFO: renamed from: x8.x0, reason: use source file name */
/* JADX INFO: compiled from: ResolveThread.java */
/* JADX INFO: loaded from: classes3.dex */
public class ResolveThread extends Thread {

    /* JADX INFO: renamed from: e */
    public Message4 f21690e;

    /* JADX INFO: renamed from: i */
    public Object f21691i;

    /* JADX INFO: renamed from: j */
    public ResolverListener f21692j;

    /* JADX INFO: renamed from: k */
    public Resolver2 f21693k;

    public ResolveThread(Resolver2 resolver2, Message4 message4, Object obj, ResolverListener resolverListener) {
        this.f21693k = resolver2;
        this.f21690e = message4;
        this.f21691i = obj;
        this.f21692j = resolverListener;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f21692j.mo25791b(this.f21691i, this.f21693k.mo25844b(this.f21690e));
        } catch (Exception e9) {
            this.f21692j.mo25790a(this.f21691i, e9);
        }
    }
}
