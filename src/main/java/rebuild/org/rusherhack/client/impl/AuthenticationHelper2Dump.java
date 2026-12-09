package rebuild.org.rusherhack.client.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/impl/AuthenticationHelper2.class
public final class AuthenticationHelper2Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/client/impl/AuthenticationHelper2", null, "java/lang/Object", null);

classWriter.visitSource("\u040a.java", null);

classWriter.visitNestHost("org/rusherhack/client/impl/AuthenticationHelper");

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u03c2", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "device_code");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u056c", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "user_code");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u0255", "I", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "expires_in");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u018a", "I", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "interval");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u0131", "Ljava/net/URI;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "verification_uri");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "\u00c3", "Ljava/lang/String;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lcom/google/gson/annotations/SerializedName;", true);
annotationVisitor0.visit("value", "message");
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(275, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
