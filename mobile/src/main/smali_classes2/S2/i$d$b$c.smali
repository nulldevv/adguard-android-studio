.class public final LS2/i$d$b$c;
.super LS2/i$d$b;
.source "SecurityCertificateViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/i$d$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0011\u001a\u0004\u0008\u0010\u0010\u0013R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0015\u001a\u0004\u0008\u0018\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "LS2/i$d$b$c;",
        "LS2/i$d$b;",
        "Ljava/util/Date;",
        "personalValidationDate",
        "intermediateValidationDate",
        "LJ/p;",
        "rootType",
        "",
        "personalCertExpired",
        "intermediateCertExpired",
        "httpsFilteringEnabled",
        "httpsCertificateInstalled",
        "LI5/b$b;",
        "rawRootType",
        "<init>",
        "(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V",
        "j",
        "Ljava/util/Date;",
        "l",
        "()Ljava/util/Date;",
        "k",
        "Z",
        "()Z",
        "m",
        "i",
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

.field public final k:Ljava/util/Date;

.field public final l:Z

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/util/Date;Ljava/util/Date;LJ/p;ZZZZLI5/b$b;)V
    .locals 12

    .line 1
    move-object v9, p0

    .line 2
    move-object v10, p1

    .line 3
    move-object v11, p2

    .line 4
    const-string v0, "personalValidationDate"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "intermediateValidationDate"

    .line 10
    .line 11
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "rootType"

    .line 15
    .line 16
    move-object v3, p3

    .line 17
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "rawRootType"

    .line 21
    .line 22
    move-object/from16 v7, p8

    .line 23
    .line 24
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v1, 0x1

    .line 30
    const/4 v2, 0x1

    .line 31
    move-object v0, p0

    .line 32
    move/from16 v5, p6

    .line 33
    .line 34
    move/from16 v6, p7

    .line 35
    .line 36
    invoke-direct/range {v0 .. v8}, LS2/i$d$b;-><init>(ZZLJ/p;ZZZLI5/b$b;Lkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    iput-object v10, v9, LS2/i$d$b$c;->j:Ljava/util/Date;

    .line 40
    .line 41
    iput-object v11, v9, LS2/i$d$b$c;->k:Ljava/util/Date;

    .line 42
    .line 43
    move/from16 v0, p4

    .line 44
    .line 45
    iput-boolean v0, v9, LS2/i$d$b$c;->l:Z

    .line 46
    .line 47
    move/from16 v0, p5

    .line 48
    .line 49
    iput-boolean v0, v9, LS2/i$d$b$c;->m:Z

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS2/i$d$b$c;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/i$d$b$c;->k:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS2/i$d$b$c;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/i$d$b$c;->j:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method
