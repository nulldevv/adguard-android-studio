package p393l0;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p463r4.ZipEntryInfo;
import p463r4.Zipper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l0.a, reason: use source file name */
/* JADX INFO: compiled from: ZipStructure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m34209d2 = {"Ll0/a;", "", "", "zipPath", "", "Lr4/i;", "entries", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "path", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Lr4/i;", "", "e", "()Ljava/util/List;", "Lkotlin/Function1;", "", "predicate", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "dirPath", "c", "(Ljava/lang/String;)Ljava/util/List;", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Ljava/util/Map;", "", "f", "()I", "size", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ZipStructure {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final Logger2 f36752d = LoggerFactory.f756a.m1215b(Reflection.m34216b(ZipStructure.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String zipPath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<String, ZipEntryInfo> entries;

    /* JADX INFO: renamed from: l0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ZipStructure.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Ll0/a$a;", "", "<init>", "()V", "Lr4/m;", "zipper", "", "zipPath", "Ll0/a;", "b", "(Lr4/m;Ljava/lang/String;)Ll0/a;", "path", "c", "(Ljava/lang/String;)Ljava/lang/String;", "LC3/n;", "LOG", "LC3/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final ZipStructure m34303b(Zipper zipper, String zipPath) {
            Intrinsics3.m34267g(zipper, "zipper");
            Intrinsics3.m34267g(zipPath, "zipPath");
            List<ZipEntryInfo> listMo37748c = zipper.mo37748c(zipPath);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (listMo37748c == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            for (ZipEntryInfo zipEntryInfo : listMo37748c) {
                String strM34304c = ZipStructure.INSTANCE.m34304c(zipEntryInfo.getPath());
                if (linkedHashMap.containsKey(strM34304c)) {
                    ZipStructure.f36752d.warn("Duplicate entry found in ZIP: " + zipEntryInfo.getPath() + " (normalized: " + strM34304c + ")");
                    i10++;
                }
                linkedHashMap.put(strM34304c, zipEntryInfo);
            }
            if (i10 > 0) {
                ZipStructure.f36752d.warn("ZIP contains " + i10 + " duplicate entries");
            }
            ZipStructure.f36752d.debug("Loaded ZIP structure: " + linkedHashMap.size() + " unique entries from " + listMo37748c.size() + " total");
            return new ZipStructure(zipPath, linkedHashMap, defaultConstructorMarker);
        }

        /* JADX INFO: renamed from: c */
        public final String m34304c(String path) {
            return Strings2.m9053g1(StringsJVM.m8981D(path, CoreConstants.ESCAPE_CHAR, JsonPointer.SEPARATOR, false, 4, null), JsonPointer.SEPARATOR);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ZipStructure(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final List<ZipEntryInfo> m34296b(Function1<? super ZipEntryInfo, Boolean> predicate) {
        Intrinsics3.m34267g(predicate, "predicate");
        Collection<ZipEntryInfo> collectionValues = this.entries.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (predicate.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final List<ZipEntryInfo> m34297c(String dirPath) {
        Intrinsics3.m34267g(dirPath, "dirPath");
        String str = Strings2.m9049e1(INSTANCE.m34304c(dirPath), JsonPointer.SEPARATOR) + "/";
        int length = str.length();
        Collection<ZipEntryInfo> collectionValues = this.entries.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            String strM34304c = INSTANCE.m34304c(((ZipEntryInfo) obj).getPath());
            if (StringsJVM.m8988K(strM34304c, str, false, 2, null) && Strings2.m9042b0(strM34304c, JsonPointer.SEPARATOR, length, false, 4, null) == -1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final ZipEntryInfo m34298d(String path) {
        Intrinsics3.m34267g(path, "path");
        return this.entries.get(INSTANCE.m34304c(path));
    }

    /* JADX INFO: renamed from: e */
    public final List<ZipEntryInfo> m34299e() {
        Collection<ZipEntryInfo> collectionValues = this.entries.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((ZipEntryInfo) obj).getIsDirectory()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final int m34300f() {
        return this.entries.size();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getZipPath() {
        return this.zipPath;
    }

    public ZipStructure(String str, Map<String, ZipEntryInfo> map) {
        this.zipPath = str;
        this.entries = map;
    }
}
