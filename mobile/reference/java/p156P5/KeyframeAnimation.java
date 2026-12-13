package p156P5;

import java.util.List;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: P5.g, reason: use source file name */
/* JADX INFO: compiled from: KeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyframeAnimation<T> extends BaseKeyframeAnimation<T, T> {
    public KeyframeAnimation(List<? extends Keyframe<T>> list) {
        super(list);
    }
}
