.class public final LH3/c$a;
.super Ljava/lang/Object;
.source "DnsServersDataResolverImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000b\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0008\u00a8\u0006\u000c"
    }
    d2 = {
        "LH3/c$a;",
        "",
        "<init>",
        "()V",
        "LI3/c;",
        "b",
        "LI3/c;",
        "a",
        "()LI3/c;",
        "ABSENT_SERVER_TYPE",
        "c",
        "UNDECODABLE_SERVER_TYPE",
        "dns_servers_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LH3/c$a;

.field public static final b:LI3/c;

.field public static final c:LI3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH3/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LH3/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH3/c$a;->a:LH3/c$a;

    .line 7
    .line 8
    sget-object v0, LI3/c;->Regular:LI3/c;

    .line 9
    .line 10
    sput-object v0, LH3/c$a;->b:LI3/c;

    .line 11
    .line 12
    sput-object v0, LH3/c$a;->c:LI3/c;

    .line 13
    .line 14
    return-void
.end method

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
.method public final a()LI3/c;
    .locals 1

    .line 1
    sget-object v0, LH3/c$a;->b:LI3/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LI3/c;
    .locals 1

    .line 1
    sget-object v0, LH3/c$a;->c:LI3/c;

    .line 2
    .line 3
    return-object v0
.end method
