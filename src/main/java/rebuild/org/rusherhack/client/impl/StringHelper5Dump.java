package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/StringHelper5.class
public final class StringHelper5Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/rusherhack/client/impl/StringHelper5", null, "java/lang/Object", null);

classWriter.visitSource("\u01d3.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/AuthenticationHelper");

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "\u019f", "Lorg/rusherhack/client/impl/ClientHelper13;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "Properties");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "\u045e", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "TokenType");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "\u0126", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "RelyingParty");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/impl/ClientHelper13;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(298, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(DUP_X1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(DUP_X1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(299, label1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/StringHelper5", "\u0126", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(300, label2);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/StringHelper5", "\u045e", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(301, label3);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/client/impl/StringHelper5", "\u019f", "Lorg/rusherhack/client/impl/ClientHelper13;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(302, label4);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
