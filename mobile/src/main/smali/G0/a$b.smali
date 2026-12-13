.class public final LG0/a$b;
.super LG0/a;
.source "ChannelInfo.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u00c6\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0004\u001a\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0010\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\n\u001a\u0004\u0008\u000f\u0010\u000cR\u001a\u0010\u0013\u001a\u00020\u00088\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\n\u001a\u0004\u0008\u0012\u0010\u000cR\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "LG0/a$b;",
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
        "",
        "getShowBadge",
        "()Z",
        "showBadge",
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
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    const/4 v4, 0x1

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move v2, p2

    .line 7
    invoke-direct/range {v0 .. v5}, LG0/a;-><init>(Ljava/lang/String;ILS4/d;ILkotlin/jvm/internal/h;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "App Updates"

    .line 11
    .line 12
    iput-object p1, p0, LG0/a$b;->e:Ljava/lang/String;

    .line 13
    .line 14
    sget p1, Le/l;->dg:I

    .line 15
    .line 16
    iput p1, p0, LG0/a$b;->i:I

    .line 17
    .line 18
    sget p1, Le/l;->Xf:I

    .line 19
    .line 20
    iput p1, p0, LG0/a$b;->j:I

    .line 21
    .line 22
    const/4 p1, 0x3

    .line 23
    iput p1, p0, LG0/a$b;->k:I

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public getDescriptionId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$b;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LG0/a$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImportance()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$b;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public getNameId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$b;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public getShowBadge()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
