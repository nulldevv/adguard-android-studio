.class public final LH0/h$k;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerNotificationAssistantImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH0/h;->C(LH0/i$j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ3/a;",
        "Landroid/content/Context;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ3/a;",
        "Landroid/content/Context;",
        "context",
        "Lm6/E;",
        "a",
        "(LJ3/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH0/h;

.field public final synthetic i:Lo1/r;


# direct methods
.method public constructor <init>(LH0/h;Lo1/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH0/h$k;->e:LH0/h;

    .line 2
    .line 3
    iput-object p2, p0, LH0/h$k;->i:Lo1/r;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LJ3/a;Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "$this$showNotificationAndSave"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LH0/h$k;->e:LH0/h;

    .line 12
    .line 13
    iget-object v1, p0, LH0/h$k;->i:Lo1/r;

    .line 14
    .line 15
    invoke-static {v0, p1, v1, p2}, LH0/h;->j(LH0/h;LJ3/a;Lo1/r;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ3/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LH0/h$k;->a(LJ3/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
