package rebuild.com.jagrosh.discordipc.entities;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/entities/DiscordBuild.class
public final class DiscordBuildDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/entities/DiscordBuild", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/entities/DiscordBuild;>;", "java/lang/Enum", null);

classWriter.visitSource("DiscordBuild.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CANARY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PTB", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "STABLE", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ANY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "endpoint", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "$VALUES", "[Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/entities/DiscordBuild;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/entities/DiscordBuild;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "(Ljava/lang/String;)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/jagrosh/discordipc/entities/DiscordBuild", "endpoint", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("endpoint", "Ljava/lang/String;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/DiscordBuild", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, label0, label2, 0);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "from", "(I)Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "values", "()[Lcom/jagrosh/discordipc/entities/DiscordBuild;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lcom/jagrosh/discordipc/entities/DiscordBuild;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(71, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/entities/DiscordBuild", "ordinal", "()I", false);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(72, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(70, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(75, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "ANY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("value", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, label3, label4, 4);
methodVisitor.visitLocalVariable("index", "I", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "from", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "values", "()[Lcom/jagrosh/discordipc/entities/DiscordBuild;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lcom/jagrosh/discordipc/entities/DiscordBuild;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(89, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/entities/DiscordBuild", "endpoint", "Ljava/lang/String;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/entities/DiscordBuild", "endpoint", "Ljava/lang/String;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(90, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(88, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(93, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "ANY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("value", "Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, label3, label4, 4);
methodVisitor.visitLocalVariable("endpoint", "Ljava/lang/String;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/entities/DiscordBuild;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "CANARY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "PTB", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "STABLE", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "ANY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CANARY");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("//canary.discord.com/api");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/DiscordBuild", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "CANARY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PTB");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("//ptb.discord.com/api");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/DiscordBuild", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "PTB", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(39, label2);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("STABLE");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("//discord.com/api");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/DiscordBuild", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "STABLE", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/DiscordBuild");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ANY");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/DiscordBuild", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "ANY", "Lcom/jagrosh/discordipc/entities/DiscordBuild;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "$values", "()[Lcom/jagrosh/discordipc/entities/DiscordBuild;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/DiscordBuild", "$VALUES", "[Lcom/jagrosh/discordipc/entities/DiscordBuild;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
