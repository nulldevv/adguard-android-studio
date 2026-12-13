package com.adguard.corelibs.proxy;

import com.adguard.filter.NativeFilterRule;
import java.util.EnumSet;

public class HtmlElementRemovedEvent {
    public String blockedUrl;
    public NativeFilterRule filterRule;
    public String htmlElement;
    public String htmlElementName;
    public long requestId;
    public EnumSet<d3.a> resourceType;
    public long sessionId;

    public HtmlElementRemovedEvent() {
    }

    public HtmlElementRemovedEvent(long sessionId, long requestId, NativeFilterRule filterRule, String blockedUrl, String htmlElementName, String htmlElement, int i) {
        this.sessionId = sessionId;
        this.requestId = requestId;
        this.filterRule = filterRule;
        this.blockedUrl = blockedUrl;
        this.htmlElementName = htmlElementName;
        this.htmlElement = htmlElement;
        this.resourceType = d3.a.toEnumSet(i);
    }
}
