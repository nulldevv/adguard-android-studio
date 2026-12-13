.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;
.super LN4/v;
.source "DnsProviderDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u000c\u001a\u0004\u0008\u0010\u0010\u000eR\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;",
        "LN4/v;",
        "",
        "name",
        "description",
        "",
        "drawableId",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;ILX4/a;)V",
        "g",
        "Ljava/lang/String;",
        "k",
        "()Ljava/lang/String;",
        "h",
        "j",
        "i",
        "LX4/a;",
        "()LX4/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:LX4/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILX4/a;)V
    .locals 9
    .param p3    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "description"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "colorStrategy"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$a;

    .line 17
    .line 18
    invoke-direct {v2, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$a;-><init>(Ljava/lang/String;Ljava/lang/String;ILX4/a;)V

    .line 19
    .line 20
    .line 21
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$b;

    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$c;

    .line 24
    .line 25
    invoke-direct {v5, p1, p2, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b$c;-><init>(Ljava/lang/String;Ljava/lang/String;LX4/a;)V

    .line 26
    .line 27
    .line 28
    const/16 v7, 0x12

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->g:Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->h:Ljava/lang/String;

    .line 40
    .line 41
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->i:LX4/a;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final i()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->i:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
