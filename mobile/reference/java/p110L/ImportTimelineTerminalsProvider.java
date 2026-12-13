package p110L;

import java.util.Iterator;
import java.util.List;
import p382k0.TimelineTerminal;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L.o, reason: use source file name */
/* JADX INFO: compiled from: ImportTimelineTerminalsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"LL/o;", "", "", "id", "Lk0/b;", "a", "(I)Lk0/b;", "", "b", "()Ljava/util/List;", "importTerminals", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ImportTimelineTerminalsProvider {

    /* JADX INFO: renamed from: L.o$a */
    /* JADX INFO: compiled from: ImportTimelineTerminalsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static TimelineTerminal m7327a(ImportTimelineTerminalsProvider importTimelineTerminalsProvider, int i10) {
            Object next;
            Iterator<T> it = importTimelineTerminalsProvider.mo7326b().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((TimelineTerminal) next).getId() == i10) {
                    return (TimelineTerminal) next;
                }
            }
            next = null;
            return (TimelineTerminal) next;
        }
    }

    /* JADX INFO: renamed from: a */
    TimelineTerminal mo7325a(int id);

    /* JADX INFO: renamed from: b */
    List<TimelineTerminal> mo7326b();
}
