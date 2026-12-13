package p262c3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.List;
import p197V7.StringNumberConversions;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c3.c, reason: use source file name */
/* JADX INFO: compiled from: PreparsedArrayView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001\u0017B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J3\u0010#\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b#\u0010$J3\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b%\u0010&J9\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b.\u0010/J+\u00100\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b4\u0010+J1\u00105\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001c2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00109R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010;R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010<¨\u0006>"}, m19802d2 = {"Lc3/c;", "Lf3/a;", "", "packed", "", "Lc3/b;", "elements", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V", "entry", "r", "(Lc3/b;)Ljava/lang/String;", "q", "(Lc3/b;)Lf3/a;", Action.KEY_ATTRIBUTE, "o", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "La3/a;", "deserializable", "p", "(Ljava/lang/String;La3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "f", "(Ljava/lang/String;La3/a;)Ljava/util/List;", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "l", "(La3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "n", "()Z", "c", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "Ljava/lang/String;", "Ljava/util/List;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "I", "cursor", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PreparsedArrayView implements DeserializedJsonView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<PreparsedObjectView> elements;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int cursor;

    /* JADX INFO: renamed from: c3.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreparsedArrayView.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Lc3/c$a;", "", "<init>", "()V", "", "packed", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "Lc3/c;", "b", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)Lc3/c;", "", "typeSecond", "packedValue", "a", "(CLjava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)Lc3/c;", "", "Lc3/b;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/util/List;", "elemType", "c", "(Ljava/lang/String;C)Ljava/util/List;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PreparsedArrayView m10225a(char typeSecond, String packedValue, JsonerDriver jsonerDriver) {
            Intrinsics.m19859f(packedValue, "packedValue");
            Intrinsics.m19859f(jsonerDriver, "jsonerDriver");
            return new PreparsedArrayView(packedValue, m10227c(packedValue, typeSecond), jsonerDriver, null);
        }

        /* JADX INFO: renamed from: b */
        public final PreparsedArrayView m10226b(String packed, JsonerDriver jsonerDriver) {
            Intrinsics.m19859f(packed, "packed");
            Intrinsics.m19859f(jsonerDriver, "jsonerDriver");
            return new PreparsedArrayView(packed, m10228d(packed), jsonerDriver, null);
        }

        /* JADX INFO: renamed from: c */
        public final List<PreparsedObjectView> m10227c(String packed, char elemType) {
            int i9;
            int i10;
            int i11 = 0;
            int iCharAt = 0;
            while (i11 < packed.length() && packed.charAt(i11) != ':') {
                iCharAt = (iCharAt * 10) + (packed.charAt(i11) - '0');
                i11++;
            }
            if (i11 >= packed.length()) {
                return Collections5.m22325m();
            }
            int i12 = i11 + 1;
            ArrayList arrayList = new ArrayList(iCharAt);
            while (iCharAt > 0 && i12 < packed.length()) {
                int iCharAt2 = 0;
                while (i12 < packed.length() && packed.charAt(i12) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i12) - '0');
                    i12++;
                }
                if (i12 >= packed.length() || (i10 = iCharAt2 + (i9 = i12 + 1)) > packed.length()) {
                    break;
                }
                arrayList.add(new PreparsedObjectView(elemType, (char) 0, i9, i10));
                iCharAt--;
                i12 = i10;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public final List<PreparsedObjectView> m10228d(String packed) {
            int i9;
            int i10;
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < packed.length()) {
                int iCharAt = 0;
                while (i11 < packed.length() && packed.charAt(i11) != ':') {
                    iCharAt = (iCharAt * 10) + (packed.charAt(i11) - '0');
                    i11++;
                }
                if (i11 >= packed.length()) {
                    break;
                }
                int i12 = i11 + 1;
                char cCharAt = packed.charAt(i12);
                char cCharAt2 = iCharAt > 1 ? packed.charAt(i11 + 2) : (char) 0;
                int i13 = i12 + iCharAt;
                int iCharAt2 = 0;
                while (i13 < packed.length() && packed.charAt(i13) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i13) - '0');
                    i13++;
                }
                if (i13 >= packed.length() || (i10 = iCharAt2 + (i9 = i13 + 1)) > packed.length()) {
                    break;
                }
                arrayList.add(new PreparsedObjectView(cCharAt, cCharAt2, i9, i10));
                i11 = i10;
            }
            return arrayList;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PreparsedArrayView(String str, List list, JsonerDriver jsonerDriver, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, jsonerDriver);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo10207a(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo10208b(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo10209c() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo10210d() {
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i9 = this.cursor;
        this.cursor = i9 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i9);
        if (preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m7120m(m10224r(preparsedObjectView));
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo10211e() {
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i9 = this.cursor;
        this.cursor = i9 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i9);
        if (preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return m10224r(preparsedObjectView);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo10212f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo10213g(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo10214h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics.m19859f(iterator, "iterator");
        ArrayList arrayList = new ArrayList();
        while (mo10220n()) {
            arrayList.add(iterator.invoke(this));
        }
        return arrayList;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo10215i() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo10216j(Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonView deserializedJsonViewM10223q;
        Intrinsics.m19859f(block, "block");
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i9 = this.cursor;
        this.cursor = i9 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i9);
        if (preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM10223q = m10223q(preparsedObjectView)) == null) {
            return null;
        }
        return block.invoke(deserializedJsonViewM10223q);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo10217k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(block, "block");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> T mo10218l(JsonDeserializable<T> deserializable) {
        DeserializedJsonView deserializedJsonViewM10223q;
        Intrinsics.m19859f(deserializable, "deserializable");
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i9 = this.cursor;
        this.cursor = i9 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i9);
        if (preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM10223q = m10223q(preparsedObjectView)) == null) {
            return null;
        }
        return deserializable.mo7a(deserializedJsonViewM10223q);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo10219m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(iterator, "iterator");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo10220n() {
        return this.cursor < this.elements.size();
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public String mo10221o(String key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public <T> T mo10222p(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final DeserializedJsonView m10223q(PreparsedObjectView entry) {
        String strM10224r = m10224r(entry);
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            char typeSecond = entry.getTypeSecond();
            if (typeSecond == 'O') {
                return new PreparsedObjectView2(strM10224r, this.jsonerDriver);
            }
            if (typeSecond == 'A') {
                return INSTANCE.m10226b(strM10224r, this.jsonerDriver);
            }
            return null;
        }
        if (typeFirst != 'O') {
            if (typeFirst == 'N') {
                return null;
            }
            return new PreparsedPrimitiveView(entry.getTypeFirst(), strM10224r);
        }
        DeserializedJsonViewDriver deserializedJsonViewDriverM11823b = this.jsonerDriver.m11823b(strM10224r);
        if (deserializedJsonViewDriverM11823b == null) {
            return null;
        }
        try {
            String strM11821d = deserializedJsonViewDriverM11823b.m11821d();
            if (strM11821d == null) {
                strM11821d = "";
            }
            return new PreparsedObjectView2(strM11821d, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM11823b.m11818a();
        }
    }

    /* JADX INFO: renamed from: r */
    public final String m10224r(PreparsedObjectView entry) {
        String strSubstring = this.packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public PreparsedArrayView(String str, List<PreparsedObjectView> list, JsonerDriver jsonerDriver) {
        this.packed = str;
        this.elements = list;
        this.jsonerDriver = jsonerDriver;
    }
}
