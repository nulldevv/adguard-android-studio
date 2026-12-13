package p570o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p235X4.ColorStrategy;
import p334f7.Sets2;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: o2.p0, reason: use source file name */
/* JADX INFO: compiled from: RowDynamic.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B£\u0001\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0012\b\u0002\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u000e¢\u0006\u0004\b\u0015\u0010\u0016R!\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR!\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001aR!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R!\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u000e8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b \u0010#¨\u0006%"}, m34209d2 = {"Lo2/p0;", "", "Lkotlin/Function0;", "Lo2/F0;", "summary", "note", "Lkotlin/Function1;", "", "LX4/a;", "colorStrategy", "Lo2/r0;", "snack", "Lo2/n0;", "customContent", "", "Lo2/A0;", "deps", "Lz1/p;", "storageKeys", "Lkotlin/reflect/KClass;", "events", "<init>", "(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "a", "Lt7/a;", "h", "()Lt7/a;", "b", "e", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DateTokenConverter.CONVERTER_KEY, "f", "Ljava/util/Set;", "()Ljava/util/Set;", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RowDynamic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<SettingText> summary;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<SettingText> note;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<Boolean, ColorStrategy> colorStrategy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC10177a<RowSnack> snack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<RowCustomContent> customContent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Set<SettingKey> deps;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Set<StorageKey2> storageKeys;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Set<KClass<?>> events;

    public RowDynamic() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: a */
    public final Function1<Boolean, ColorStrategy> m36051a() {
        return this.colorStrategy;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10177a<RowCustomContent> m36052b() {
        return this.customContent;
    }

    /* JADX INFO: renamed from: c */
    public final Set<SettingKey> m36053c() {
        return this.deps;
    }

    /* JADX INFO: renamed from: d */
    public final Set<KClass<?>> m36054d() {
        return this.events;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC10177a<SettingText> m36055e() {
        return this.note;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC10177a<RowSnack> m36056f() {
        return this.snack;
    }

    /* JADX INFO: renamed from: g */
    public final Set<StorageKey2> m36057g() {
        return this.storageKeys;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC10177a<SettingText> m36058h() {
        return this.summary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RowDynamic(InterfaceC10177a<? extends SettingText> interfaceC10177a, InterfaceC10177a<? extends SettingText> interfaceC10177a2, Function1<? super Boolean, ? extends ColorStrategy> function1, InterfaceC10177a<? extends RowSnack> interfaceC10177a3, InterfaceC10177a<? extends RowCustomContent> interfaceC10177a4, Set<? extends SettingKey> deps, Set<? extends StorageKey2> storageKeys, Set<? extends KClass<?>> events) {
        Intrinsics3.m34267g(deps, "deps");
        Intrinsics3.m34267g(storageKeys, "storageKeys");
        Intrinsics3.m34267g(events, "events");
        this.summary = interfaceC10177a;
        this.note = interfaceC10177a2;
        this.colorStrategy = function1;
        this.snack = interfaceC10177a3;
        this.customContent = interfaceC10177a4;
        this.deps = deps;
        this.storageKeys = storageKeys;
        this.events = events;
    }

    public /* synthetic */ RowDynamic(InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, Function1 function1, InterfaceC10177a interfaceC10177a3, InterfaceC10177a interfaceC10177a4, Set set, Set set2, Set set3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : interfaceC10177a, (i10 & 2) != 0 ? null : interfaceC10177a2, (i10 & 4) != 0 ? null : function1, (i10 & 8) != 0 ? null : interfaceC10177a3, (i10 & 16) == 0 ? interfaceC10177a4 : null, (i10 & 32) != 0 ? Sets2.m28321d() : set, (i10 & 64) != 0 ? Sets2.m28321d() : set2, (i10 & 128) != 0 ? Sets2.m28321d() : set3);
    }
}
