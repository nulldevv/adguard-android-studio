.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a;->c(LD4/s;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:Landroid/widget/Button;

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lkotlin/jvm/internal/D;

.field public final synthetic l:Lkotlin/jvm/internal/D;

.field public final synthetic m:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;Landroid/widget/Button;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->i:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->l:Lkotlin/jvm/internal/D;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->m:Lkotlin/jvm/internal/D;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-boolean p1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 4
    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->i:Landroid/widget/Button;

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->j:Lkotlin/jvm/internal/D;

    .line 10
    .line 11
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->k:Lkotlin/jvm/internal/D;

    .line 16
    .line 17
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->l:Lkotlin/jvm/internal/D;

    .line 22
    .line 23
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->m:Lkotlin/jvm/internal/D;

    .line 28
    .line 29
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 37
    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$t$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
