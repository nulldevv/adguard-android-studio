package p353k3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteDbStatement;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p016B6.InterfaceC0107a;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k3.h, reason: use source file name */
/* JADX INFO: compiled from: RowIteratorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001c"}, m19802d2 = {"Lk3/h;", "Lk3/g;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "stmt", "<init>", "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V", "", "hasNext", "()Z", "Lk3/e;", "N", "()Lk3/e;", "X", "Lm6/E;", "close", "()V", "", "iterator", "()Ljava/util/Iterator;", "e", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", IntegerTokenConverter.CONVERTER_KEY, "Z", "closed", "j", "stepped", "k", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RowIteratorImpl implements RowIterator {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f16648l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(RowIteratorImpl.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SqliteDbStatement stmt;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean stepped;

    /* JADX INFO: renamed from: k3.h$b */
    /* JADX INFO: compiled from: RowIteratorImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f16652e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Statement finalized and iterator closed";
        }
    }

    public RowIteratorImpl(SqliteDbStatement stmt) {
        Intrinsics.m19859f(stmt, "stmt");
        this.stmt = stmt;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Row2 next() {
        Row2 row2Mo19273X = mo19273X();
        if (row2Mo19273X != null) {
            return row2Mo19273X;
        }
        throw new NoSuchElementException();
    }

    @Override // p353k3.RowIterator
    /* JADX INFO: renamed from: X */
    public Row2 mo19273X() {
        if (this.closed || !hasNext()) {
            return null;
        }
        try {
            RowImpl rowImpl = new RowImpl(this.stmt);
            this.stepped = false;
            return rowImpl;
        } catch (Throwable th) {
            f16648l.mo1491c("Error in next(): " + th.getMessage(), th);
            close();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.stmt.m11848f();
        this.closed = true;
        f16648l.mo1493e(b.f16652e);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.stepped) {
            return true;
        }
        if (this.closed) {
            return false;
        }
        boolean zM11849g = this.stmt.m11849g();
        this.stepped = true;
        if (zM11849g) {
            return true;
        }
        close();
        return false;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.lang.Iterable
    public Iterator<Row2> iterator() {
        return this;
    }
}
