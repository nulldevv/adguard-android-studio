.class public final Lcom/adguard/android/ui/fragment/HomeFragment$A$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$A;->a(Lt7/a;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->i:Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    move-result-object v0

    invoke-virtual {v0}, LI2/G;->a0()LI2/G$j;

    move-result-object v0

    invoke-virtual {v0}, LI2/G$j;->j()V

    .line 3
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 4
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->i:Landroidx/fragment/app/FragmentActivity;

    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->D(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/h;

    move-result-object v0

    .line 6
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/HomeFragment;->B(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/a;

    move-result-object v3

    invoke-interface {v3}, LD1/a;->m()Lz1/i;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toLowerCase(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$A$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment;->z(Lcom/adguard/android/ui/fragment/HomeFragment;)LY2/c;

    move-result-object v4

    invoke-interface {v4}, LY2/c;->a()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v4

    .line 8
    const-string v5, "home_screen"

    invoke-interface {v0, v5, v3, v4}, LD1/h;->b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 9
    invoke-static/range {v1 .. v7}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    return-void
.end method
