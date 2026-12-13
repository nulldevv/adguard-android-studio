package p104L4;

import java.util.List;
import p194V4.Keyframe;

/* JADX INFO: renamed from: L4.g, reason: use source file name */
/* JADX INFO: compiled from: KeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyframeAnimation<T> extends BaseKeyframeAnimation<T, T> {
    public KeyframeAnimation(List<? extends Keyframe<T>> list) {
        super(list);
    }
}
