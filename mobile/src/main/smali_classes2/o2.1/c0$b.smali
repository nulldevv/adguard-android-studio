.class public final Lo2/c0$b;
.super Lkotlin/jvm/internal/r;
.source "OutcomeDelivery.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c0;->c(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lkotlin/jvm/functions/Function1<",
        "-",
        "Lo2/N0;",
        "+",
        "Le7/E;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lo2/N0;",
        "Le7/E;",
        "deliver",
        "a",
        "(Lkotlin/jvm/functions/Function1;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/N0;

.field public final synthetic i:Lo2/z0;

.field public final synthetic j:Lo2/A0;

.field public final synthetic k:Lo2/h$a;


# direct methods
.method public constructor <init>(Lo2/N0;Lo2/z0;Lo2/A0;Lo2/h$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/c0$b;->e:Lo2/N0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c0$b;->i:Lo2/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/c0$b;->j:Lo2/A0;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/c0$b;->k:Lo2/h$a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo2/N0;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "deliver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo2/c0$b;->e:Lo2/N0;

    .line 7
    .line 8
    check-cast v0, Lo2/N0$d;

    .line 9
    .line 10
    invoke-virtual {v0}, Lo2/N0$d;->a()Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lo2/c0$b$a;

    .line 15
    .line 16
    iget-object v2, p0, Lo2/c0$b;->i:Lo2/z0;

    .line 17
    .line 18
    iget-object v3, p0, Lo2/c0$b;->j:Lo2/A0;

    .line 19
    .line 20
    iget-object v4, p0, Lo2/c0$b;->k:Lo2/h$a;

    .line 21
    .line 22
    invoke-direct {v1, v2, v3, v4, p1}, Lo2/c0$b$a;-><init>(Lo2/z0;Lo2/A0;Lo2/h$a;Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/c0$b;->a(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
