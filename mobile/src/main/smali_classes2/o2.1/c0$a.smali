.class public final Lo2/c0$a;
.super Lkotlin/jvm/internal/r;
.source "OutcomeDelivery.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lo2/N0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo2/N0;",
        "result",
        "Le7/E;",
        "a",
        "(Lo2/N0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/A0;

.field public final synthetic i:Lo2/z0;


# direct methods
.method public constructor <init>(Lo2/A0;Lo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/c0$a;->e:Lo2/A0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c0$a;->i:Lo2/z0;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lo2/N0;)V
    .locals 4

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lo2/N0$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lo2/c0$a;->e:Lo2/A0;

    .line 11
    .line 12
    iget-object v1, p0, Lo2/c0$a;->i:Lo2/z0;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 19
    .line 20
    const-class v1, Lm3/N;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v1, v2}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lm3/N;

    .line 32
    .line 33
    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lo2/c0$a$a;

    .line 38
    .line 39
    iget-object v2, p0, Lo2/c0$a;->e:Lo2/A0;

    .line 40
    .line 41
    iget-object v3, p0, Lo2/c0$a;->i:Lo2/z0;

    .line 42
    .line 43
    invoke-direct {v1, p1, v2, v3}, Lo2/c0$a$a;-><init>(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0, v1}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo2/N0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/c0$a;->a(Lo2/N0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
