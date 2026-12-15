package com.adguard.mobile.multikit.common.ui.view;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;
import l5.g;

/** AnimatedSwitch.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u00a2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\t\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\u0014\u00a8\u0006\u0016"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;", "", "<init>", "()V", "", "Ll5/g;", "", "map", "Le7/E;", "a", "(Ljava/util/Map;)V", "text", "b", "(Ljava/lang/String;)V", "slot", "c", "(Ll5/g;)Ljava/lang/String;", "Ljava/lang/String;", "override", "", "Ljava/util/Map;", "defaults", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class AnimatedSwitch$c {
    public String a;
    public final Map b = new LinkedHashMap();

    public final void a(Map map) {
        p.g(map, "map");
        this.b.clear();

        for (Object elementOfvar3 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar3;
            g value = (g)entry.getKey();
            String text = (String)entry.getValue();
            if (text != null) {
                this.b.put(value, text);
            }
        }
    }

    public final void b(String text) {
        this.a = text;
    }

    public final String c(g slot) {
        p.g(slot, "slot");
        String text = this.a;
        String text2 = text;
        if (text == null) {
            String text3 = (String)this.b.get(slot);
            text2 = text3;
            if (text3 == null) {
                text2 = "";
            }
        }

        return text2;
    }
}
