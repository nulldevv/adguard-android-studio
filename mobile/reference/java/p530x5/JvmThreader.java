package p530x5;

import java.util.Comparator;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p106K5.StringBuilder;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.MapsJVM;
import p367i7.Comparisons;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x5.m, reason: use source file name */
/* JADX INFO: compiled from: JvmThreader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Lx5/m;", "Lx5/u;", "<init>", "()V", "", "millis", "Le7/E;", "b", "(J)V", "", "a", "()Ljava/lang/String;", "LC3/n;", "Le7/g;", "c", "()LC3/n;", "log", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class JvmThreader implements Threader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 log = LazyJVM.m27662b(b.f41770e);

    /* JADX INFO: renamed from: x5.m$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(((Thread) t10).getId()), Long.valueOf(((Thread) t11).getId()));
        }
    }

    /* JADX INFO: renamed from: x5.m$b */
    /* JADX INFO: compiled from: JvmThreader.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/n;", "a", "()LC3/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Logger2> {

        /* JADX INFO: renamed from: e */
        public static final b f41770e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Logger2 invoke() {
            return LoggerFactory.f756a.m1215b(Reflection.m34216b(JvmThreader.class));
        }
    }

    @Override // p530x5.Threader
    /* JADX INFO: renamed from: a */
    public String mo39894a() {
        StringBuilder stringBuilder = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        Intrinsics3.m34266f(allStackTraces, "getAllStackTraces(...)");
        for (Map.Entry entry : MapsJVM.m28277g(allStackTraces, new a()).entrySet()) {
            Thread thread = (Thread) entry.getKey();
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
            if (stringBuilder.m7204d()) {
                stringBuilder.m7200f().m7200f();
            }
            try {
                String name = thread.getName();
                long id = thread.getId();
                ThreadGroup threadGroup = thread.getThreadGroup();
                stringBuilder.m7199e("\"" + name + "\" #" + id + " group='" + (threadGroup != null ? threadGroup.getName() : null) + "' prio=" + thread.getPriority() + " state='" + thread.getState() + "'");
                if (stackTraceElementArr == null) {
                    stackTraceElementArr = null;
                    break;
                }
                Intrinsics3.m34264d(stackTraceElementArr);
                int length = stackTraceElementArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        stackTraceElementArr = null;
                        break;
                    }
                    if (stackTraceElementArr[i10] != null) {
                        break;
                    }
                    i10++;
                }
                if (stackTraceElementArr == null) {
                    stringBuilder.m7200f().m7199e("\tStack trace is empty");
                } else {
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        stringBuilder.m7200f().m7199e("\tat " + stackTraceElement);
                    }
                }
            } catch (Throwable th) {
                m39896c().debug("The error occurred while dumping stack for all threads", th);
                stringBuilder.m7199e("Stack hasn't been collected for thread '" + thread.getName() + "', see logs");
            }
        }
        return stringBuilder.m7203c();
    }

    @Override // p530x5.Threader
    /* JADX INFO: renamed from: b */
    public void mo39895b(long millis) throws InterruptedException {
        Thread.sleep(millis);
    }

    /* JADX INFO: renamed from: c */
    public final Logger2 m39896c() {
        return (Logger2) this.log.getValue();
    }
}
