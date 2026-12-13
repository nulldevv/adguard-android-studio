.class public final LG/n$s;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;->Zb(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LG/n;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

.field public final synthetic k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;


# direct methods
.method public constructor <init>(LG/n;Ljava/lang/String;Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$s;->e:LG/n;

    .line 2
    .line 3
    iput-object p2, p0, LG/n$s;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LG/n$s;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    .line 6
    .line 7
    iput-object p4, p0, LG/n$s;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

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
    invoke-virtual {p0}, LG/n$s;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LG/n$s;->e:LG/n;

    invoke-static {v0}, LG/n;->Ib(LG/n;)V

    .line 3
    iget-object v2, p0, LG/n$s;->i:Ljava/lang/String;

    .line 4
    iget-object v0, p0, LG/n$s;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v3, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElementName:Ljava/lang/String;

    const-string v0, "htmlElementName"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LG/n$s;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v0, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElement:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v4, 0x3e8

    if-le v1, v4, :cond_0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v1, "substring(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, LG/n$s;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v5, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->filterRule:Lcom/adguard/filter/NativeFilterRule;

    .line 7
    iget-object v6, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->blockedUrl:Ljava/lang/String;

    .line 8
    iget-object v0, p0, LG/n$s;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    iget-object v7, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->url:Ljava/lang/String;

    .line 9
    iget-object v8, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->referer:Ljava/lang/String;

    .line 10
    iget-object v9, v0, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->host:Ljava/lang/String;

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    .line 12
    iget-object v0, p0, LG/n$s;->j:Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;

    iget-object v12, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->resourceType:Ljava/util/EnumSet;

    .line 13
    new-instance v0, LG/h$r;

    move-object v1, v0

    invoke-direct/range {v1 .. v12}, LG/h$r;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V

    .line 14
    iget-object v1, p0, LG/n$s;->i:Ljava/lang/String;

    .line 15
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LG/h;

    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 17
    iget-object v2, p0, LG/n$s;->e:LG/n;

    invoke-static {v2}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v2

    new-instance v3, Le7/n;

    iget-object v4, p0, LG/n$s;->e:LG/n;

    invoke-static {v4}, LG/n;->Bb(LG/n;)LG/n$h;

    move-result-object v4

    invoke-virtual {v4}, LG/n$h;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v3, v4, v1}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 18
    :goto_0
    iget-object v1, p0, LG/n$s;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    move-result v1

    const/16 v2, 0x2710

    if-le v1, v2, :cond_1

    .line 19
    iget-object v1, p0, LG/n$s;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, p0, LG/n$s;->e:LG/n;

    invoke-static {v1}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v1

    new-instance v2, LG/o;

    invoke-direct {v2, v0}, LG/o;-><init>(Ljava/lang/String;)V

    .line 21
    const-class v0, LG/o;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
