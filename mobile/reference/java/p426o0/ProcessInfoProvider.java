package p426o0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o0.a, reason: use source file name */
/* JADX INFO: compiled from: ProcessInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR<\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000fj\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m34209d2 = {"Lo0/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "uid", "", "a", "(I)Z", "Landroid/content/pm/PackageManager;", "kotlin.jvm.PlatformType", "Landroid/content/pm/PackageManager;", "packageManager", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "processesInfoCache", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProcessInfoProvider {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f37650d = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProcessInfoProvider.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HashMap<Integer, List<Integer>> processesInfoCache;

    public ProcessInfoProvider(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.packageManager = context.getPackageManager();
        this.processesInfoCache = new HashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0063 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:23:0x0052, B:25:0x005a, B:27:0x0063, B:29:0x006f, B:32:0x0079, B:33:0x007c, B:34:0x007f, B:46:0x00ba, B:48:0x00be, B:37:0x0093, B:40:0x009e, B:41:0x00a5, B:44:0x00b4, B:54:0x00c9), top: B:62:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x007c A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x005a, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m35465a(int uid) {
        String[] packagesForUid;
        ArrayList arrayList;
        int i10;
        Iterator it;
        int iIntValue;
        Object next;
        int iIntValue2;
        Integer num;
        int iIntValue3;
        ApplicationInfo applicationInfo;
        Integer numValueOf;
        Object next2;
        List<Integer> list = this.processesInfoCache.get(Integer.valueOf(uid));
        Object next3 = null;
        if (list == null) {
            packagesForUid = this.packageManager.getPackagesForUid(uid);
            if (packagesForUid != null) {
                arrayList = new ArrayList();
                for (String str : packagesForUid) {
                    applicationInfo = this.packageManager.getPackageInfo(str, 0).applicationInfo;
                    if (applicationInfo != null) {
                        numValueOf = Integer.valueOf(applicationInfo.targetSdkVersion);
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList.add(numValueOf);
                    }
                }
                this.processesInfoCache.put(Integer.valueOf(uid), arrayList);
                it = arrayList.iterator();
                if (!it.hasNext()) {
                    next3 = it.next();
                    if (!it.hasNext()) {
                        iIntValue = ((Number) next3).intValue();
                        do {
                            next = it.next();
                            iIntValue2 = ((Number) next).intValue();
                            if (iIntValue > iIntValue2) {
                                next3 = next;
                                iIntValue = iIntValue2;
                            }
                        } while (it.hasNext());
                    }
                }
                num = (Integer) next3;
                if (num != null) {
                    iIntValue3 = num.intValue();
                }
            }
            f37650d.debug("Failed to get min SDK version for uid " + uid);
            return true;
        }
        Iterator<T> it2 = list.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int iIntValue4 = ((Number) next2).intValue();
                do {
                    Object next4 = it2.next();
                    int iIntValue5 = ((Number) next4).intValue();
                    if (iIntValue4 > iIntValue5) {
                        next2 = next4;
                        iIntValue4 = iIntValue5;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        Integer num2 = (Integer) next2;
        if (num2 == null) {
            try {
                packagesForUid = this.packageManager.getPackagesForUid(uid);
                if (packagesForUid != null) {
                    arrayList = new ArrayList();
                    while (i10 < r5) {
                        applicationInfo = this.packageManager.getPackageInfo(str, 0).applicationInfo;
                        if (applicationInfo != null) {
                            numValueOf = Integer.valueOf(applicationInfo.targetSdkVersion);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            arrayList.add(numValueOf);
                        }
                    }
                    this.processesInfoCache.put(Integer.valueOf(uid), arrayList);
                    it = arrayList.iterator();
                    if (!it.hasNext()) {
                        next3 = it.next();
                        if (!it.hasNext()) {
                            iIntValue = ((Number) next3).intValue();
                            do {
                                next = it.next();
                                iIntValue2 = ((Number) next).intValue();
                                if (iIntValue > iIntValue2) {
                                    next3 = next;
                                    iIntValue = iIntValue2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    num = (Integer) next3;
                    if (num != null) {
                        iIntValue3 = num.intValue();
                    }
                }
                f37650d.debug("Failed to get min SDK version for uid " + uid);
                return true;
            } catch (Throwable unused) {
                f37650d.mo1120a("The error occurred while checking whether packages with uid " + uid + " targets Nougat or newer or not");
                return true;
            }
        }
        iIntValue3 = num2.intValue();
        return iIntValue3 >= 24;
    }
}
