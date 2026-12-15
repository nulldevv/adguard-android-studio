package f7;

import f7.c$b;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import u7.a;

/** AbstractList.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0092\u0004\u0018\u00002\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u000f\u0010\f\u00a8\u0006\u0010"},
    d2 = {"Lf7/c$c;", "Lf7/c$b;", "Lf7/c;", "", "", "index", "<init>", "(Lf7/c;I)V", "", "hasPrevious", "()Z", "nextIndex", "()I", "previous", "()Ljava/lang/Object;", "previousIndex", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public class c$c extends c$b implements ListIterator, a {
    public final c j;

    public c$c(c value, int number) {
        super(value);
        this.j = value;
        c.e.c(number, value.size());
        this.b(number);
    }

    public void add(Object value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean hasPrevious() {
        boolean flag = this.a() > 0;

        return flag;
    }

    public int nextIndex() {
        return this.a();
    }

    public Object previous() {
        if (this.hasPrevious()) {
            c value = this.j;
            this.b(this.a() - 1);
            return value.get(this.a());
        } else {
            throw new NoSuchElementException();
        }
    }

    public int previousIndex() {
        return this.a() - 1;
    }

    public void set(Object value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
