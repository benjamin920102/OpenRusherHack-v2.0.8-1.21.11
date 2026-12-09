package rebuild.com.jagrosh.discordipc;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/IPCClient$1.class
public final class IPCClient$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "com/jagrosh/discordipc/IPCClient$1", null, "java/lang/Object", new String[] { "java/lang/Runnable" });

classWriter.visitSource("IPCClient.java", null);

classWriter.visitOuterClass("com/jagrosh/discordipc/IPCClient", "startReading", "()V");

classWriter.visitInnerClass("com/jagrosh/discordipc/IPCClient$1", null, null, 0);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "val$localInstance", "Lcom/jagrosh/discordipc/IPCClient;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Lcom/jagrosh/discordipc/IPCClient;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lcom/jagrosh/discordipc/IPCClient;Lcom/jagrosh/discordipc/IPCClient;)V", "()V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(655, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/jagrosh/discordipc/IPCClient$1", "this$0", "Lcom/jagrosh/discordipc/IPCClient;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/jagrosh/discordipc/IPCClient$1", "val$localInstance", "Lcom/jagrosh/discordipc/IPCClient;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/IPCClient$1;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("this$0", "Lcom/jagrosh/discordipc/IPCClient;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "run", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(658, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/IPCClient$1", "this$0", "Lcom/jagrosh/discordipc/IPCClient;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/IPCClient$1", "val$localInstance", "Lcom/jagrosh/discordipc/IPCClient;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/IPCClient", "access$000", "(Lcom/jagrosh/discordipc/IPCClient;Lcom/jagrosh/discordipc/IPCClient;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(659, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/IPCClient$1;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
