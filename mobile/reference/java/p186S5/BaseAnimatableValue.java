package p186S5;

import java.util.Arrays;
import java.util.List;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: S5.n, reason: use source file name */
/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {

    /* JADX INFO: renamed from: a */
    public final List<Keyframe<V>> f9400a;

    public BaseAnimatableValue(List<Keyframe<V>> list) {
        this.f9400a = list;
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo10826l() {
        if (this.f9400a.isEmpty()) {
            return true;
        }
        return this.f9400a.size() == 1 && this.f9400a.get(0).m14070h();
    }

    @Override // p186S5.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<V>> mo10828n() {
        return this.f9400a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f9400a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f9400a.toArray()));
        }
        return sb.toString();
    }
}
