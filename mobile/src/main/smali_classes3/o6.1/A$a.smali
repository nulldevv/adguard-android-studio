.class public Lo6/A$a;
.super Ljava/lang/Object;
.source "HashType.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/A$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo6/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/crypto/tink/shaded/protobuf/A$d<",
        "Lo6/A;",
        ">;"
    }
.end annotation


# direct methods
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
.method public bridge synthetic a(I)Lcom/google/crypto/tink/shaded/protobuf/A$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo6/A$a;->b(I)Lo6/A;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(I)Lo6/A;
    .locals 0

    .line 1
    invoke-static {p1}, Lo6/A;->forNumber(I)Lo6/A;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
