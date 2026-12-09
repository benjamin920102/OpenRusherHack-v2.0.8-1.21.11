package rebuild.com.jagrosh.discordipc.entities;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/entities/User$DefaultAvatar.class
public final class User$DefaultAvatarDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;>;", "java/lang/Enum", null);

classWriter.visitSource("User.java", null);

classWriter.visitInnerClass("com/jagrosh/discordipc/entities/User$DefaultAvatar", "com/jagrosh/discordipc/entities/User", "DefaultAvatar", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "BLURPLE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "GREY", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "GREEN", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ORANGE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "RED", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "text", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(204, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "$VALUES", "[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(204, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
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
methodVisitor.visitLineNumber(213, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(214, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "text", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(215, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("text", "Ljava/lang/String;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(219, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "text", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(204, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "BLURPLE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "GREY", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "GREEN", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "ORANGE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "RED", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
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
methodVisitor.visitLineNumber(205, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("BLURPLE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("6debd47ed13483642cf09e832ed0bc1b");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "BLURPLE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(206, label1);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("GREY");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("322c936a8c8be1b803cd94861bdfa868");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "GREY", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(207, label2);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("GREEN");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("dd4dbc0016779df1378e7812eabaa04d");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "GREEN", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(208, label3);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ORANGE");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitLdcInsn("0e291f67c9274a1abdddeb3fd919cbaa");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "ORANGE", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(209, label4);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/User$DefaultAvatar");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("RED");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitLdcInsn("1cbd08c76f8af6dddce02c5138971129");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "RED", "Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(204, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "$values", "()[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/User$DefaultAvatar", "$VALUES", "[Lcom/jagrosh/discordipc/entities/User$DefaultAvatar;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
