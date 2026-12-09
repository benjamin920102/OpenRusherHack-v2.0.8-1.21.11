package rebuild.com.github.weisj.jsvg.rh.attributes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType$2.class
public final class PreserveAspectRatio$AlignType$2Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType$2", null, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", null);

classWriter.visitSource("PreserveAspectRatio.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio", "AlignType", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType$2", null, null, ACC_FINAL | ACC_ENUM);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/lang/String;I)V", null, null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType$2;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "align", "(DD)D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DSUB);
methodVisitor.visitLdcInsn(new Double("2.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType$2;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("size1", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("size2", "D", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
