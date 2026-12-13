.class public final LG0/a$c;
.super LG0/a;
.source "ChannelInfo.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u00c6\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0004\u001a\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0010\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\n\u001a\u0004\u0008\u000f\u0010\u000cR\u001a\u0010\u0013\u001a\u00020\u00088\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\n\u001a\u0004\u0008\u0012\u0010\u000c\u00a8\u0006\u0014"
    }
    d2 = {
        "LG0/a$c;",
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
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    new-instance v0, LS4/d;

    .line 2
    .line 3
    sget v1, Le/l;->lg:I

    .line 4
    .line 5
    sget v2, Le/l;->jg:I

    .line 6
    .line 7
    sget v3, Le/l;->ma:I

    .line 8
    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const-string v4, "Firewall"

    .line 14
    .line 15
    invoke-direct {v0, v4, v1, v2, v3}, LS4/d;-><init>(Ljava/lang/String;IILjava/lang/Integer;)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {p0, p1, p2, v0, v1}, LG0/a;-><init>(Ljava/lang/String;ILS4/d;Lkotlin/jvm/internal/h;)V

    .line 20
    .line 21
    .line 22
    iput-object v4, p0, LG0/a$c;->e:Ljava/lang/String;

    .line 23
    .line 24
    sget p1, Le/l;->eg:I

    .line 25
    .line 26
    iput p1, p0, LG0/a$c;->i:I

    .line 27
    .line 28
    sget p1, Le/l;->Yf:I

    .line 29
    .line 30
    iput p1, p0, LG0/a$c;->j:I

    .line 31
    .line 32
    const/4 p1, 0x3

    .line 33
    iput p1, p0, LG0/a$c;->k:I

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public getDescriptionId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$c;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LG0/a$c;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImportance()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$c;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public getNameId()I
    .locals 1

    .line 1
    iget v0, p0, LG0/a$c;->i:I

    .line 2
    .line 3
    return v0
.end method
