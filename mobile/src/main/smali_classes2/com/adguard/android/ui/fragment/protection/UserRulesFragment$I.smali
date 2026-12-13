.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->I0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "a",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic i:LX2/a;

.field public final synthetic j:Landroid/net/Uri;

.field public final synthetic k:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->i:LX2/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->j:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->k:Landroid/app/Activity;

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
.method public final a(LC4/h;)V
    .locals 10

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    invoke-virtual {p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v8

    .line 18
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->i:LX2/a;

    .line 23
    .line 24
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->j:Landroid/net/Uri;

    .line 25
    .line 26
    move-object v1, v9

    .line 27
    move v5, v8

    .line 28
    move v6, v7

    .line 29
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;II)V

    .line 30
    .line 31
    .line 32
    const-string v1, "Export processing"

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1, v9}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "Export successfully ended"

    .line 38
    .line 39
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$b;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$b;

    .line 40
    .line 41
    invoke-virtual {p1, v7, v0, v1}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->k:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/app/Activity;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "Export failed"

    .line 54
    .line 55
    invoke-virtual {p1, v8, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->a(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
