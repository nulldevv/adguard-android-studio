package p057F6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: F6.r, reason: use source file name */
/* JADX INFO: compiled from: RenderPropsImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class RenderPropsImpl implements RenderProps {

    /* JADX INFO: renamed from: a */
    public final Map<Prop2, Object> f2135a = new HashMap(3);

    @Override // p057F6.RenderProps
    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T mo3274a(@NonNull Prop2<T> prop2) {
        return (T) this.f2135a.get(prop2);
    }

    @Override // p057F6.RenderProps
    /* JADX INFO: renamed from: b */
    public <T> void mo3275b(@NonNull Prop2<T> prop2, @Nullable T t10) {
        if (t10 == null) {
            this.f2135a.remove(prop2);
        } else {
            this.f2135a.put(prop2, t10);
        }
    }
}
