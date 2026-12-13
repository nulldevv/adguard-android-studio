package p131O4;

import java.util.Arrays;
import java.util.List;
import p194V4.Keyframe;

/* JADX INFO: renamed from: O4.n, reason: use source file name */
/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {

    /* JADX INFO: renamed from: a */
    public final List<Keyframe<V>> f3959a;

    public BaseAnimatableValue(List<Keyframe<V>> list) {
        this.f3959a = list;
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo4730l() {
        if (this.f3959a.isEmpty()) {
            return true;
        }
        return this.f3959a.size() == 1 && this.f3959a.get(0).m6958h();
    }

    @Override // p131O4.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List<Keyframe<V>> mo4732n() {
        return this.f3959a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f3959a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f3959a.toArray()));
        }
        return sb.toString();
    }
}
