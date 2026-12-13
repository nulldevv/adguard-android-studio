package com.adguard.android.service.protectionstate;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7._Collections;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c, reason: use source file name */
/* JADX INFO: compiled from: State.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\u0002\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c;", "LX3/b;", "g", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "h", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/service/protectionstate/c$c;", "Lcom/adguard/android/service/protectionstate/c$d;", "Lcom/adguard/android/service/protectionstate/c$e;", "Lcom/adguard/android/service/protectionstate/c$f;", "Lcom/adguard/android/service/protectionstate/c$g;", "Lcom/adguard/android/service/protectionstate/c$h;", "Lcom/adguard/android/service/protectionstate/c$i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface State2 extends JsonSerializable2 {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f15910e;

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$a;", "LX3/a;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lcom/adguard/android/service/protectionstate/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<State2> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f15910e = new Companion();

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "o", "Lcom/adguard/android/service/protectionstate/c$e;", "a", "(Lc4/a;)Lcom/adguard/android/service/protectionstate/c$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11096a extends Lambda implements Function1<DeserializedJsonView, PausedTimer> {

            /* JADX INFO: renamed from: e */
            public static final C11096a f15911e = new C11096a();

            public C11096a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PausedTimer invoke(DeserializedJsonView o10) {
                Intrinsics3.m34267g(o10, "o");
                PauseDuration.Companion companion = PauseDuration.INSTANCE;
                Integer numMo13964b = o10.mo13964b("duration");
                PauseDuration pauseDuration = (PauseDuration) Countable.a.ofOrNull$default(companion, numMo13964b != null ? numMo13964b.intValue() : 0, null, 2, null);
                if (pauseDuration != null) {
                    return new PausedTimer(pauseDuration);
                }
                return null;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public State2 mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                return i.f15925e;
            }
            switch (str.hashCode()) {
                case -1911454386:
                    if (str.equals("Paused")) {
                        return c.f15919e;
                    }
                    break;
                case -232531871:
                    if (str.equals("Started")) {
                        return g.f15923e;
                    }
                    break;
                case -219666003:
                    if (str.equals("Stopped")) {
                        return i.f15925e;
                    }
                    break;
                case 218294163:
                    if (str.equals("Restarting")) {
                        return f.f15922e;
                    }
                    break;
                case 319074967:
                    if (str.equals("PausedTimer")) {
                        PausedTimer pausedTimer = (PausedTimer) view.mo13973k(str, C11096a.f15911e);
                        return pausedTimer == null ? new PausedTimer(PauseDuration.Minutes_2) : pausedTimer;
                    }
                    break;
                case 1343188080:
                    if (str.equals("PausedByThirdPartyVpn")) {
                        return d.f15920e;
                    }
                    break;
                case 1381450848:
                    if (str.equals("Starting")) {
                        return h.f15924e;
                    }
                    break;
            }
            return i.f15925e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$a */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15912e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17029a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17029a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11097b extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C11097b f15913e = new C11097b();

            public C11097b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17030a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17030a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$c */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f15914e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17031a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17031a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$d */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f15915e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17032a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17032a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$e */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "o", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ State2 f15916e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(State2 state2) {
                super(1);
                this.f15916e = state2;
            }

            /* JADX INFO: renamed from: a */
            public final void m17033a(SerializedJsonView o10) {
                Intrinsics3.m34267g(o10, "o");
                o10.mo14002j("duration", Integer.valueOf(((PausedTimer) this.f15916e).getDuration().getCode()));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17033a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$f */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final f f15917e = new f();

            public f() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17034a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17034a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$b$g */
        /* JADX INFO: compiled from: State.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final g f15918e = new g();

            public g() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17035a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m17035a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m17028a(State2 state2, SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            if (state2 instanceof h) {
                view.mo13994b("Starting", a.f15912e);
                return;
            }
            if (state2 instanceof g) {
                view.mo13994b("Started", C11097b.f15913e);
                return;
            }
            if (state2 instanceof i) {
                view.mo13994b("Stopped", c.f15914e);
                return;
            }
            if (state2 instanceof c) {
                view.mo13994b("Paused", d.f15915e);
                return;
            }
            if (state2 instanceof PausedTimer) {
                view.mo13994b("PausedTimer", new e(state2));
            } else if (state2 instanceof d) {
                view.mo13994b("PausedByThirdPartyVpn", f.f15917e);
            } else {
                if (!(state2 instanceof f)) {
                    throw new NoWhenBranchMatchedException();
                }
                view.mo13994b("Restarting", g.f15918e);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$c */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$c;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c implements State2 {

        /* JADX INFO: renamed from: e */
        public static final c f15919e = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -921839790;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "Paused";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$d */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$d;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d implements State2 {

        /* JADX INFO: renamed from: e */
        public static final d f15920e = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 2095862252;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "PausedByThirdPartyVpn";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$e, reason: from toString */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$e;", "Lcom/adguard/android/service/protectionstate/c;", "Lcom/adguard/android/management/protection/PauseDuration;", "duration", "<init>", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/management/protection/PauseDuration;", "a", "()Lcom/adguard/android/management/protection/PauseDuration;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class PausedTimer implements State2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final PauseDuration duration;

        public PausedTimer(PauseDuration duration) {
            Intrinsics3.m34267g(duration, "duration");
            this.duration = duration;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PauseDuration getDuration() {
            return this.duration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PausedTimer) && this.duration == ((PausedTimer) other).duration;
        }

        public int hashCode() {
            return this.duration.hashCode();
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "PausedTimer(duration=" + this.duration + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$f */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$f;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class f implements State2 {

        /* JADX INFO: renamed from: e */
        public static final f f15922e = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return -306276457;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "Restarting";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$g */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$g;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class g implements State2 {

        /* JADX INFO: renamed from: e */
        public static final g f15923e = new g();

        public boolean equals(Object other) {
            return this == other || (other instanceof g);
        }

        public int hashCode() {
            return 380749533;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "Started";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$h */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$h;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class h implements State2 {

        /* JADX INFO: renamed from: e */
        public static final h f15924e = new h();

        public boolean equals(Object other) {
            return this == other || (other instanceof h);
        }

        public int hashCode() {
            return -1081662108;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "Starting";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.c$i */
    /* JADX INFO: compiled from: State.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/c$i;", "Lcom/adguard/android/service/protectionstate/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class i implements State2 {

        /* JADX INFO: renamed from: e */
        public static final i f15925e = new i();

        public boolean equals(Object other) {
            return this == other || (other instanceof i);
        }

        public int hashCode() {
            return 393615401;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            b.m17028a(this, serializedJsonView);
        }

        public String toString() {
            return "Stopped";
        }
    }
}
