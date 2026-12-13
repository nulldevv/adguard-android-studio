.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/J;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/J;",
        "Le7/E;",
        "a",
        "(LN4/J;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

.field public final synthetic i:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/V$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;",
            "LC5/b<",
            "LI2/V$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->i:LC5/b;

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
.method public final a(LN4/J;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->i:LC5/b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LN4/a;->r(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->i:LC5/b;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LN4/a;->v(Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 39
    .line 40
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$c;

    .line 41
    .line 42
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0, v2}, LN4/a;->z(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->a(LN4/J;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
