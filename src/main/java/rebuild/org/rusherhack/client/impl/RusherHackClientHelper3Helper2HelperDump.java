package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/RusherHackClientHelper3Helper2Helper.class
public final class RusherHackClientHelper3Helper2HelperDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/RusherHackClientHelper3Helper2Helper", null, "java/net/URLStreamHandler", null);

classWriter.visitSource("\u039e.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/RusherHackClientHelper3Helper2");

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_SYNTHETIC, "\u0178", "Lorg/rusherhack/client/impl/RusherHackClientHelper3Helper2;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lorg/rusherhack/client/impl/RusherHackClientHelper3Helper2;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/RusherHackClientHelper3Helper2Helper", "\u0178", "Lorg/rusherhack/client/impl/RusherHackClientHelper3Helper2;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/URLStreamHandler", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openConnection", "(Ljava/net/URL;)Ljava/net/URLConnection;", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/client/impl/URLConnectionAdapter");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/URLConnectionAdapter", "<init>", "(Lorg/rusherhack/client/impl/RusherHackClientHelper3Helper2Helper;Ljava/net/URL;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
