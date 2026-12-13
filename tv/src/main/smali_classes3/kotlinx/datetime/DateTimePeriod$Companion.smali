.class public final Lkotlinx/datetime/DateTimePeriod$Companion;
.super Ljava/lang/Object;
.source "DateTimePeriod.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/datetime/DateTimePeriod;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000f\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0008H\u00c6\u0001\u00a8\u0006\t"
    }
    d2 = {
        "Lkotlinx/datetime/DateTimePeriod$Companion;",
        "",
        "()V",
        "parse",
        "Lkotlinx/datetime/DateTimePeriod;",
        "text",
        "",
        "serializer",
        "Lkotlinx/serialization/KSerializer;",
        "kotlinx-datetime"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lkotlinx/datetime/DateTimePeriod$Companion;-><init>()V

    return-void
.end method

.method private static final parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;
    .locals 3

    .line 1
    new-instance v0, Lkotlinx/datetime/DateTimeFormatException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Parse error at char "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, ": "

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Lkotlinx/datetime/DateTimeFormatException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method private static final parse$toIntThrowing(JIC)I
    .locals 2

    .line 1
    const-wide/32 v0, -0x80000000

    .line 2
    .line 3
    .line 4
    cmp-long v0, p0, v0

    .line 5
    .line 6
    if-ltz v0, :cond_0

    .line 7
    .line 8
    const-wide/32 v0, 0x7fffffff

    .line 9
    .line 10
    .line 11
    cmp-long v0, p0, v0

    .line 12
    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    long-to-int p0, p0

    .line 16
    return p0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Value "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, " does not fit into an Int, which is required for component \'"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const/16 p0, 0x27

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 48
    .line 49
    .line 50
    new-instance p0, Lm6/d;

    .line 51
    .line 52
    invoke-direct {p0}, Lm6/d;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0
.end method


# virtual methods
.method public final parse(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod;
    .locals 21

    move-object/from16 v0, p1

    const-string v1, "text"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    .line 1
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v15

    const/4 v2, 0x6

    const/4 v1, 0x7

    if-lt v3, v15, :cond_4

    if-eqz v4, :cond_3

    if-eq v4, v2, :cond_2

    int-to-long v2, v6

    mul-int/2addr v7, v1

    int-to-long v0, v7

    add-long/2addr v2, v0

    const-wide/32 v0, -0x80000000

    cmp-long v0, v0, v2

    if-gtz v0, :cond_1

    const-wide/32 v0, 0x7fffffff

    cmp-long v0, v2, v0

    if-gtz v0, :cond_1

    long-to-int v0, v2

    if-eqz v8, :cond_0

    int-to-long v1, v11

    move v11, v0

    move-wide v15, v1

    .line 2
    invoke-static/range {v9 .. v16}, Lkotlinx/datetime/DateTimePeriodKt;->DateTimePeriod(IIIIIIJ)Lkotlinx/datetime/DateTimePeriod;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    const-string v0, "At least one component is required, but none were found"

    const/4 v15, 0x0

    invoke-static {v0, v15}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_1
    const/4 v15, 0x0

    .line 4
    const-string v0, "The total number of days under \'D\' and \'W\' designators should fit into an Int"

    invoke-static {v0, v15}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 5
    :cond_2
    const-string v0, "Unexpected end of input; at least one time component is required after \'T\'"

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 6
    :cond_3
    const-string v0, "Unexpected end of input; \'P\' designator is required"

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_4
    const/16 v1, 0x2b

    const/16 v2, 0x2d

    if-nez v4, :cond_c

    add-int/lit8 v4, v3, 0x1

    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v15

    if-lt v4, v15, :cond_6

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-eq v15, v1, :cond_5

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-eq v15, v2, :cond_5

    goto :goto_1

    .line 8
    :cond_5
    const-string v0, "Unexpected end of string; \'P\' designator is required"

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 9
    :cond_6
    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v15

    const/16 v2, 0x50

    if-ne v15, v1, :cond_7

    const/16 v1, 0x2d

    goto :goto_2

    :cond_7
    const/16 v1, 0x2d

    if-ne v15, v1, :cond_a

    .line 10
    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-ne v15, v1, :cond_8

    const/4 v5, -0x1

    .line 11
    :cond_8
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-ne v1, v2, :cond_9

    add-int/lit8 v3, v3, 0x2

    goto :goto_3

    .line 12
    :cond_9
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected \'P\', got \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v0, 0x27

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_a
    if-ne v15, v2, :cond_b

    move v3, v4

    :goto_3
    const/4 v4, 0x1

    goto/16 :goto_0

    .line 13
    :cond_b
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected \'+\', \'-\', \'P\', got \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v0, 0x27

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 14
    :cond_c
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v15, 0x30

    if-ne v2, v1, :cond_d

    const/16 v1, 0x2d

    goto :goto_4

    :cond_d
    const/16 v1, 0x2d

    if-ne v2, v1, :cond_10

    .line 15
    :goto_4
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v2, v1, :cond_e

    mul-int/lit8 v1, v5, -0x1

    goto :goto_5

    :cond_e
    move v1, v5

    :goto_5
    add-int/lit8 v2, v3, 0x1

    .line 16
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v8

    if-ge v2, v8, :cond_f

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-gt v15, v8, :cond_f

    const/16 v15, 0x3a

    if-ge v8, v15, :cond_f

    goto :goto_7

    .line 17
    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "A number expected after \'"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v0, 0x27

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_10
    move v1, v15

    if-gt v1, v2, :cond_11

    const/16 v1, 0x3a

    if-ge v2, v1, :cond_11

    goto :goto_6

    :cond_11
    const/16 v1, 0x54

    if-ne v2, v1, :cond_13

    const/4 v1, 0x6

    if-ge v4, v1, :cond_12

    add-int/lit8 v3, v3, 0x1

    const/4 v4, 0x6

    goto/16 :goto_0

    .line 18
    :cond_12
    const-string v0, "Only one \'T\' designator is allowed"

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_13
    :goto_6
    move v2, v3

    move v1, v5

    :goto_7
    const-wide/16 v18, 0x0

    move v8, v5

    move v15, v6

    move/from16 v17, v7

    move-wide/from16 v5, v18

    .line 19
    :goto_8
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v7

    if-ge v2, v7, :cond_14

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v7

    move/from16 v18, v8

    const/16 v8, 0x30

    if-gt v8, v7, :cond_15

    const/16 v8, 0x3a

    if-ge v7, v8, :cond_15

    const-wide/16 v7, 0xa

    .line 20
    :try_start_0
    invoke-static {v5, v6, v7, v8}, Lkotlinx/datetime/internal/MathJvmKt;->safeMultiply(JJ)J

    move-result-wide v5

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x30

    sub-int/2addr v7, v8

    int-to-long v7, v7

    invoke-static {v5, v6, v7, v8}, Lkotlinx/datetime/internal/MathJvmKt;->safeAdd(JJ)J

    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/ArithmeticException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    move/from16 v8, v18

    goto :goto_8

    .line 21
    :catch_0
    const-string v0, "The number is too large"

    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_14
    move/from16 v18, v8

    :cond_15
    int-to-long v7, v1

    mul-long/2addr v5, v7

    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v7

    const-string v8, "Expected a designator after the numerical value"

    if-eq v2, v7, :cond_2b

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v7

    invoke-static {v7}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v7

    move/from16 v19, v9

    const/16 v9, 0x59

    move/from16 v20, v10

    .line 24
    const-string v10, "Wrong component order: should be \'Y\', \'M\', \'W\', \'D\', then designator \'T\', then \'H\', \'M\', \'S\'"

    if-ne v7, v9, :cond_17

    const/4 v1, 0x2

    if-ge v4, v1, :cond_16

    .line 25
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v9

    move v4, v1

    move v6, v15

    move/from16 v7, v17

    :goto_9
    move/from16 v10, v20

    :goto_a
    const/4 v1, 0x1

    goto/16 :goto_10

    .line 26
    :cond_16
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_17
    const/16 v9, 0x4d

    if-ne v7, v9, :cond_1b

    const/4 v9, 0x6

    if-lt v4, v9, :cond_19

    const/16 v1, 0x8

    if-ge v4, v1, :cond_18

    const/16 v7, 0x4d

    .line 27
    invoke-static {v5, v6, v3, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v13

    move v4, v1

    :goto_b
    move v6, v15

    :goto_c
    move/from16 v7, v17

    :goto_d
    move/from16 v9, v19

    goto :goto_9

    .line 28
    :cond_18
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_19
    const/16 v7, 0x4d

    const/4 v1, 0x3

    if-ge v4, v1, :cond_1a

    .line 29
    invoke-static {v5, v6, v3, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v10

    move v4, v1

    move v6, v15

    move/from16 v7, v17

    move/from16 v9, v19

    goto :goto_a

    .line 30
    :cond_1a
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_1b
    const/16 v9, 0x57

    if-ne v7, v9, :cond_1d

    const/4 v1, 0x4

    if-ge v4, v1, :cond_1c

    .line 31
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v3

    move v4, v1

    move v7, v3

    move v6, v15

    goto :goto_d

    .line 32
    :cond_1c
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_1d
    const/16 v9, 0x44

    if-ne v7, v9, :cond_1f

    const/4 v1, 0x5

    if-ge v4, v1, :cond_1e

    .line 33
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v3

    move v4, v1

    move v6, v3

    goto :goto_c

    .line 34
    :cond_1e
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_1f
    const/16 v9, 0x48

    if-ne v7, v9, :cond_21

    const/4 v9, 0x7

    if-ge v4, v9, :cond_20

    const/4 v1, 0x6

    if-lt v4, v1, :cond_20

    const/16 v1, 0x48

    .line 35
    invoke-static {v5, v6, v3, v1}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v12

    move v4, v9

    goto :goto_b

    .line 36
    :cond_20
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_21
    const/16 v9, 0x53

    const/16 v14, 0x9

    if-ne v7, v9, :cond_23

    if-ge v4, v14, :cond_22

    const/4 v1, 0x6

    if-lt v4, v1, :cond_22

    .line 37
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v1

    move v4, v14

    move v6, v15

    move/from16 v7, v17

    move/from16 v9, v19

    move/from16 v10, v20

    move v14, v1

    goto/16 :goto_a

    .line 38
    :cond_22
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    :cond_23
    const/16 v11, 0x2e

    if-ne v7, v11, :cond_24

    goto :goto_e

    :cond_24
    const/16 v11, 0x2c

    if-ne v7, v11, :cond_2a

    :goto_e
    add-int/lit8 v7, v2, 0x1

    .line 39
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v8

    if-ge v7, v8, :cond_29

    move v2, v7

    .line 40
    :goto_f
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v8

    if-ge v2, v8, :cond_25

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v11, 0x30

    if-gt v11, v8, :cond_25

    const/16 v11, 0x3a

    if-ge v8, v11, :cond_25

    add-int/lit8 v2, v2, 0x1

    goto :goto_f

    :cond_25
    sub-int v8, v2, v7

    if-gt v8, v14, :cond_28

    .line 41
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    const-string v14, "substring(...)"

    invoke-static {v7, v14}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    rsub-int/lit8 v7, v8, 0x9

    const-string v8, "0"

    invoke-static {v8, v7}, LV7/o;->A(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const/16 v8, 0xa

    .line 42
    invoke-static {v8}, LV7/a;->a(I)I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v7

    mul-int/2addr v7, v1

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-ne v1, v9, :cond_27

    const/16 v1, 0x9

    if-ge v4, v1, :cond_26

    const/4 v8, 0x6

    if-lt v4, v8, :cond_26

    .line 44
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    move-result v14

    move v4, v1

    move v11, v7

    goto/16 :goto_b

    :goto_10
    add-int/lit8 v3, v2, 0x1

    move v8, v1

    move/from16 v5, v18

    goto/16 :goto_0

    .line 45
    :cond_26
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 46
    :cond_27
    const-string v0, "Expected the \'S\' designator after a fraction"

    invoke-static {v0, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 47
    :cond_28
    const-string v0, "Only the nanosecond fractions of a second are supported"

    invoke-static {v0, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 48
    :cond_29
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Expected designator \'S\' after "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 49
    :cond_2a
    invoke-static {v8, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0

    .line 50
    :cond_2b
    invoke-static {v8, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    new-instance v0, Lm6/d;

    invoke-direct {v0}, Lm6/d;-><init>()V

    throw v0
.end method

.method public final serializer()Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer<",
            "Lkotlinx/datetime/DateTimePeriod;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlinx/datetime/serializers/DateTimePeriodIso8601Serializer;->INSTANCE:Lkotlinx/datetime/serializers/DateTimePeriodIso8601Serializer;

    .line 2
    .line 3
    check-cast v0, Lkotlinx/serialization/KSerializer;

    .line 4
    .line 5
    return-object v0
.end method
