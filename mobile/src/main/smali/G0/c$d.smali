.class public final LG0/c$d;
.super LS4/e;
.source "NotificationManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LG0/c$d;",
        "LS4/e;",
        "<init>",
        "()V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:LG0/c$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG0/c$d;

    .line 2
    .line 3
    invoke-direct {v0}, LG0/c$d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG0/c$d;->b:LG0/c$d;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0xa91

    .line 2
    .line 3
    invoke-direct {p0, v0}, LS4/e;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
