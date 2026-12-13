.class public final Lr4/g$c;
.super Lkotlin/jvm/internal/r;
.source "AndroidZipperImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr4/g;->d(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "[B>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0012\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "a",
        "()[B"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lr4/g;

.field public final synthetic i:Ll4/a;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lr4/g;Ll4/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/g$c;->e:Lr4/g;

    .line 2
    .line 3
    iput-object p2, p0, Lr4/g$c;->i:Ll4/a;

    .line 4
    .line 5
    iput-object p3, p0, Lr4/g$c;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()[B
    .locals 3

    .line 1
    iget-object v0, p0, Lr4/g$c;->e:Lr4/g;

    .line 2
    .line 3
    invoke-static {v0}, Lr4/g;->i(Lr4/g;)Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lr4/g$c;->i:Ll4/a;

    .line 8
    .line 9
    invoke-interface {v1}, Ll4/a;->getValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lr4/g$c;->j:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;->nativeReadEntry(ILjava/lang/String;)[B

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v0, v0, [B

    .line 23
    .line 24
    :cond_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr4/g$c;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
