.class public final LA5/f$b;
.super Ljava/lang/Object;
.source "MinimalEncoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA5/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Lz5/b;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:LA5/f$b;

.field public final f:I

.field public final synthetic g:LA5/f;


# direct methods
.method public constructor <init>(LA5/f;Lz5/b;IIILA5/f$b;Lz5/c;)V
    .locals 5

    .line 2
    iput-object p1, p0, LA5/f$b;->g:LA5/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, LA5/f$b;->a:Lz5/b;

    .line 4
    iput p3, p0, LA5/f$b;->b:I

    .line 5
    sget-object v0, Lz5/b;->BYTE:Lz5/b;

    if-eq p2, v0, :cond_1

    if-nez p6, :cond_0

    goto :goto_0

    :cond_0
    iget v1, p6, LA5/f$b;->c:I

    goto :goto_1

    :cond_1
    :goto_0
    move v1, p4

    :goto_1
    iput v1, p0, LA5/f$b;->c:I

    .line 6
    iput p5, p0, LA5/f$b;->d:I

    .line 7
    iput-object p6, p0, LA5/f$b;->e:LA5/f$b;

    const/4 v2, 0x0

    if-eqz p6, :cond_2

    .line 8
    iget v3, p6, LA5/f$b;->f:I

    goto :goto_2

    :cond_2
    move v3, v2

    :goto_2
    const/4 v4, 0x1

    if-ne p2, v0, :cond_3

    if-nez p6, :cond_3

    if-nez v1, :cond_4

    :cond_3
    if-eqz p6, :cond_5

    .line 9
    iget v0, p6, LA5/f$b;->c:I

    if-eq v1, v0, :cond_5

    :cond_4
    move v2, v4

    :cond_5
    const/4 v0, 0x4

    if-eqz p6, :cond_6

    .line 10
    iget-object p6, p6, LA5/f$b;->a:Lz5/b;

    if-ne p2, p6, :cond_6

    if-eqz v2, :cond_7

    .line 11
    :cond_6
    invoke-virtual {p2, p7}, Lz5/b;->getCharacterCountBits(Lz5/c;)I

    move-result p6

    add-int/2addr p6, v0

    add-int/2addr v3, p6

    .line 12
    :cond_7
    sget-object p6, LA5/f$a;->b:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, p6, p2

    if-eq p2, v4, :cond_e

    const/4 p6, 0x2

    if-eq p2, p6, :cond_c

    const/4 p7, 0x3

    if-eq p2, p7, :cond_9

    if-eq p2, v0, :cond_8

    goto :goto_5

    .line 13
    :cond_8
    invoke-static {p1}, LA5/f;->c(LA5/f;)Lr5/d;

    move-result-object p2

    invoke-static {p1}, LA5/f;->b(LA5/f;)Ljava/lang/String;

    move-result-object p1

    add-int/2addr p5, p3

    invoke-virtual {p1, p3, p5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1, p4}, Lr5/d;->c(Ljava/lang/String;I)[B

    move-result-object p1

    array-length p1, p1

    mul-int/lit8 p1, p1, 0x8

    add-int/2addr v3, p1

    if-eqz v2, :cond_f

    add-int/lit8 v3, v3, 0xc

    goto :goto_5

    :cond_9
    if-ne p5, v4, :cond_a

    goto :goto_3

    :cond_a
    if-ne p5, p6, :cond_b

    const/4 v0, 0x7

    goto :goto_3

    :cond_b
    const/16 v0, 0xa

    :goto_3
    add-int/2addr v3, v0

    goto :goto_5

    :cond_c
    if-ne p5, v4, :cond_d

    const/4 p1, 0x6

    goto :goto_4

    :cond_d
    const/16 p1, 0xb

    :goto_4
    add-int/2addr v3, p1

    goto :goto_5

    :cond_e
    add-int/lit8 v3, v3, 0xd

    .line 14
    :cond_f
    :goto_5
    iput v3, p0, LA5/f$b;->f:I

    return-void
.end method

.method public synthetic constructor <init>(LA5/f;Lz5/b;IIILA5/f$b;Lz5/c;LA5/f$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, LA5/f$b;-><init>(LA5/f;Lz5/b;IIILA5/f$b;Lz5/c;)V

    return-void
.end method

.method public static synthetic a(LA5/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LA5/f$b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(LA5/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LA5/f$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(LA5/f$b;)Lz5/b;
    .locals 0

    .line 1
    iget-object p0, p0, LA5/f$b;->a:Lz5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LA5/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LA5/f$b;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(LA5/f$b;)LA5/f$b;
    .locals 0

    .line 1
    iget-object p0, p0, LA5/f$b;->e:LA5/f$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LA5/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LA5/f$b;->b:I

    .line 2
    .line 3
    return p0
.end method
