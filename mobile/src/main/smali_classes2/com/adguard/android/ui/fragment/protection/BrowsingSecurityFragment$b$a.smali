.class public final Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b$a;
.super Lkotlin/jvm/internal/r;
.source "BrowsingSecurityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b;->invoke(Ljava/lang/Object;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->G(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LI2/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LI2/o;->g(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->G(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LI2/o;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LI2/o;->f()LX4/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->H(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;LX4/a;)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
