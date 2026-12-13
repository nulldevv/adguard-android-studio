.class public final enum Ll9/i$b;
.super Ljava/lang/Enum;
.source "Entities.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll9/i$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ll9/i$b;

.field public static final enum ascii:Ll9/i$b;

.field public static final enum fallback:Ll9/i$b;

.field public static final enum utf:Ll9/i$b;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ll9/i$b;

    .line 2
    .line 3
    const-string v1, "ascii"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ll9/i$b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ll9/i$b;->ascii:Ll9/i$b;

    .line 10
    .line 11
    new-instance v1, Ll9/i$b;

    .line 12
    .line 13
    const-string v2, "utf"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ll9/i$b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ll9/i$b;->utf:Ll9/i$b;

    .line 20
    .line 21
    new-instance v2, Ll9/i$b;

    .line 22
    .line 23
    const-string v3, "fallback"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ll9/i$b;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Ll9/i$b;->fallback:Ll9/i$b;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Ll9/i$b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Ll9/i$b;->$VALUES:[Ll9/i$b;

    .line 36
    .line 37
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static byName(Ljava/lang/String;)Ll9/i$b;
    .locals 1

    .line 1
    const-string v0, "US-ASCII"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll9/i$b;->ascii:Ll9/i$b;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "UTF-"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll9/i$b;->utf:Ll9/i$b;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, Ll9/i$b;->fallback:Ll9/i$b;

    .line 24
    .line 25
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Ll9/i$b;
    .locals 1

    .line 1
    const-class v0, Ll9/i$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll9/i$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll9/i$b;
    .locals 1

    .line 1
    sget-object v0, Ll9/i$b;->$VALUES:[Ll9/i$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ll9/i$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll9/i$b;

    .line 8
    .line 9
    return-object v0
.end method
