.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFiltersFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u;->d(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

.field public final synthetic j:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Ly/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Ly/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;",
            "Lkotlin/jvm/internal/G<",
            "Ly/b;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ly/b;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->l:I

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
.method public final a(LF4/c;)V
    .locals 8

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->bu:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    new-instance v3, Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    invoke-direct {v3}, Lkotlin/jvm/internal/G;-><init>()V

    .line 18
    .line 19
    .line 20
    sget v0, Le/g;->E:I

    .line 21
    .line 22
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a$a;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->e:Lkotlin/jvm/internal/G;

    .line 25
    .line 26
    invoke-direct {v1, v3, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a$a;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a$b;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 35
    .line 36
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->j:Lkotlin/jvm/internal/G;

    .line 37
    .line 38
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->k:Lkotlin/jvm/functions/Function1;

    .line 39
    .line 40
    iget v7, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->l:I

    .line 41
    .line 42
    move-object v2, v0

    .line 43
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u$a;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
