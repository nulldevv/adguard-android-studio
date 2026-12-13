.class public final LG0/a$a;
.super LG0/a;
.source "ChannelInfo.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u00c6\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0004\u001a\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0010\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\n\u001a\u0004\u0008\u000f\u0010\u000cR\u001a\u0010\u0013\u001a\u00020\u00088\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\n\u001a\u0004\u0008\u0012\u0010\u000c\u00a8\u0006\u0014"
    }
    d2 = {
        "LG0/a$a;",
        "LG0/a;",
        "",
        "e",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "id",
        "",
        "i",
        "I",
        "getNameId",
        "()I",
        "nameId",
        "j",
        "getDescriptionId",
        "descriptionId",
        "k",
        "getImportance",
        "importance",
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
.field public final e:Ljava/lang/String;

.field public final i:I

.field public final j:I

.field public final k:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    new-instance v7, LS4/d;

    .line 2
    .line 3
    sget v2, Le/l;->kg:I

    .line 4
    .line 5
    sget v3, Le/l;->ig:I

    .line 6
    .line 7
    const/16 v5, 0x8

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const-string v1, "App conflicts"

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v0, v7

    .line 14
    invoke-direct/range {v0 .. v6}, LS4/d;-><init>(Ljava/lang/String;IILjava/lang/Integer;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, p1, p2, v7, v0}, LG0/a;-><init>(Ljava/lang/String;ILS4/d;Lkotlin/jvm/internal/h;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "App conflicts"

    .line 22
    .line 23
    iput-object p1, p0, LG0/a$a;->e:Ljava/lang/String;

    .line 24
    .line 25
    sget p1, Le/l;->cg:I

    .line 26
    .line 27
    iput p1, p0, LG0/a$a;->i:I

    .line 28
    .line 29
    sget p1, Le/l;->Wf:I

    .line 30
    .line 31
    iput p1, p0, LG0/a$a;->j:I

    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    iput p1, p0, LG0/a$a;->k:I

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public getDescriptionId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$a;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LG0/a$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImportance()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$a;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public getNameId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$a;->i:I

    .line 2
    .line 3
    return v0
.end method
