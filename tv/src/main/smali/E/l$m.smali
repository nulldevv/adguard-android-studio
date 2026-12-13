.class public final LE/l$m;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/l;->m2(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LE/l;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

.field public final synthetic k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;


# direct methods
.method public constructor <init>(LE/l;Ljava/lang/String;Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/l$m;->e:LE/l;

    .line 2
    .line 3
    iput-object p2, p0, LE/l$m;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LE/l$m;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    .line 6
    .line 7
    iput-object p4, p0, LE/l$m;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE/l$m;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LE/l$m;->e:LE/l;

    invoke-static {v0}, LE/l;->Z1(LE/l;)V

    .line 3
    iget-object v2, p0, LE/l$m;->i:Ljava/lang/String;

    .line 4
    iget-object v0, p0, LE/l$m;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v3, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElementName:Ljava/lang/String;

    const-string v0, "htmlElementName"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LE/l$m;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v0, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElement:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v4, 0x3e8

    if-le v1, v4, :cond_0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "substring(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "..."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    move-object v4, v0

    const-string v0, "let(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, LE/l$m;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v5, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->filterRule:Lcom/adguard/filter/NativeFilterRule;

    .line 7
    iget-object v6, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->blockedUrl:Ljava/lang/String;

    .line 8
    iget-object v0, p0, LE/l$m;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    iget-object v7, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->url:Ljava/lang/String;

    .line 9
    iget-object v8, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->referer:Ljava/lang/String;

    .line 10
    iget-object v9, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->host:Ljava/lang/String;

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    .line 12
    iget-object v0, p0, LE/l$m;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v12, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->resourceType:Ljava/util/EnumSet;

    .line 13
    new-instance v0, LE/h$r;

    move-object v1, v0

    invoke-direct/range {v1 .. v12}, LE/h$r;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V

    .line 14
    iget-object v1, p0, LE/l$m;->i:Ljava/lang/String;

    .line 15
    invoke-static {v0, v1}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lm6/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LE/h;

    invoke-virtual {v0}, Lm6/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 17
    iget-object v2, p0, LE/l$m;->e:LE/l;

    invoke-static {v2}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v2

    new-instance v3, Lm6/n;

    iget-object v4, p0, LE/l$m;->e:LE/l;

    invoke-static {v4}, LE/l;->S1(LE/l;)LE/l$d;

    move-result-object v4

    invoke-virtual {v4}, LE/l$d;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v3, v4, v1}, Lm6/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 18
    :goto_0
    iget-object v1, p0, LE/l$m;->e:LE/l;

    invoke-static {v1}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    move-result v1

    const/16 v2, 0x2710

    if-le v1, v2, :cond_1

    .line 19
    iget-object v1, p0, LE/l$m;->e:LE/l;

    invoke-static {v1}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, p0, LE/l$m;->e:LE/l;

    invoke-static {v1}, LE/l;->O0(LE/l;)Lp2/e;

    move-result-object v1

    new-instance v2, LE/m;

    invoke-direct {v2, v0}, LE/m;-><init>(Ljava/lang/String;)V

    .line 21
    const-class v0, LE/m;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
