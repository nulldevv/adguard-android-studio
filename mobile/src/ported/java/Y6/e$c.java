package Y6;

/** IoScheduler.java */
public final class e$c extends Y6.g {
    public long j;

    public e$c(java.util.concurrent.ThreadFactory threadFactory) {
        super(threadFactory);
        this.j = 0L;
    }

    public long i() {
        return this.j;
    }

    public void j(long value) {
        this.j = value;
    }
}
