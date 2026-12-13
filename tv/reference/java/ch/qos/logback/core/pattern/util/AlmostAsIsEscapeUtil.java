package ch.qos.logback.core.pattern.util;

/* JADX INFO: loaded from: classes.dex */
public class AlmostAsIsEscapeUtil extends RestrictedEscapeUtil {
    @Override // ch.qos.logback.core.pattern.util.RestrictedEscapeUtil, ch.qos.logback.core.pattern.util.IEscapeUtil
    public void escape(String str, StringBuffer stringBuffer, char c9, int i9) {
        super.escape("%)", stringBuffer, c9, i9);
    }
}
