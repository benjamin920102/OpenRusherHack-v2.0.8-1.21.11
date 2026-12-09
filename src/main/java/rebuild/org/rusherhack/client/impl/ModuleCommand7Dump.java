package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/ModuleCommand7.class
public final class ModuleCommand7Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/ModuleCommand7", null, "org/rusherhack/client/api/feature/command/ModuleCommand", null);

classWriter.visitSource("\u0391.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/CustomFontModule");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lorg/rusherhack/client/impl/CustomFontModule;Lorg/rusherhack/client/api/feature/module/IModule;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(135, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/api/feature/command/ModuleCommand", "<init>", "(Lorg/rusherhack/client/api/feature/module/IModule;)V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isHidden", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(138, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
