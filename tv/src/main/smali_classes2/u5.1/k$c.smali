.class public final Lu5/k$c;
.super Lr5/f;
.source "MinimalEncoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu5/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final c:Lu5/m;

.field public final d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/nio/charset/Charset;ILu5/m;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lr5/f;-><init>(Ljava/lang/String;Ljava/nio/charset/Charset;I)V

    .line 3
    iput-object p4, p0, Lu5/k$c;->c:Lu5/m;

    .line 4
    iput p5, p0, Lu5/k$c;->d:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/nio/charset/Charset;ILu5/m;ILu5/k$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lu5/k$c;-><init>(Ljava/lang/String;Ljava/nio/charset/Charset;ILu5/m;I)V

    return-void
.end method

.method public static synthetic i(Lu5/k$c;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lu5/k$c;->k()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic j(Lu5/k$c;)Lu5/m;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lu5/k$c;->l()Lu5/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lu5/k$c;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()Lu5/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/k$c;->c:Lu5/m;

    .line 2
    .line 3
    return-object v0
.end method
