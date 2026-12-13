.class public Lcom/adguard/corelibs/proxy/FilteringLogAction;
.super Ljava/lang/Object;
.source "FilteringLogAction.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;,
        Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;
    }
.end annotation


# instance fields
.field private final allowedOptions:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation
.end field

.field private final code:Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;

.field private final requiredOptions:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation
.end field

.field private final suggestedOptions:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation
.end field

.field private final templates:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;IIILcom/adguard/corelibs/proxy/FilteringLogAction$Code;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;",
            ">;III",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->templates:Ljava/util/List;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->fromValues(I)Ljava/util/EnumSet;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->allowedOptions:Ljava/util/EnumSet;

    .line 11
    .line 12
    invoke-static {p3}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->fromValues(I)Ljava/util/EnumSet;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->requiredOptions:Ljava/util/EnumSet;

    .line 17
    .line 18
    invoke-static {p4}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->fromValues(I)Ljava/util/EnumSet;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->suggestedOptions:Ljava/util/EnumSet;

    .line 23
    .line 24
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->code:Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;

    .line 25
    .line 26
    return-void
.end method

.method public static synthetic access$000(JLcom/adguard/corelibs/proxy/RequestProcessedEvent;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/corelibs/proxy/FilteringLogAction;->generateRuleFromTemplate0(JLcom/adguard/corelibs/proxy/RequestProcessedEvent;I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static native actionFromCookieEvent(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)Lcom/adguard/corelibs/proxy/FilteringLogAction;
.end method

.method public static actionFromEvent(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)Lcom/adguard/corelibs/proxy/FilteringLogAction;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/adguard/corelibs/proxy/FilteringLogAction;->actionFromEventAndRule(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/FilteringLogAction;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static native actionFromEventAndRule(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/FilteringLogAction;
.end method

.method public static native actionFromHtmlEvent(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)Lcom/adguard/corelibs/proxy/FilteringLogAction;
.end method

.method private static native generateRuleFromTemplate0(JLcom/adguard/corelibs/proxy/RequestProcessedEvent;I)Ljava/lang/String;
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->templates:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;->destroy()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->templates:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getAllowedOptions()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->allowedOptions:Ljava/util/EnumSet;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->copyOf(Ljava/util/EnumSet;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCode()Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->code:Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequiredOptions()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->requiredOptions:Ljava/util/EnumSet;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->copyOf(Ljava/util/EnumSet;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSuggestedOptions()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->suggestedOptions:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTemplates()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction;->templates:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
