.class public final enum Ll9/i$c;
.super Ljava/lang/Enum;
.source "Entities.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll9/i$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ll9/i$c;

.field public static final enum base:Ll9/i$c;

.field public static final enum extended:Ll9/i$c;

.field public static final enum xhtml:Ll9/i$c;


# instance fields
.field private codeKeys:[I

.field private codeVals:[I

.field private nameKeys:[Ljava/lang/String;

.field private nameVals:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Ll9/i$c;

    .line 2
    .line 3
    sget-object v1, Ll9/j;->a:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const-string v3, "xhtml"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    invoke-direct {v0, v3, v4, v1, v2}, Ll9/i$c;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Ll9/i$c;->xhtml:Ll9/i$c;

    .line 13
    .line 14
    new-instance v1, Ll9/i$c;

    .line 15
    .line 16
    sget-object v2, Ll9/j;->b:Ljava/lang/String;

    .line 17
    .line 18
    const/16 v3, 0x6a

    .line 19
    .line 20
    const-string v4, "base"

    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-direct {v1, v4, v5, v2, v3}, Ll9/i$c;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Ll9/i$c;->base:Ll9/i$c;

    .line 27
    .line 28
    new-instance v2, Ll9/i$c;

    .line 29
    .line 30
    sget-object v3, Ll9/j;->c:Ljava/lang/String;

    .line 31
    .line 32
    const/16 v4, 0x84d

    .line 33
    .line 34
    const-string v5, "extended"

    .line 35
    .line 36
    const/4 v6, 0x2

    .line 37
    invoke-direct {v2, v5, v6, v3, v4}, Ll9/i$c;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    sput-object v2, Ll9/i$c;->extended:Ll9/i$c;

    .line 41
    .line 42
    filled-new-array {v0, v1, v2}, [Ll9/i$c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Ll9/i$c;->$VALUES:[Ll9/i$c;

    .line 47
    .line 48
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p3, p4}, Ll9/i;->a(Ll9/i$c;Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$100(Ll9/i$c;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/i$c;->nameKeys:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Ll9/i$c;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Ll9/i$c;->nameKeys:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Ll9/i$c;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/i$c;->codeVals:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Ll9/i$c;[I)[I
    .locals 0

    .line 1
    iput-object p1, p0, Ll9/i$c;->codeVals:[I

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Ll9/i$c;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/i$c;->codeKeys:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Ll9/i$c;[I)[I
    .locals 0

    .line 1
    iput-object p1, p0, Ll9/i$c;->codeKeys:[I

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Ll9/i$c;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/i$c;->nameVals:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Ll9/i$c;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Ll9/i$c;->nameVals:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method private size()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/i$c;->nameKeys:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public static valueOf(Ljava/lang/String;)Ll9/i$c;
    .locals 1

    .line 1
    const-class v0, Ll9/i$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll9/i$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll9/i$c;
    .locals 1

    .line 1
    sget-object v0, Ll9/i$c;->$VALUES:[Ll9/i$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ll9/i$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll9/i$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public codepointForName(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/i$c;->nameKeys:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll9/i$c;->codeVals:[I

    .line 10
    .line 11
    aget p1, v0, p1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    :goto_0
    return p1
.end method

.method public nameForCodepoint(I)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Ll9/i$c;->codeKeys:[I

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/util/Arrays;->binarySearch([II)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Ll9/i$c;->nameVals:[Ljava/lang/String;

    .line 10
    .line 11
    array-length v2, v1

    .line 12
    add-int/lit8 v2, v2, -0x1

    .line 13
    .line 14
    if-ge v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Ll9/i$c;->codeKeys:[I

    .line 17
    .line 18
    add-int/lit8 v3, v0, 0x1

    .line 19
    .line 20
    aget v2, v2, v3

    .line 21
    .line 22
    if-ne v2, p1, :cond_0

    .line 23
    .line 24
    aget-object p1, v1, v3

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    aget-object p1, v1, v0

    .line 28
    .line 29
    :goto_0
    return-object p1

    .line 30
    :cond_1
    const-string p1, ""

    .line 31
    .line 32
    return-object p1
.end method
