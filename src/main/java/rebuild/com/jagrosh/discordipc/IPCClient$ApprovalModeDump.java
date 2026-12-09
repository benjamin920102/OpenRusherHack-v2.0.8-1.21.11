package rebuild.com.jagrosh.discordipc;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/IPCClient$ApprovalMode.class
public final class IPCClient$ApprovalModeDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;>;", "java/lang/Enum", null);

classWriter.visitSource("IPCClient.java", null);

classWriter.visitInnerClass("com/jagrosh/discordipc/IPCClient$ApprovalMode", "com/jagrosh/discordipc/IPCClient", "ApprovalMode", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ACCEPT", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DENY", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(780, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(780, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/IPCClient$ApprovalMode");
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
methodVisitor.visitLineNumber(780, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(780, label0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/IPCClient$ApprovalMode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "ACCEPT", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "DENY", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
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
methodVisitor.visitLineNumber(781, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$ApprovalMode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ACCEPT");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "ACCEPT", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$ApprovalMode");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DENY");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "DENY", "Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(780, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "$values", "()[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$ApprovalMode", "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$ApprovalMode;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
