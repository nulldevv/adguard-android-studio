.class public final LS4/b$g;
.super Lkotlin/jvm/internal/r;
.source "BaseNotificationManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS4/b;->m(LS4/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/Context;",
        "Landroidx/core/app/NotificationCompat$Builder;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroid/content/Context;",
        "localContext",
        "Landroidx/core/app/NotificationCompat$Builder;",
        "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;",
        "a",
        "(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LS4/b;

.field public final synthetic i:LS4/c;

.field public final synthetic j:I

.field public final synthetic k:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "LJ4/a;",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/core/app/NotificationCompat$Builder;",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS4/b;LS4/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS4/b;",
            "LS4/c;",
            "I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LJ4/a;",
            "-",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/core/app/NotificationCompat$Builder;",
            "-",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS4/b$g;->e:LS4/b;

    .line 2
    .line 3
    iput-object p2, p0, LS4/b$g;->i:LS4/c;

    .line 4
    .line 5
    iput p3, p0, LS4/b$g;->j:I

    .line 6
    .line 7
    iput-object p4, p0, LS4/b$g;->k:Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    iput-object p5, p0, LS4/b$g;->l:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;
    .locals 5

    .line 1
    const-string v0, "localContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS4/b$g;->e:LS4/b;

    .line 7
    .line 8
    new-instance v1, LJ4/a;

    .line 9
    .line 10
    iget-object v2, p0, LS4/b$g;->i:LS4/c;

    .line 11
    .line 12
    invoke-direct {v1, p1, v2}, LJ4/a;-><init>(Landroid/content/Context;LS4/c;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, LS4/b$g;->e:LS4/b;

    .line 16
    .line 17
    iget-object v3, p0, LS4/b$g;->i:LS4/c;

    .line 18
    .line 19
    iget-object v4, p0, LS4/b$g;->k:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    invoke-virtual {v2, v1, v3}, LS4/b;->h(LJ4/a;LS4/c;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v4, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LS4/b$g;->e:LS4/b;

    .line 28
    .line 29
    invoke-virtual {v2}, LS4/b;->r()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget v3, p0, LS4/b$g;->j:I

    .line 34
    .line 35
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, LJ4/a;->r(Le7/n;)Lkotlin/jvm/functions/Function1;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroidx/core/app/NotificationCompat$Builder;

    .line 52
    .line 53
    iget-object v2, p0, LS4/b$g;->i:LS4/c;

    .line 54
    .line 55
    invoke-interface {v2}, LS4/c;->getGroup()LS4/d;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-virtual {v2}, LS4/d;->a()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v2, 0x0

    .line 67
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/core/app/NotificationCompat$Builder;->setGroup(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, LS4/b$g;->l:Lkotlin/jvm/functions/Function2;

    .line 72
    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v2, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_1
    const-string v2, "also(...)"

    .line 82
    .line 83
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget v2, p0, LS4/b$g;->j:I

    .line 87
    .line 88
    invoke-static {v0, v1, p1, v2}, LS4/b;->g(LS4/b;Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS4/b$g;->a(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
