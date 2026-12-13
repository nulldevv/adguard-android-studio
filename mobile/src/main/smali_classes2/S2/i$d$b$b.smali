.class public final LS2/i$d$b$b;
.super LS2/i$d$b;
.source "SecurityCertificateViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/i$d$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "LS2/i$d$b$b;",
        "LS2/i$d$b;",
        "Ljava/util/Date;",
        "intermediateValidationDate",
        "LJ/p;",
        "rootType",
        "",
        "intermediateCertExpired",
        "httpsFilteringEnabled",
        "httpsCertificateInstalled",
        "LI5/b$b;",
        "rawRootType",
        "<init>",
        "(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V",
        "j",
        "Ljava/util/Date;",
        "()Ljava/util/Date;",
        "k",
        "Z",
        "i",
        "()Z",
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
.field public final j:Ljava/util/Date;

.field public final k:Z


# direct methods
.method public constructor <init>(Ljava/util/Date;LJ/p;ZZZLI5/b$b;)V
    .locals 11

    .line 1
    move-object v9, p0

    .line 2
    move-object v10, p1

    .line 3
    const-string v0, "intermediateValidationDate"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "rootType"

    .line 9
    .line 10
    move-object v3, p2

    .line 11
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "rawRootType"

    .line 15
    .line 16
    move-object/from16 v7, p6

    .line 17
    .line 18
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x1

    .line 25
    move-object v0, p0

    .line 26
    move v5, p4

    .line 27
    move/from16 v6, p5

    .line 28
    .line 29
    invoke-direct/range {v0 .. v8}, LS2/i$d$b;-><init>(ZZLJ/p;ZZZLI5/b$b;Lkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput-object v10, v9, LS2/i$d$b$b;->j:Ljava/util/Date;

    .line 33
    .line 34
    move v0, p3

    .line 35
    iput-boolean v0, v9, LS2/i$d$b$b;->k:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS2/i$d$b$b;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/i$d$b$b;->j:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method
