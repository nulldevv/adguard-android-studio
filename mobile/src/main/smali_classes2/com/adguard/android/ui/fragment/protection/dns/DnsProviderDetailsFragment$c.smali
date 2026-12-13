.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;
.super LN4/S;
.source "DnsProviderDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;",
        "",
        "name",
        "description",
        "LX4/a;",
        "colorStrategy",
        "",
        "providerId",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Ljava/lang/String;Ljava/lang/String;LX4/a;I)V",
        "g",
        "LX4/a;",
        "i",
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
.field public final g:LX4/a;

.field public final synthetic h:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Ljava/lang/String;Ljava/lang/String;LX4/a;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LX4/a;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "description"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;->h:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    .line 17
    .line 18
    sget v2, Le/g;->g3:I

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$a;

    .line 21
    .line 22
    move-object v3, v0

    .line 23
    move-object v4, p2

    .line 24
    move-object v5, p3

    .line 25
    move-object v6, p1

    .line 26
    move v7, p5

    .line 27
    move-object v8, p4

    .line 28
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;ILX4/a;)V

    .line 29
    .line 30
    .line 31
    sget-object v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$b;

    .line 32
    .line 33
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$c;

    .line 34
    .line 35
    invoke-direct {v6, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c$c;-><init>(LX4/a;)V

    .line 36
    .line 37
    .line 38
    const/16 v8, 0x24

    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    move-object v1, p0

    .line 44
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 45
    .line 46
    .line 47
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;->g:LX4/a;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final i()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;->g:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method
