package p014B3;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: B3.d, reason: use source file name */
/* JADX INFO: compiled from: ViewLifecycleState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LB3/d;", "", "LB3/c;", "<init>", "(Ljava/lang/String;I)V", "Created", "Resumed", "Paused", "Destroyed", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum ViewLifecycleState implements LifecycleState {
    Created,
    Resumed,
    Paused,
    Destroyed;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<ViewLifecycleState> getEntries() {
        return $ENTRIES;
    }
}
