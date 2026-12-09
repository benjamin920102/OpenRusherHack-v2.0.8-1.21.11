package rebuild.com.jagrosh.discordipc.entities;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/entities/Packet$OpCode.class
public final class Packet$OpCodeDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/entities/Packet$OpCode", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/entities/Packet$OpCode;>;", "java/lang/Enum", null);

classWriter.visitSource("Packet.java", null);

classWriter.visitInnerClass("com/jagrosh/discordipc/entities/Packet$OpCode", "com/jagrosh/discordipc/entities/Packet", "OpCode", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "HANDSHAKE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FRAME", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CLOSE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PING", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PONG", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "$VALUES", "[Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/entities/Packet$OpCode;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/entities/Packet$OpCode;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/entities/Packet$OpCode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "HANDSHAKE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "FRAME", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "CLOSE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "PING", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "PONG", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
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
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("HANDSHAKE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/Packet$OpCode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "HANDSHAKE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FRAME");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/Packet$OpCode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "FRAME", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CLOSE");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/Packet$OpCode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "CLOSE", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PING");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/Packet$OpCode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "PING", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/Packet$OpCode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PONG");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/Packet$OpCode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "PONG", "Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(120, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "$values", "()[Lcom/jagrosh/discordipc/entities/Packet$OpCode;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/Packet$OpCode", "$VALUES", "[Lcom/jagrosh/discordipc/entities/Packet$OpCode;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
