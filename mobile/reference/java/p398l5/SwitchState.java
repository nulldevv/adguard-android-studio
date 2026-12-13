package p398l5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l5.f, reason: use source file name */
/* JADX INFO: compiled from: SwitchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\b\u0002\r\u000b\u0013J\u000f\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m34209d2 = {"Ll5/f;", "", "c", "()Ll5/f;", "", "isChecked", "()Z", "Ll5/a;", "b", "()Ll5/a;", "compositionSlot", "e", "isAnimated", DateTokenConverter.CONVERTER_KEY, "suppressesListener", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "f", "Ll5/f$b;", "Ll5/f$c;", "Ll5/f$d;", "Ll5/f$e;", "Ll5/f$f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SwitchState {

    /* JADX INFO: renamed from: l5.f$a */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static SwitchState m34380a(SwitchState switchState) {
            if (Intrinsics3.m34262b(switchState, f.f36999a)) {
                return d.f36987a;
            }
            if (Intrinsics3.m34262b(switchState, e.f36993a)) {
                return b.f36975a;
            }
            d dVar = d.f36987a;
            if (Intrinsics3.m34262b(switchState, dVar)) {
                return b.f36975a;
            }
            if (Intrinsics3.m34262b(switchState, c.f36981a) || Intrinsics3.m34262b(switchState, b.f36975a)) {
                return dVar;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: l5.f$b */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Ll5/f$b;", "Ll5/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "isChecked", "()Z", "Ll5/a;", "c", "Ll5/a;", "()Ll5/a;", "compositionSlot", DateTokenConverter.CONVERTER_KEY, "e", "isAnimated", "suppressesListener", "Ll5/g;", "f", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b implements SwitchState {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean isChecked = false;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean suppressesListener = false;

        /* JADX INFO: renamed from: a */
        public static final b f36975a = new b();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompositionSlot compositionSlot = CompositionSlot.Default;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean isAnimated = true;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final TalkbackSlot talkbackSlot = TalkbackSlot.Off;

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: a */
        public TalkbackSlot mo34375a() {
            return talkbackSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: b */
        public CompositionSlot mo34376b() {
            return compositionSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: c */
        public SwitchState mo34377c() {
            return a.m34380a(this);
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: d */
        public boolean mo34378d() {
            return suppressesListener;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: e */
        public boolean mo34379e() {
            return isAnimated;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -501522813;
        }

        @Override // p398l5.SwitchState
        public boolean isChecked() {
            return isChecked;
        }

        public String toString() {
            return "OffAnimated";
        }
    }

    /* JADX INFO: renamed from: l5.f$c */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Ll5/f$c;", "Ll5/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "isChecked", "()Z", "Ll5/a;", "c", "Ll5/a;", "()Ll5/a;", "compositionSlot", DateTokenConverter.CONVERTER_KEY, "e", "isAnimated", "suppressesListener", "Ll5/g;", "f", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c implements SwitchState {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean isChecked = false;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean isAnimated = false;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean suppressesListener = false;

        /* JADX INFO: renamed from: a */
        public static final c f36981a = new c();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompositionSlot compositionSlot = CompositionSlot.Default;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final TalkbackSlot talkbackSlot = TalkbackSlot.Off;

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: a */
        public TalkbackSlot mo34375a() {
            return talkbackSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: b */
        public CompositionSlot mo34376b() {
            return compositionSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: c */
        public SwitchState mo34377c() {
            return a.m34380a(this);
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: d */
        public boolean mo34378d() {
            return suppressesListener;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: e */
        public boolean mo34379e() {
            return isAnimated;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -2050829055;
        }

        @Override // p398l5.SwitchState
        public boolean isChecked() {
            return isChecked;
        }

        public String toString() {
            return "OffInstant";
        }
    }

    /* JADX INFO: renamed from: l5.f$d */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Ll5/f$d;", "Ll5/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "isChecked", "()Z", "Ll5/a;", "c", "Ll5/a;", "()Ll5/a;", "compositionSlot", DateTokenConverter.CONVERTER_KEY, "e", "isAnimated", "suppressesListener", "Ll5/g;", "f", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d implements SwitchState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean suppressesListener = false;

        /* JADX INFO: renamed from: a */
        public static final d f36987a = new d();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean isChecked = true;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompositionSlot compositionSlot = CompositionSlot.Default;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean isAnimated = true;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final TalkbackSlot talkbackSlot = TalkbackSlot.On;

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: a */
        public TalkbackSlot mo34375a() {
            return talkbackSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: b */
        public CompositionSlot mo34376b() {
            return compositionSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: c */
        public SwitchState mo34377c() {
            return a.m34380a(this);
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: d */
        public boolean mo34378d() {
            return suppressesListener;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: e */
        public boolean mo34379e() {
            return isAnimated;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1061405647;
        }

        @Override // p398l5.SwitchState
        public boolean isChecked() {
            return isChecked;
        }

        public String toString() {
            return "OnAnimated";
        }
    }

    /* JADX INFO: renamed from: l5.f$e */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Ll5/f$e;", "Ll5/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "isChecked", "()Z", "Ll5/a;", "c", "Ll5/a;", "()Ll5/a;", "compositionSlot", DateTokenConverter.CONVERTER_KEY, "e", "isAnimated", "suppressesListener", "Ll5/g;", "f", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class e implements SwitchState {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean isAnimated = false;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean suppressesListener = false;

        /* JADX INFO: renamed from: a */
        public static final e f36993a = new e();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean isChecked = true;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompositionSlot compositionSlot = CompositionSlot.Default;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final TalkbackSlot talkbackSlot = TalkbackSlot.On;

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: a */
        public TalkbackSlot mo34375a() {
            return talkbackSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: b */
        public CompositionSlot mo34376b() {
            return compositionSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: c */
        public SwitchState mo34377c() {
            return a.m34380a(this);
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: d */
        public boolean mo34378d() {
            return suppressesListener;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: e */
        public boolean mo34379e() {
            return isAnimated;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 702056851;
        }

        @Override // p398l5.SwitchState
        public boolean isChecked() {
            return isChecked;
        }

        public String toString() {
            return "OnInstant";
        }
    }

    /* JADX INFO: renamed from: l5.f$f */
    /* JADX INFO: compiled from: SwitchState.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Ll5/f$f;", "Ll5/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "isChecked", "()Z", "Ll5/a;", "c", "Ll5/a;", "()Ll5/a;", "compositionSlot", DateTokenConverter.CONVERTER_KEY, "e", "isAnimated", "suppressesListener", "Ll5/g;", "f", "Ll5/g;", "a", "()Ll5/g;", "talkbackSlot", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class f implements SwitchState {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean isChecked = false;

        /* JADX INFO: renamed from: a */
        public static final f f36999a = new f();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompositionSlot compositionSlot = CompositionSlot.Pause;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean isAnimated = true;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean suppressesListener = true;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final TalkbackSlot talkbackSlot = TalkbackSlot.Paused;

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: a */
        public TalkbackSlot mo34375a() {
            return talkbackSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: b */
        public CompositionSlot mo34376b() {
            return compositionSlot;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: c */
        public SwitchState mo34377c() {
            return a.m34380a(this);
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: d */
        public boolean mo34378d() {
            return suppressesListener;
        }

        @Override // p398l5.SwitchState
        /* JADX INFO: renamed from: e */
        public boolean mo34379e() {
            return isAnimated;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1461430528;
        }

        @Override // p398l5.SwitchState
        public boolean isChecked() {
            return isChecked;
        }

        public String toString() {
            return "PausedAnimated";
        }
    }

    /* JADX INFO: renamed from: a */
    TalkbackSlot mo34375a();

    /* JADX INFO: renamed from: b */
    CompositionSlot mo34376b();

    /* JADX INFO: renamed from: c */
    SwitchState mo34377c();

    /* JADX INFO: renamed from: d */
    boolean mo34378d();

    /* JADX INFO: renamed from: e */
    boolean mo34379e();

    boolean isChecked();
}
