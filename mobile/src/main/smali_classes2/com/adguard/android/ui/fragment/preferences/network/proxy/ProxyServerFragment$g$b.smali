.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/b0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/b0;",
        "Le7/E;",
        "a",
        "(LN4/b0;)V"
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;->i:LC5/b;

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
.method public final a(LN4/b0;)V
    .locals 5

    .line 1
    const-string v0, "$this$onSwipe"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 13
    .line 14
    sget-object v1, LN4/Z;->Left:LN4/Z;

    .line 15
    .line 16
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b$a;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 19
    .line 20
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;->i:LC5/b;

    .line 21
    .line 22
    invoke-direct {v2, v0, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b$a;-><init>(Lkotlin/jvm/internal/E;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1, v2}, LN4/b0;->c(LN4/Z;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/b0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$b;->a(LN4/b0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
