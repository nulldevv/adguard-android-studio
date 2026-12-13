.class public final Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;
.super Lkotlin/jvm/internal/r;
.source "AppDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;->s0(Ljava/lang/String;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "a",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;->i:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;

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
.method public final a(LC4/b;)V
    .locals 9

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v2}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, v2, Lkotlin/jvm/internal/D;->e:Z

    .line 13
    .line 14
    new-instance v3, Lkotlin/jvm/internal/D;

    .line 15
    .line 16
    invoke-direct {v3}, Lkotlin/jvm/internal/D;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, v3, Lkotlin/jvm/internal/D;->e:Z

    .line 20
    .line 21
    new-instance v4, Lkotlin/jvm/internal/D;

    .line 22
    .line 23
    invoke-direct {v4}, Lkotlin/jvm/internal/D;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-boolean v0, v4, Lkotlin/jvm/internal/D;->e:Z

    .line 27
    .line 28
    new-instance v5, Lkotlin/jvm/internal/D;

    .line 29
    .line 30
    invoke-direct {v5}, Lkotlin/jvm/internal/D;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-boolean v0, v5, Lkotlin/jvm/internal/D;->e:Z

    .line 34
    .line 35
    new-instance v6, Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    invoke-direct {v6}, Lkotlin/jvm/internal/D;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-boolean v0, v6, Lkotlin/jvm/internal/D;->e:Z

    .line 41
    .line 42
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget v1, Le/l;->Ch:I

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l$a;

    .line 56
    .line 57
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;->e:Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct {v1, v7}, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l$a;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    sget v0, Le/g;->S4:I

    .line 66
    .line 67
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l$b;

    .line 68
    .line 69
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;->i:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;

    .line 70
    .line 71
    move-object v1, v8

    .line 72
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l$b;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0, v8}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$l;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
