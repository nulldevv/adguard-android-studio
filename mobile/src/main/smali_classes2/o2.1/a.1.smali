.class public final Lo2/a;
.super Ljava/lang/Object;
.source "AboutAppSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lo2/a;",
        "Lo2/G0;",
        "LD1/h;",
        "links",
        "La1/a;",
        "settingsManager",
        "<init>",
        "(LD1/h;La1/a;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "Lo2/K0;",
        "id",
        "",
        "titleResId",
        "",
        "link",
        "c",
        "(Lo2/K0;ILjava/lang/String;)Lo2/y0;",
        "e",
        "LD1/h;",
        "i",
        "La1/a;",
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
.field public final e:LD1/h;

.field public final i:La1/a;


# direct methods
.method public constructor <init>(LD1/h;La1/a;)V
    .locals 1

    .line 1
    const-string v0, "links"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lo2/a;->e:LD1/h;

    .line 15
    .line 16
    iput-object p2, p0, Lo2/a;->i:La1/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lo2/K0;->AboutPrivacyPolicy:Lo2/K0;

    .line 2
    .line 3
    sget v1, Le/l;->Ry:I

    .line 4
    .line 5
    iget-object v2, p0, Lo2/a;->e:LD1/h;

    .line 6
    .line 7
    const-string v3, "about"

    .line 8
    .line 9
    invoke-interface {v2, v3}, LD1/h;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, v0, v1, v2}, Lo2/a;->c(Lo2/K0;ILjava/lang/String;)Lo2/y0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lo2/K0;->AboutLicenseAgreement:Lo2/K0;

    .line 18
    .line 19
    sget v2, Le/l;->Py:I

    .line 20
    .line 21
    iget-object v4, p0, Lo2/a;->e:LD1/h;

    .line 22
    .line 23
    invoke-interface {v4, v3}, LD1/h;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {p0, v1, v2, v4}, Lo2/a;->c(Lo2/K0;ILjava/lang/String;)Lo2/y0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, Lo2/K0;->AboutAcknowledgements:Lo2/K0;

    .line 32
    .line 33
    sget v4, Le/l;->Ny:I

    .line 34
    .line 35
    iget-object v5, p0, Lo2/a;->e:LD1/h;

    .line 36
    .line 37
    invoke-interface {v5}, LD1/h;->n()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p0, v2, v4, v5}, Lo2/a;->c(Lo2/K0;ILjava/lang/String;)Lo2/y0;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v4, Lo2/K0;->AboutVersionHistory:Lo2/K0;

    .line 46
    .line 47
    sget v5, Le/l;->Uy:I

    .line 48
    .line 49
    iget-object v6, p0, Lo2/a;->e:LD1/h;

    .line 50
    .line 51
    iget-object v7, p0, Lo2/a;->i:La1/a;

    .line 52
    .line 53
    invoke-interface {v7}, La1/a;->k2()Lcom/adguard/android/storage/UpdateChannel;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-virtual {v7}, Lcom/adguard/android/storage/UpdateChannel;->getChannelName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-interface {v6, v3, v7}, LD1/h;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {p0, v4, v5, v3}, Lo2/a;->c(Lo2/K0;ILjava/lang/String;)Lo2/y0;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    sget-object v4, Lo2/K0;->AboutOfficialWebsite:Lo2/K0;

    .line 70
    .line 71
    sget v5, Le/l;->Qy:I

    .line 72
    .line 73
    iget-object v6, p0, Lo2/a;->e:LD1/h;

    .line 74
    .line 75
    invoke-interface {v6}, LD1/h;->c0()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {p0, v4, v5, v6}, Lo2/a;->c(Lo2/K0;ILjava/lang/String;)Lo2/y0;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    filled-new-array {v0, v1, v2, v3, v4}, [Lo2/y0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method public b(Lo2/l;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/l;",
            ")",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lo2/G0$a;->a(Lo2/G0;Lo2/l;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final c(Lo2/K0;ILjava/lang/String;)Lo2/y0;
    .locals 14

    .line 1
    new-instance v13, Lo2/y0;

    .line 2
    .line 3
    new-instance v1, Lo2/A0$d;

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    invoke-direct {v1, p1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lo2/u0;->a:Lo2/u0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lo2/u0;->a()Lo2/v0;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Lo2/F0$g;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v4, 0x2

    .line 19
    move/from16 v5, p2

    .line 20
    .line 21
    invoke-direct {v3, v5, v0, v4, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    new-instance v8, Lo2/t0$a;

    .line 25
    .line 26
    new-instance v0, Lo2/t0$c;

    .line 27
    .line 28
    new-instance v4, Lo2/a$a;

    .line 29
    .line 30
    move-object/from16 v5, p3

    .line 31
    .line 32
    invoke-direct {v4, v5}, Lo2/a$a;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v4}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {v8, v0}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 39
    .line 40
    .line 41
    const/16 v11, 0x378

    .line 42
    .line 43
    const/4 v12, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    const/4 v10, 0x0

    .line 50
    move-object v0, v13

    .line 51
    invoke-direct/range {v0 .. v12}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 52
    .line 53
    .line 54
    return-object v13
.end method
