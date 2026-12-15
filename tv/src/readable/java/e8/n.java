package e8;

import Z7.i;
import androidx.concurrent.futures.a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.F;

/** WorkQueue.kt */
@kotlin.Metadata(
    d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0014\u0010\u0006J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\bH\u0002\u00a2\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\bH\u0002\u00a2\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000fH\u0002\u00a2\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\b(\u0010\u0006J\u0015\u0010)\u001a\u00020\u0017*\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u00100\u001a\u00020\f8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010/R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u000b\u00105\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004068\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002038\u0002X\u0082\u0004\u00a8\u00069"},
    d2 = {"Le8/n;", "", "<init>", "()V", "Le8/h;", "g", "()Le8/h;", "task", "", "fair", "a", "(Le8/h;Z)Le8/h;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "Lkotlin/jvm/internal/F;", "stolenTaskRef", "", "n", "(ILkotlin/jvm/internal/F;)J", "h", "Le8/d;", "globalQueue", "Lm6/E;", "f", "(Le8/d;)V", "b", "(Le8/h;)Le8/h;", "l", "(I)Le8/h;", "onlyBlocking", "k", "(Z)Le8/h;", "index", "m", "(IZ)Le8/h;", "o", "queue", "j", "(Le8/d;)Z", "i", "c", "(Le8/h;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "size", "d", "bufferSize", "Lkotlinx/atomicfu/AtomicInt;", "blockingTasksInBuffer", "consumerIndex", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "producerIndex", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class n {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");
    public static final AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    public final h a(h task, boolean fair) {
        if (fair) {
            return this.b(task);
        } else {
            task = (h)b.getAndSet(this, task);
            return task == null ? null : this.b(task);
        }
    }

    public final h b(h task) {
        if (this.d() == 127) {
            return task;
        } else {
            if (task.i.b() == 1) {
                e.incrementAndGet(this);
            }

            int number = c.get(this) & 127;

            while (this.a.get(number) != null) {
                Thread.yield();
            }

            this.a.lazySet(number, task);
            c.incrementAndGet(this);
            return null;
        }
    }

    public final void c(h value) {
        if (value != null && value.i.b() == 1) {
            e.decrementAndGet(this);
        }
    }

    public final int d() {
        return c.get(this) - d.get(this);
    }

    public final int e() {
        int number;
        if (b.get(this) != null) {
            number = this.d() + 1;
        } else {
            number = this.d();
        }

        return number;
    }

    public final void f(d globalQueue) {
        h value = (h)b.getAndSet(this, null);
        if (value != null) {
            globalQueue.a(value);
        }

        while (this.j(globalQueue)) {
        }
    }

    public final h g() {
        h value = (h)b.getAndSet(this, null);
        h value2 = value;
        if (value == null) {
            value2 = this.i();
        }

        return value2;
    }

    public final h h() {
        return this.k(true);
    }

    public final h i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int number = atomicIntegerFieldUpdater.get(this);
            if (number - c.get(this) == 0) {
                return null;
            }

            if (atomicIntegerFieldUpdater.compareAndSet(this, number, number + 1)) {
                h value = (h)this.a.getAndSet(number & 127, null);
                if (value != null) {
                    this.c(value);
                    return value;
                }
            }
        }
    }

    public final boolean j(d queue) {
        h value = this.i();
        if (value == null) {
            return false;
        } else {
            queue.a(value);
            return true;
        }
    }

    public final h k(boolean onlyBlocking) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            h value = (h)atomicReferenceFieldUpdater.get(this);
            if (value != null) {
                int number = value.i.b();
                boolean flag = true;
                if (number != 1) {
                    flag = false;
                }

                if (flag == onlyBlocking) {
                    if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, value, null)) {
                        continue;
                    }

                    return value;
                }
            }

            int number2 = d.get(this);
            int number3 = c.get(this);

            while (number2 != number3) {
                if (onlyBlocking && e.get(this) == 0) {
                    return null;
                }

                value = this.m(--number3, onlyBlocking);
                if (value != null) {
                    return value;
                }
            }

            return null;
        }
    }

    public final h l(int stealingMode) {
        int number = d.get(this);
        int number2 = c.get(this);
        boolean flag = true;
        if (stealingMode == 1) {
            stealingMode = number;
        } else {
            flag = false;
            stealingMode = number;
        }

        while (stealingMode != number2) {
            if (flag && e.get(this) == 0) {
                return null;
            }

            h value = this.m(stealingMode, flag);
            if (value != null) {
                return value;
            }

            stealingMode++;
        }

        return null;
    }

    public final h m(int index, boolean onlyBlocking) {
        int number = index & 127;
        h value = (h)this.a.get(number);
        if (value != null) {
            index = value.i.b();
            boolean flag = true;
            if (index != 1) {
                flag = false;
            }

            if (flag == onlyBlocking && i.a(this.a, number, value, null)) {
                if (onlyBlocking) {
                    e.decrementAndGet(this);
                }

                return value;
            }
        }

        return null;
    }

    public final long n(int number, F value) {
        h value2;
        if (number == 3) {
            value2 = this.i();
        } else {
            value2 = this.l(number);
        }

        if (value2 != null) {
            value.e = value2;
            return -1L;
        } else {
            return this.o(number, value);
        }
    }

    public final long o(int stealingMode, F stolenTaskRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h value;
        do {
            atomicReferenceFieldUpdater = b;
            value = (h)atomicReferenceFieldUpdater.get(this);
            if (value == null) {
                return -2L;
            }

            int number = value.i.b();
            byte octet = 1;
            if (number != 1) {
                octet = 2;
            }

            if ((octet & stealingMode) == 0) {
                return -2L;
            }

            long number2 = l.f.a() - value.e;
            long number3 = l.b;
            if (number2 < number3) {
                return number3 - number2;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, value, null));

        stolenTaskRef.e = value;
        return -1L;
    }
}
