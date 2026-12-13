.class public final LE/l$i;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/l;->j2(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V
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

.field public final synthetic j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

.field public final synthetic k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;


# direct methods
.method public constructor <init>(LE/l;Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/l$i;->e:LE/l;

    .line 2
    .line 3
    iput-object p2, p0, LE/l$i;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    .line 6
    .line 7
    iput-object p4, p0, LE/l$i;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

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
    invoke-virtual {p0}, LE/l$i;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LE/l$i;->e:LE/l;

    invoke-static {v1}, LE/l;->Z1(LE/l;)V

    .line 3
    new-instance v1, LE/h$n;

    .line 4
    iget-object v3, v0, LE/l$i;->i:Ljava/lang/String;

    .line 5
    iget-object v2, v0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    iget-object v2, v2, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->original:Lcom/adguard/corelibs/proxy/HttpHeader;

    invoke-virtual {v2}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    move-result-object v5

    const-string v2, "getValue(...)"

    invoke-static {v5, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v4, v0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    iget-object v4, v4, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->original:Lcom/adguard/corelibs/proxy/HttpHeader;

    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    move-result-object v6

    const-string v4, "getName(...)"

    invoke-static {v6, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v7, v0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    iget-object v7, v7, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->modified:Lcom/adguard/corelibs/proxy/HttpHeader;

    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v2, v0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    iget-object v2, v2, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->modified:Lcom/adguard/corelibs/proxy/HttpHeader;

    invoke-virtual {v2}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v2, v0, LE/l$i;->j:Lcom/adguard/corelibs/proxy/CookieModifiedEvent;

    iget-object v9, v2, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->appliedRules:[Lcom/adguard/filter/NativeFilterRule;

    .line 10
    iget-object v2, v0, LE/l$i;->k:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    iget-object v10, v2, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->url:Ljava/lang/String;

    .line 11
    iget-object v11, v2, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->referer:Ljava/lang/String;

    .line 12
    iget-object v12, v2, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->host:Ljava/lang/String;

    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    const/4 v15, 0x2

    const/16 v16, 0x0

    const/4 v4, 0x0

    move-object v2, v1

    .line 14
    invoke-direct/range {v2 .. v16}, LE/h$n;-><init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/h;)V

    .line 15
    iget-object v2, v0, LE/l$i;->i:Ljava/lang/String;

    .line 16
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lm6/n;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LE/h;

    invoke-virtual {v1}, Lm6/n;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 18
    iget-object v3, v0, LE/l$i;->e:LE/l;

    invoke-static {v3}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v3

    new-instance v4, Lm6/n;

    iget-object v5, v0, LE/l$i;->e:LE/l;

    invoke-static {v5}, LE/l;->S1(LE/l;)LE/l$d;

    move-result-object v5

    invoke-virtual {v5}, LE/l$d;->a()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-direct {v4, v5, v2}, Lm6/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 19
    :goto_0
    iget-object v2, v0, LE/l$i;->e:LE/l;

    invoke-static {v2}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->size()I

    move-result v2

    const/16 v3, 0x2710

    if-le v2, v3, :cond_0

    .line 20
    iget-object v2, v0, LE/l$i;->e:LE/l;

    invoke-static {v2}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_0

    .line 21
    :cond_0
    iget-object v2, v0, LE/l$i;->e:LE/l;

    invoke-static {v2}, LE/l;->O0(LE/l;)Lp2/e;

    move-result-object v2

    new-instance v3, LE/m;

    invoke-direct {v3, v1}, LE/m;-><init>(Ljava/lang/String;)V

    .line 22
    const-class v1, LE/m;

    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v2, v1, v3}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
