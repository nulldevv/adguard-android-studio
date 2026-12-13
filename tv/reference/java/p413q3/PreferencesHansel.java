package p413q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323h3.StorageKeyImpl;
import p423r3.AbstractC7007c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.l, reason: use source file name */
/* JADX INFO: compiled from: PreferencesHansel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lq3/l;", "Lq3/f;", "Lq3/g;", "adapterFactory", "Lr3/c;", "prefsInfo", "", "crumbKey", "<init>", "(Lq3/g;Lr3/c;Ljava/lang/String;)V", "", "a", "()Ljava/lang/Integer;", "pointId", "Lm6/E;", "b", "(I)V", "Lq3/g;", "Lr3/c;", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PreferencesHansel implements Hansel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6946g adapterFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AbstractC7007c prefsInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String crumbKey;

    public PreferencesHansel(InterfaceC6946g adapterFactory, AbstractC7007c prefsInfo, String crumbKey) {
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(prefsInfo, "prefsInfo");
        Intrinsics.m19859f(crumbKey, "crumbKey");
        this.adapterFactory = adapterFactory;
        this.prefsInfo = prefsInfo;
        this.crumbKey = crumbKey;
    }

    @Override // p413q3.Hansel
    /* JADX INFO: renamed from: a */
    public Integer mo23359a() {
        return this.adapterFactory.mo21177a(this.prefsInfo).mo18795p(new StorageKeyImpl(this.crumbKey), null);
    }

    @Override // p413q3.Hansel
    /* JADX INFO: renamed from: b */
    public void mo23360b(int pointId) {
        this.adapterFactory.mo21177a(this.prefsInfo).mo18793n(new StorageKeyImpl(this.crumbKey), Integer.valueOf(pointId));
    }

    public /* synthetic */ PreferencesHansel(InterfaceC6946g interfaceC6946g, AbstractC7007c abstractC7007c, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6946g, abstractC7007c, (i9 & 4) != 0 ? "point_id" : str);
    }
}
