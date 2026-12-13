package p320e4;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e4.d, reason: use source file name */
/* JADX INFO: compiled from: StorageKeyImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Le4/d;", "Le4/c;", "LX3/b;", "", "value", "<init>", "(Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StorageKeyImpl implements StorageKey, JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String value;

    /* JADX INFO: renamed from: e4.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StorageKeyImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Le4/d$a;", "LX3/a;", "Le4/d;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Le4/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<StorageKeyImpl> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StorageKeyImpl mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13965c = view.mo13965c();
            if (strMo13965c == null) {
                strMo13965c = "";
            }
            return new StorageKeyImpl(strMo13965c);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StorageKeyImpl(String value) {
        Intrinsics3.m34267g(value, "value");
        this.value = value;
    }

    @Override // p320e4.StorageKey
    public String getValue() {
        return this.value;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14003k(getValue());
    }
}
