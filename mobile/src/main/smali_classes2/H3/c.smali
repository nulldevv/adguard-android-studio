.class public final LH3/c;
.super Ljava/lang/Object;
.source "DnsServersDataResolverImpl.kt"

# interfaces
.implements LH3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH3/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LH3/c;",
        "LH3/b;",
        "<init>",
        "()V",
        "",
        "name",
        "LI3/c;",
        "a",
        "(Ljava/lang/String;)LI3/c;",
        "dns_servers_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)LI3/c;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    sget-object v0, LI3/c;->Companion:LI3/c$a;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LI3/c$a;->a(Ljava/lang/String;)LI3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, LH3/c$a;->a:LH3/c$a;

    .line 12
    .line 13
    invoke-virtual {p1}, LH3/c$a;->b()LI3/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    if-nez p1, :cond_2

    .line 18
    .line 19
    :cond_1
    sget-object p1, LH3/c$a;->a:LH3/c$a;

    .line 20
    .line 21
    invoke-virtual {p1}, LH3/c$a;->a()LI3/c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_2
    return-object p1
.end method
