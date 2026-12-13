package p008A7;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: A7.k, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u000f\u0010R\u001a\u0010\u0004\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0007\u001a\u0004\b\b\u0010\u0005R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\n8&X¦\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m34209d2 = {"LA7/k;", "V", "LA7/c;", "", "isLateinit", "()Z", "isLateinit$annotations", "()V", "isConst", "isConst$annotations", "LA7/k$b;", "getGetter", "()LA7/k$b;", "getGetter$annotations", "getter", "a", "b", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface KProperty4<V> extends KCallable<V> {

    /* JADX INFO: renamed from: A7.k$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m34209d2 = {"LA7/k$a;", "V", "", "LA7/k;", "b", "()LA7/k;", "property", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a<V> {
        /* JADX INFO: renamed from: b */
        KProperty4<V> mo227b();
    }

    /* JADX INFO: renamed from: A7.k$b */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, m34209d2 = {"LA7/k$b;", "V", "LA7/k$a;", "LA7/f;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b<V> extends a<V>, KFunction<V> {
    }

    b<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
