.class public final Lo2/c0$b$a;
.super Lkotlin/jvm/internal/r;
.source "OutcomeDelivery.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c0$b;->a(Lkotlin/jvm/functions/Function1;)V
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
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Lo2/A0;

.field public final synthetic j:Lo2/h$a;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo2/N0;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/A0;Lo2/h$a;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/z0;",
            "Lo2/A0;",
            "Lo2/h$a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo2/N0;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/c0$b$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c0$b$a;->i:Lo2/A0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/c0$b$a;->j:Lo2/h$a;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/c0$b$a;->k:Lkotlin/jvm/functions/Function1;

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
.method public final a(Lo2/N0;)V
    .locals 3

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo2/c0$b$a;->e:Lo2/z0;

    .line 7
    .line 8
    invoke-interface {v0}, Lo2/z0;->j()Lo2/l;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lo2/l;->a()Lo2/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lo2/c0$b$a;->i:Lo2/A0;

    .line 17
    .line 18
    iget-object v2, p0, Lo2/c0$b$a;->j:Lo2/h$a;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lo2/h;->a(Lo2/A0;Lo2/h$a;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lo2/c0$b$a;->k:Lkotlin/jvm/functions/Function1;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo2/N0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/c0$b$a;->a(Lo2/N0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
