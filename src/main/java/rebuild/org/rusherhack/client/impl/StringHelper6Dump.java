package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/StringHelper6.class
public final class StringHelper6Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/StringHelper6", null, "org/rusherhack/client/impl/StringHelper3", null);

classWriter.visitSource("\u03d5.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/AuthenticationHelper");

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u0542", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "access_token");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u023a", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "refresh_token");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(346, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/client/impl/StringHelper3", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
