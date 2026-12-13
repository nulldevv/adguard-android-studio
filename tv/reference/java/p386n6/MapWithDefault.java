package p386n6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Map;
import p025C6.KMarkers;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: n6.K, reason: use source file name */
/* JADX INFO: compiled from: MapWithDefault.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bb\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J\u0017\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Ln6/K;", "K", "V", "", Action.KEY_ATTRIBUTE, "J", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface MapWithDefault<K, V> extends Map<K, V>, KMarkers {
    /* JADX INFO: renamed from: J */
    V m21960J(K key);
}
