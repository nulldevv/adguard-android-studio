package p353h4;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteDbStatement;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h4.h, reason: use source file name */
/* JADX INFO: compiled from: RowIteratorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001c"}, m34209d2 = {"Lh4/h;", "Lh4/g;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "stmt", "<init>", "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V", "", "hasNext", "()Z", "Lh4/e;", "N", "()Lh4/e;", "V", "Le7/E;", "close", "()V", "", "iterator", "()Ljava/util/Iterator;", "e", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", IntegerTokenConverter.CONVERTER_KEY, "Z", "closed", "j", "stepped", "k", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RowIteratorImpl implements RowIterator {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f32806l = LoggerFactory.f756a.m1215b(Reflection.m34216b(RowIteratorImpl.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SqliteDbStatement stmt;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean stepped;

    /* JADX INFO: renamed from: h4.h$b */
    /* JADX INFO: compiled from: RowIteratorImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f32810e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Statement finalized and iterator closed";
        }
    }

    public RowIteratorImpl(SqliteDbStatement stmt) {
        Intrinsics3.m34267g(stmt, "stmt");
        this.stmt = stmt;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Row2 next() {
        Row2 row2Mo29553V = mo29553V();
        if (row2Mo29553V != null) {
            return row2Mo29553V;
        }
        throw new NoSuchElementException();
    }

    @Override // p353h4.RowIterator
    /* JADX INFO: renamed from: V */
    public Row2 mo29553V() {
        if (this.closed || !hasNext()) {
            return null;
        }
        try {
            RowImpl rowImpl = new RowImpl(this.stmt);
            this.stepped = false;
            return rowImpl;
        } catch (Throwable th) {
            f32806l.mo1121b("Error in next(): " + th.getMessage(), th);
            close();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.stmt.m23771f();
        this.closed = true;
        f32806l.mo1123d(b.f32810e);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.stepped) {
            return true;
        }
        if (this.closed) {
            return false;
        }
        boolean zM23772g = this.stmt.m23772g();
        this.stepped = true;
        if (zM23772g) {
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
