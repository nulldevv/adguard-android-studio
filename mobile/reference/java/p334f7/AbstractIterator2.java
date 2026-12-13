package p334f7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p499u7.KMarkers;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: f7.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractIterator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH$¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lf7/b;", "T", "", "<init>", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "Le7/E;", "a", "value", "c", "(Ljava/lang/Object;)V", "b", DateTokenConverter.CONVERTER_KEY, "Lf7/a0;", "e", "Lf7/a0;", "state", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "nextValue", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractIterator2<T> implements Iterator<T>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public AbstractIterator state = AbstractIterator.NotReady;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public T nextValue;

    /* JADX INFO: renamed from: f7.b$a */
    /* JADX INFO: compiled from: AbstractIterator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31921a;

        static {
            int[] iArr = new int[AbstractIterator.values().length];
            try {
                iArr[AbstractIterator.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractIterator.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31921a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4472a();

    /* JADX INFO: renamed from: b */
    public final void m28335b() {
        this.state = AbstractIterator.Done;
    }

    /* JADX INFO: renamed from: c */
    public final void m28336c(T value) {
        this.nextValue = value;
        this.state = AbstractIterator.Ready;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28337d() {
        this.state = AbstractIterator.Failed;
        mo4472a();
        return this.state == AbstractIterator.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        AbstractIterator abstractIterator = this.state;
        if (abstractIterator == AbstractIterator.Failed) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i10 = a.f31921a[abstractIterator.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return m28337d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.state = AbstractIterator.NotReady;
        return this.nextValue;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
