package androidx.room;

import androidx.sqlite.db.SupportSQLiteProgram;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;

@kotlin.Metadata(
    d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u001b\u0010\u0003R\"\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001c8\u0000X\u0080\u0004\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \u00a8\u0006!"},
    d2 = {"Landroidx/room/QueryInterceptorProgram;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "<init>", "()V", "", "bindIndex", "", "value", "Lm6/E;", "saveArgsToCache", "(ILjava/lang/Object;)V", "index", "bindNull", "(I)V", "", "bindLong", "(IJ)V", "", "bindDouble", "(ID)V", "", "bindString", "(ILjava/lang/String;)V", "", "bindBlob", "(I[B)V", "clearBindings", "close", "", "bindArgsCache", "Ljava/util/List;", "getBindArgsCache$room_runtime_release", "()Ljava/util/List;", "room-runtime_release"},
    k = 1,
    mv = {1, 7, 1}
)
public final class QueryInterceptorProgram implements SupportSQLiteProgram {
    private final List bindArgsCache = new ArrayList();

    private final void saveArgsToCache(int bindIndex, Object value) {
        int number = bindIndex - 1;
        if (number >= this.bindArgsCache.size()) {
            bindIndex = this.bindArgsCache.size();
            if (bindIndex <= number) {
                while (true) {
                    this.bindArgsCache.add(null);
                    if (bindIndex == number) {
                        break;
                    }

                    bindIndex++;
                }
            }
        }

        this.bindArgsCache.set(number, value);
    }

    public void bindBlob(int index, byte[] value) {
        p.f(value, "value");
        this.saveArgsToCache(index, value);
    }

    public void bindDouble(int index, double value) {
        this.saveArgsToCache(index, value);
    }

    public void bindLong(int index, long value) {
        this.saveArgsToCache(index, value);
    }

    public void bindNull(int index) {
        this.saveArgsToCache(index, null);
    }

    public void bindString(int index, String value) {
        p.f(value, "value");
        this.saveArgsToCache(index, value);
    }

    public void clearBindings() {
        this.bindArgsCache.clear();
    }

    public void close() {
    }

    public final List getBindArgsCache$room_runtime_release() {
        return this.bindArgsCache;
    }
}
