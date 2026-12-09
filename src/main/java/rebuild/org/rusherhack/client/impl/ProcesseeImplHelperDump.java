package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/ProcesseeImplHelper.class
public final class ProcesseeImplHelperDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/ProcesseeImplHelper", null, "java/lang/Object", null);

classWriter.visitSource("\u0499.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/SearchModule");

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "\u0272", "Ljava/util/HashMap;", "Ljava/util/HashMap<Lnet/minecraft/class_2338;Lnet/minecraft/class_3545<Lnet/minecraft/class_265;Ljava/lang/Integer;>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "\u01ba", "Ljava/util/HashSet;", "Ljava/util/HashSet<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(601, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(602, label1);
methodVisitor.visitTypeInsn(NEW, "java/util/HashMap");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP_X2);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(POP2);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/ProcesseeImplHelper", "\u0272", "Ljava/util/HashMap;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(603, label2);
methodVisitor.visitTypeInsn(NEW, "java/util/HashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/ProcesseeImplHelper", "\u01ba", "Ljava/util/HashSet;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
