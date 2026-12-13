package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: N5.r, reason: use source file name */
/* JADX INFO: compiled from: RenderPropsImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class RenderPropsImpl implements RenderProps {

    /* JADX INFO: renamed from: a */
    public final Map<Prop2, Object> f3875a = new HashMap(3);

    @Override // p123N5.RenderProps
    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T mo4645a(@NonNull Prop2<T> prop2) {
        return (T) this.f3875a.get(prop2);
    }

    @Override // p123N5.RenderProps
    /* JADX INFO: renamed from: b */
    public <T> void mo4646b(@NonNull Prop2<T> prop2, @Nullable T t9) {
        if (t9 == null) {
            this.f3875a.remove(prop2);
        } else {
            this.f3875a.put(prop2, t9);
        }
    }
}
