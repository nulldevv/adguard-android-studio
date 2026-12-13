package p546z1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p320e4.StorageKey;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: z1.h, reason: use source file name */
/* JADX INFO: compiled from: LocalizationsStorageKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m34209d2 = {"Lz1/h;", "", "", "id", "<init>", "(I)V", "e", "I", "a", "()I", "", "getValue", "()Ljava/lang/String;", "value", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalizationsStorageKey2 implements StorageKey {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int id;

    public LocalizationsStorageKey2(int i10) {
        this.id = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public int getId() {
        return this.id;
    }

    @Override // p320e4.StorageKey
    public String getValue() {
        return "filter_" + getId();
    }
}
