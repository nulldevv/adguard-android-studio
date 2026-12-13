package p094J3;

import java.util.Map;
import p104K3.SessionStartResponse;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: J3.x, reason: use source file name */
/* JADX INFO: compiled from: EventsSender.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LJ3/x;", "", "LJ3/c;", "eventInfo", "Le7/E;", "a", "(LJ3/c;)V", "", "", "tests", "LK3/i;", "b", "(LJ3/c;Ljava/util/Map;)LK3/i;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface EventsSender {
    /* JADX INFO: renamed from: a */
    void mo6825a(EventInfo2 eventInfo);

    /* JADX INFO: renamed from: b */
    SessionStartResponse mo6826b(EventInfo2 eventInfo, Map<String, String> tests);
}
