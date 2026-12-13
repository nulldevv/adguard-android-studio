.class public final LG0/d$a;
.super Lkotlin/jvm/internal/r;
.source "PrivateDnsConflictNotificationPresenter.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG0/d;->a(Lw3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ4/a;",
        "Landroid/content/Context;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ4/a;",
        "Landroid/content/Context;",
        "it",
        "Le7/E;",
        "a",
        "(LJ4/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LG0/d$a;->e:I

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LJ4/a;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "$this$updateNotification"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget v0, Le/l;->et:I

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget v0, p0, LG0/d$a;->e:I

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 27
    .line 28
    .line 29
    sget-object p2, LK4/c;->Activity:LK4/c;

    .line 30
    .line 31
    sget-object v0, LG0/d$a$a;->e:LG0/d$a$a;

    .line 32
    .line 33
    invoke-virtual {p1, p2, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LG0/d$a;->a(LJ4/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
