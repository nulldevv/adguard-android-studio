.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;
.super Lkotlin/jvm/internal/r;
.source "DnsFilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a;->c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/e;",
        "Le7/E;",
        "a",
        "(LL4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

.field public final synthetic j:LI2/t$b;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LI2/t$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->j:LI2/t$b;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LL4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$popup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/f;->a8:I

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b$a;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->e:Landroid/view/View;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->j:LI2/t$b;

    .line 15
    .line 16
    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b$a;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LI2/t$b;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b$a$b;->a(LL4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
