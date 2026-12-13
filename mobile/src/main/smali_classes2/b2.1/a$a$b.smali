.class public final Lb2/a$a$b;
.super Lb2/a$a;
.source "AdGuardVPNIntegrationSupport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lb2/a$a$b;",
        "Lb2/a$a;",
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
.field public static final e:Lb2/a$a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lb2/a$a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb2/a$a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb2/a$a$b;->e:Lb2/a$a$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    sget v2, Le/l;->f1:I

    .line 2
    .line 3
    sget v3, Le/l;->c1:I

    .line 4
    .line 5
    sget v4, Le/e;->P:I

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    const-string v1, "AdGuard VPN"

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    invoke-direct/range {v0 .. v5}, Lb2/a$a;-><init>(Ljava/lang/String;IIILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
