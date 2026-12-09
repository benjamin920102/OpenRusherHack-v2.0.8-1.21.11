package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter.class
public final class FeColorMatrix$LuminanceToAlphaFilterDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter", null, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", null);

classWriter.visitSource("FeColorMatrix.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix", "AffineRGBImageFilter", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter", "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix", "LuminanceToAlphaFilter", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(255, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "isLinear", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(259, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "filterRGB", "(III)I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(264, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter", "getRGB", "(I)[I", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(265, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "computeLuminance", "(III)I", false);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(266, label2);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitInsn(IAND);
methodVisitor.visitIntInsn(BIPUSH, 24);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$LuminanceToAlphaFilter;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label3, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("rgb", "I", null, label0, label3, 3);
methodVisitor.visitLocalVariable("argb", "[I", null, label1, label3, 4);
methodVisitor.visitLocalVariable("na", "I", null, label2, label3, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
