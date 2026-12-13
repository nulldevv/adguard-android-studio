package p263c4;

import android.content.res.Resources;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c4.j, reason: use source file name */
/* JADX INFO: compiled from: ThemeAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lc4/j;", "", "<init>", "()V", "", "a", "()Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ThemeAssistant {

    /* JADX INFO: renamed from: a */
    public static final ThemeAssistant f8530a = new ThemeAssistant();

    /* JADX INFO: renamed from: a */
    public final boolean m10282a() {
        return (Resources.getSystem().getConfiguration().uiMode & 48) == 32;
    }
}
