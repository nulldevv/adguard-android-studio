package io.sentry.android.fragment;

import java.util.HashSet;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 io.sentry.android.fragment.a, still in use, count: 1, list:
  (r0v0 io.sentry.android.fragment.a) from 0x009a: INVOKE (r11v5 java.util.HashSet<io.sentry.android.fragment.a>), (r0v0 io.sentry.android.fragment.a) VIRTUAL call: java.util.HashSet.add(java.lang.Object):boolean A[MD:(E):boolean (c)] (LINE:155)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: io.sentry.android.fragment.a, reason: use source file name */
/* JADX INFO: compiled from: FragmentLifecycleState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m34209d2 = {"Lio/sentry/android/fragment/a;", "", "", "breadcrumbName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getBreadcrumbName$sentry_android_fragment_release", "()Ljava/lang/String;", "Companion", "a", "ATTACHED", "SAVE_INSTANCE_STATE", "CREATED", "VIEW_CREATED", "STARTED", "RESUMED", "PAUSED", "STOPPED", "VIEW_DESTROYED", "DESTROYED", "DETACHED", "sentry-android-fragment_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class FragmentLifecycleState {
    ATTACHED("attached"),
    SAVE_INSTANCE_STATE("save instance state"),
    CREATED("created"),
    VIEW_CREATED("view created"),
    STARTED("started"),
    RESUMED("resumed"),
    PAUSED("paused"),
    STOPPED("stopped"),
    VIEW_DESTROYED("view destroyed"),
    DESTROYED("destroyed"),
    DETACHED("detached");

    private static final HashSet<FragmentLifecycleState> states;
    private final String breadcrumbName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: io.sentry.android.fragment.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FragmentLifecycleState.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lio/sentry/android/fragment/a$a;", "", "<init>", "()V", "Ljava/util/HashSet;", "Lio/sentry/android/fragment/a;", "Lkotlin/collections/HashSet;", "states", "Ljava/util/HashSet;", "a", "()Ljava/util/HashSet;", "sentry-android-fragment_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HashSet<FragmentLifecycleState> m31158a() {
            return FragmentLifecycleState.states;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        HashSet<FragmentLifecycleState> hashSet = new HashSet<>();
        hashSet.add(new FragmentLifecycleState("attached"));
        hashSet.add(new FragmentLifecycleState("save instance state"));
        hashSet.add(new FragmentLifecycleState("created"));
        hashSet.add(new FragmentLifecycleState("view created"));
        hashSet.add(new FragmentLifecycleState("started"));
        hashSet.add(new FragmentLifecycleState("resumed"));
        hashSet.add(new FragmentLifecycleState("paused"));
        hashSet.add(new FragmentLifecycleState("stopped"));
        hashSet.add(new FragmentLifecycleState("view destroyed"));
        hashSet.add(new FragmentLifecycleState("destroyed"));
        hashSet.add(new FragmentLifecycleState("detached"));
        states = hashSet;
    }

    private FragmentLifecycleState(String str) {
        super(str, i);
        this.breadcrumbName = str;
    }

    public static FragmentLifecycleState valueOf(String str) {
        return (FragmentLifecycleState) Enum.valueOf(FragmentLifecycleState.class, str);
    }

    public static FragmentLifecycleState[] values() {
        return (FragmentLifecycleState[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getBreadcrumbName$sentry_android_fragment_release, reason: from getter */
    public final String getBreadcrumbName() {
        return this.breadcrumbName;
    }
}
