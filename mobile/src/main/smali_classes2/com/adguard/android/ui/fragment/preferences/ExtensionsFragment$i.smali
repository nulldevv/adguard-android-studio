.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->l0(LI2/u$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

.field public final synthetic i:LI2/u$b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LI2/u$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->i:LI2/u$b;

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
.method public final a(Landroid/view/View;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->i:LI2/u$b;

    .line 13
    .line 14
    invoke-virtual {v0}, LI2/u$b;->a()LC/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->i:LI2/u$b;

    .line 19
    .line 20
    invoke-virtual {v1}, LI2/u$b;->b()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p1, v0, v1}, LI2/w;->t(LC/a;I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, LI2/p;->f()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$i;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
