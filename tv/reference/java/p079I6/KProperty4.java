package p079I6;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: I6.k, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u000f\u0010R\u001a\u0010\u0004\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0007\u001a\u0004\b\b\u0010\u0005R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\n8&X¦\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m19802d2 = {"LI6/k;", "V", "LI6/c;", "", "isLateinit", "()Z", "isLateinit$annotations", "()V", "isConst", "isConst$annotations", "LI6/k$b;", "getGetter", "()LI6/k$b;", "getGetter$annotations", "getter", "a", "b", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KProperty4<V> extends KCallable<V> {

    /* JADX INFO: renamed from: I6.k$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m19802d2 = {"LI6/k$a;", "V", "", "LI6/k;", "n", "()LI6/k;", "property", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a<V> {
        /* JADX INFO: renamed from: n */
        KProperty4<V> mo2459n();
    }

    /* JADX INFO: renamed from: I6.k$b */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, m19802d2 = {"LI6/k$b;", "V", "LI6/k$a;", "LI6/f;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b<V> extends a<V>, KFunction<V> {
    }

    b<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
