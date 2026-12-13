package p419n4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p320e4.StorageKeyImpl;
import p430o4.AbstractC9808c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n4.l, reason: use source file name */
/* JADX INFO: compiled from: PreferencesHansel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Ln4/l;", "Ln4/f;", "Ln4/g;", "adapterFactory", "Lo4/c;", "prefsInfo", "", "crumbKey", "<init>", "(Ln4/g;Lo4/c;Ljava/lang/String;)V", "", "a", "()Ljava/lang/Integer;", "pointId", "Le7/E;", "b", "(I)V", "Ln4/g;", "Lo4/c;", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreferencesHansel implements Hansel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9676g adapterFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AbstractC9808c prefsInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String crumbKey;

    public PreferencesHansel(InterfaceC9676g adapterFactory, AbstractC9808c prefsInfo, String crumbKey) {
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(prefsInfo, "prefsInfo");
        Intrinsics3.m34267g(crumbKey, "crumbKey");
        this.adapterFactory = adapterFactory;
        this.prefsInfo = prefsInfo;
        this.crumbKey = crumbKey;
    }

    @Override // p419n4.Hansel
    /* JADX INFO: renamed from: a */
    public Integer mo35391a() {
        return this.adapterFactory.mo9080e(this.prefsInfo).mo9386h(new StorageKeyImpl(this.crumbKey), null);
    }

    @Override // p419n4.Hansel
    /* JADX INFO: renamed from: b */
    public void mo35392b(int pointId) {
        this.adapterFactory.mo9080e(this.prefsInfo).mo9398t(new StorageKeyImpl(this.crumbKey), Integer.valueOf(pointId));
    }

    public /* synthetic */ PreferencesHansel(InterfaceC9676g interfaceC9676g, AbstractC9808c abstractC9808c, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC9676g, abstractC9808c, (i10 & 4) != 0 ? "point_id" : str);
    }
}
