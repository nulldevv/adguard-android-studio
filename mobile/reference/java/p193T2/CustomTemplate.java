package p193T2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p323e7.NoWhenBranchMatchedException;
import p334f7._Collections;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.b, reason: use source file name */
/* JADX INFO: compiled from: CustomTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LT2/b;", "LT2/j;", "", "templateString", "<init>", "(Ljava/lang/String;)V", "", "LT2/i;", "options", "b", "(Ljava/util/Collection;)Ljava/lang/String;", "c", "(LT2/i;)Ljava/lang/String;", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomTemplate implements RuleTemplate2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String templateString;

    public CustomTemplate(String templateString) {
        Intrinsics3.m34267g(templateString, "templateString");
        this.templateString = templateString;
    }

    @Override // p193T2.RuleTemplate2
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTemplateString() {
        return this.templateString;
    }

    @Override // p193T2.RuleTemplate2
    /* JADX INFO: renamed from: b */
    public String mo11417b(Collection<? extends RuleModifier> options) {
        Intrinsics3.m34267g(options, "options");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = options.iterator();
        while (it.hasNext()) {
            String strM11418c = m11418c((RuleModifier) it.next());
            if (strM11418c != null) {
                arrayList.add(strM11418c);
            }
        }
        String str = (String) StringExtensions3.m39841e(_Collections.m28223u0(arrayList, ",", null, null, 0, null, null, 62, null));
        if (str != null) {
            String str2 = "$" + str;
            if (str2 != null) {
                return getTemplateString() + str2;
            }
        }
        return getTemplateString();
    }

    /* JADX INFO: renamed from: c */
    public final String m11418c(RuleModifier ruleModifier) {
        if (ruleModifier instanceof RuleModifier.a) {
            if (ruleModifier.getEnabled()) {
                return null;
            }
            RuleModifier.a aVar = (RuleModifier.a) ruleModifier;
            if (aVar.getDomain() == null) {
                return null;
            }
            return "domain=" + aVar.getDomain();
        }
        if (ruleModifier instanceof RuleModifier.b) {
            if (!ruleModifier.getEnabled()) {
                return null;
            }
            return "app=" + ((RuleModifier.b) ruleModifier).getAppName();
        }
        if (ruleModifier instanceof RuleModifier.c) {
            if (ruleModifier.getEnabled()) {
                return "important";
            }
            return null;
        }
        if (ruleModifier instanceof RuleModifier.d) {
            if (ruleModifier.getEnabled()) {
                return "removeparam";
            }
            return null;
        }
        if (!(ruleModifier instanceof RuleModifier.e)) {
            throw new NoWhenBranchMatchedException();
        }
        if (ruleModifier.getEnabled()) {
            return "third-party";
        }
        return null;
    }
}
