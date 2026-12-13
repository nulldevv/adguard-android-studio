package p570o2;

import ch.qos.logback.core.joran.action.Action;
import java.util.concurrent.ConcurrentHashMap;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.h, reason: use source file name */
/* JADX INFO: compiled from: CatalogChoices.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Lo2/h;", "", "<init>", "()V", "Lo2/A0;", Action.KEY_ATTRIBUTE, "", "value", "Lo2/h$a;", "b", "(Lo2/A0;Z)Lo2/h$a;", "c", "(Lo2/A0;)Ljava/lang/Boolean;", "entry", "Le7/E;", "a", "(Lo2/A0;Lo2/h$a;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "entries", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CatalogChoices {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap<SettingKey, a> entries = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: o2.h$a */
    /* JADX INFO: compiled from: CatalogChoices.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lo2/h$a;", "", "", "value", "<init>", "(Z)V", "a", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean value;

        public a(boolean z9) {
            this.value = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m35966a(SettingKey key, a entry) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(entry, "entry");
        this.entries.remove(key, entry);
    }

    /* JADX INFO: renamed from: b */
    public final a m35967b(SettingKey key, boolean value) {
        Intrinsics3.m34267g(key, "key");
        a aVar = new a(value);
        this.entries.put(key, aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public final Boolean m35968c(SettingKey key) {
        Intrinsics3.m34267g(key, "key");
        a aVar = this.entries.get(key);
        if (aVar != null) {
            return Boolean.valueOf(aVar.getValue());
        }
        return null;
    }
}
